/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.Color;
import org.apache.poi.ss.usermodel.Font;

public interface CellStyle {
    public static final short ALIGN_GENERAL = 0;
    public static final short ALIGN_LEFT = 1;
    public static final short ALIGN_CENTER = 2;
    public static final short ALIGN_RIGHT = 3;
    public static final short ALIGN_FILL = 4;
    public static final short ALIGN_JUSTIFY = 5;
    public static final short ALIGN_CENTER_SELECTION = 6;
    public static final short VERTICAL_TOP = 0;
    public static final short VERTICAL_CENTER = 1;
    public static final short VERTICAL_BOTTOM = 2;
    public static final short VERTICAL_JUSTIFY = 3;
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
    public static final short NO_FILL = 0;
    public static final short SOLID_FOREGROUND = 1;
    public static final short FINE_DOTS = 2;
    public static final short ALT_BARS = 3;
    public static final short SPARSE_DOTS = 4;
    public static final short THICK_HORZ_BANDS = 5;
    public static final short THICK_VERT_BANDS = 6;
    public static final short THICK_BACKWARD_DIAG = 7;
    public static final short THICK_FORWARD_DIAG = 8;
    public static final short BIG_SPOTS = 9;
    public static final short BRICKS = 10;
    public static final short THIN_HORZ_BANDS = 11;
    public static final short THIN_VERT_BANDS = 12;
    public static final short THIN_BACKWARD_DIAG = 13;
    public static final short THIN_FORWARD_DIAG = 14;
    public static final short SQUARES = 15;
    public static final short DIAMONDS = 16;
    public static final short LESS_DOTS = 17;
    public static final short LEAST_DOTS = 18;

    public short getIndex();

    public void setDataFormat(short var1);

    public short getDataFormat();

    public String getDataFormatString();

    public void setFont(Font var1);

    public short getFontIndex();

    public void setHidden(boolean var1);

    public boolean getHidden();

    public void setLocked(boolean var1);

    public boolean getLocked();

    public void setAlignment(short var1);

    public short getAlignment();

    public void setWrapText(boolean var1);

    public boolean getWrapText();

    public void setVerticalAlignment(short var1);

    public short getVerticalAlignment();

    public void setRotation(short var1);

    public short getRotation();

    public void setIndention(short var1);

    public short getIndention();

    public void setBorderLeft(short var1);

    public short getBorderLeft();

    public void setBorderRight(short var1);

    public short getBorderRight();

    public void setBorderTop(short var1);

    public short getBorderTop();

    public void setBorderBottom(short var1);

    public short getBorderBottom();

    public void setLeftBorderColor(short var1);

    public short getLeftBorderColor();

    public void setRightBorderColor(short var1);

    public short getRightBorderColor();

    public void setTopBorderColor(short var1);

    public short getTopBorderColor();

    public void setBottomBorderColor(short var1);

    public short getBottomBorderColor();

    public void setFillPattern(short var1);

    public short getFillPattern();

    public void setFillBackgroundColor(short var1);

    public short getFillBackgroundColor();

    public Color getFillBackgroundColorColor();

    public void setFillForegroundColor(short var1);

    public short getFillForegroundColor();

    public Color getFillForegroundColorColor();

    public void cloneStyleFrom(CellStyle var1);
}

