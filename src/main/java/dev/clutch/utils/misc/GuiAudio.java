package dev.clutch.utils.misc;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Bounded playback for the client's short, bundled interface sounds. */
final class GuiAudio {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/GuiAudio");
   private static final Pattern SAMPLE_NAME = Pattern.compile("(?:gui/|ui/)?[a-z0-9_]+");
   private static final float PLAYBACK_RATE = 48000.0F;
   private static final int MAX_PENDING = 16;
   private static final int MAX_ACTIVE = 6;
   private static final int MAX_CACHED = 32;
   private static final int MAX_SAMPLE_BYTES = 2 * 1024 * 1024;
   private static final int MAX_CACHE_BYTES = 8 * 1024 * 1024;
   private static final long MAX_EVENT_AGE = TimeUnit.MILLISECONDS.toNanos(250);
   private static final long RETRY_DELAY = TimeUnit.SECONDS.toNanos(10);

   private final ArrayBlockingQueue<Request> pending = new ArrayBlockingQueue<>(MAX_PENDING);
   // Decoded samples and failures belong exclusively to the playback worker.
   private final Map<String, Sample> samples = new LinkedHashMap<>(MAX_CACHED, 0.75F, true);
   private final Set<String> unavailableSamples = new LinkedHashSet<>();
   private final ArrayDeque<Playback> active = new ArrayDeque<>();
   private final AtomicBoolean closed = new AtomicBoolean();
   private final AtomicBoolean warned = new AtomicBoolean();
   private final Thread worker;
   private int cachedBytes;
   private volatile long retryAfter;

   private GuiAudio() {
      worker = new Thread(this::run, "clutch-gui-audio");
      worker.setDaemon(true);
      try {
         Runtime.getRuntime().addShutdownHook(new Thread(this::shutdown, "clutch-gui-audio-shutdown"));
      } catch (IllegalStateException | SecurityException error) {
         warnOnce("Unable to register GUI audio cleanup", error);
      }
      worker.start();
   }

   static void play(String name, float volume) {
      play(name, volume, 1.0F);
   }

   static void play(String name, float volume, float pitch) {
      if (!Boolean.getBoolean("clutch.gui.sounds")) return; // disabled by default (same reason)
      if (name == null || name.isBlank() || !Float.isFinite(volume) || volume <= 0.0F) return;
      // This API only addresses packaged samples, never files or remote resources.
      if (!SAMPLE_NAME.matcher(name).matches()) return;
      float safeVolume = Math.min(1.0F, volume);
      float safePitch = Float.isFinite(pitch) ? Math.max(0.5F, Math.min(2.0F, pitch)) : 1.0F;
      Holder.INSTANCE.enqueue(new Request(name, safeVolume, safePitch, System.nanoTime()));
   }

   private void enqueue(Request request) {
      if (closed.get() || System.nanoTime() < retryAfter) return;
      if (!pending.offer(request)) {
         // Prefer current input feedback over playing old clicks after the user stops.
         pending.poll();
         pending.offer(request);
      }
   }

   private void run() {
      try {
         while (!closed.get()) {
            Request request = pending.poll(250, TimeUnit.MILLISECONDS);
            if (request == null || System.nanoTime() - request.createdAt() > MAX_EVENT_AGE) continue;
            if (System.nanoTime() < retryAfter || unavailableSamples.contains(request.name())) continue;
            try {
               Sample sample = sample(request.name());
               if (closed.get() || System.nanoTime() - request.createdAt() > MAX_EVENT_AGE) continue;
               start(sample, request.volume(), request.pitch());
            } catch (LineUnavailableException error) {
               // An unavailable device must not be retried for every key press.
               retryAfter = System.nanoTime() + RETRY_DELAY;
               pending.clear();
               warnOnce("GUI audio device unavailable; playback will retry later", error);
            } catch (Exception error) {
               warnOnce("Unable to play a GUI sound; unavailable sounds are skipped", error);
            }
         }
      } catch (InterruptedException ignored) {
         Thread.currentThread().interrupt();
      } finally {
         closed.set(true);
         pending.clear();
         closeActive();
         samples.clear();
         unavailableSamples.clear();
         cachedBytes = 0;
      }
   }

   private Sample sample(String name) throws Exception {
      Sample cached = samples.get(name);
      if (cached != null) return cached;
      Sample decoded;
      try {
         decoded = decode(name);
      } catch (Exception error) {
         if (unavailableSamples.size() >= MAX_CACHED) {
            unavailableSamples.remove(unavailableSamples.iterator().next());
         }
         unavailableSamples.add(name);
         throw error;
      }
      while (!samples.isEmpty() && (samples.size() >= MAX_CACHED
            || cachedBytes + decoded.pcm().length > MAX_CACHE_BYTES)) {
         String oldest = samples.keySet().iterator().next();
         cachedBytes -= samples.remove(oldest).pcm().length;
      }
      samples.put(name, decoded);
      cachedBytes += decoded.pcm().length;
      return decoded;
   }

   private Sample decode(String name) throws Exception {
      InputStream resource = GuiAudio.class.getResourceAsStream("/assets/client/sound/" + name + ".wav");
      if (resource == null) throw new IOException("Missing bundled GUI sound: " + name);
      try (InputStream input = new BufferedInputStream(resource);
           AudioInputStream source = AudioSystem.getAudioInputStream(input)) {
         AudioFormat sourceFormat = source.getFormat();
         float rate = sourceFormat.getSampleRate();
         int channels = sourceFormat.getChannels();
         if (!Float.isFinite(rate) || rate < 8000.0F || rate > 96000.0F || channels < 1 || channels > 2) {
            throw new IOException("Unsupported GUI audio format: " + name);
         }
         AudioFormat pcmFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED,
               PLAYBACK_RATE, 16, channels, channels * 2, PLAYBACK_RATE, false);
         try (AudioInputStream pcm = AudioSystem.getAudioInputStream(pcmFormat, source)) {
            byte[] bytes = pcm.readNBytes(MAX_SAMPLE_BYTES + pcmFormat.getFrameSize());
            if (bytes.length == 0 || bytes.length > MAX_SAMPLE_BYTES
                  || bytes.length % pcmFormat.getFrameSize() != 0
                  || bytes.length / (double)pcmFormat.getFrameSize() / PLAYBACK_RATE > 12.0) {
               throw new IOException("GUI sound is empty or exceeds the short-sound limit: " + name);
            }
            return new Sample(pcmFormat, bytes);
         }
      }
   }

   private void start(Sample sample, float volume, float pitch) throws LineUnavailableException {
      byte[] pcm = playbackPcm(sample, volume, pitch);
      Playback oldest = null;
      synchronized (active) {
         if (closed.get()) return;
         if (active.size() >= MAX_ACTIVE) oldest = active.removeFirst();
      }
      if (oldest != null) release(oldest);
      Clip clip;
      try {
         clip = AudioSystem.getClip();
      } catch (IllegalArgumentException | SecurityException error) {
         LineUnavailableException unavailable = new LineUnavailableException("No GUI audio output is available");
         unavailable.initCause(error);
         throw unavailable;
      }
      Playback playback = new Playback(clip);
      boolean started = false;
      try {
         clip.open(sample.format(), pcm, 0, pcm.length);
         clip.addLineListener(event -> {
            if (event.getType() == LineEvent.Type.STOP) release(playback);
            else if (event.getType() == LineEvent.Type.CLOSE) {
               synchronized (active) {
                  active.remove(playback);
               }
            }
         });
         synchronized (active) {
            if (closed.get()) return;
            active.addLast(playback);
         }
         if (!closed.get()) {
            clip.start();
            started = true;
         }
      } catch (IllegalArgumentException | SecurityException error) {
         LineUnavailableException unavailable = new LineUnavailableException("GUI audio output rejected PCM playback");
         unavailable.initCause(error);
         throw unavailable;
      } finally {
         if (!started) release(playback);
      }
   }

   private static byte[] playbackPcm(Sample sample, float volume, float pitch) {
      byte[] source = sample.pcm();
      if (volume == 1.0F && pitch == 1.0F) return source;
      int channels = sample.format().getChannels();
      int frameSize = sample.format().getFrameSize();
      int sourceFrames = source.length / frameSize;
      int frames = Math.max(1, (int)(sourceFrames / (double)pitch));
      byte[] output = new byte[frames * frameSize];
      for (int frame = 0; frame < frames; frame++) {
         double position = frame * (double)pitch;
         int first = Math.min(sourceFrames - 1, (int)position);
         int second = Math.min(sourceFrames - 1, first + 1);
         double fraction = position - first;
         for (int channel = 0; channel < channels; channel++) {
            int a = signedSample(source, first * frameSize + channel * 2);
            int b = signedSample(source, second * frameSize + channel * 2);
            int value = (int)Math.round((a + (b - a) * fraction) * volume);
            value = Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, value));
            int offset = frame * frameSize + channel * 2;
            output[offset] = (byte)value;
            output[offset + 1] = (byte)(value >> 8);
         }
      }
      // Software gain works even on mixers that expose no MASTER_GAIN control.
      return output;
   }

   private static int signedSample(byte[] pcm, int offset) {
      return (short)((pcm[offset] & 0xFF) | pcm[offset + 1] << 8);
   }

   private void release(Playback playback) {
      // Closing a playing Clip can itself emit STOP; claim cleanup before closing.
      if (!playback.released.compareAndSet(false, true)) return;
      synchronized (active) {
         active.remove(playback);
      }
      try {
         playback.clip.close();
      } catch (RuntimeException error) {
         warnOnce("Unable to close a GUI audio line", error);
      }
   }

   private void closeActive() {
      ArrayList<Playback> clips;
      synchronized (active) {
         clips = new ArrayList<>(active);
         active.clear();
      }
      for (Playback clip : clips) release(clip);
   }

   private void shutdown() {
      closed.set(true);
      pending.clear();
      worker.interrupt();
      closeActive();
      if (Thread.currentThread() != worker) {
         try {
            worker.join(500);
         } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private void warnOnce(String message, Exception error) {
      if (!closed.get() && warned.compareAndSet(false, true)) LOGGER.warn(message, error);
   }

   private record Request(String name, float volume, float pitch, long createdAt) { }
   private record Sample(AudioFormat format, byte[] pcm) { }

   private static final class Playback {
      private final Clip clip;
      private final AtomicBoolean released = new AtomicBoolean();

      private Playback(Clip clip) {
         this.clip = clip;
      }
   }

   private static final class Holder {
      private static final GuiAudio INSTANCE = new GuiAudio();
   }
}
