/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.SheetProperties;

public final class DuplicateSheetResponse
extends GenericJson {
    @Key
    private SheetProperties properties;

    public SheetProperties getProperties() {
        return this.properties;
    }

    public DuplicateSheetResponse setProperties(SheetProperties sheetProperties) {
        this.properties = sheetProperties;
        return this;
    }

    public DuplicateSheetResponse set(String string, Object object) {
        return (DuplicateSheetResponse)super.set(string, object);
    }

    public DuplicateSheetResponse clone() {
        return (DuplicateSheetResponse)super.clone();
    }
}

