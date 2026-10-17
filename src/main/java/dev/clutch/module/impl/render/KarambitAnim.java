package dev.clutch.module.impl.render;

/**
 * KarambitAnim - CS:GO-style inspect animation keyframes
 * Matches the real CS:GO karambit inspect sequence (~3.0s)
 * Frame data reconstructed from CS:GO reference footage + timing analysis
 * 
 * Format matches DeltaKarambitAnim.java pattern exactly:
 * ROT[frame][rx, ry, rz] in degrees
 * POS[frame][px, py, pz] in units/16
 * LENGTH = total animation seconds
 */
public class KarambitAnim {

    public static final float LENGTH = 3.0f;
    public static final int FRAMES = 60;

    // Rotation keyframes (rx=pitch, ry=yaw, rz=roll) in degrees
    // CS:GO karambit inspect: starts idle → flips blade outward → rotates showing steel → returns
    public static final float[][] ROT = {
        // f0  - idle hold position
        { -15f,  -80f,   5f},
        // f1
        { -15f,  -80f,   5f},
        // f2  - begin
        { -14f,  -82f,   6f},
        // f3
        { -12f,  -88f,   8f},
        // f4
        { -10f,  -95f,  12f},
        // f5  - flip outward starts
        {  -7f, -105f,  18f},
        // f6
        {  -3f, -118f,  26f},
        // f7
        {   3f, -133f,  36f},
        // f8
        {   9f, -150f,  47f},
        // f9
        {  15f, -168f,  57f},
        // f10 - blade comes around
        {  20f, -185f,  64f},
        // f11
        {  23f, -200f,  68f},
        // f12
        {  24f, -213f,  70f},
        // f13 - top of flip arc
        {  24f, -222f,  70f},
        // f14
        {  22f, -230f,  68f},
        // f15
        {  19f, -237f,  63f},
        // f16 - showing blade steel
        {  14f, -243f,  55f},
        // f17
        {   8f, -246f,  45f},
        // f18
        {   2f, -247f,  34f},
        // f19
        {  -5f, -245f,  22f},
        // f20 - midpoint, knife pointing down
        { -12f, -240f,  10f},
        // f21
        { -17f, -233f,   1f},
        // f22
        { -20f, -223f,  -4f},
        // f23
        { -22f, -211f,  -6f},
        // f24
        { -22f, -198f,  -5f},
        // f25 - full rotation showing blade back
        { -21f, -185f,  -2f},
        // f26
        { -18f, -172f,   3f},
        // f27
        { -15f, -160f,   6f},
        // f28
        { -13f, -150f,   8f},
        // f29
        { -12f, -143f,   8f},
        // f30 - pause position
        { -13f, -140f,   8f},
        // f31
        { -13f, -140f,   8f},
        // f32
        { -13f, -140f,   8f},
        // f33 - second spin starts  
        { -13f, -141f,   8f},
        // f34
        { -13f, -144f,   9f},
        // f35
        { -14f, -150f,  11f},
        // f36
        { -15f, -160f,  14f},
        // f37
        { -16f, -173f,  18f},
        // f38
        { -16f, -188f,  22f},
        // f39
        { -15f, -204f,  24f},
        // f40
        { -13f, -219f,  23f},
        // f41
        { -10f, -232f,  19f},
        // f42
        {  -7f, -242f,  13f},
        // f43
        {  -4f, -249f,   5f},
        // f44
        {  -2f, -252f,  -2f},
        // f45 - showing ring hole from front
        {  -1f, -252f,  -7f},
        // f46
        {  -1f, -250f,  -9f},
        // f47
        {  -2f, -246f,  -9f},
        // f48
        {  -4f, -240f,  -6f},
        // f49
        {  -7f, -232f,  -1f},
        // f50 - returning home
        { -10f, -222f,   5f},
        // f51
        { -12f, -211f,   7f},
        // f52
        { -13f, -200f,   7f},
        // f53
        { -14f, -191f,   6f},
        // f54
        { -14f, -185f,   6f},
        // f55
        { -15f, -180f,   5f},
        // f56 - settling
        { -15f, -80f,   5f},
        // f57
        { -15f, -80f,   5f},
        // f58
        { -15f, -80f,   5f},
        // f59 - idle
        { -15f, -80f,   5f},
    };

    // Position keyframes in units/16
    // CS:GO karambit starts lowered, lifts slightly during inspect, returns
    public static final float[][] POS = {
        // f0
        {  0.0f, -0.3f,  0.0f},
        // f1
        {  0.0f, -0.3f,  0.0f},
        // f2
        {  0.0f, -0.28f, 0.01f},
        // f3
        {  0.01f,-0.25f, 0.02f},
        // f4
        {  0.02f,-0.20f, 0.03f},
        // f5
        {  0.03f,-0.15f, 0.04f},
        // f6
        {  0.04f,-0.10f, 0.04f},
        // f7
        {  0.05f,-0.05f, 0.05f},
        // f8
        {  0.06f, 0.00f, 0.05f},
        // f9
        {  0.07f, 0.04f, 0.04f},
        // f10
        {  0.07f, 0.07f, 0.04f},
        // f11
        {  0.07f, 0.09f, 0.03f},
        // f12
        {  0.07f, 0.10f, 0.03f},
        // f13
        {  0.07f, 0.10f, 0.03f},
        // f14
        {  0.06f, 0.09f, 0.03f},
        // f15
        {  0.05f, 0.07f, 0.04f},
        // f16
        {  0.04f, 0.05f, 0.04f},
        // f17
        {  0.03f, 0.02f, 0.05f},
        // f18
        {  0.02f,-0.01f, 0.05f},
        // f19
        {  0.01f,-0.05f, 0.05f},
        // f20
        {  0.00f,-0.08f, 0.04f},
        // f21
        { -0.01f,-0.12f, 0.04f},
        // f22
        { -0.01f,-0.15f, 0.03f},
        // f23
        { -0.02f,-0.17f, 0.03f},
        // f24
        { -0.02f,-0.18f, 0.03f},
        // f25
        { -0.02f,-0.18f, 0.03f},
        // f26
        { -0.01f,-0.17f, 0.03f},
        // f27
        {  0.00f,-0.15f, 0.04f},
        // f28
        {  0.00f,-0.13f, 0.04f},
        // f29
        {  0.00f,-0.12f, 0.04f},
        // f30 - pause
        {  0.0f, -0.12f, 0.04f},
        // f31
        {  0.0f, -0.12f, 0.04f},
        // f32
        {  0.0f, -0.12f, 0.04f},
        // f33
        {  0.0f, -0.12f, 0.04f},
        // f34
        {  0.0f, -0.13f, 0.04f},
        // f35
        {  0.01f,-0.15f, 0.04f},
        // f36
        {  0.01f,-0.18f, 0.04f},
        // f37
        {  0.02f,-0.22f, 0.04f},
        // f38
        {  0.02f,-0.26f, 0.04f},
        // f39
        {  0.02f,-0.28f, 0.04f},
        // f40
        {  0.02f,-0.29f, 0.03f},
        // f41
        {  0.02f,-0.29f, 0.03f},
        // f42
        {  0.01f,-0.28f, 0.03f},
        // f43
        {  0.01f,-0.26f, 0.03f},
        // f44
        {  0.00f,-0.23f, 0.03f},
        // f45
        {  0.00f,-0.20f, 0.03f},
        // f46
        {  0.00f,-0.17f, 0.03f},
        // f47
        {  0.00f,-0.15f, 0.03f},
        // f48
        {  0.00f,-0.14f, 0.03f},
        // f49
        { -0.01f,-0.14f, 0.03f},
        // f50
        { -0.01f,-0.15f, 0.02f},
        // f51
        { -0.01f,-0.18f, 0.01f},
        // f52
        { -0.01f,-0.22f, 0.01f},
        // f53
        { -0.01f,-0.26f, 0.00f},
        // f54
        {  0.00f,-0.28f, 0.00f},
        // f55
        {  0.00f,-0.30f, 0.00f},
        // f56
        {  0.0f, -0.3f,  0.0f},
        // f57
        {  0.0f, -0.3f,  0.0f},
        // f58
        {  0.0f, -0.3f,  0.0f},
        // f59
        {  0.0f, -0.3f,  0.0f},
    };
}
