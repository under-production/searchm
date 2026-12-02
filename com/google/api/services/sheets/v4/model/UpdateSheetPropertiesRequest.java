/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.SheetProperties;

public final class UpdateSheetPropertiesRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private SheetProperties properties;

    public String getFields() {
        return this.fields;
    }

    public UpdateSheetPropertiesRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public SheetProperties getProperties() {
        return this.properties;
    }

    public UpdateSheetPropertiesRequest setProperties(SheetProperties sheetProperties) {
        this.properties = sheetProperties;
        return this;
    }

    public UpdateSheetPropertiesRequest set(String string, Object object) {
        return (UpdateSheetPropertiesRequest)super.set(string, object);
    }

    public UpdateSheetPropertiesRequest clone() {
        return (UpdateSheetPropertiesRequest)super.clone();
    }
}

