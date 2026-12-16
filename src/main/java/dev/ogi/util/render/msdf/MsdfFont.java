package dev.ogi.util.render.msdf;

import java.util.Map;

public record MsdfFont(
        String name,
        String texturePath,
        MsdfAtlas atlas,
        MsdfMetrics metrics,
        Map<Integer, MsdfGlyph> glyphs
) {

    public MsdfGlyph getGlyph(int unicode) {
        return glyphs.get(unicode);
    }

    public float getWidth(String text, float size) {
        float width = 0;

        for (int code : text.codePoints().toArray()) {
            MsdfGlyph glyph = getGlyph(code);

            if (glyph != null) {
                width += glyph.advance() * size;
            }
        }

        return width;
    }

    public float getLineHeight(float size) {
        return metrics.lineHeight() * size;
    }
}