package dev.ogi.util.render;


import dev.ogi.util.render.builder.*;
import net.minecraft.client.gui.GuiGraphicsExtractor;


public final class Render2D {

    public static TextBuilder text(GuiGraphicsExtractor graphics) {
        return new TextBuilder(graphics);
    }

    public static RectangleBuilder rectangle(GuiGraphicsExtractor graphics) {
        return new RectangleBuilder(graphics);
    }

    public static OutlineBuilder outline(GuiGraphicsExtractor graphics) {
        return new OutlineBuilder(graphics);
    }

    public static BlurBuilder blur(GuiGraphicsExtractor graphics) {
        return new BlurBuilder(graphics);
    }

    public static LiquidGlassBuilder liquidGlass(GuiGraphicsExtractor graphics) {
        return new LiquidGlassBuilder(graphics);
    }

    public static ImageBuilder image(GuiGraphicsExtractor graphics) {
        return new ImageBuilder(graphics);
    }

    public static ShadowBuilder shadow(GuiGraphicsExtractor graphics) {

        return new ShadowBuilder(graphics);

    }

}
