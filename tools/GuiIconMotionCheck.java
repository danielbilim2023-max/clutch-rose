package dev.clutch.ui.icon;

/** Standalone interaction timing check; requires compiled GuiIcons classes. */
public final class GuiIconMotionCheck {
    private static final long FRAME = 30_000_000L;
    private static final long CYCLE = 32 * FRAME;

    public static void main(String[] args) {
        GuiIcons.Motion motion = new GuiIcons.Motion();
        long start = 1_000_000_000L;
        check(motion.frameAt(start, false, true) == 0, "idle");
        check(motion.frameAt(start, true, true) == 0, "entry");
        for (int frame = 0; frame < 32; frame++) {
            check(motion.frameAt(start + frame * FRAME, true, true) == frame, "frame " + frame);
        }
        check(motion.frameAt(start + CYCLE, true, true) == 0, "loop seam");
        check(motion.frameAt(start + CYCLE + 5 * FRAME, true, true) == 5, "second loop");
        check(motion.frameAt(start + CYCLE + 5 * FRAME + FRAME / 2, false, true) == 5, "exit retains current frame");
        check(motion.frameAt(start + CYCLE + 31 * FRAME, false, true) == 31, "exit completes cycle");
        check(motion.frameAt(start + CYCLE * 2, false, true) == 0, "exit returns to idle");
        check(motion.frameAt(start + CYCLE * 4, false, true) == 0, "idle remains stable");
        check(motion.frameAt(start + CYCLE * 4, true, true) == 0, "reentry restarts");
        check(motion.frameAt(start + CYCLE * 4 + 7 * FRAME, true, false) == 0, "reduced motion");
        check(motion.frameAt(start + CYCLE * 5, true, true) == 0, "motion resumes at beginning");
        motion.reset();
        check(motion.frameAt(start + CYCLE * 6, false, true) == 0, "manual reset");
        System.out.println("Passed: idle, all 32 frames, loop seam, hover exit completion, reentry, reduced motion, reset.");
    }

    private static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
    }
}
