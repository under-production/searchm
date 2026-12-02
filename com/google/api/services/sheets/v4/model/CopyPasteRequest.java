/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class CopyPasteRequest
extends GenericJson {
    @Key
    private GridRange destination;
    @Key
    private String pasteOrientation;
    @Key
    private String pasteType;
    @Key
    private GridRange source;

    public GridRange getDestination() {
        return this.destination;
    }

    public CopyPasteRequest setDestination(GridRange gridRange) {
        this.destination = gridRange;
        return this;
    }

    public String getPasteOrientation() {
        return this.pasteOrientation;
    }

    public CopyPasteRequest setPasteOrientation(String string) {
        this.pasteOrientation = string;
        return this;
    }

    public String getPasteType() {
        return this.pasteType;
    }

    public CopyPasteRequest setPasteType(String string) {
        this.pasteType = string;
        return this;
    }

    public GridRange getSource() {
        return this.source;
    }

    public CopyPasteRequest setSource(GridRange gridRange) {
        this.source = gridRange;
        return this;
    }

    public CopyPasteRequest set(String string, Object object) {
        return (CopyPasteRequest)super.set(string, object);
    }

    public CopyPasteRequest clone() {
        return (CopyPasteRequest)super.clone();
    }
}

