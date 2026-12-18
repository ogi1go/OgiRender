package dev.ogi.util.render.builder;


import dev.ogi.util.render.msdf.MsdfFont;
import dev.ogi.util.render.msdf.MsdfRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.Objects;

public final class TextBuilder {

    private final GuiGraphicsExtractor graphics;

    private MsdfFont font;
    private String text = "";
    private float x, y;
    private float size = 12;
    private int color = 0xFFFFFFFF;

    public TextBuilder(GuiGraphicsExtractor graphics) {
        this.graphics = Objects.requireNonNull(graphics);
    }

    public TextBuilder font(MsdfFont font) {
        this.font = font;
        return this;
    }

    public TextBuilder text(String text) {
        this.text = text;
        return this;
    }

    public TextBuilder position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public TextBuilder size(float size) {
        this.size = size;
        return this;
    }

    public TextBuilder color(int color) {
        this.color = color;
        return this;
    }

    public void draw() {
        MsdfRenderer.draw(
                graphics,
                font,
                text,
                x, y,
                size,
                color
        );
    }
}