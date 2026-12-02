/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.RichTextString;

public interface Textbox {
    public static final short OBJECT_TYPE_TEXT = 6;

    public RichTextString getString();

    public void setString(RichTextString var1);

    public int getMarginLeft();

    public void setMarginLeft(int var1);

    public int getMarginRight();

    public void setMarginRight(int var1);

    public int getMarginTop();

    public void setMarginTop(int var1);

    public int getMarginBottom();

    public void setMarginBottom(int var1);
}

