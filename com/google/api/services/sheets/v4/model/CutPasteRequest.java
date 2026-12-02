/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridCoordinate;
import com.google.api.services.sheets.v4.model.GridRange;

public final class CutPasteRequest
extends GenericJson {
    @Key
    private GridCoordinate destination;
    @Key
    private String pasteType;
    @Key
    private GridRange source;

    public GridCoordinate getDestination() {
        return this.destination;
    }

    public CutPasteRequest setDestination(GridCoordinate gridCoordinate) {
        this.destination = gridCoordinate;
        return this;
    }

    public String getPasteType() {
        return this.pasteType;
    }

    public CutPasteRequest setPasteType(String string) {
        this.pasteType = string;
        return this;
    }

    public GridRange getSource() {
        return this.source;
    }

    public CutPasteRequest setSource(GridRange gridRange) {
        this.source = gridRange;
        return this;
    }

    public CutPasteRequest set(String string, Object object) {
        return (CutPasteRequest)super.set(string, object);
    }

    public CutPasteRequest clone() {
        return (CutPasteRequest)super.clone();
    }
}

