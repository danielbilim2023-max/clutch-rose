#version 330

layout(std140) uniform ShaderSkyData {
    vec4 screenTimeOpacity;
    vec4 primaryColor;
    vec4 secondaryColor;
    vec4 accentColor;
    vec4 params;
    vec4 extra;
    vec4 controls;
};

out vec3 skyDir;

const vec2 TRIANGLE[3] = vec2[](
    vec2(-1.0, -1.0),
    vec2( 3.0, -1.0),
    vec2(-1.0,  3.0)
);

void main() {
    vec2 position = TRIANGLE[gl_VertexID];
    gl_Position = vec4(position, 0.0, 1.0);
    skyDir = normalize(vec3(position.x * controls.z, -position.y, 1.35));
}
