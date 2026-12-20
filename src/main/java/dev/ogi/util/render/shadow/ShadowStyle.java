package dev.ogi.util.render.shadow;

public record ShadowStyle(
        float topLeftRadius,
        float topRightRadius,
        float bottomRightRadius,
        float bottomLeftRadius,

        float blur,
        float spread,

        float offsetX,
        float offsetY,

        int color
) {}