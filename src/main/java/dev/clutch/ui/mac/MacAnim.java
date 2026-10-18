package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Animation toolkit for the desktop: a full easing library, spring/tween
 * channels with named presets, keyframed timelines, sequences and the small
 * motion helpers (shake, breathe, pulse, marquee, count-up, stagger) that the
 * widgets share. Everything is time-based and allocation-light.
 */
@Environment(EnvType.CLIENT)
public final class MacAnim {
    private MacAnim() {}

    public static final float PI = (float) Math.PI;
    public static final float TAU = (float) (Math.PI * 2.0);

    // --- Easings -------------------------------------------------------------

    public static float linear(float t) { return clamp(t); }

    public static float inQuad(float t) { t = clamp(t); return t * t; }
    public static float outQuad(float t) { t = clamp(t); return 1.0F - (1.0F - t) * (1.0F - t); }
    public static float inOutQuad(float t) {
        t = clamp(t);
        return t < 0.5F ? 2.0F * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 2.0F) / 2.0F;
    }

    public static float inCubic(float t) { t = clamp(t); return t * t * t; }
    public static float outCubic(float t) { float p = 1.0F - clamp(t); return 1.0F - p * p * p; }
    public static float inOutCubic(float t) {
        t = clamp(t);
        return t < 0.5F ? 4.0F * t * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 3.0F) / 2.0F;
    }

    public static float inQuart(float t) { t = clamp(t); return t * t * t * t; }
    public static float outQuart(float t) { float p = 1.0F - clamp(t); return 1.0F - p * p * p * p; }
    public static float inOutQuart(float t) {
        t = clamp(t);
        return t < 0.5F ? 8.0F * t * t * t * t : 1.0F - (float) Math.pow(-2.0F * t + 2.0F, 4.0F) / 2.0F;
    }

    public static float inExpo(float t) {
        t = clamp(t);
        return t <= 0.0F ? 0.0F : (float) Math.pow(2.0F, 10.0F * t - 10.0F);
    }

    public static float outExpo(float t) {
        t = clamp(t);
        return t >= 1.0F ? 1.0F : 1.0F - (float) Math.pow(2.0F, -10.0F * t);
    }

    public static float inOutExpo(float t) {
        t = clamp(t);
        if (t <= 0.0F) return 0.0F;
        if (t >= 1.0F) return 1.0F;
        return t < 0.5F ? (float) Math.pow(2.0F, 20.0F * t - 10.0F) / 2.0F
            : (2.0F - (float) Math.pow(2.0F, -20.0F * t + 10.0F)) / 2.0F;
    }

    public static float outSine(float t) { return (float) Math.sin(clamp(t) * PI * 0.5F); }
    public static float inSine(float t) { return 1.0F - (float) Math.cos(clamp(t) * PI * 0.5F); }
    public static float inOutSine(float t) { return -((float) Math.cos(PI * clamp(t)) - 1.0F) * 0.5F; }

    public static float outBack(float t) {
        t = clamp(t);
        float c = 1.70158F;
        float p = t - 1.0F;
        return 1.0F + (c + 1.0F) * p * p * p + c * p * p;
    }

    public static float inBack(float t) {
        t = clamp(t);
        float c = 1.70158F;
        return (c + 1.0F) * t * t * t - c * t * t;
    }

    public static float outElastic(float t) {
        t = clamp(t);
        if (t <= 0.0F) return 0.0F;
        if (t >= 1.0F) return 1.0F;
        float c = TAU / 3.0F;
        return (float) Math.pow(2.0F, -10.0F * t) * (float) Math.sin((t * 10.0F - 0.75F) * c) + 1.0F;
    }

    public static float outBounce(float t) {
        t = clamp(t);
        float n = 7.5625F;
        float d = 2.75F;
        if (t < 1.0F / d) return n * t * t;
        if (t < 2.0F / d) {
            t -= 1.5F / d;
            return n * t * t + 0.75F;
        }
        if (t < 2.5F / d) {
            t -= 2.25F / d;
            return n * t * t + 0.9375F;
        }
        t -= 2.625F / d;
        return n * t * t + 0.984375F;
    }

    public static float clamp(float t) {
        return t < 0.0F ? 0.0F : t > 1.0F ? 1.0F : t;
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * clamp(t);
    }

    // --- Channels ------------------------------------------------------------

    /** Named curve presets for {@link Channel}. */
    public enum Preset {
        /** Quick settle, slight overshoot. */
        SNAPPY(0.18F, 1.0F, 0.0F),
        /** Gentle, no overshoot. */
        SMOOTH(0.28F, 0.0F, 0.0F),
        /** Bouncy entrance. */
        SPRINGY(0.42F, 1.0F, 0.0F),
        /** Very slow drift, for ambient motion. */
        AMBIENT(1.60F, 0.0F, 0.0F),
        /** Instant. */
        INSTANT(0.0F, 0.0F, 0.0F);

        final float duration;
        final float overshoot;
        final float delay;

        Preset(float duration, float overshoot, float delay) {
            this.duration = duration;
            this.overshoot = overshoot;
            this.delay = delay;
        }
    }

    /**
     * A single animated scalar with a delay, a duration and an optional
     * overshoot curve. Frame-rate independent: {@link #update()} advances it.
     */
    public static final class Channel {
        private float value;
        private float from;
        private float to;
        private float elapsed;
        private float duration = 0.24F;
        private float delay;
        private float overshoot;
        private long lastNanos;
        private boolean running;

        public Channel() {
            this(0.0F);
        }

        public Channel(float initial) {
            this.value = initial;
            this.from = initial;
            this.to = initial;
        }

        public Channel preset(Preset preset) {
            this.duration = preset.duration;
            this.overshoot = preset.overshoot;
            this.delay = preset.delay;
            return this;
        }

        public Channel duration(float seconds) {
            this.duration = Math.max(0.0F, seconds);
            return this;
        }

        public Channel delay(float seconds) {
            this.delay = Math.max(0.0F, seconds);
            return this;
        }

        public Channel overshoot(float amount) {
            this.overshoot = amount;
            return this;
        }

        public Channel to(float target) {
            return to(target, true);
        }

        public Channel to(float target, boolean restart) {
            if (!restart && Math.abs(target - to) < 0.0001F) return this;
            this.from = value;
            this.to = target;
            this.elapsed = 0.0F;
            this.running = true;
            return this;
        }

        public void jump(float target) {
            value = target;
            from = target;
            to = target;
            elapsed = 0.0F;
            running = false;
        }

        public float update() {
            if (!running) return value;
            float dt = step();
            if (dt <= 0.0F) return value;
            if (delay > 0.0F) {
                delay -= dt;
                if (delay > 0.0F) return value;
                dt = -delay;
                delay = 0.0F;
            }
            elapsed += dt;
            if (duration <= 0.0F) {
                value = to;
                running = false;
                return value;
            }
            float t = clamp(elapsed / duration);
            float eased = overshoot > 0.0F
                ? lerp(outCubic(t), outBack(t), clamp(overshoot))
                : outCubic(t);
            value = from + (to - from) * eased;
            if (t >= 1.0F) {
                value = to;
                running = false;
            }
            return value;
        }

        public float value() {
            return value;
        }

        public boolean running() {
            return running;
        }

        private float step() {
            long now = System.nanoTime();
            if (lastNanos == 0L) {
                lastNanos = now;
                return 0.0F;
            }
            float dt = (now - lastNanos) / 1_000_000_000.0F;
            lastNanos = now;
            return Math.max(0.0F, Math.min(dt, 0.1F));
        }
    }

    /** Multi-stop keyframe track with per-segment easing. */
    public static final class Timeline {
        private final float[] times;
        private final float[] values;
        private float cursor;
        private boolean looping;

        public Timeline(float[] times, float[] values) {
            this.times = times;
            this.values = values;
        }

        public Timeline looping(boolean value) {
            this.looping = value;
            return this;
        }

        public void reset() {
            cursor = 0.0F;
        }

        public float advance(float deltaSeconds) {
            if (times.length == 0 || times.length != values.length) return 0.0F;
            float total = times[times.length - 1];
            if (total <= 0.0F) return values[0];
            cursor += deltaSeconds;
            if (looping) {
                cursor = cursor % total;
            } else if (cursor > total) {
                cursor = total;
            }
            return sample(cursor);
        }

        public float sample(float time) {
            if (time <= times[0]) return values[0];
            for (int i = 1; i < times.length; i++) {
                if (time <= times[i]) {
                    float span = Math.max(0.0001F, times[i] - times[i - 1]);
                    float t = (time - times[i - 1]) / span;
                    return lerp(values[i - 1], values[i], inOutCubic(t));
                }
            }
            return values[values.length - 1];
        }
    }

    /** Runs a list of channels one after another with fixed spacing. */
    public static final class Sequence {
        private final Channel[] channels;
        private int active;

        public Sequence(Channel... channels) {
            this.channels = channels;
            if (channels.length > 0) channels[0].to(1.0F);
        }

        public void restart() {
            active = 0;
            for (Channel channel : channels) channel.jump(0.0F);
            if (channels.length > 0) channels[0].to(1.0F);
        }

        public void update() {
            if (active >= channels.length) return;
            Channel channel = channels[active];
            channel.update();
            if (channel.value() >= 0.999F && !channel.running()) {
                active++;
                if (active < channels.length) channels[active].to(1.0F);
            }
        }
    }

    // --- Motion helpers ------------------------------------------------------

    /** Deterministic shake that decays over {@code duration} seconds. */
    public static float shake(long seed, float elapsed, float duration, float amplitude) {
        if (elapsed <= 0.0F || elapsed >= duration) return 0.0F;
        float decay = 1.0F - elapsed / duration;
        float wave = (float) Math.sin(elapsed * 52.0F + seed * 0.37F);
        return wave * decay * decay * amplitude;
    }

    /** Slow breathing value in [-1, 1] for ambient pulsing. */
    public static float breathe(long seed, float speed) {
        return (float) Math.sin(System.nanoTime() / 1_000_000_000.0 * speed + seed * 0.71F);
    }

    /** 0..1 pulse that peaks every {@code period} seconds. */
    public static float pulse(float period) {
        if (period <= 0.0F) return 0.0F;
        float phase = (System.nanoTime() % (long) (period * 1_000_000_000.0)) / (period * 1_000_000_000.0F);
        return (float) Math.sin(phase * PI);
    }

    /** Marquee offset in pixels for text that overflows its box. */
    public static float marquee(float textWidth, float boxWidth, float speed, float startDelay) {
        if (textWidth <= boxWidth) return 0.0F;
        float travel = textWidth - boxWidth + 24.0F;
        float period = travel / Math.max(1.0F, speed) + startDelay * 2.0F;
        float phase = (System.nanoTime() % (long) (period * 1_000_000_000.0)) / (period * 1_000_000_000.0F);
        if (phase < startDelay / period) return 0.0F;
        float t = (phase - startDelay / period) / (1.0F - 2.0F * startDelay / period);
        double tri = 1.0 - Math.abs(2.0 * t - 1.0);
        return (float) tri * travel;
    }

    /** Animated number roll (odometer). */
    public static float countUp(float from, float target, float elapsed, float duration) {
        return lerp(from, target, outCubic(clamp(elapsed / Math.max(0.001F, duration))));
    }

    /** Staggered delays for a list of items entering a screen. */
    public static float stagger(int index, float stepSeconds) {
        return Math.max(0, index) * stepSeconds;
    }

    /** A wobble used by the hover-spring on cards. */
    public static float springLift(float progress, float distance) {
        return (1.0F - outBack(progress)) * distance;
    }
}
