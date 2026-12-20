
package dev.ogi.util.render.image;

import dev.ogi.mixin.GuiGraphicsExtractorAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.joml.Matrix3x2f;

import java.util.List;

import static dev.ogi.util.MinecraftUtil.mc;

public final class ImageRenderer {

    private ImageRenderer() {}

    public static void draw(
            GuiGraphicsExtractor graphics,
            ImageQuad quad
    ) {
        if (quad.width() <= 0 || quad.height() <= 0) {
            return;
        }

        AbstractTexture texture = mc.getTextureManager()
                .getTexture(quad.texture());

        TextureSetup textureSetup = TextureSetup.singleTexture(
                texture.getTextureView(),
                texture.getSampler()
        );

        GuiGraphicsExtractorAccessor accessor =
                (GuiGraphicsExtractorAccessor) graphics;

        ScreenRectangle scissorArea =
                accessor.ogi$getScissorStack().peek();

        Matrix3x2f pose = new Matrix3x2f(graphics.pose());

        int left = (int) Math.floor(quad.x());
        int top = (int) Math.floor(quad.y());

        int right = (int) Math.ceil(
                quad.x() + quad.width()
        );

        int bottom = (int) Math.ceil(
                quad.y() + quad.height()
        );

        ScreenRectangle bounds = new ScreenRectangle(
                left,
                top,
                right - left,
                bottom - top
        ).transformMaxBounds(pose);

        if (scissorArea != null) {
            bounds = bounds.intersection(scissorArea);

            if (bounds == null) {
                return;
            }
        }

        ImageRendererState state = new ImageRendererState(
                ImagePipeline.IMAGE,
                textureSetup,
                pose,
                List.of(quad),
                scissorArea,
                bounds
        );

        accessor.ogi$getGuiRenderState()
                .addGuiElement(state);
    }
}
