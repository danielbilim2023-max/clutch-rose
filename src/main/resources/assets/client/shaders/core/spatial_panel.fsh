// language: GLSL, file: spatial_panel.fsh, runtime: MC 1.21.11 GL backend, target: world-space textured quad
#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 texCoord0;
in vec2 panelCoord;
in vec4 vertexColor;

uniform sampler2D Sampler0;

out vec4 fragColor;

float roundedPanelMask(vec2 uv) {
    // Matches the normal ClickGUI's roughly 10 px outer corner radius while
    // remaining stable as the world-space panel is resized.
    const float radius = 0.035;
    vec2 q = abs(uv - vec2(0.5)) - vec2(0.5 - radius);
    float distanceToEdge = length(max(q, vec2(0.0)))
        + min(max(q.x, q.y), 0.0) - radius;
    float smoothing = max(fwidth(distanceToEdge), 0.0015);
    return 1.0 - smoothstep(0.0, smoothing, distanceToEdge);
}

void main() {
    float cornerMask = roundedPanelMask(panelCoord);
    if (cornerMask <= 0.001) {
        discard;
    }
    vec4 c = texture(Sampler0, texCoord0) * vertexColor * ColorModulator;
    // The off-screen GUI is rendered with normal alpha blending. Its sampled
    // RGB is therefore premultiplied by alpha; undo that before putting text
    // and controls on the world-space panel, otherwise translucent white text
    // becomes nearly black after the second composite.
    float sourceAlpha = clamp(c.a, 0.0, 1.0);
    vec3 sourceColor = sourceAlpha > 0.001
        ? min(c.rgb / sourceAlpha, vec3(1.0))
        : vec3(0.0);

    // Low-alpha pixels are the intentionally empty part of the GUI texture.
    // Keep them on the same neutral surface as the reverse face while still
    // preserving the actual labels, icons, and controls.
    float uiAlpha = smoothstep(0.04, 0.52, sourceAlpha);
    vec3 panelColor = vec3(0.120, 0.125, 0.130);
    c.rgb = mix(panelColor, sourceColor, uiAlpha);
    c.a = 0.94 * cornerMask;
    fragColor = c;
}
