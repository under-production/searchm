/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.common.usermodel;

public interface Hyperlink {
    public static final int LINK_URL = 1;
    public static final int LINK_DOCUMENT = 2;
    public static final int LINK_EMAIL = 3;
    public static final int LINK_FILE = 4;

    public String getAddress();

    public void setAddress(String var1);

    public String getLabel();

    public void setLabel(String var1);

    public int getType();
}

