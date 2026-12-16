package dev.ogi.util.render.msdf;

public record MsdfGlyph(
        int unicode,
        float advance,
        Bounds planeBounds,
        Bounds atlasBounds
) {}