package dev.ogi.util.render.msdf;

import dev.ogi.mixin.GuiGraphicsExtractorAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MsdfRenderer {

    public static void draw(
            GuiGraphicsExtractor graphics,
            MsdfFont font,
            String text,
            float x,
            float y,
            float size,
            int color
    ) {
        Identifier textureId = Identifier.fromNamespaceAndPath(
                "ogirender",
                font.texturePath().replace("/assets/ogirender/", "")
        );

        var texture = Minecraft.getInstance()
                .getTextureManager()
                .getTexture(textureId);

        TextureSetup textureSetup = TextureSetup.singleTexture(
                texture.getTextureView(),
                texture.getSampler()
        );

        // Accessor
        GuiGraphicsExtractorAccessor accessor =
                (GuiGraphicsExtractorAccessor) graphics;

        // Scissor
        ScreenRectangle scissorArea =
                accessor.ogi$getScissorStack().peek();

        // Pose Matrix
        Matrix3x2f pose = new Matrix3x2f(graphics.pose());

        // Geometry
        MsdfAtlas atlas = font.atlas();

        List<MsdfQuad> quads = new ArrayList<>();

        float cursorX = x;
        float baseline = y + Math.abs(
                font.metrics().ascender()
        ) * size;

        for (int code : text.codePoints().toArray()) {

            MsdfGlyph glyph = font.getGlyph(code);

            if (glyph == null) {
                continue;
            }

            Bounds plane = glyph.planeBounds();
            Bounds uv = glyph.atlasBounds();

            if (plane != null && uv != null) {

                float glyphX = cursorX + plane.left() * size;
                float glyphY = baseline + plane.top() * size;

                float glyphWidth =
                        (plane.right() - plane.left()) * size;

                float glyphHeight =
                        (plane.bottom() - plane.top()) * size;

                quads.add(new MsdfQuad(
                        glyphX,
                        glyphY,
                        glyphX + glyphWidth,
                        glyphY + glyphHeight,

                        uv.left() / (float) atlas.width(),
                        uv.top() / (float) atlas.height(),
                        uv.right() / (float) atlas.width(),
                        uv.bottom() / (float) atlas.height(),

                        color
                ));
            }

            cursorX += glyph.advance() * size;
        }

        if (quads.isEmpty()) {
            return;
        }

        // Bounds
        ScreenRectangle bounds = calculateBounds(
                quads,
                pose,
                scissorArea
        );

        if (bounds == null) {
            return;
        }

        // Render State
        MsdfRenderState state = new MsdfRenderState(
                MsdfPipeline.MSDF,
                textureSetup,
                pose,
                List.copyOf(quads),
                scissorArea,
                bounds
        );

        // Submit geometry
        accessor.ogi$getGuiRenderState()
                .addGuiElement(state);
    }

    private static @Nullable ScreenRectangle calculateBounds(
            List<MsdfQuad> quads,
            Matrix3x2f pose,
            @Nullable ScreenRectangle scissorArea
    ) {
        if (quads.isEmpty()) {
            return null;
        }

        float minX = Float.POSITIVE_INFINITY;
        float minY = Float.POSITIVE_INFINITY;

        float maxX = Float.NEGATIVE_INFINITY;
        float maxY = Float.NEGATIVE_INFINITY;

        for (MsdfQuad quad : quads) {

            minX = Math.min(minX, quad.x0());
            minY = Math.min(minY, quad.y0());

            maxX = Math.max(maxX, quad.x1());
            maxY = Math.max(maxY, quad.y1());
        }

        int left = (int) Math.floor(minX);
        int top = (int) Math.floor(minY);

        int right = (int) Math.ceil(maxX);
        int bottom = (int) Math.ceil(maxY);

        ScreenRectangle bounds = new ScreenRectangle(
                left,
                top,
                right - left,
                bottom - top
        ).transformMaxBounds(pose);

        return scissorArea != null
                ? scissorArea.intersection(bounds)
                : bounds;
    }
}