package dev.clutch.ui.menu;

/** Frame-rate independent animation. Interactive geometry remains stationary. */
public final class MenuMotion {
    private double value;
    private long lastTime;

    public float towards(boolean active) {
        long now = System.nanoTime();
        double dt = lastTime == 0 ? 1.0 / 60.0 : Math.min(0.05, Math.max(0.0, (now - lastTime) / 1_000_000_000.0));
        lastTime = now;
        double target = active ? 1 : 0;
        if (MenuPreferences.reducedMotion()) value = target;
        else value += (target - value) * (1 - Math.exp(-dt * (active ? 18 : 12)));
        if (Math.abs(target - value) < 0.001) value = target;
        return (float)value;
    }
}
