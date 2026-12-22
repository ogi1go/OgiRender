package dev.ogi;

import dev.ogi.util.render.Render2D;
import dev.ogi.util.render.builder.ImageBuilder;
import dev.ogi.util.render.msdf.*;
import dev.ogi.util.render.rectangle.RectangleQuad;
import dev.ogi.util.render.rectangle.RectangleRenderer;
import net.fabricmc.api.ModInitializer;


import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OgiRender implements ModInitializer {
    public static final String MOD_ID = "ogirender";

    public final FontManager fontManager = new FontManager();

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Hello Fabric world!");
        MsdfFont font = MsdfLoader.load(
                "Inter",
                "/assets/ogirender/textures/fonts/inter.json",
                "/assets/ogirender/textures/fonts/inter.png"
        );
        MsdfFont australianMiragesBold = MsdfLoader.load(
                "AustralianMiragesBold",
                "/assets/ogirender/textures/fonts/australian_mirages_bold.json",
                "/assets/ogirender/textures/fonts/australian_mirages_bold.png"
        );
        System.out.println(font.name());
        System.out.println(font.atlas());
        System.out.println(font.metrics());
        System.out.println(font.glyphs().size());
        System.out.println(font.getGlyph('A'));
        System.out.println(font.getWidth("Hello World", 20));

        Identifier texture = id("textures/fonts/inter.png");

        MsdfGlyph glyph = font.getGlyph('A');
        Bounds bounds = glyph.atlasBounds();

        fontManager.registerFont(australianMiragesBold);

        HudElementRegistry.addLast(
                id("hud"),
                (graphics, deltaTracker) -> {
//                    RectangleQuad quad = Render2D.rectangle(graphics)
//                            .bounds(10, 10, 100, 50)
//                            .radius(8)
//                            .color(0xFFFFFFFF)
//                            .build();
                    RectangleQuad quad = Render2D.blur(graphics)
                            .bounds(10, 10, 100, 50)
                            .radius(8)
                            .color(0xFFFFFFFF)
                            .build();

                    RectangleRenderer.draw(graphics, quad);

                    Render2D.liquidGlass(graphics)
                            .bounds(120, 10, 110, 50)
                            .radius(14)
                            .refraction(18)
                            .blurRadius(2.5f)
                            .horizontalGradient(0xFFBDEAFF, 0xFFE1CBFF)
                            .draw();

                    Render2D.text(graphics)
                            .font(font)
                            .text("Liquid Glass")
                            .position(133, 26)
                            .size(14)
                            .color(0xFFFFFFFF)
                            .draw();

                    Render2D.text(graphics)
                            .font(font)
                            .text("OgiRender")
                            .position(15, 28)
                            .size(15)
                            .color(0xFFFFFFFF)
                            .draw();
                    Render2D.text(graphics)
                            .font(font)
                            .text("Hello world!")
                            .position(10, 10)
                            .size(15)
                            .color(0xFFFFFFFF)
                            .draw();

                    MsdfRenderer.draw(
                            graphics, australianMiragesBold,
                            "OgiRender",
                            10, 45, 32, 0xFFAA88FF
                    );

                    MsdfRenderer.draw(
                            graphics, font,
                            "Custom MSDF Engine",
                            10, 90, 14, 0xFF55FF55
                    );

                    Render2D.shadow(graphics)
                            .position(10, 112)
                            .size(100, 100)
                            .radius(15)
                            .blur(6)
                            .spread(2)
                            .offset(0, 4)
                            .color(0xAA000000)
                            .draw();


                    Render2D.image(graphics)
                            .texture(Identifier.fromNamespaceAndPath(
                                    "ogirender", "textures/gui/cat.png"
                            ))
                            .position(10, 112)
                            .size(100, 100)
                            .radius(15)
                            .smoothness(1.0f)
                            .color(0xFFFFFFFF)
                            .draw();

                    Render2D.outline(graphics)
                            .bounds(10, 10, 150, 50)
                            .radius(8)
                            .thickness(1.5f)
                            .color(0xFFFFFFFF)
                            .smoothness(1.0f)
                            .draw();
                }
        );
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
