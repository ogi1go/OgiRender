package dev.ogi.util.render.shadow;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import dev.ogi.mixin.GuiGraphicsExtractorAccessor;
import dev.ogi.util.render.rectangle.RectanglePipeline;
import dev.ogi.util.render.rectangle.RectangleRenderState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;

import java.util.List;

public class ShadowRenderer {
    public static void draw(
            GuiGraphicsExtractor graphics,
            ShadowQuad quad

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

        var state = new ShadowRenderState(RectanglePipeline.SHADOW, pose, List.of(quad), scissorArea, bounds);

        accessor.ogi$getGuiRenderState().addGuiElement(state);
    }


}
