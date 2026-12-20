package dev.ogi.util.render.image;

import net.minecraft.resources.Identifier;

public record ImageQuad(
        Identifier texture,

        float x,
        float y,
        float width,
        float height,

        float u0,
        float v0,
        float u1,
        float v1,

        float radius,
        float smoothness,
        int color
) {}