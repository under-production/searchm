/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.SpreadsheetProperties;

public final class UpdateSpreadsheetPropertiesRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private SpreadsheetProperties properties;

    public String getFields() {
        return this.fields;
    }

    public UpdateSpreadsheetPropertiesRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public SpreadsheetProperties getProperties() {
        return this.properties;
    }

    public UpdateSpreadsheetPropertiesRequest setProperties(SpreadsheetProperties spreadsheetProperties) {
        this.properties = spreadsheetProperties;
        return this;
    }

    public UpdateSpreadsheetPropertiesRequest set(String string, Object object) {
        return (UpdateSpreadsheetPropertiesRequest)super.set(string, object);
    }

    public UpdateSpreadsheetPropertiesRequest clone() {
        return (UpdateSpreadsheetPropertiesRequest)super.clone();
    }
}

