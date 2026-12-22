#version 330
#extension GL_ARB_separate_shader_objects : require

layout(location = 0) in vec2 localPos;
layout(location = 1) in vec4 vertexColor;
layout(location = 2) flat in vec2 halfSize;
layout(location = 3) flat in vec4 radii;
layout(location = 4) flat in float smoothness;
layout(location = 5) flat in vec2 glassParams;

layout(location = 0) out vec4 fragColor;

void main() {
    float thickness = glassParams.x;
    vec2 row = localPos.y < 0.0 ? radii.xy : radii.wz;
    float radius = localPos.x < 0.0 ? row.x : row.y;
    vec2 q = abs(localPos) - halfSize + radius;
    float dist = length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
    float aa = max(fwidth(dist) * smoothness, 0.0001);
    float alpha = 1.0 - smoothstep(-aa, aa, dist);
    if (thickness < min(halfSize.x, halfSize.y)) {
        alpha -= 1.0 - smoothstep(-aa, aa, dist + thickness);
    }
    fragColor = vec4(vertexColor.rgb, vertexColor.a * alpha);
}
