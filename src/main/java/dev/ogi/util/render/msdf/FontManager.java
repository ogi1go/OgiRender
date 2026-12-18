package dev.ogi.util.render.msdf;

import java.util.ArrayList;
import java.util.List;

public class FontManager {
    private static final List<MsdfFont> fonts = new ArrayList<MsdfFont>();

    public void registerFont(MsdfFont font){
        fonts.add(font);
    }

    public static MsdfFont getFontByName (String name){
        for(MsdfFont font : fonts){
            if(font.name().equals(name)){
                return font;
            }
        }
        return null;
    }
}
