/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class FontMetricsDumper {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void main(String[] args) throws IOException {
        Properties props = new Properties();
        Font[] allFonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts();
        for (int i = 0; i < allFonts.length; ++i) {
            int c;
            char c2;
            String fontName = allFonts[i].getFontName();
            Font font = new Font(fontName, 1, 10);
            FontMetrics fontMetrics = Toolkit.getDefaultToolkit().getFontMetrics(font);
            int fontHeight = fontMetrics.getHeight();
            props.setProperty("font." + fontName + ".height", fontHeight + "");
            StringBuffer characters = new StringBuffer();
            for (c2 = 'a'; c2 <= 'z'; c2 = (char)(c2 + '\u0001')) {
                characters.append(c2 + ", ");
            }
            for (c2 = 'A'; c2 <= 'Z'; c2 = (char)(c2 + '\u0001')) {
                characters.append(c2 + ", ");
            }
            for (c2 = '0'; c2 <= '9'; c2 = (char)(c2 + '\u0001')) {
                characters.append(c2 + ", ");
            }
            StringBuffer widths = new StringBuffer();
            for (c = 97; c <= 122; c = (int)((char)(c + 1))) {
                widths.append(fontMetrics.getWidths()[c] + ", ");
            }
            for (c = 65; c <= 90; c = (int)((char)(c + 1))) {
                widths.append(fontMetrics.getWidths()[c] + ", ");
            }
            for (c = 48; c <= 57; c = (int)((char)(c + 1))) {
                widths.append(fontMetrics.getWidths()[c] + ", ");
            }
            props.setProperty("font." + fontName + ".characters", characters.toString());
            props.setProperty("font." + fontName + ".widths", widths.toString());
        }
        FileOutputStream fileOut = new FileOutputStream("font_metrics.properties");
        try {
            props.store(fileOut, "Font Metrics");
        }
        finally {
            fileOut.close();
        }
    }
}

