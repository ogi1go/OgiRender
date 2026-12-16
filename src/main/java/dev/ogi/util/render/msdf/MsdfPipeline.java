package dev.ogi.util.render.msdf;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class MsdfPipeline {

    public static final RenderPipeline MSDF =
            RenderPipeline.builder(
                            RenderPipelines.GUI_TEXTURED_SNIPPET
                    )
                    .withLocation(id("pipeline/msdf"))
                    .withFragmentShader(id("core/msdf"))
                    .build();

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(
                "ogirender", path
        );
    }
}