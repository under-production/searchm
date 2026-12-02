/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridCoordinate;

public final class OverlayPosition
extends GenericJson {
    @Key
    private GridCoordinate anchorCell;
    @Key
    private Integer heightPixels;
    @Key
    private Integer offsetXPixels;
    @Key
    private Integer offsetYPixels;
    @Key
    private Integer widthPixels;

    public GridCoordinate getAnchorCell() {
        return this.anchorCell;
    }

    public OverlayPosition setAnchorCell(GridCoordinate gridCoordinate) {
        this.anchorCell = gridCoordinate;
        return this;
    }

    public Integer getHeightPixels() {
        return this.heightPixels;
    }

    public OverlayPosition setHeightPixels(Integer n) {
        this.heightPixels = n;
        return this;
    }

    public Integer getOffsetXPixels() {
        return this.offsetXPixels;
    }

    public OverlayPosition setOffsetXPixels(Integer n) {
        this.offsetXPixels = n;
        return this;
    }

    public Integer getOffsetYPixels() {
        return this.offsetYPixels;
    }

    public OverlayPosition setOffsetYPixels(Integer n) {
        this.offsetYPixels = n;
        return this;
    }

    public Integer getWidthPixels() {
        return this.widthPixels;
    }

    public OverlayPosition setWidthPixels(Integer n) {
        this.widthPixels = n;
        return this;
    }

    public OverlayPosition set(String string, Object object) {
        return (OverlayPosition)super.set(string, object);
    }

    public OverlayPosition clone() {
        return (OverlayPosition)super.clone();
    }
}

