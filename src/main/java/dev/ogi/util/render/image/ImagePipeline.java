package dev.ogi.util.render.image;

import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class ImagePipeline {

    public static final String MOD_ID = "ogirender";

    private static VertexFormat.Builder baseFormat() {
        return VertexFormat.builder(0)
                .addAttribute("Position", GpuFormat.RGB32_FLOAT)
                .addAttribute("UV0", GpuFormat.RG32_FLOAT)
                .addAttribute("UV1", GpuFormat.RG16_SINT)
                .addAttribute("UV3", GpuFormat.RG32_FLOAT)
                .addAttribute("LineWidth", GpuFormat.R32_FLOAT)
                .addAttribute("Color", GpuFormat.RGBA8_UNORM);
    }

    private static final VertexFormat FORMAT = baseFormat().build();

    public static final RenderPipeline IMAGE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_TEXTURED_SNIPPET)
                    .withLocation(id("pipeline/image"))
                    .withVertexShader(id("core/image"))
                    .withFragmentShader(id("core/image"))
                    .withVertexBinding(0, FORMAT)
                    .build()
    );

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
