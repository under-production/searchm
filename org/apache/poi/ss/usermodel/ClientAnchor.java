/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

public interface ClientAnchor {
    public static final int MOVE_AND_RESIZE = 0;
    public static final int MOVE_DONT_RESIZE = 2;
    public static final int DONT_MOVE_AND_RESIZE = 3;

    public short getCol1();

    public void setCol1(int var1);

    public short getCol2();

    public void setCol2(int var1);

    public int getRow1();

    public void setRow1(int var1);

    public int getRow2();

    public void setRow2(int var1);

    public int getDx1();

    public void setDx1(int var1);

    public int getDy1();

    public void setDy1(int var1);

    public int getDy2();

    public void setDy2(int var1);

    public int getDx2();

    public void setDx2(int var1);

    public void setAnchorType(int var1);

    public int getAnchorType();
}

