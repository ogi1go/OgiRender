package dev.ogi.util.render;


import dev.ogi.util.render.builder.RectangleBuilder;
import dev.ogi.util.render.builder.TextBuilder;
import net.minecraft.client.gui.GuiGraphicsExtractor;


public final class Render2D {

    public static TextBuilder text(GuiGraphicsExtractor graphics) {
        return new TextBuilder(graphics);
    }

    public  static RectangleBuilder rectangle(GuiGraphicsExtractor graphics) {
        return new RectangleBuilder(graphics);
    }

}
