// language: GLSL, file: spatial_panel.vsh, runtime: MC 1.21.11 GL backend, target: world-space textured quad
#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec3 Position;
in vec2 UV0;
in vec4 Color;

layout(std140) uniform Projection {
    mat4 ProjMat;
};

out vec2 texCoord0;
out vec2 panelCoord;
out vec4 vertexColor;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    texCoord0 = UV0;
    // Position is the unscaled local panel quad (-0.5 .. 0.5). Passing it
    // separately lets both faces apply the same pixel-independent rounded
    // corner mask, regardless of texture UV cropping on the front face.
    panelCoord = Position.xy + vec2(0.5);
    vertexColor = Color;
}
