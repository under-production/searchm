/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.OverlayPosition;

public final class EmbeddedObjectPosition
extends GenericJson {
    @Key
    private Boolean newSheet;
    @Key
    private OverlayPosition overlayPosition;
    @Key
    private Integer sheetId;

    public Boolean getNewSheet() {
        return this.newSheet;
    }

    public EmbeddedObjectPosition setNewSheet(Boolean bl) {
        this.newSheet = bl;
        return this;
    }

    public OverlayPosition getOverlayPosition() {
        return this.overlayPosition;
    }

    public EmbeddedObjectPosition setOverlayPosition(OverlayPosition overlayPosition) {
        this.overlayPosition = overlayPosition;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public EmbeddedObjectPosition setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public EmbeddedObjectPosition set(String string, Object object) {
        return (EmbeddedObjectPosition)super.set(string, object);
    }

    public EmbeddedObjectPosition clone() {
        return (EmbeddedObjectPosition)super.clone();
    }
}

