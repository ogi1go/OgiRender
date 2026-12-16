#version 330
#extension GL_ARB_separate_shader_objects : require

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    mat4 TextureMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
};

uniform sampler2D Sampler0;

layout(location = 0) in vec2 texCoord0;
layout(location = 1) in vec4 vertexColor;

layout(location = 0) out vec4 fragColor;

float medianRGB(vec3 rgb) {
    return max(
        min(rgb.r, rgb.g),
        min(max(rgb.r, rgb.g), rgb.b)
    );
}

void main() {
    vec3 rgb = texture(Sampler0, texCoord0).rgb;

    float sd = medianRGB(rgb);

    vec2 unitRange = vec2(4.0) /
                     vec2(textureSize(Sampler0, 0));

    vec2 screenTexSize = 1.0 /
                         max(fwidth(texCoord0), vec2(0.000001));

    float screenPxRange = max(
        0.5 * dot(unitRange, screenTexSize),
        1.0
    );

    float alpha = clamp(
        screenPxRange * (sd - 0.5) + 0.5,
        0.0,
        1.0
    );

    vec4 color = vec4(
        vertexColor.rgb,
        vertexColor.a * alpha
    ) * ColorModulator;

    if (color.a == 0.0) {
        discard;
    }

    fragColor = color;
}