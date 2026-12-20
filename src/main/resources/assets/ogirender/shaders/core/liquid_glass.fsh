
#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D Sampler0;

layout(location = 0) in vec2 localPos;
layout(location = 1) in vec4 vertexColor;
layout(location = 2) flat in vec2 halfSize;
layout(location = 3) flat in vec4 radii;
layout(location = 4) flat in float smoothness;
layout(location = 5) flat in vec2 glassParams; // refraction, blur radius in pixels

layout(location = 0) out vec4 fragColor;

// Glass configuration
const float DISPERSION = 1.8;
const float EDGE_WIDTH = 14.0;
const float FRESNEL_STRENGTH = 0.18;
const float SPECULAR_STRENGTH = 0.45;
const float TINT_STRENGTH = 0.06;

const vec2 LIGHT_DIR = vec2(-0.7071, -0.7071);

float roundedRectSDF(vec2 p) {
    vec2 row = p.y < 0.0 ? radii.xy : radii.wz;
    float radius = p.x < 0.0 ? row.x : row.y;

    radius = clamp(
        radius,
        0.0,
        min(halfSize.x, halfSize.y)
    );

    vec2 q = abs(p) - halfSize + radius;

    return length(max(q, 0.0))
        + min(max(q.x, q.y), 0.0)
        - radius;
}

vec2 getNormal(vec2 p) {
    const float e = 0.1;

    vec2 gradient = vec2(
        roundedRectSDF(p + vec2(e, 0.0))
            - roundedRectSDF(p - vec2(e, 0.0)),

        roundedRectSDF(p + vec2(0.0, e))
            - roundedRectSDF(p - vec2(0.0, e))
    );

    return gradient / max(length(gradient), 0.0001);
}

vec3 sampleScene(vec2 uv) {
    return texture(
        Sampler0,
        clamp(uv, vec2(0.0), vec2(1.0))
    ).rgb;
}

vec3 blurScene(vec2 uv, vec2 texel, float radius) {
    vec2 offset = texel * radius;

    vec3 color = sampleScene(uv) * 4.0;

    color += sampleScene(uv + vec2(offset.x, 0.0)) * 2.0;
    color += sampleScene(uv - vec2(offset.x, 0.0)) * 2.0;
    color += sampleScene(uv + vec2(0.0, offset.y)) * 2.0;
    color += sampleScene(uv - vec2(0.0, offset.y)) * 2.0;

    color += sampleScene(uv + offset);
    color += sampleScene(uv - offset);
    color += sampleScene(uv + vec2(offset.x, -offset.y));
    color += sampleScene(uv + vec2(-offset.x, offset.y));

    return color / 16.0;
}

void main() {
    float dist = roundedRectSDF(localPos);

    float aa = max(
        fwidth(dist) * smoothness,
        0.0001
    );

    float alpha = 1.0 - smoothstep(-aa, aa, dist);

    vec2 resolution = vec2(textureSize(Sampler0, 0));
    vec2 texel = 1.0 / resolution;
    vec2 screenUV = gl_FragCoord.xy / resolution;

    // Distance from the glass edge
    float depth = max(-dist, 0.0);

    float edgeWidth = max(
        min(EDGE_WIDTH, min(halfSize.x, halfSize.y)),
        0.001
    );

    float edge = 1.0 - smoothstep(
        0.0,
        edgeWidth,
        depth
    );

    vec2 normal = getNormal(localPos);

    // Convert local normal into framebuffer space
    vec2 screenNormal = vec2(
        dot(normal, dFdx(localPos)),
        dot(normal, dFdy(localPos))
    );

    screenNormal /= max(length(screenNormal), 0.0001);

    if (alpha <= 0.0) {
        discard;
    }

    // Curved glass refraction
    float curvature = pow(edge, 1.5);

    vec2 refractionOffset =
        -screenNormal
        * curvature
        * glassParams.x
        * texel;

    vec2 refractedUV = screenUV + refractionOffset;

    // Chromatic dispersion
    vec2 dispersionOffset =
        screenNormal
        * DISPERSION
        * curvature
        * texel;

    float blurAmount = mix(
        glassParams.y,
        glassParams.y * 0.35,
        edge
    );

    vec3 glass = blurScene(
        refractedUV,
        texel,
        blurAmount
    );

    glass.r = blurScene(
        refractedUV + dispersionOffset,
        texel,
        blurAmount
    ).r;

    glass.b = blurScene(
        refractedUV - dispersionOffset,
        texel,
        blurAmount
    ).b;

    // Fresnel reflection approximation
    float fresnel = pow(edge, 3.0)
        * FRESNEL_STRENGTH;

    glass = mix(glass, vec3(1.0), fresnel);

    // Directional specular highlights
    float light = max(
        dot(normal, LIGHT_DIR),
        0.0
    );

    float specular = pow(light, 4.0)
        * pow(edge, 5.0)
        * SPECULAR_STRENGTH;

    glass += vec3(specular);

    // Secondary reflection on the opposite edge
    float secondary = pow(
        max(dot(normal, -LIGHT_DIR), 0.0),
        5.0
    ) * pow(edge, 6.0) * 0.15;

    glass += vec3(secondary);

    // Thin glass rim
    float rim = 1.0 - smoothstep(
        0.0,
        1.2,
        depth
    );

    glass += vec3(rim * 0.10);

    // Glass tint
    glass = mix(
        glass,
        vertexColor.rgb,
        TINT_STRENGTH
    );

    fragColor = vec4(
        clamp(glass, 0.0, 1.0),
        alpha * vertexColor.a
    );
}
