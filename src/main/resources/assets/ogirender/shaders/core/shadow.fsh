
#version 330
#extension GL_ARB_separate_shader_objects : require

layout(location = 0) in vec2 localPos;
layout(location = 1) flat in vec2 halfSize;
layout(location = 2) flat in vec4 radii;
layout(location = 3) flat in float blurRadius;
layout(location = 4) flat in float spread;
layout(location = 5) in vec4 vertexColor;

layout(location = 0) out vec4 fragColor;

float roundedRectSDF(vec2 p) {
    vec2 row = p.y < 0.0
        ? radii.xy
        : radii.wz;

    float radius = p.x < 0.0
        ? row.x
        : row.y;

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

// Approximation of the error function
float erf(float x) {
    float s = sign(x);

    x = abs(x);

    float t = 1.0 / (1.0 + 0.3275911 * x);

    float y = 1.0 - (
        (
            (
                (
                    1.061405429 * t
                    - 1.453152027
                ) * t
                + 1.421413741
            ) * t
            - 0.284496736
        ) * t
        + 0.254829592
    ) * t * exp(-x * x);

    return s * y;
}

float softShadow(float dist, float sigma) {
    return 0.5 * (
        1.0 - erf(
            dist / (sigma * 1.41421356237)
        )
    );
}

void main() {
    float dist = roundedRectSDF(localPos);

    dist -= spread;

    float sigma = max(
        blurRadius,
        fwidth(dist) * 0.5
    );

    float shadow = softShadow(
        dist,
        max(sigma, 0.0001)
    );

    float alpha = shadow * vertexColor.a;

    if (alpha < 0.001) {
        discard;
    }

    fragColor = vec4(
        vertexColor.rgb,
        alpha
    );
}
