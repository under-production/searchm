/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.RichTextString;

public interface Comment {
    public void setVisible(boolean var1);

    public boolean isVisible();

    public int getRow();

    public void setRow(int var1);

    public int getColumn();

    public void setColumn(int var1);

    public String getAuthor();

    public void setAuthor(String var1);

    public RichTextString getString();

    public void setString(RichTextString var1);
}

