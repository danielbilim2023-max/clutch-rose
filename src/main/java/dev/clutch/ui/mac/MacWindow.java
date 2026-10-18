package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

/**
 * Thin GLFW bridge for the macOS window chrome: it hides the OS title bar while
 * the desktop is active, wires the traffic-light buttons to real window
 * actions, lets the drawn title bar drag the window, and swaps the system
 * cursor so clickables read as pointer targets (Apple HIG).
 *
 * <p>Every call is guarded and happens on the render thread; if GLFW rejects a
 * request the client simply keeps the native frame.</p>
 */
@Environment(EnvType.CLIENT)
public final class MacWindow {
    public static final int CURSOR_ARROW = 0;
    public static final int CURSOR_HAND = 1;
    public static final int CURSOR_IBEAM = 2;

    private static boolean frameless;
    private static boolean cursorHidden;
    private static long arrowCursor;
    private static long handCursor;
    private static long ibeamCursor;
    private static int cursorKind = -1;
    private static boolean dragging;
    private static int dragWinX;
    private static int dragWinY;
    private static double dragGrabX;
    private static double dragGrabY;

    private MacWindow() {}

    private static long handle() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return 0L;
        return client.getWindow().getHandle();
    }

    private static boolean usable(long handle) {
        return handle != 0L && GLFW.glfwGetWindowMonitor(handle) == 0L;
    }

    /** Hides (or restores) the native title bar / border. */
    public static void setFrameless(boolean value) {
        long h = handle();
        if (!usable(h)) {
            frameless = false;
            return;
        }
        try {
            int wanted = value ? GLFW.GLFW_FALSE : GLFW.GLFW_TRUE;
            if (GLFW.glfwGetWindowAttrib(h, GLFW.GLFW_DECORATED) != wanted) {
                GLFW.glfwSetWindowAttrib(h, GLFW.GLFW_DECORATED, wanted);
            }
            frameless = value;
        } catch (Throwable error) { MacLog.once("MacWindow", error);
            frameless = false;
        }
    }

    public static boolean isFrameless() {
        return frameless;
    }

    public static void close() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) client.scheduleStop();
    }

    public static void minimize() {
        long h = handle();
        if (usable(h)) {
            try {
                GLFW.glfwIconifyWindow(h);
            } catch (Throwable error) { MacLog.once("MacWindow", error); }
        }
    }

    /** Zoom (maximise / restore), matching the green macOS button. */
    public static void zoom() {
        long h = handle();
        if (!usable(h)) return;
        try {
            if (GLFW.glfwGetWindowAttrib(h, GLFW.GLFW_MAXIMIZED) == GLFW.GLFW_TRUE) {
                GLFW.glfwRestoreWindow(h);
            } else {
                GLFW.glfwMaximizeWindow(h);
            }
        } catch (Throwable error) { MacLog.once("MacWindow", error); }
    }

    /** Mouse position inside the window content area, for drag maths. */
    private static double[] cursorInWindow(long h) {
        double[] x = new double[1];
        double[] y = new double[1];
        GLFW.glfwGetCursorPos(h, x, y);
        return new double[]{x[0], y[0]};
    }

    public static void beginDrag() {
        long h = handle();
        if (!usable(h)) return;
        try {
            int[] wx = new int[1];
            int[] wy = new int[1];
            GLFW.glfwGetWindowPos(h, wx, wy);
            double[] cursor = cursorInWindow(h);
            dragWinX = wx[0];
            dragWinY = wy[0];
            dragGrabX = cursor[0];
            dragGrabY = cursor[1];
            dragging = GLFW.glfwGetMouseButton(h, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        } catch (Throwable error) { MacLog.once("MacWindow", error);
            dragging = false;
        }
    }

    public static void drag() {
        long h = handle();
        if (!dragging || !usable(h)) return;
        try {
            if (GLFW.glfwGetMouseButton(h, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
                dragging = false;
                return;
            }
            double[] cursor = cursorInWindow(h);
            GLFW.glfwSetWindowPos(h, dragWinX + (int) Math.round(cursor[0] - dragGrabX),
                dragWinY + (int) Math.round(cursor[1] - dragGrabY));
        } catch (Throwable error) { MacLog.once("MacWindow", error);
            dragging = false;
        }
    }

    public static void endDrag() {
        dragging = false;
    }

    /** Hides the OS pointer while the desktop draws its own software cursor. */
    public static void setCursorHidden(boolean value) {
        if (value == cursorHidden) return;
        long h = handle();
        if (h == 0L) {
            cursorHidden = value;
            return;
        }
        try {
            GLFW.glfwSetInputMode(h, GLFW.GLFW_CURSOR,
                value ? GLFW.GLFW_CURSOR_HIDDEN : GLFW.GLFW_CURSOR_NORMAL);
        } catch (Throwable error) { MacLog.once("MacWindow", error); }
        cursorHidden = value;
    }

    /** Swaps the OS cursor only when the requested style actually changes. */
    public static void setCursor(int kind) {
        if (kind == cursorKind) return;
        long h = handle();
        if (!usable(h)) return;
        try {
            if (arrowCursor == 0L) arrowCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_ARROW_CURSOR);
            if (handCursor == 0L) handCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_HAND_CURSOR);
            if (ibeamCursor == 0L) ibeamCursor = GLFW.glfwCreateStandardCursor(GLFW.GLFW_IBEAM_CURSOR);
            long cursor = switch (kind) {
                case CURSOR_HAND -> handCursor;
                case CURSOR_IBEAM -> ibeamCursor;
                default -> arrowCursor;
            };
            GLFW.glfwSetCursor(h, cursor);
            cursorKind = kind;
        } catch (Throwable error) { MacLog.once("MacWindow", error);
            cursorKind = kind;
        }
    }
}
