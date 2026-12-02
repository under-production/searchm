/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

public interface BorderFormatting {
    public static final short BORDER_NONE = 0;
    public static final short BORDER_THIN = 1;
    public static final short BORDER_MEDIUM = 2;
    public static final short BORDER_DASHED = 3;
    public static final short BORDER_HAIR = 4;
    public static final short BORDER_THICK = 5;
    public static final short BORDER_DOUBLE = 6;
    public static final short BORDER_DOTTED = 7;
    public static final short BORDER_MEDIUM_DASHED = 8;
    public static final short BORDER_DASH_DOT = 9;
    public static final short BORDER_MEDIUM_DASH_DOT = 10;
    public static final short BORDER_DASH_DOT_DOT = 11;
    public static final short BORDER_MEDIUM_DASH_DOT_DOT = 12;
    public static final short BORDER_SLANTED_DASH_DOT = 13;

    public short getBorderBottom();

    public short getBorderDiagonal();

    public short getBorderLeft();

    public short getBorderRight();

    public short getBorderTop();

    public short getBottomBorderColor();

    public short getDiagonalBorderColor();

    public short getLeftBorderColor();

    public short getRightBorderColor();

    public short getTopBorderColor();

    public void setBorderBottom(short var1);

    public void setBorderDiagonal(short var1);

    public void setBorderLeft(short var1);

    public void setBorderRight(short var1);

    public void setBorderTop(short var1);

    public void setBottomBorderColor(short var1);

    public void setDiagonalBorderColor(short var1);

    public void setLeftBorderColor(short var1);

    public void setRightBorderColor(short var1);

    public void setTopBorderColor(short var1);
}

