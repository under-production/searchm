/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionProperties;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class UpdateDimensionPropertiesRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private DimensionProperties properties;
    @Key
    private DimensionRange range;

    public String getFields() {
        return this.fields;
    }

    public UpdateDimensionPropertiesRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public DimensionProperties getProperties() {
        return this.properties;
    }

    public UpdateDimensionPropertiesRequest setProperties(DimensionProperties dimensionProperties) {
        this.properties = dimensionProperties;
        return this;
    }

    public DimensionRange getRange() {
        return this.range;
    }

    public UpdateDimensionPropertiesRequest setRange(DimensionRange dimensionRange) {
        this.range = dimensionRange;
        return this;
    }

    public UpdateDimensionPropertiesRequest set(String string, Object object) {
        return (UpdateDimensionPropertiesRequest)super.set(string, object);
    }

    public UpdateDimensionPropertiesRequest clone() {
        return (UpdateDimensionPropertiesRequest)super.clone();
    }
}

