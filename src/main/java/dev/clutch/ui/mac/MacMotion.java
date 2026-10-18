package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Frame-rate independent animation channel. Two flavours:
 * a critically-damped "towards" for hover/press states, and a spring that can
 * overshoot for widgets that enter the desktop. Kept allocation-free: one
 * instance per animated property.
 */
@Environment(EnvType.CLIENT)
public final class MacMotion {
    private float value;
    private float velocity;
    private long lastNanos;
    private float duration = MacStyle.DUR_MEDIUM;

    public MacMotion() { this(0.0F); }

    public MacMotion(float initial) {
        this.value = initial;
    }

    /** Sets the target transition duration (seconds) and returns this. */
    public MacMotion duration(float seconds) {
        this.duration = seconds;
        return this;
    }

    public void jump(float target) {
        this.value = target;
        this.velocity = 0.0F;
        this.lastNanos = 0L;
    }

    /** Smoothly approaches 1 when active, 0 otherwise. */
    public float towards(boolean active) {
        return approach(active ? 1.0F : 0.0F, active ? 16.0F : 11.0F);
    }

    public float approach(float target) {
        return approach(target, 14.0F);
    }

    public float approach(float target, float responsiveness) {
        float dt = step();
        if (dt <= 0.0F) return value;
        // Exponential smoothing expressed as a stable per-second rate.
        float factor = 1.0F - (float) Math.exp(-dt * responsiveness);
        value += (target - value) * factor;
        if (Math.abs(target - value) < 0.0005F) value = target;
        return value;
    }

    /** Damped spring towards a target; may overshoot for bounce. */
    public float spring(float target, float stiffness, float damping) {
        float dt = step();
        if (dt <= 0.0F) return value;
        float sub = Math.min(dt, 1.0F / 30.0F);
        int steps = Math.max(1, (int) Math.ceil(dt / sub));
        for (int i = 0; i < steps; i++) {
            float force = (target - value) * stiffness;
            velocity += force * sub;
            velocity *= (float) Math.exp(-damping * sub);
            value += velocity * sub;
        }
        if (Math.abs(target - value) < 0.0005F && Math.abs(velocity) < 0.0005F) {
            value = target;
            velocity = 0.0F;
        }
        return value;
    }

    /** Progress from the current value to a target using an explicit duration. */
    public float timed(float target, float seconds) {
        float dt = step();
        if (dt <= 0.0F || seconds <= 0.0F) return value;
        float delta = target - value;
        float maxStep = dt / seconds;
        if (Math.abs(delta) <= maxStep) value = target;
        else value += Math.signum(delta) * maxStep;
        return value;
    }

    public float value() { return value; }

    public void set(float value) { this.value = value; }

    public float duration() { return duration; }

    private float step() {
        long now = System.nanoTime();
        if (lastNanos == 0L) {
            lastNanos = now;
            return 0.0F;
        }
        float dt = (now - lastNanos) / 1_000_000_000.0F;
        lastNanos = now;
        if (dt < 0.0F) return 0.0F;
        return Math.min(dt, 0.1F);
    }

    /** Persisted microseconds-independent inverse-lerp helper. */
    public static float lerp(float a, float b, float t) {
        return a + (b - a) * MacStyle.clamp01(t);
    }
}
