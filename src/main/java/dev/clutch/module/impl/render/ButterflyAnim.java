package dev.clutch.module.impl.render;

/**
 * ButterflyAnim - CS:GO butterfly knife inspect animation keyframes
 * Full balisong flip sequence (~5.0s)
 * 
 * CS:GO butterfly inspect phases:
 *   0-15:  draw from hip, settle
 *   15-25: open bite handle (handle A flips backward)
 *   25-35: aerial flip, balisong spins in air
 *   35-45: catch, close handle B over blade
 *   45-55: second aerial flip
 *   55-65: catch and settle
 *   65-80: idle settle back to hold
 * 
 * BF_OPEN_ANGLE = angle of handle B relative to blade (0=closed, 180=fully open)
 * BF_SAFE_ANGLE = angle of handle A (safe/bite handle)
 */
public class ButterflyAnim {

    public static final float LENGTH = 5.0f;
    public static final int FRAMES = 80;

    // ROT[frame] = {rx, ry, rz} whole knife world rotation degrees
    public static final float[][] ROT = {
        // f0 - start: held idle slightly angled
        { -10f, -95f, 0f},
        { -10f, -95f, 0f},
        // f2 - begin lift
        {  -9f, -97f, 1f},
        {  -7f,-100f, 3f},
        {  -4f,-105f, 6f},
        {  -1f,-110f,10f},
        // f6 - knife comes forward
        {   3f,-116f,15f},
        {   7f,-122f,21f},
        {  11f,-128f,27f},
        {  14f,-133f,32f},
        // f10 - level to show knife
        {  16f,-137f,35f},
        {  17f,-139f,36f},
        {  17f,-140f,36f},
        {  17f,-140f,36f},
        // f14 - pause showing knife flat
        {  17f,-140f,36f},
        {  17f,-140f,36f},
        // f16 - handle begins opening
        {  16f,-141f,35f},
        {  15f,-142f,34f},
        {  13f,-144f,32f},
        {  11f,-147f,29f},
        // f20 - aerial flip begins
        {   8f,-152f,25f},
        {   4f,-158f,20f},
        {  -1f,-165f,14f},
        {  -6f,-173f, 7f},
        { -11f,-182f, 0f},
        // f25 - mid flip, knife spinning
        { -15f,-191f,-7f},
        { -18f,-200f,-13f},
        { -20f,-208f,-18f},
        { -21f,-215f,-22f},
        { -21f,-221f,-25f},
        // f30 - top of flip arc
        { -20f,-226f,-26f},
        { -19f,-229f,-26f},
        { -17f,-231f,-24f},
        { -14f,-232f,-21f},
        { -11f,-231f,-17f},
        // f35 - catch
        {  -7f,-229f,-12f},
        {  -3f,-225f, -6f},
        {   1f,-220f, -0f},
        {   5f,-214f,  5f},
        {   8f,-208f, 10f},
        // f40
        {  11f,-202f, 14f},
        {  13f,-197f, 17f},
        {  14f,-193f, 18f},
        {  14f,-190f, 18f},
        {  14f,-188f, 18f},
        // f45 - settle after first catch
        {  14f,-187f, 18f},
        {  14f,-187f, 18f},
        {  14f,-187f, 18f},
        // f48 - second flip starts
        {  13f,-188f, 17f},
        {  12f,-190f, 16f},
        {  10f,-194f, 13f},
        {   7f,-199f,  9f},
        {   3f,-206f,  4f},
        {  -1f,-213f, -1f},
        // f54 - full second flip
        {  -6f,-221f, -7f},
        { -11f,-229f,-13f},
        { -15f,-236f,-18f},
        { -18f,-241f,-22f},
        { -20f,-244f,-24f},
        // f59 - peak of second flip
        { -21f,-246f,-25f},
        { -20f,-246f,-24f},
        { -18f,-244f,-21f},
        { -15f,-240f,-17f},
        { -11f,-234f,-12f},
        // f64 - second catch
        {  -7f,-227f, -6f},
        {  -2f,-219f,  0f},
        {   3f,-211f,  5f},
        {   7f,-204f, 10f},
        {  10f,-198f, 14f},
        // f69 - returning to idle
        {  12f,-193f, 16f},
        {  13f,-190f, 17f},
        {  13f,-188f, 17f},
        {  13f,-187f, 17f},
        // f73 - settling
        {  10f,-140f, 10f},
        {   6f,-122f,  6f},
        {   2f,-108f,  2f},
        { -2f,-100f,  1f},
        { -6f, -97f,  0f},
        // f78
        { -9f, -96f,  0f},
        {-10f, -95f,  0f},
    };

    // POS[frame] = {px, py, pz} in units/16
    public static final float[][] POS = {
        // f0 - idle position, slightly lowered
        {  0.0f,-0.35f,  0.0f},
        {  0.0f,-0.35f,  0.0f},
        // f2
        {  0.0f,-0.33f,  0.01f},
        {  0.01f,-0.29f, 0.02f},
        {  0.02f,-0.24f, 0.03f},
        {  0.03f,-0.18f, 0.04f},
        // f6
        {  0.04f,-0.12f, 0.05f},
        {  0.05f,-0.06f, 0.05f},
        {  0.06f, 0.00f, 0.05f},
        {  0.07f, 0.04f, 0.05f},
        // f10
        {  0.07f, 0.07f, 0.04f},
        {  0.07f, 0.09f, 0.04f},
        {  0.07f, 0.10f, 0.04f},
        {  0.07f, 0.10f, 0.04f},
        // f14 - flat show pose
        {  0.07f, 0.10f, 0.04f},
        {  0.07f, 0.10f, 0.04f},
        // f16 - handle opening
        {  0.07f, 0.10f, 0.04f},
        {  0.07f, 0.09f, 0.04f},
        {  0.06f, 0.07f, 0.05f},
        {  0.05f, 0.04f, 0.05f},
        // f20 - flip
        {  0.04f, 0.01f, 0.06f},
        {  0.03f,-0.03f, 0.06f},
        {  0.02f,-0.07f, 0.06f},
        {  0.01f,-0.11f, 0.06f},
        {  0.0f,-0.14f,  0.06f},
        // f25
        { -0.01f,-0.17f, 0.05f},
        { -0.02f,-0.19f, 0.05f},
        { -0.02f,-0.20f, 0.05f},
        { -0.02f,-0.20f, 0.05f},
        { -0.02f,-0.20f, 0.05f},
        // f30
        { -0.01f,-0.19f, 0.05f},
        { -0.01f,-0.18f, 0.05f},
        {  0.0f,-0.16f,  0.05f},
        {  0.01f,-0.14f, 0.05f},
        {  0.02f,-0.11f, 0.05f},
        // f35 - catch
        {  0.03f,-0.09f, 0.05f},
        {  0.04f,-0.07f, 0.05f},
        {  0.05f,-0.05f, 0.05f},
        {  0.05f,-0.04f, 0.05f},
        {  0.06f,-0.03f, 0.04f},
        // f40
        {  0.06f,-0.02f, 0.04f},
        {  0.06f,-0.01f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        // f45 - pause
        {  0.06f, 0.00f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        // f48 - second flip
        {  0.05f,-0.01f, 0.04f},
        {  0.04f,-0.03f, 0.05f},
        {  0.03f,-0.06f, 0.05f},
        {  0.02f,-0.09f, 0.06f},
        {  0.01f,-0.13f, 0.06f},
        {  0.00f,-0.16f, 0.06f},
        // f54
        { -0.01f,-0.19f, 0.05f},
        { -0.02f,-0.21f, 0.05f},
        { -0.02f,-0.22f, 0.05f},
        { -0.02f,-0.22f, 0.05f},
        { -0.02f,-0.21f, 0.05f},
        // f59
        { -0.01f,-0.20f, 0.05f},
        { -0.01f,-0.18f, 0.05f},
        {  0.0f,-0.15f,  0.05f},
        {  0.01f,-0.12f, 0.05f},
        {  0.03f,-0.09f, 0.05f},
        // f64 - second catch
        {  0.04f,-0.07f, 0.05f},
        {  0.05f,-0.05f, 0.05f},
        {  0.05f,-0.03f, 0.05f},
        {  0.06f,-0.01f, 0.04f},
        {  0.06f, 0.00f, 0.04f},
        // f69 - return
        {  0.06f, 0.01f, 0.04f},
        {  0.06f, 0.01f, 0.04f},
        {  0.06f, 0.01f, 0.04f},
        {  0.06f, 0.01f, 0.04f},
        // f73 - settling home
        {  0.04f,-0.04f, 0.02f},
        {  0.02f,-0.15f, 0.01f},
        {  0.01f,-0.25f, 0.01f},
        {  0.00f,-0.31f, 0.00f},
        { -0.01f,-0.34f, 0.00f},
        // f78
        {  0.0f,-0.35f,  0.0f},
        {  0.0f,-0.35f,  0.0f},
    };

    // Handle open/close angles for the balisong flip animation
    // BF_HANDLE_A[frame] = bite handle angle (degrees, 0=closed/over blade, 180=fully open)
    // BF_HANDLE_B[frame] = safe handle angle (degrees, 0=closed/over blade, 180=fully open)
    public static final float[] BF_HANDLE_A = {
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f0-9
         0f,  0f,  0f,  0f,  0f,  0f, // f10-15
        20f, 55f, 90f,120f,150f,170f,180f,180f,180f,180f,  // f16-25 (A opens)
       180f,180f,180f,180f,180f,180f,180f,180f,180f,180f,  // f26-35
       180f,180f,180f,180f,150f,120f, 90f, 55f, 20f,  5f,  // f36-45 (A closes)
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f46-55
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f56-65
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f66-75
         0f,  0f,  0f,  0f  // f76-79
    };

    public static final float[] BF_HANDLE_B = {
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f0-9
         0f,  0f,  0f,  0f,  0f,  0f, // f10-15
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f16-25
         0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f,  0f, // f26-35
         0f,  0f,  0f,  0f, 20f, 55f, 90f,120f,150f,175f, // f36-45 (B opens on catch)
       180f,180f,180f, // f46-48
       170f,140f,100f, 65f, 35f, 10f,  // f49-54 (B closes for flip)
         0f,  0f,  0f,  0f,  0f,  0f, // f55-60
         0f,  0f,  0f, 20f, 60f,100f,140f,170f,180f,180f, // f61-70 (B reopens)
       180f,180f,180f,170f,120f, 70f, 30f,  5f,  0f,  0f  // f71-79 (B closes)
    };
}
