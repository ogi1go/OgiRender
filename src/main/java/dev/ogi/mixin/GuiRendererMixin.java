package dev.ogi.mixin;

import dev.ogi.util.render.rectangle.blur.BlurBackground;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
abstract class GuiRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void ogi$beginGui(CallbackInfo ci) {
        BlurBackground.beginFrame();
    }

    @Inject(method = "close", at = @At("HEAD"))
    private void ogi$releaseBackground(CallbackInfo ci) {
        BlurBackground.close();
    }
}
