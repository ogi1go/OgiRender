package dev.ogi.util.render.shadow;

public record ShadowQuad(
        float x0,
        float y0,
        float x1,
        float y1,
        ShadowStyle style
) {
    public float width() {
        return x1 - x0;
    }

    public float height() {
        return y1 - y0;
    }

    public float padding() {
        return style.blur() * 3.0f
                + Math.max(style.spread(), 0.0f);
    }
}