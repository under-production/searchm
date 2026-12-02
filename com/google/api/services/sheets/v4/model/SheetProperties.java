/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;
import com.google.api.services.sheets.v4.model.GridProperties;

public final class SheetProperties
extends GenericJson {
    @Key
    private GridProperties gridProperties;
    @Key
    private Boolean hidden;
    @Key
    private Integer index;
    @Key
    private Boolean rightToLeft;
    @Key
    private Integer sheetId;
    @Key
    private String sheetType;
    @Key
    private Color tabColor;
    @Key
    private String title;

    public GridProperties getGridProperties() {
        return this.gridProperties;
    }

    public SheetProperties setGridProperties(GridProperties gridProperties) {
        this.gridProperties = gridProperties;
        return this;
    }

    public Boolean getHidden() {
        return this.hidden;
    }

    public SheetProperties setHidden(Boolean bl) {
        this.hidden = bl;
        return this;
    }

    public Integer getIndex() {
        return this.index;
    }

    public SheetProperties setIndex(Integer n) {
        this.index = n;
        return this;
    }

    public Boolean getRightToLeft() {
        return this.rightToLeft;
    }

    public SheetProperties setRightToLeft(Boolean bl) {
        this.rightToLeft = bl;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public SheetProperties setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public String getSheetType() {
        return this.sheetType;
    }

    public SheetProperties setSheetType(String string) {
        this.sheetType = string;
        return this;
    }

    public Color getTabColor() {
        return this.tabColor;
    }

    public SheetProperties setTabColor(Color color) {
        this.tabColor = color;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public SheetProperties setTitle(String string) {
        this.title = string;
        return this;
    }

    public SheetProperties set(String string, Object object) {
        return (SheetProperties)super.set(string, object);
    }

    public SheetProperties clone() {
        return (SheetProperties)super.clone();
    }
}

