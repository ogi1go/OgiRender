
#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D Sampler0;

layout(location = 0) in vec2 localPos;
layout(location = 1) in vec4 vertexColor;
layout(location = 2) flat in vec2 halfSize;
layout(location = 3) flat in vec4 radii;
layout(location = 4) flat in float smoothness;

layout(location = 0) out vec4 fragColor;

const int BLUR_RADIUS = 5;
const float SIGMA = 3.0;
const float BLUR_STRENGTH = 2.0;

float roundedRectSDF(vec2 pos) {
    vec2 row = pos.y < 0.0 ? radii.xy : radii.wz;
    float radius = pos.x < 0.0 ? row.x : row.y;

    vec2 q = abs(pos) - halfSize + radius;

    return length(max(q, 0.0))
        + min(max(q.x, q.y), 0.0)
        - radius;
}

float gaussian(float x, float y) {
    return exp(
        -(x * x + y * y) /
        (2.0 * SIGMA * SIGMA)
    );
}

vec3 gaussianBlur(vec2 uv, vec2 texelSize) {
    vec3 result = vec3(0.0);
    float totalWeight = 0.0;

    for (int x = -BLUR_RADIUS; x <= BLUR_RADIUS; x++) {
        for (int y = -BLUR_RADIUS; y <= BLUR_RADIUS; y++) {
            vec2 offset = vec2(float(x), float(y))
                * texelSize * BLUR_STRENGTH;

            float weight = gaussian(float(x), float(y));

            result += texture(
                Sampler0,
                clamp(uv + offset, vec2(0.0), vec2(1.0))
            ).rgb * weight;

            totalWeight += weight;
        }
    }

    return result / totalWeight;
}

void main() {
    float dist = roundedRectSDF(localPos);

    float aa = max(fwidth(dist) * smoothness, 0.0001);
    float alpha = 1.0 - smoothstep(-aa, aa, dist);

    if (alpha <= 0.0) {
        discard;
    }

    vec2 resolution = vec2(textureSize(Sampler0, 0));
    vec2 texelSize = 1.0 / resolution;
    vec2 uv = gl_FragCoord.xy / resolution;

    vec3 blurred = gaussianBlur(uv, texelSize);

    fragColor = vec4(
        blurred * vertexColor.rgb,
        alpha * vertexColor.a
    );
}
