package dev.ogi.util.render.msdf;

public record MsdfAtlas(
        String type,
        float distanceRange,
        float size,
        int width,
        int height,
        String yOrigin
) {
    public float getU(float x) {
        return x / width;
    }

    public float getV(float y) {
        return y / height;
    }

}