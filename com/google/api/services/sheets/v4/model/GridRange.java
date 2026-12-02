/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class GridRange
extends GenericJson {
    @Key
    private Integer endColumnIndex;
    @Key
    private Integer endRowIndex;
    @Key
    private Integer sheetId;
    @Key
    private Integer startColumnIndex;
    @Key
    private Integer startRowIndex;

    public Integer getEndColumnIndex() {
        return this.endColumnIndex;
    }

    public GridRange setEndColumnIndex(Integer n) {
        this.endColumnIndex = n;
        return this;
    }

    public Integer getEndRowIndex() {
        return this.endRowIndex;
    }

    public GridRange setEndRowIndex(Integer n) {
        this.endRowIndex = n;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public GridRange setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public Integer getStartColumnIndex() {
        return this.startColumnIndex;
    }

    public GridRange setStartColumnIndex(Integer n) {
        this.startColumnIndex = n;
        return this;
    }

    public Integer getStartRowIndex() {
        return this.startRowIndex;
    }

    public GridRange setStartRowIndex(Integer n) {
        this.startRowIndex = n;
        return this;
    }

    public GridRange set(String string, Object object) {
        return (GridRange)super.set(string, object);
    }

    public GridRange clone() {
        return (GridRange)super.clone();
    }
}

