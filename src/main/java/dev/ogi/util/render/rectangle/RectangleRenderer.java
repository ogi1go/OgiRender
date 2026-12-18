package dev.ogi.util.render.rectangle;

import dev.ogi.mixin.GuiGraphicsExtractorAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;

import java.util.List;

public class RectangleRenderer {
    public static void draw(
            GuiGraphicsExtractor graphics,
            RectangleQuad quad
    ){
        GuiGraphicsExtractorAccessor accessor = (GuiGraphicsExtractorAccessor) graphics;
        ScreenRectangle scissorArea =
                accessor.ogi$getScissorStack().peek();
        Matrix3x2f pose = new Matrix3x2f(graphics.pose());

        int left = (int) Math.floor(quad.x0());
        int top = (int) Math.floor(quad.y0());
        int right = (int) Math.ceil(quad.x1());
        int bottom = (int) Math.ceil(quad.y1());

        ScreenRectangle bounds = new ScreenRectangle(left, top, right - left, bottom -top).transformMaxBounds(pose);
        if(scissorArea != null){
            bounds = scissorArea.transformMaxBounds(pose);
        }
        RectangleRenderState state = new RectangleRenderState(RectanglePipeline.RECTANGLE, TextureSetup.noTexture(),pose, List.of(quad),scissorArea,bounds);

        accessor.ogi$getGuiRenderState().addGuiElement(state);

    }
}
