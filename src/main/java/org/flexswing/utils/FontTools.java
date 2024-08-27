package org.flexswing.utils;

import org.flexswing.Main;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class FontTools {


    public static void loadFontsFromDirectory(String directoryPath) throws URISyntaxException {
        URL pathFontFolder = Main.class.getResource(directoryPath);

        File fontDir = new File(pathFontFolder.toURI());
        File[] fontFiles = fontDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".ttf") || name.toLowerCase().endsWith(".otf"));

        if (fontFiles != null) {
            for (File fontFile : fontFiles) {
                try {
                    Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                    GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(font);
                } catch (IOException | FontFormatException e) {
                    e.printStackTrace();
                }
            }
        } else {
            System.err.println("No fonts found in directory: " + directoryPath);
        }
    }
}
