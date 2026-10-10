#version 150

in vec2 texCoord;
in vec4 markerData;
out vec4 fragColor;

float hash21(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float noise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash21(i), hash21(i + vec2(1.0, 0.0)), f.x),
               mix(hash21(i + vec2(0.0, 1.0)), hash21(i + vec2(1.0)), f.x), f.y);
}

float fbm(vec2 p) {
    float sum = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 4; ++i) {
        sum += noise2(p) * amp;
        p = mat2(1.6, -1.2, 1.2, 1.6) * p + vec2(0.17, 0.31);
        amp *= 0.5;
    }
    return sum;
}

void main() {
    float phase = markerData.r * 6.2831853;
    float confidence = clamp(markerData.g, 0.0, 1.0);
    float seed = markerData.b * 31.0;
    vec2 p = (texCoord - 0.5) * 3.2 + vec2(seed, seed * 0.37);
    vec2 drift = vec2(phase * 0.22, -phase * 0.15);
    float warpA = fbm(p + drift);
    float warpB = fbm(p + vec2(warpA * 1.6, -warpA * 1.1) - drift * 0.7);
    float cloud = smoothstep(0.24, 0.78, warpB);
    float filament = pow(clamp(1.0 - abs(warpA - warpB), 0.0, 1.0), 5.0);
    float scan = 1.0 - smoothstep(0.0, 0.035, abs(fract(texCoord.y - phase * 0.16) - 0.5));
    float edgeDistance = min(min(texCoord.x, 1.0 - texCoord.x), min(texCoord.y, 1.0 - texCoord.y));
    float edge = smoothstep(0.0, 0.012, edgeDistance);
    float stars = step(0.997, hash21(floor(texCoord * 52.0) + seed)) * (0.25 + 0.75 * confidence);

    vec3 deep = vec3(0.025, 0.035, 0.16);
    vec3 cyan = vec3(0.08, 0.78, 0.98);
    vec3 violet = vec3(0.58, 0.20, 0.95);
    vec3 color = mix(deep, cyan, smoothstep(0.22, 0.72, cloud));
    color = mix(color, violet, smoothstep(0.58, 0.92, warpA) * 0.68);
    color += vec3(0.65, 0.83, 1.0) * (filament * 0.42 + scan * 0.12 + stars * 0.55);

    float body = 0.23 + cloud * 0.32 + filament * 0.22 + scan * (0.08 + confidence * 0.18) + stars * 0.16;
    float alpha = markerData.a * edge * clamp(body, 0.0, 0.78);
    fragColor = vec4(color, alpha);
}
