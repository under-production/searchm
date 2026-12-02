/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.util;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Map;
import org.apache.poi.ss.usermodel.Color;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class HSSFColor
implements Color {
    private static Map<Integer, HSSFColor> indexHash;

    public static final Map<Integer, HSSFColor> getIndexHash() {
        if (indexHash == null) {
            indexHash = Collections.unmodifiableMap(HSSFColor.createColorsByIndexMap());
        }
        return indexHash;
    }

    public static final Hashtable<Integer, HSSFColor> getMutableIndexHash() {
        return HSSFColor.createColorsByIndexMap();
    }

    private static Hashtable<Integer, HSSFColor> createColorsByIndexMap() {
        HSSFColor color;
        int i;
        HSSFColor[] colors = HSSFColor.getAllColors();
        Hashtable<Integer, HSSFColor> result = new Hashtable<Integer, HSSFColor>(colors.length * 3 / 2);
        for (i = 0; i < colors.length; ++i) {
            color = colors[i];
            Integer index1 = color.getIndex();
            if (result.containsKey(index1)) {
                HSSFColor prevColor = result.get(index1);
                throw new RuntimeException("Dup color index (" + index1 + ") for colors (" + prevColor.getClass().getName() + "),(" + color.getClass().getName() + ")");
            }
            result.put(index1, color);
        }
        for (i = 0; i < colors.length; ++i) {
            color = colors[i];
            Integer index2 = HSSFColor.getIndex2(color);
            if (index2 == null) continue;
            if (result.containsKey(index2)) {
                // empty if block
            }
            result.put(index2, color);
        }
        return result;
    }

    private static Integer getIndex2(HSSFColor color) {
        Short s;
        Field f;
        try {
            f = color.getClass().getDeclaredField("index2");
        }
        catch (NoSuchFieldException e) {
            return null;
        }
        try {
            s = (Short)f.get(color);
        }
        catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
        catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return s.intValue();
    }

    private static HSSFColor[] getAllColors() {
        return new HSSFColor[]{new BLACK(), new BROWN(), new OLIVE_GREEN(), new DARK_GREEN(), new DARK_TEAL(), new DARK_BLUE(), new INDIGO(), new GREY_80_PERCENT(), new ORANGE(), new DARK_YELLOW(), new GREEN(), new TEAL(), new BLUE(), new BLUE_GREY(), new GREY_50_PERCENT(), new RED(), new LIGHT_ORANGE(), new LIME(), new SEA_GREEN(), new AQUA(), new LIGHT_BLUE(), new VIOLET(), new GREY_40_PERCENT(), new PINK(), new GOLD(), new YELLOW(), new BRIGHT_GREEN(), new TURQUOISE(), new DARK_RED(), new SKY_BLUE(), new PLUM(), new GREY_25_PERCENT(), new ROSE(), new LIGHT_YELLOW(), new LIGHT_GREEN(), new LIGHT_TURQUOISE(), new PALE_BLUE(), new LAVENDER(), new WHITE(), new CORNFLOWER_BLUE(), new LEMON_CHIFFON(), new MAROON(), new ORCHID(), new CORAL(), new ROYAL_BLUE(), new LIGHT_CORNFLOWER_BLUE(), new TAN()};
    }

    public static final Hashtable<String, HSSFColor> getTripletHash() {
        return HSSFColor.createColorsByHexStringMap();
    }

    private static Hashtable<String, HSSFColor> createColorsByHexStringMap() {
        HSSFColor[] colors = HSSFColor.getAllColors();
        Hashtable<String, HSSFColor> result = new Hashtable<String, HSSFColor>(colors.length * 3 / 2);
        for (int i = 0; i < colors.length; ++i) {
            HSSFColor color = colors[i];
            String hexString = color.getHexString();
            if (result.containsKey(hexString)) {
                HSSFColor other = result.get(hexString);
                throw new RuntimeException("Dup color hexString (" + hexString + ") for color (" + color.getClass().getName() + ") - " + " already taken by (" + other.getClass().getName() + ")");
            }
            result.put(hexString, color);
        }
        return result;
    }

    public short getIndex() {
        return 8;
    }

    public short[] getTriplet() {
        return BLACK.triplet;
    }

    public String getHexString() {
        return "0:0:0";
    }

    public static final class AUTOMATIC
    extends HSSFColor {
        private static HSSFColor instance = new AUTOMATIC();
        public static final short index = 64;

        public short getIndex() {
            return 64;
        }

        public short[] getTriplet() {
            return BLACK.triplet;
        }

        public String getHexString() {
            return "0:0:0";
        }

        public static HSSFColor getInstance() {
            return instance;
        }
    }

    public static final class LIGHT_CORNFLOWER_BLUE
    extends HSSFColor {
        public static final short index = 31;
        public static final short[] triplet = new short[]{204, 204, 255};
        public static final String hexString = "CCCC:CCCC:FFFF";

        public short getIndex() {
            return 31;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class ROYAL_BLUE
    extends HSSFColor {
        public static final short index = 30;
        public static final short[] triplet = new short[]{0, 102, 204};
        public static final String hexString = "0:6666:CCCC";

        public short getIndex() {
            return 30;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class CORAL
    extends HSSFColor {
        public static final short index = 29;
        public static final short[] triplet = new short[]{255, 128, 128};
        public static final String hexString = "FFFF:8080:8080";

        public short getIndex() {
            return 29;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class ORCHID
    extends HSSFColor {
        public static final short index = 28;
        public static final short[] triplet = new short[]{102, 0, 102};
        public static final String hexString = "6666:0:6666";

        public short getIndex() {
            return 28;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class MAROON
    extends HSSFColor {
        public static final short index = 25;
        public static final short[] triplet = new short[]{127, 0, 0};
        public static final String hexString = "8000:0:0";

        public short getIndex() {
            return 25;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LEMON_CHIFFON
    extends HSSFColor {
        public static final short index = 26;
        public static final short[] triplet = new short[]{255, 255, 204};
        public static final String hexString = "FFFF:FFFF:CCCC";

        public short getIndex() {
            return 26;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class CORNFLOWER_BLUE
    extends HSSFColor {
        public static final short index = 24;
        public static final short[] triplet = new short[]{153, 153, 255};
        public static final String hexString = "9999:9999:FFFF";

        public short getIndex() {
            return 24;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class WHITE
    extends HSSFColor {
        public static final short index = 9;
        public static final short[] triplet = new short[]{255, 255, 255};
        public static final String hexString = "FFFF:FFFF:FFFF";

        public short getIndex() {
            return 9;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LAVENDER
    extends HSSFColor {
        public static final short index = 46;
        public static final short[] triplet = new short[]{204, 153, 255};
        public static final String hexString = "CCCC:9999:FFFF";

        public short getIndex() {
            return 46;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class PALE_BLUE
    extends HSSFColor {
        public static final short index = 44;
        public static final short[] triplet = new short[]{153, 204, 255};
        public static final String hexString = "9999:CCCC:FFFF";

        public short getIndex() {
            return 44;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIGHT_TURQUOISE
    extends HSSFColor {
        public static final short index = 41;
        public static final short index2 = 27;
        public static final short[] triplet = new short[]{204, 255, 255};
        public static final String hexString = "CCCC:FFFF:FFFF";

        public short getIndex() {
            return 41;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIGHT_GREEN
    extends HSSFColor {
        public static final short index = 42;
        public static final short[] triplet = new short[]{204, 255, 204};
        public static final String hexString = "CCCC:FFFF:CCCC";

        public short getIndex() {
            return 42;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIGHT_YELLOW
    extends HSSFColor {
        public static final short index = 43;
        public static final short[] triplet = new short[]{255, 255, 153};
        public static final String hexString = "FFFF:FFFF:9999";

        public short getIndex() {
            return 43;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class TAN
    extends HSSFColor {
        public static final short index = 47;
        public static final short[] triplet = new short[]{255, 204, 153};
        public static final String hexString = "FFFF:CCCC:9999";

        public short getIndex() {
            return 47;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class ROSE
    extends HSSFColor {
        public static final short index = 45;
        public static final short[] triplet = new short[]{255, 153, 204};
        public static final String hexString = "FFFF:9999:CCCC";

        public short getIndex() {
            return 45;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GREY_25_PERCENT
    extends HSSFColor {
        public static final short index = 22;
        public static final short[] triplet = new short[]{192, 192, 192};
        public static final String hexString = "C0C0:C0C0:C0C0";

        public short getIndex() {
            return 22;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class PLUM
    extends HSSFColor {
        public static final short index = 61;
        public static final short index2 = 25;
        public static final short[] triplet = new short[]{153, 51, 102};
        public static final String hexString = "9999:3333:6666";

        public short getIndex() {
            return 61;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class SKY_BLUE
    extends HSSFColor {
        public static final short index = 40;
        public static final short[] triplet = new short[]{0, 204, 255};
        public static final String hexString = "0:CCCC:FFFF";

        public short getIndex() {
            return 40;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class TURQUOISE
    extends HSSFColor {
        public static final short index = 15;
        public static final short index2 = 35;
        public static final short[] triplet = new short[]{0, 255, 255};
        public static final String hexString = "0:FFFF:FFFF";

        public short getIndex() {
            return 15;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class BRIGHT_GREEN
    extends HSSFColor {
        public static final short index = 11;
        public static final short index2 = 35;
        public static final short[] triplet = new short[]{0, 255, 0};
        public static final String hexString = "0:FFFF:0";

        public short getIndex() {
            return 11;
        }

        public String getHexString() {
            return hexString;
        }

        public short[] getTriplet() {
            return triplet;
        }
    }

    public static final class YELLOW
    extends HSSFColor {
        public static final short index = 13;
        public static final short index2 = 34;
        public static final short[] triplet = new short[]{255, 255, 0};
        public static final String hexString = "FFFF:FFFF:0";

        public short getIndex() {
            return 13;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GOLD
    extends HSSFColor {
        public static final short index = 51;
        public static final short[] triplet = new short[]{255, 204, 0};
        public static final String hexString = "FFFF:CCCC:0";

        public short getIndex() {
            return 51;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class PINK
    extends HSSFColor {
        public static final short index = 14;
        public static final short index2 = 33;
        public static final short[] triplet = new short[]{255, 0, 255};
        public static final String hexString = "FFFF:0:FFFF";

        public short getIndex() {
            return 14;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GREY_40_PERCENT
    extends HSSFColor {
        public static final short index = 55;
        public static final short[] triplet = new short[]{150, 150, 150};
        public static final String hexString = "9696:9696:9696";

        public short getIndex() {
            return 55;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class VIOLET
    extends HSSFColor {
        public static final short index = 20;
        public static final short index2 = 36;
        public static final short[] triplet = new short[]{128, 0, 128};
        public static final String hexString = "8080:0:8080";

        public short getIndex() {
            return 20;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIGHT_BLUE
    extends HSSFColor {
        public static final short index = 48;
        public static final short[] triplet = new short[]{51, 102, 255};
        public static final String hexString = "3333:6666:FFFF";

        public short getIndex() {
            return 48;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class AQUA
    extends HSSFColor {
        public static final short index = 49;
        public static final short[] triplet = new short[]{51, 204, 204};
        public static final String hexString = "3333:CCCC:CCCC";

        public short getIndex() {
            return 49;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class SEA_GREEN
    extends HSSFColor {
        public static final short index = 57;
        public static final short[] triplet = new short[]{51, 153, 102};
        public static final String hexString = "3333:9999:6666";

        public short getIndex() {
            return 57;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIME
    extends HSSFColor {
        public static final short index = 50;
        public static final short[] triplet = new short[]{153, 204, 0};
        public static final String hexString = "9999:CCCC:0";

        public short getIndex() {
            return 50;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class LIGHT_ORANGE
    extends HSSFColor {
        public static final short index = 52;
        public static final short[] triplet = new short[]{255, 153, 0};
        public static final String hexString = "FFFF:9999:0";

        public short getIndex() {
            return 52;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class RED
    extends HSSFColor {
        public static final short index = 10;
        public static final short[] triplet = new short[]{255, 0, 0};
        public static final String hexString = "FFFF:0:0";

        public short getIndex() {
            return 10;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GREY_50_PERCENT
    extends HSSFColor {
        public static final short index = 23;
        public static final short[] triplet = new short[]{128, 128, 128};
        public static final String hexString = "8080:8080:8080";

        public short getIndex() {
            return 23;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class BLUE_GREY
    extends HSSFColor {
        public static final short index = 54;
        public static final short[] triplet = new short[]{102, 102, 153};
        public static final String hexString = "6666:6666:9999";

        public short getIndex() {
            return 54;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class BLUE
    extends HSSFColor {
        public static final short index = 12;
        public static final short index2 = 39;
        public static final short[] triplet = new short[]{0, 0, 255};
        public static final String hexString = "0:0:FFFF";

        public short getIndex() {
            return 12;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class TEAL
    extends HSSFColor {
        public static final short index = 21;
        public static final short index2 = 38;
        public static final short[] triplet = new short[]{0, 128, 128};
        public static final String hexString = "0:8080:8080";

        public short getIndex() {
            return 21;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GREEN
    extends HSSFColor {
        public static final short index = 17;
        public static final short[] triplet = new short[]{0, 128, 0};
        public static final String hexString = "0:8080:0";

        public short getIndex() {
            return 17;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class DARK_YELLOW
    extends HSSFColor {
        public static final short index = 19;
        public static final short[] triplet = new short[]{128, 128, 0};
        public static final String hexString = "8080:8080:0";

        public short getIndex() {
            return 19;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class ORANGE
    extends HSSFColor {
        public static final short index = 53;
        public static final short[] triplet = new short[]{255, 102, 0};
        public static final String hexString = "FFFF:6666:0";

        public short getIndex() {
            return 53;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class DARK_RED
    extends HSSFColor {
        public static final short index = 16;
        public static final short index2 = 37;
        public static final short[] triplet = new short[]{128, 0, 0};
        public static final String hexString = "8080:0:0";

        public short getIndex() {
            return 16;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class GREY_80_PERCENT
    extends HSSFColor {
        public static final short index = 63;
        public static final short[] triplet = new short[]{51, 51, 51};
        public static final String hexString = "3333:3333:3333";

        public short getIndex() {
            return 63;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class INDIGO
    extends HSSFColor {
        public static final short index = 62;
        public static final short[] triplet = new short[]{51, 51, 153};
        public static final String hexString = "3333:3333:9999";

        public short getIndex() {
            return 62;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class DARK_BLUE
    extends HSSFColor {
        public static final short index = 18;
        public static final short index2 = 32;
        public static final short[] triplet = new short[]{0, 0, 128};
        public static final String hexString = "0:0:8080";

        public short getIndex() {
            return 18;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class DARK_TEAL
    extends HSSFColor {
        public static final short index = 56;
        public static final short[] triplet = new short[]{0, 51, 102};
        public static final String hexString = "0:3333:6666";

        public short getIndex() {
            return 56;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class DARK_GREEN
    extends HSSFColor {
        public static final short index = 58;
        public static final short[] triplet = new short[]{0, 51, 0};
        public static final String hexString = "0:3333:0";

        public short getIndex() {
            return 58;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static class OLIVE_GREEN
    extends HSSFColor {
        public static final short index = 59;
        public static final short[] triplet = new short[]{51, 51, 0};
        public static final String hexString = "3333:3333:0";

        public short getIndex() {
            return 59;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class BROWN
    extends HSSFColor {
        public static final short index = 60;
        public static final short[] triplet = new short[]{153, 51, 0};
        public static final String hexString = "9999:3333:0";

        public short getIndex() {
            return 60;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }

    public static final class BLACK
    extends HSSFColor {
        public static final short index = 8;
        public static final short[] triplet = new short[]{0, 0, 0};
        public static final String hexString = "0:0:0";

        public short getIndex() {
            return 8;
        }

        public short[] getTriplet() {
            return triplet;
        }

        public String getHexString() {
            return hexString;
        }
    }
}

