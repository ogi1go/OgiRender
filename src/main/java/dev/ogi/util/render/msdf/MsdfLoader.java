package dev.ogi.util.render.msdf;

import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class MsdfLoader {

    private static final Gson GSON = new Gson();

    private MsdfLoader() {}

    public static MsdfFont load(
            String name,
            String jsonPath,
            String texturePath
    ) {
        try (InputStream stream = MsdfLoader.class
                .getResourceAsStream(jsonPath)) {

            if (stream == null) {
                throw new IllegalArgumentException(
                        "Font not found: " + jsonPath
                );
            }

            MsdfFontData data = GSON.fromJson(
                    new InputStreamReader(
                            stream,
                            StandardCharsets.UTF_8
                    ),
                    MsdfFontData.class
            );

            Map<Integer, MsdfGlyph> glyphs =
                    data.glyphs().stream()
                            .collect(Collectors.toUnmodifiableMap(
                                    MsdfGlyph::unicode,
                                    Function.identity()
                            ));

            return new MsdfFont(
                    name,
                    texturePath,
                    data.atlas(),
                    data.metrics(),
                    glyphs
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load font: " + name, e
            );
        }
    }
}