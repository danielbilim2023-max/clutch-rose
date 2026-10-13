#version 330

#moj_import <minecraft:dynamictransforms.glsl>
#moj_import <minecraft:projection.glsl>

in vec3 Position;
out vec3 skyDir;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    // A sky is infinitely distant: avoid clipping the sphere at short
    // render distances while leaving world geometry to draw over it.
    gl_Position.z = gl_Position.w;
    skyDir = normalize(Position);
}
