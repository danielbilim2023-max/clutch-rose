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

void main() {
    vec4 c = texture(Sampler0, texCoord0) * vertexColor * ColorModulator;
    // The off-screen GUI is rendered with normal alpha blending. Its sampled
    // RGB is therefore premultiplied by alpha; undo that before putting text
    // and controls on the world-space panel, otherwise translucent white text
    // becomes nearly black after the second composite.
    float sourceAlpha = clamp(c.a, 0.0, 1.0);
    vec3 sourceColor = sourceAlpha > 0.001
        ? min(c.rgb / sourceAlpha, vec3(1.0))
        : vec3(0.0);

    fragColor = vec4(sourceColor, sourceAlpha);
}
