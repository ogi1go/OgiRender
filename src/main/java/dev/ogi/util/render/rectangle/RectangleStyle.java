package dev.ogi.util.render.rectangle;


public record RectangleStyle(
        float topLeftRadius,
        float topRightRadius,
        float bottomRightRadius,
        float bottomLeftRadius,

        int topLeftColor,
        int topRightColor,
        int bottomRightColor,
        int bottomLeftColor,

        float borderWidth,
        int borderColor,

        float smoothness,
        RectangleType type
) {}