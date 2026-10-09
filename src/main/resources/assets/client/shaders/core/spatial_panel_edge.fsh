// language: GLSL, file: spatial_panel_edge.fsh, runtime: MC 1.21.11 GL backend
#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec4 vertexColor;
out vec4 fragColor;

void main() {
    fragColor = vec4(0.120, 0.125, 0.130, 0.94)
        * vertexColor * ColorModulator;
}
