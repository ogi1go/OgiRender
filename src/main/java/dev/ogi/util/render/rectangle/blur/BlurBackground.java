package dev.ogi.util.render.rectangle.blur;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.TextureSetup;

public final class BlurBackground {
    private static TextureTarget copy;
    private static TextureSetup snapshot;

    private BlurBackground() {}

    public static void beginFrame() {
        snapshot = null;
    }

    public static TextureSetup texture() {
        if (snapshot != null) return snapshot;

        RenderTarget main = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        var format = main.getColorTexture().getFormat();
        if (copy == null || copy.getColorTexture().getFormat() != format) {
            close();
            copy = new TextureTarget("Ogi blur background", main.width, main.height, format, null);
        } else if (copy.width != main.width || copy.height != main.height) {
            copy.resize(main.width, main.height);
        }

        copy.copyColorFrom(main);
        snapshot = TextureSetup.singleTexture(copy.getColorTextureView(),
                RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        return snapshot;
    }

    public static void close() {
        snapshot = null;
        if (copy != null) {
            copy.destroyBuffers();
            copy = null;
        }
    }
}
