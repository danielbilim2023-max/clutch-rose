// language: GLSL, file: spatial_panel_back.fsh, runtime: MC 1.21.11 GL backend
#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 panelCoord;
in vec4 vertexColor;
out vec4 fragColor;

float roundedPanelDistance(vec2 uv) {
    const float radius = 0.035;
    vec2 q = abs(uv - vec2(0.5)) - vec2(0.5 - radius);
    return length(max(q, vec2(0.0)))
        + min(max(q.x, q.y), 0.0) - radius;
}

void main() {
    if (roundedPanelDistance(panelCoord) > 0.0) {
        discard;
    }
    // Keep the reverse face identical to the GUI face: neutral gray with the
    // same small amount of world translucency and rounded silhouette.
    fragColor = vec4(0.120, 0.125, 0.130, 0.94)
        * vertexColor * ColorModulator;
}
