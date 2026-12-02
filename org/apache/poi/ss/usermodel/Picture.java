/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.PictureData;

public interface Picture {
    public void resize();

    public void resize(double var1);

    public ClientAnchor getPreferredSize();

    public PictureData getPictureData();
}

