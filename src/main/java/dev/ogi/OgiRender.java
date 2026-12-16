package dev.ogi;

import dev.ogi.util.render.msdf.*;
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

                    MsdfRenderer.draw(
                            graphics, font,
                            "Hello World!",
                            10, 10, 24, 0xFFFFFFFF
                    );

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
                }
        );
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
