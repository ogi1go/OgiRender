<img width="1920" height="1017" alt="2026-12-20_13 04 19" src="https://github.com/user-attachments/assets/ca6f83bf-300d-4e56-a8e5-7d1e34a3a728" /># OgiRender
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
## License!


[Uploading 2026-12-20_13.04.19.png…]()


This template is available under the CC0 license. Feel free to learn from it and incorporate it in your own projects.
