# OgiRender
OgiRender - is custom render system for Minecraft 26.3 Fabric. It is using Fabric API and Mojang Mappings. 
## How to use it
Firstly you need to install Java 25 on your PC. Then just clone the repository and enjoy!<3

Syntax example for Text Builder:
```java
Render2D.text(graphics)
                            .font(font)
                            .text("OgiRender")
                            .position(45, 45)
                            .size(15)
                            .color(0xFFFFFFFF)
                            .draw();
```
Syntax example for Rectangle Builder:
```java
RectangleQuad quad = Render2D.rectangle(graphics)
                            .bounds(10, 10, 100, 50)
                            .radius(8)
                            .color(0xFFFFFFFF)
                            .build();

RectangleRenderer.draw(graphics, quad);
```
## License

This template is available under the CC0 license. Feel free to learn from it and incorporate it in your own projects.
