/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.HeaderFooter;

public interface Footer
extends HeaderFooter {
    public String getLeft();

    public void setLeft(String var1);

    public String getCenter();

    public void setCenter(String var1);

    public String getRight();

    public void setRight(String var1);
}

