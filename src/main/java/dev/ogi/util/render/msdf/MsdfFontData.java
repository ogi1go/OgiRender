package dev.ogi.util.render.msdf;

import java.util.List;

public record MsdfFontData(
        MsdfAtlas atlas,
        MsdfMetrics metrics,
        List<MsdfGlyph> glyphs
) {}