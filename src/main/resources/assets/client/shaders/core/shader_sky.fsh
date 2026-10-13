#version 330

layout(std140) uniform ShaderSkyData {
    vec4 screenTimeOpacity;
    vec4 primaryColor;
    vec4 secondaryColor;
    vec4 accentColor;
    vec4 params;
    vec4 extra;
    vec4 controls; // density, brightness, reserved, reserved
};

in vec3 skyDir;

out vec4 fragColor;

float hash(vec3 p) {
    p = fract(p * vec3(123.34, 456.21, 321.79));
    p += dot(p, p.yzx + 45.32);
    return fract((p.x + p.y) * p.z);
}

float noise(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);

    float n000 = hash(i + vec3(0.0, 0.0, 0.0));
    float n100 = hash(i + vec3(1.0, 0.0, 0.0));
    float n010 = hash(i + vec3(0.0, 1.0, 0.0));
    float n110 = hash(i + vec3(1.0, 1.0, 0.0));
    float n001 = hash(i + vec3(0.0, 0.0, 1.0));
    float n101 = hash(i + vec3(1.0, 0.0, 1.0));
    float n011 = hash(i + vec3(0.0, 1.0, 1.0));
    float n111 = hash(i + vec3(1.0, 1.0, 1.0));

    float nx00 = mix(n000, n100, u.x);
    float nx10 = mix(n010, n110, u.x);
    float nx01 = mix(n001, n101, u.x);
    float nx11 = mix(n011, n111, u.x);
    float nxy0 = mix(nx00, nx10, u.y);
    float nxy1 = mix(nx01, nx11, u.y);
    return mix(nxy0, nxy1, u.z);
}

float fbm(vec3 p) {
    float value = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 5; i++) {
        value += noise(p) * amp;
        p = mat3(
            1.53, 0.72, 0.21,
           -0.64, 1.39, 0.57,
            0.31,-0.48, 1.71
        ) * p;
        amp *= 0.5;
    }
    return value;
}

vec2 domeUv(vec3 dir) {
    dir = normalize(dir);
    float k = 1.0 / (1.0 + max(dir.y, -0.35));
    return dir.xz * k * 0.55 + 0.5;
}

float hash2_(vec2 p) {
    p = fract(p * vec2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float noise2_(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    float a = hash2_(i);
    float b = hash2_(i + vec2(1.0, 0.0));
    float c = hash2_(i + vec2(0.0, 1.0));
    float d = hash2_(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

float fbm2(vec2 p) {
    float value = 0.0;
    float amp = 0.5;
    for (int i = 0; i < 6; i++) {
        value += noise2_(p) * amp;
        p = mat2(1.6, 1.2, -1.2, 1.6) * p;
        amp *= 0.5;
    }
    return value;
}

float stars(vec3 dir, float amount, float time, float twinkleAmount) {
    vec3 grid = dir * 130.0;
    vec3 cell = floor(grid);
    vec3 local = fract(grid) - 0.5;
    float h = hash(cell);
    float sparkle = smoothstep(0.997 - amount * 0.045, 1.0, h);
    float shape = smoothstep(0.18, 0.0, length(local));
    float twinkle = 0.65 + 0.35 * sin(time * 2.0 + h * 12.0);
    return sparkle * shape * max(0.0, mix(1.0, twinkle, clamp(twinkleAmount, 0.0, 2.0)));
}

vec3 aurora(vec3 dir, float time, float scale, float intensity) {
    vec3 p = dir * scale * 2.6;
    float flow = fbm(p + vec3(time * 0.08, -time * 0.03, time * 0.04));
    float bands = 0.0;
    for (int i = 0; i < 4; i++) {
        float fi = float(i);
        float center = -0.15 + fi * 0.18 + sin((dir.x + dir.z) * (2.2 + fi) + time * (0.35 + fi * 0.08)) * 0.10;
        bands += smoothstep(0.18, 0.0, abs(dir.y - center - flow * 0.16));
    }
    vec3 base = mix(primaryColor.rgb * 0.16, secondaryColor.rgb * 0.32, clamp(dir.y * 0.5 + 0.5, 0.0, 1.0));
    vec3 glow = mix(primaryColor.rgb, secondaryColor.rgb, flow);
    return base + glow * bands * 0.55 * intensity + accentColor.rgb * pow(bands, 3.0) * 0.24;
}

vec3 night(vec3 dir, float time, float scale, float intensity) {
    vec2 uv = domeUv(dir) * scale;
    vec2 drift = vec2(time * 0.0062379, cos(time * 0.0962379)) * (sin(time * 0.0041839) + 1.1);
    float n1 = fbm2(uv * 2.0 + drift);
    float n2 = fbm2(uv * 6.0 + drift * 1.15 + 12.523);
    float cloud = pow(max(0.8 - n1, 0.0), 2.0);
    float core = pow(max((0.9 - n2) * cloud, 0.0), 1.1);
    vec2 starCell = floor(uv * 420.0);
    float r1 = hash2_(starCell);
    float r2 = hash2_(starCell.yx + 17.0);
    float twinkle = max(0.0, mix(1.0, sin((time + 10.0) * r1 * 2.7) * 0.8 + 0.5, extra.z));
    float star = r1 * pow(r2, 20.0) * twinkle * 0.9 * extra.x * primaryColor.a;
    float h = clamp(dir.y * 0.5 + 0.5, 0.0, 1.0);
    vec3 base = mix(primaryColor.rgb * 0.08, secondaryColor.rgb * 0.22, h);
    return base + (primaryColor.rgb * cloud * 0.55 + secondaryColor.rgb * core * 0.95 + accentColor.rgb * star) * intensity;
}

vec3 snow(vec3 dir, float time, float scale, float intensity) {
    vec2 uv = domeUv(dir) * 2.0 - 1.0;
    float h = clamp(dir.y * 0.5 + 0.5, 0.0, 1.0);
    vec3 base = mix(primaryColor.rgb * 0.10, secondaryColor.rgb * 0.18, h);
    float c = smoothstep(1.0, 0.3, clamp(uv.y * 0.3 + 0.8, 0.0, 0.75));
    for (int i = 0; i < 7; i++) {
        float fi = float(i);
        float sc = (6.0 + fi * 2.5) * scale;
        vec2 p = uv;
        p += time / sc;
        p.y += time * 2.0 / sc;
        p.x += sin(p.y + time * 0.5) / sc;
        p *= sc;
        vec2 cell = floor(p);
        vec2 local = fract(p);
        vec2 flake = 0.5 + 0.35 * sin(11.0 * fract(sin((cell + sc) * mat2(7.0, 3.0, 6.0, 5.0)) * 5.0)) - local;
        c += smoothstep(0.035, 0.0, length(flake)) * (0.45 + fi * 0.08);
    }
    return base + mix(primaryColor.rgb, accentColor.rgb, 0.75) * c * intensity;
}

vec3 sky(vec3 dir, float time, float scale, float intensity) {
    vec2 p = domeUv(dir) * scale * 1.1;
    float h = clamp(dir.y * 0.5 + 0.5, 0.0, 1.0);
    float q = fbm2(p * 0.5);
    float r = 0.0;
    vec2 uv = p - q + time * 0.03;
    float weight = 0.8;
    for (int i = 0; i < 8; i++) {
        r += abs(weight * noise2_(uv));
        uv = mat2(1.6, 1.2, -1.2, 1.6) * uv + time * 0.03;
        weight *= 0.7;
    }
    float f = 0.0;
    uv = p - q + time * 0.03;
    weight = 0.2;
    for (int i = 0; i < 8; i++) {
        f += weight * noise2_(uv);
        uv = mat2(1.6, 1.2, -1.2, 1.6) * uv + time * 0.03;
        weight *= 0.6;
    }
    float clouds = clamp(0.2 + 8.0 * f * r + r * 0.25, 0.0, 1.0);
    vec3 base = mix(primaryColor.rgb * 0.30, secondaryColor.rgb * 0.50, h);
    vec3 cloud = vec3(1.1, 1.1, 0.9) * mix(accentColor.rgb, secondaryColor.rgb, 0.18);
    return mix(base, cloud, clouds * intensity);
}

vec3 starMode(vec3 dir, float time, float scale, float intensity) {
    vec2 uv = (domeUv(dir) - 0.5) * vec2(2.0, 2.0) * scale;
    uv.x += sin(0.2 + uv.y * 0.8) * 0.5;
    uv.x *= 50.0;
    float dx = fract(uv.x);
    uv.x = floor(uv.x);
    uv.y *= 0.15;
    float o = sin(uv.x * 215.4);
    float s = cos(uv.x * 33.1) * 0.3 + 0.7;
    float trail = mix(95.0, 35.0, s);
    float yv = fract(uv.y + time * 0.4 * s + o) * trail;
    yv = 1.0 / max(yv, 0.001);
    yv = smoothstep(0.0, 1.0, yv * yv);
    yv = sin(yv * 3.14159) * (s * 5.0);
    float d2 = sin(dx * 3.14159);
    yv *= d2 * d2;
    float h = clamp(dir.y * 0.5 + 0.5, 0.0, 1.0);
    vec3 base = mix(primaryColor.rgb * 0.05, secondaryColor.rgb * 0.18, h);
    return base + mix(primaryColor.rgb, secondaryColor.rgb, s) * sqrt(max(yv, 0.0)) * intensity;
}

vec3 glow(vec3 dir, float time, float scale, float intensity) {
    vec2 uv = (domeUv(dir) - 0.5) * 2.0 * scale;
    for (float i = 1.0; i < 10.0; i++) {
        uv.x += 0.6 / i * cos(i * 2.5 * uv.y + time);
        uv.y += 0.6 / i * cos(i * 1.5 * uv.x + time);
    }
    float wave = 0.1 / max(abs(sin(time - uv.y - uv.x)), 0.035);
    float h = clamp(dir.y * 0.5 + 0.5, 0.0, 1.0);
    vec3 base = mix(primaryColor.rgb * 0.04, secondaryColor.rgb * 0.10, h);
    return base + mix(primaryColor.rgb, secondaryColor.rgb, smoothstep(0.0, 1.2, wave)) * wave * intensity;
}

// Nebula/Stratus noise and cloud patterns from the supplied Clutch PvP shader.
float hash13(vec3 p3) {
    p3 = fract(p3 * 0.1031);
    p3 += dot(p3, p3.zyx + 31.32);
    return fract((p3.x + p3.y) * p3.z);
}

float vnoise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float n000 = hash13(i);
    float n100 = hash13(i + vec3(1.0, 0.0, 0.0));
    float n010 = hash13(i + vec3(0.0, 1.0, 0.0));
    float n110 = hash13(i + vec3(1.0, 1.0, 0.0));
    float n001 = hash13(i + vec3(0.0, 0.0, 1.0));
    float n101 = hash13(i + vec3(1.0, 0.0, 1.0));
    float n011 = hash13(i + vec3(0.0, 1.0, 1.0));
    float n111 = hash13(i + vec3(1.0, 1.0, 1.0));
    return mix(mix(mix(n000, n100, f.x), mix(n010, n110, f.x), f.y),
               mix(mix(n001, n101, f.x), mix(n011, n111, f.x), f.y), f.z);
}

float fbm3(vec3 p) {
    float amp = 0.5;
    float sum = 0.0;
    for (int i = 0; i < 5; i++) {
        sum += amp * vnoise3(p);
        p = p * 2.03 + vec3(11.3, 7.7, 5.1);
        amp *= 0.5;
    }
    return sum;
}

float fbm3lo(vec3 p) {
    float amp = 0.5;
    float sum = 0.0;
    for (int i = 0; i < 3; i++) {
        sum += amp * vnoise3(p);
        p = p * 2.03 + vec3(11.3, 7.7, 5.1);
        amp *= 0.5;
    }
    return sum / 0.875;
}

vec3 hash33(vec3 q) {
    uvec3 p = uvec3(ivec3(q));
    p = p * uvec3(374761393U, 1103515245U, 668265263U) + p.zxy + p.yzx;
    p = p.yzx * (p.zxy ^ (p >> 3U));
    return vec3(p ^ (p >> 16U)) * (1.0 / vec3(0xffffffffU));
}

vec3 referenceSky(vec3 sp, float time, float scale, float density, float starAlpha,
                  float twinkle, float starAmount, bool stratusMode) {
    float domainScale = scale / 1.1;
    vec3 col = vec3(0.004, 0.005, 0.012);
    float m = 0.0;
    if (!stratusMode) {
        vec3 q = sp * 1.7 * domainScale;
        vec3 drift = vec3(time * 0.020, time * 0.011, -time * 0.014);
        float warp = fbm3lo(q * 0.9 + drift * 1.7);
        float warp2 = fbm3lo(q * 1.6 - drift * 1.2 + warp * 1.3);
        vec3 pq = q + vec3(warp - 0.5, warp2 - 0.5, (warp + warp2) * 0.5 - 0.5) * 1.15;
        float base = fbm3(pq * 1.3 + drift);
        float fine = fbm3(pq * 2.9 - drift * 0.8 + vec3(4.7, 9.1, 3.3));
        float n = base * 0.66 + fine * 0.34;
        m = clamp((n - (0.60 - 0.22 * density)) / 0.45, 0.0, 1.0);
        m = pow(m, 1.3);
        col = mix(col, primaryColor.rgb, smoothstep(0.04, 0.42, m));
        col = mix(col, secondaryColor.rgb, smoothstep(0.38, 0.78, m) * 0.9);
        col += accentColor.rgb * pow(smoothstep(0.58, 1.0, m), 1.7);
        float hot = smoothstep(0.80, 1.0, m);
        col += vec3(0.55, 0.85, 1.0) * hot * hot * 0.5;
    } else {
        vec2 cp = sp.xy * vec2(1.3, 2.0) * domainScale;
        vec3 drift3 = vec3(time * 0.008, time * 0.003, 0.0);
        float c = fbm3(vec3(cp * 1.15, 2.0) + drift3);
        float cover = clamp((c - (0.72 - 0.38 * density)) / 0.28, 0.0, 1.0);
        cover = smoothstep(0.0, 1.0, cover);
        float d = fbm3(vec3(cp * 3.6, 7.3) + drift3 * 1.7);
        m = clamp(cover * (0.45 + 0.75 * d), 0.0, 1.0);
        // Fake sun lighting: resample toward the light for silver linings.
        float l = fbm3(vec3((cp + vec2(0.12, 0.16)) * 1.15, 2.0) + drift3);
        float lining = clamp((l - c) * 9.0 + 0.25, 0.0, 1.0) * cover;
        float h = clamp(sp.y * 0.5 + 0.5, 0.0, 1.0);
        // Sky visible between clouds + horizon haze.
        vec3 skyBg = mix(primaryColor.rgb * 0.6, secondaryColor.rgb * 0.35 + primaryColor.rgb * 0.4, h);
        skyBg += secondaryColor.rgb * exp(-abs(sp.y + 0.1) * 4.0) * 0.10;
        // Cloud body: shadowed base blending to lit tops.
        vec3 cloudShadow = primaryColor.rgb * (0.55 + 0.45 * d);
        vec3 cloudLit = secondaryColor.rgb;
        vec3 cloud = mix(cloudShadow, cloudLit, clamp(lining * 0.75 + (d - 0.5) * 0.9 + 0.35, 0.0, 1.0));
        // Soft sun glow spot.
        vec3 sunDir = normalize(vec3(0.3, 0.45, 0.8));
        float sun = pow(max(dot(sp, sunDir), 0.0), 6.0);
        cloud += accentColor.rgb * sun * 0.35;
        col = mix(skyBg, cloud, smoothstep(0.02, 0.55, m));
        col += mix(accentColor.rgb, vec3(1.0), 0.5) * pow(lining, 2.0) * smoothstep(0.1, 0.6, m) * 0.8;
    }

    // The same stable 3D star cells move with the procedural sky.
    vec3 g = sp * 90.0 * domainScale;
    vec3 id = floor(g);
    vec3 f = fract(g) - 0.5;
    vec3 rn = hash33(id);
    float core = (1.0 - smoothstep(0.02, 0.32, length(f)));
    float hit = step(0.992 - starAlpha * 0.035 * starAmount, rn.x);
    float tw = 1.0 - twinkle + twinkle * (0.55 + 0.45 * sin(time * (1.0 + rn.z * 2.5) + rn.y * 47.0));
    vec3 starTint = mix(vec3(1.0), vec3(0.7, 0.85, 1.0), rn.y);
    float starMask = (1.0 - smoothstep(0.25, 0.75, m));
    col += starTint * (hit * core * core * max(tw, 0.0) * starMask * starAlpha * starAmount * 1.4);
    return col;
}

void main() {
    float time = screenTimeOpacity.z * params.y;
    float opacity = screenTimeOpacity.w;
    float mode = params.x;
    float scale = max(params.z, 0.01);
    float intensity = params.w;
    float starAmount = clamp(extra.x, 0.0, 1.0);
    float vanillaBlend = extra.y;
    float twinkleAmount = clamp(extra.z, 0.0, 2.0);
    float parallaxAmount = clamp(extra.w, 0.0, 1.0);
    float density = clamp(controls.x, 0.2, 2.0);
    float brightness = clamp(controls.y, 0.2, 2.0);
    float starAlpha = clamp(primaryColor.a, 0.0, 1.0);
    vec3 dir = normalize(skyDir);

    // At 1 this is the original world direction. At 0 inverse camera
    // rotations keep the pattern in the same position within the view.
    float yawOffset = -screenTimeOpacity.x * (1.0 - parallaxAmount);
    float pitchOffset = -screenTimeOpacity.y * (1.0 - parallaxAmount);
    float cy = cos(yawOffset);
    float sy = sin(yawOffset);
    float cp = cos(pitchOffset);
    float sp = sin(pitchOffset);
    dir = vec3(dir.x * cy - dir.z * sy, dir.y, dir.x * sy + dir.z * cy);
    dir = vec3(dir.x, dir.y * cp - dir.z * sp, dir.y * sp + dir.z * cp);

    vec3 color;
    float effectIntensity = intensity * density;
    if (mode < 0.5) {
        color = aurora(dir, time, scale, effectIntensity);
    } else if (mode < 1.5) {
        color = night(dir, time, scale, effectIntensity);
    } else if (mode < 2.5) {
        color = snow(dir, time, scale, effectIntensity);
    } else if (mode < 3.5) {
        color = sky(dir, time, scale, effectIntensity);
    } else if (mode < 4.5) {
        color = starMode(dir, time, scale, effectIntensity);
    } else if (mode < 5.5) {
        color = glow(dir, time, scale, effectIntensity);
    } else {
        color = referenceSky(dir, time, scale, density, starAlpha,
                             twinkleAmount, starAmount, mode > 6.5) * intensity;
    }

    if (mode < 5.5) {
        float starValue = stars(dir, starAmount, time, twinkleAmount)
                        * smoothstep(-0.15, 0.65, dir.y) * starAlpha * starAmount;
        color += accentColor.rgb * starValue;
        color *= 0.72 + smoothstep(-0.65, 0.85, dir.y) * 0.34;
        color *= brightness;
    } else {
        color *= brightness;
        color = color / (1.0 + color * 0.55);
        color = pow(max(color, vec3(0.0)), vec3(0.9));
    }

    float alpha = opacity * mix(1.0, 0.72, clamp(vanillaBlend, 0.0, 1.0));
    fragColor = vec4(color, alpha);
}
