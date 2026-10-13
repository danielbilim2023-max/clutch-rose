package dev.clutch.ui.motion;

/** Analytic critically damped spring. Its result is independent of frame rate. */
public final class SpringValue {
    private double value;
    private double velocity;

    public SpringValue(double value) {
        this.value = value;
    }

    public float update(double target, double seconds, double frequency) {
        double dt = Math.max(0.0, Math.min(0.1, seconds));
        double omega = Math.max(1.0, frequency);
        double offset = value - target;
        double impulse = velocity + omega * offset;
        double decay = Math.exp(-omega * dt);
        value = target + (offset + impulse * dt) * decay;
        velocity = (velocity - omega * impulse * dt) * decay;
        if (Math.abs(value - target) < 0.0001 && Math.abs(velocity) < 0.001) {
            value = target;
            velocity = 0.0;
        }
        return (float)value;
    }

    public void reset(double value) {
        this.value = value;
        this.velocity = 0.0;
    }

    public float get() {
        return (float)value;
    }
}
