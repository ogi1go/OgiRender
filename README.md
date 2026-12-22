
# OgiRender

OgiRender is a custom 2D rendering system for Minecraft 26.3 Fabric, built using Fabric API and Mojang Mappings.

It provides a simple, fluent builder API for rendering modern user interfaces with custom shaders, smooth rounded corners, gradients, shadows, background blur, liquid glass and MSDF text.

## Features

- Rounded rectangles
- Custom outlines
- Horizontal and vertical gradients
- Four-corner gradients
- Individual corner radii
- Background blur
- Liquid glass with refraction
- Soft shadows
- MSDF font rendering
- Rounded images
- Custom GLSL shaders
- Fluent builder API

## Requirements

| Dependency | Version |
|---|---|
| Minecraft | 26.3 |
| Java | 25 |
| Fabric Loader | 0.20.1+ |
| Fabric API | 0.169.4+26.3 |
| Mappings | Mojang Mappings |

## Getting Started

Clone the repository, open it in IntelliJ IDEA and import the Gradle project.

### Run Minecraft

./gradlew runClient

### Build

./gradlew build

The compiled JAR will be available in build/libs/.

## Usage

Import the main rendering class.

import dev.ogi.util.render.Render2D;

All builders require a GuiGraphicsExtractor instance, which can be obtained from a HUD rendering callback.

HudElementRegistry.addLast(
        Identifier.fromNamespaceAndPath("ogirender", "example"),
        (graphics, deltaTracker) -> {
            Render2D.rectangle(graphics)
                    .bounds(10, 10, 120, 50)
                    .radius(8)
                    .color(0xFF18181B)
                    .draw();
        }
);

## Render2D API

| Method | Builder | Description |
|---|---|---|
| rectangle() | RectangleBuilder | Filled rectangles |
| outline() | OutlineBuilder | Rectangle outlines |
| blur() | BlurBuilder | Background blur |
| liquidGlass() | LiquidGlassBuilder | Refractive glass effect |
| shadow() | ShadowBuilder | Soft shadows |
| image() | ImageBuilder | Textured images |
| text() | TextBuilder | MSDF text |

## RectangleBuilder

Draw a rectangle with rounded corners.

Render2D.rectangle(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .color(0xFF18181B)
        .smoothness(1.0f)
        .draw();

### Horizontal Gradient

Render2D.rectangle(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .horizontalGradient(0xFF8B5CF6, 0xFF3B82F6)
        .draw();

### Vertical Gradient

Render2D.rectangle(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .verticalGradient(0xFF27272A, 0xFF09090B)
        .draw();

### Four-Corner Gradient

Render2D.rectangle(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .gradient(
                0xFFFF5555,
                0xFF5555FF,
                0xFF55FFFF,
                0xFFFF55FF
        )
        .draw();

## OutlineBuilder

Draw an outline with a transparent center, customizable thickness and rounded corners.

Render2D.outline(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .thickness(1.5f)
        .color(0xFFFFFFFF)
        .smoothness(1.0f)
        .draw();

### Gradient Outline

Render2D.outline(graphics)
        .bounds(10, 10, 150, 50)
        .radius(10)
        .thickness(2.0f)
        .horizontalGradient(0xFF8B5CF6, 0xFF06B6D4)
        .draw();

The outline is rendered inside the specified bounds. The default thickness is 1.0f.

## BlurBuilder

Apply a background blur effect with rounded corners.

Render2D.blur(graphics)
        .bounds(10, 10, 150, 50)
        .radius(10)
        .color(0xFFFFFFFF)
        .smoothness(1.0f)
        .draw();

## LiquidGlassBuilder

Create a glass effect with customizable refraction, blur and color gradients.

Render2D.liquidGlass(graphics)
        .bounds(10, 10, 150, 50)
        .radius(14)
        .refraction(18)
        .blurRadius(2.5f)
        .horizontalGradient(0xFFBDEAFF, 0xFFE1CBFF)
        .draw();

| Method | Description |
|---|---|
| refraction(float) | Controls refraction strength |
| blurRadius(float) | Controls background blur radius |
| smoothness(float) | Controls edge smoothing |
| color(int) | Sets the glass tint |

## ShadowBuilder

Draw a soft shadow with customizable blur, spread and offset.

Render2D.shadow(graphics)
        .bounds(10, 10, 150, 50)
        .radius(10)
        .blur(8)
        .spread(2)
        .offset(0, 4)
        .color(0xAA000000)
        .draw();

| Method | Description |
|---|---|
| blur(float) | Shadow softness |
| spread(float) | Shadow expansion |
| offset(float, float) | Horizontal and vertical offset |
| color(int) | Shadow color and opacity |

## ImageBuilder

Render textures with rounded corners, custom UV coordinates and opacity.

Render2D.image(graphics)
        .texture(Identifier.fromNamespaceAndPath(
                "ogirender",
                "textures/gui/cat.png"
        ))
        .position(10, 10)
        .size(100, 100)
        .radius(15)
        .smoothness(1.0f)
        .color(0xFFFFFFFF)
        .opacity(1.0f)
        .draw();

### Custom UV Coordinates

Render2D.image(graphics)
        .texture(texture)
        .position(10, 10)
        .size(64, 64)
        .uv(0.0f, 0.0f, 0.5f, 0.5f)
        .radius(8)
        .draw();

## TextBuilder

OgiRender uses MSDF (Multi-channel Signed Distance Field) fonts for scalable text rendering.

### Loading a Font

MsdfFont font = MsdfLoader.load(
        "Inter",
        "/assets/ogirender/textures/fonts/inter.json",
        "/assets/ogirender/textures/fonts/inter.png"
);

Load fonts once during initialization and reuse them across render calls.

### Rendering Text

Render2D.text(graphics)
        .font(font)
        .text("OgiRender")
        .position(10, 10)
        .size(15)
        .color(0xFFFFFFFF)
        .draw();

### Measuring Text Width

float width = font.getWidth("OgiRender", 15);

### Centered Text

String text = "OgiRender";
float fontSize = 15;
float textWidth = font.getWidth(text, fontSize);

Render2D.text(graphics)
        .font(font)
        .text(text)
        .position(x + (width - textWidth) / 2, y)
        .size(fontSize)
        .color(0xFFFFFFFF)
        .draw();

## Common Properties

The following methods are available across multiple builders.

| Method | Description |
|---|---|
| position(x, y) | Sets the position |
| size(width, height) | Sets the dimensions |
| bounds(x, y, width, height) | Sets position and dimensions |
| radius(radius) | Sets all corner radii |
| radius(tl, tr, br, bl) | Sets individual corner radii |
| color(argb) | Sets the color |
| gradient(tl, tr, br, bl) | Sets four corner colors |
| horizontalGradient(left, right) | Creates a horizontal gradient |
| verticalGradient(top, bottom) | Creates a vertical gradient |
| smoothness(value) | Controls edge smoothing |
| build() | Creates a renderable object |
| draw() | Submits the element for rendering |

## Corner Order

Individual corner radii and gradient colors follow a clockwise order.

Top Left (1) ───────── Top Right (2)
     │                       │
     │                       │
Bottom Left (4) ───── Bottom Right (3)

.radius(4, 8, 12, 16)

## Color Format

OgiRender uses the ARGB color format.

0xAARRGGBB

| Component | Description |
|---|---|
| AA | Alpha |
| RR | Red |
| GG | Green |
| BB | Blue |

### Examples

| Color | Value |
|---|---|
| White | 0xFFFFFFFF |
| Black | 0xFF000000 |
| Red | 0xFFFF0000 |
| Green | 0xFF00FF00 |
| Blue | 0xFF0000FF |
| Purple | 0xFF8B5CF6 |
| 50% Transparent White | 0x80FFFFFF |
| Transparent | 0x00000000 |

## Manual Rendering

You can build a rectangle separately and submit it to the renderer.

RectangleQuad quad = Render2D.rectangle(graphics)
        .bounds(10, 10, 150, 50)
        .radius(8)
        .color(0xFFFFFFFF)
        .build();

RectangleRenderer.draw(graphics, quad);

## Complete Example

A simple UI panel combining a shadow, background blur, gradient outline and MSDF text.

float x = 20;
float y = 20;
float width = 180;
float height = 60;
float radius = 12;

// Shadow
Render2D.shadow(graphics)
        .bounds(x, y, width, height)
        .radius(radius)
        .blur(10)
        .spread(2)
        .offset(0, 4)
        .color(0x80000000)
        .draw();

// Background blur
Render2D.blur(graphics)
        .bounds(x, y, width, height)
        .radius(radius)
        .color(0xFFFFFFFF)
        .draw();

// Background
Render2D.rectangle(graphics)
        .bounds(x, y, width, height)
        .radius(radius)
        .color(0xAA121216)
        .draw();

// Gradient outline
Render2D.outline(graphics)
        .bounds(x, y, width, height)
        .radius(radius)
        .thickness(1.2f)
        .horizontalGradient(0xFF8B5CF6, 0xFF06B6D4)
        .draw();

// Title
Render2D.text(graphics)
        .font(font)
        .text("OgiRender")
        .position(x + 12, y + 10)
        .size(16)
        .color(0xFFFFFFFF)
        .draw();

// Description
Render2D.text(graphics)
        .font(font)
        .text("Custom rendering system")
        .position(x + 12, y + 32)
        .size(10)
        .color(0xFFAAAAAA)
        .draw();

<img width="1920" height="1017" alt="2026-12-20_13 04 19" src="https://github.com/user-attachments/assets/ca6f83bf-300d-4e56-a8e5-7d1e34a3a728" /># OgiRender
## License

OgiRender is available under the CC0 1.0 Universal license.

Feel free to use, modify and integrate it into your own projects



