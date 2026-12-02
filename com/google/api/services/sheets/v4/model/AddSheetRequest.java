/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.SheetProperties;

public final class AddSheetRequest
extends GenericJson {
    @Key
    private SheetProperties properties;

    public SheetProperties getProperties() {
        return this.properties;
    }

    public AddSheetRequest setProperties(SheetProperties sheetProperties) {
        this.properties = sheetProperties;
        return this;
    }

    public AddSheetRequest set(String string, Object object) {
        return (AddSheetRequest)super.set(string, object);
    }

    public AddSheetRequest clone() {
        return (AddSheetRequest)super.clone();
    }
}

