package dev.ogi.util.render.rectangle;

import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class RectanglePipeline {

    public static final String MOD_ID = "ogirender";

    private static VertexFormat.Builder baseFormat() {
        return VertexFormat.builder(0)
            .addAttribute("Position", GpuFormat.RGB32_FLOAT)
            .addAttribute("UV0", GpuFormat.RG32_FLOAT)
            .addAttribute("UV1", GpuFormat.RG16_SINT)
            .addAttribute("UV2", GpuFormat.RG16_SINT)
            .addAttribute("LineWidth", GpuFormat.R32_FLOAT)
            .addAttribute("Color", GpuFormat.RGBA8_UNORM);
    }

    private static final VertexFormat FORMAT = baseFormat().build();
    private static final VertexFormat GLASS_FORMAT = baseFormat()
            .addAttribute("UV3", GpuFormat.RG32_FLOAT)
            .build();

    public static final RenderPipeline RECTANGLE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
                    .withLocation(id("pipeline/rectangle"))
                    .withVertexShader(id("core/rectangle"))
                    .withFragmentShader(id("core/rectangle"))
                    .withVertexBinding(0, FORMAT)
                    .build()
    );

    public static final RenderPipeline OUTLINE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
                    .withLocation(id("pipeline/outline"))
                    .withVertexShader(id("core/liquid_glass"))
                    .withFragmentShader(id("core/outline"))
                    .withVertexBinding(0, GLASS_FORMAT)
                    .build()
    );

    public static final RenderPipeline BLUR = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_TEXTURED_SNIPPET)
                    .withLocation(id("pipeline/blur"))
                    .withVertexShader(id("core/rectangle"))
                    .withFragmentShader(id("core/blur"))
                    .withVertexBinding(0, FORMAT)
                    .build()
    );
    public static final RenderPipeline LIQUID_GLASS = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_TEXTURED_SNIPPET)
                    .withLocation(id("pipeline/liquid_glass"))
                    .withVertexShader(id("core/liquid_glass"))
                    .withFragmentShader(id("core/liquid_glass"))
                    .withVertexBinding(0, GLASS_FORMAT)
                    .build()
    );

    public static final RenderPipeline SHADOW = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
                    .withLocation(id("pipeline/shadow"))
                    .withVertexShader(id("core/shadow"))
                    .withFragmentShader(id("core/shadow"))
                    .withVertexBinding(0, GLASS_FORMAT)
                    .build()
    );

    private RectanglePipeline() {}

    public static void init() {}

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
