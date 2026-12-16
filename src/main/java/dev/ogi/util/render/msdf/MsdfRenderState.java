package dev.ogi.util.render.msdf;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record MsdfRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        List<MsdfQuad> quads,
        @Nullable ScreenRectangle scissorArea,
        @Nullable ScreenRectangle bounds
) implements GuiElementRenderState {

    @Override
    public void buildVertices(VertexConsumer consumer) {

        for (MsdfQuad quad : quads) {

            consumer.addVertexWith2DPose(
                            pose, quad.x0(), quad.y0()
                    ).setUv(quad.u0(), quad.v0())
                    .setColor(quad.color());

            consumer.addVertexWith2DPose(
                            pose, quad.x0(), quad.y1()
                    ).setUv(quad.u0(), quad.v1())
                    .setColor(quad.color());

            consumer.addVertexWith2DPose(
                            pose, quad.x1(), quad.y1()
                    ).setUv(quad.u1(), quad.v1())
                    .setColor(quad.color());

            consumer.addVertexWith2DPose(
                            pose, quad.x1(), quad.y0()
                    ).setUv(quad.u1(), quad.v0())
                    .setColor(quad.color());
        }
    }
}