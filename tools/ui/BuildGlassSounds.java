import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

/** Original Clutch UI cues. No sampled Apple, game, or commercial audio. */
public final class BuildGlassSounds {
    private static final int RATE = 48_000;
    private record Note(double delay, double frequency, double amplitude, double decay) {}
    private record Cue(double duration, double tactile, Note[] notes) {}

    public static void main(String[] arguments) throws Exception {
        Path directory = Path.of(arguments.length == 0 ? "src/main/resources/assets/client/sound/ui" : arguments[0]);
        Files.createDirectories(directory);
        Map<String, Cue> cues = new LinkedHashMap<>();
        cues.put("gui_open", cue(.30, .012, note(0, 660, .16, .070), note(.050, 990, .11, .085)));
        cues.put("gui_close", cue(.24, .010, note(0, 660, .13, .060), note(.045, 440, .12, .060)));
        cues.put("gui_open_button", cue(.18, .025, note(0, 760, .17, .040)));
        cues.put("gui_click", cue(.10, .075, note(0, 460, .14, .018)));
        cues.put("gui_hover", cue(.08, .005, note(0, 1450, .065, .013)));
        cues.put("gui_category", cue(.17, .020, note(0, 790, .15, .038)));
        cues.put("gui_theme", cue(.24, .008, note(0, 880, .12, .070), note(.025, 1320, .060, .055)));
        cues.put("gui_bind", cue(.22, .014, note(0, 700, .13, .042), note(.042, 1050, .11, .050)));
        cues.put("gui_binding", cue(.19, .012, note(0, 850, .10, .045), note(.028, 1080, .065, .035)));
        cues.put("gui_key_click", cue(.075, .050, note(0, 520, .090, .012)));
        cues.put("gui_clear", cue(.15, .024, note(0, 520, .11, .030)));
        cues.put("gui_slider", cue(.065, .014, note(0, 970, .080, .010)));
        cues.put("gui_scroll", cue(.055, .009, note(0, 610, .065, .008)));
        cues.put("gui_mode_multi", cue(.115, .025, note(0, 710, .12, .022)));
        cues.put("gui_module_open", cue(.18, .013, note(0, 740, .13, .045)));
        cues.put("gui_module_close", cue(.15, .013, note(0, 570, .12, .032)));
        cues.put("gui_multi_open", cue(.16, .015, note(0, 890, .11, .040)));
        cues.put("gui_multi_close", cue(.14, .015, note(0, 670, .10, .032)));
        cues.put("gui_boolean_enable", cue(.19, .018, note(0, 680, .12, .032), note(.027, 1020, .08, .040)));
        cues.put("gui_boolean_disable", cue(.17, .018, note(0, 630, .10, .030), note(.025, 470, .09, .030)));
        cues.put("gui_boolean2_enable", cues.get("gui_boolean_enable"));
        cues.put("gui_boolean2_disable", cues.get("gui_boolean_disable"));
        cues.put("gui_boolean3_enable", cues.get("gui_boolean_enable"));
        cues.put("gui_boolean3_disable", cues.get("gui_boolean_disable"));
        cues.put("gui_deny", cue(.22, .006, note(0, 370, .105, .040), note(.045, 300, .080, .042)));
        for (Map.Entry<String, Cue> entry : cues.entrySet()) {
            Cue cue = entry.getValue();
            int frames = (int) Math.ceil(cue.duration() * RATE);
            byte[] pcm = new byte[frames * 2];
            Random random = new Random(0xC1A7C4L + entry.getKey().hashCode());
            double noiseLowPass = 0;
            double peak = 0;
            double squared = 0;
            for (int frame = 0; frame < frames; frame++) {
                double t = frame / (double) RATE;
                double sample = 0;
                for (Note note : cue.notes()) {
                    double age = t - note.delay();
                    if (age < 0) continue;
                    double attack = 1 - Math.exp(-age / .0018);
                    double envelope = attack * Math.exp(-age / note.decay());
                    double phase = 2 * Math.PI * note.frequency() * age;
                    sample += note.amplitude() * envelope * (
                        Math.sin(phase) + .19 * Math.sin(phase * 2.756) * Math.exp(-age / .022)
                            + .045 * Math.sin(phase * 5.404) * Math.exp(-age / .010));
                }
                // A low-passed, quickly damped tactile transient; no high-frequency digital click.
                noiseLowPass += ((random.nextDouble() * 2 - 1) - noiseLowPass) * .12;
                sample += noiseLowPass * cue.tactile() * Math.exp(-t / .004) * (1 - Math.exp(-t / .0006));
                double fade = Math.min(1, Math.min(t / .001, (cue.duration() - t) / .025));
                sample *= Math.max(0, fade);
                peak = Math.max(peak, Math.abs(sample));
                squared += sample * sample;
                if (Math.abs(sample) > .8) throw new IllegalStateException("Unexpected sound clipping: " + entry.getKey());
                short value = (short) Math.round(sample * 32767);
                pcm[frame * 2] = (byte) value;
                pcm[frame * 2 + 1] = (byte) (value >>> 8);
            }
            AudioFormat format = new AudioFormat(RATE, 16, 1, true, false);
            try (AudioInputStream stream = new AudioInputStream(new ByteArrayInputStream(pcm), format, frames)) {
                Path output = directory.resolve(entry.getKey() + ".wav");
                AudioSystem.write(stream, AudioFileFormat.Type.WAVE, output.toFile());
                System.out.printf("%s: %.0f ms, peak %.3f, RMS %.3f, %d bytes%n", entry.getKey(), cue.duration() * 1000,
                    peak, Math.sqrt(squared / frames), Files.size(output));
            }
        }
    }

    private static Cue cue(double duration, double tactile, Note... notes) {
        return new Cue(duration, tactile, notes);
    }

    private static Note note(double delay, double frequency, double amplitude, double decay) {
        return new Note(delay, frequency, amplitude, decay);
    }
}
