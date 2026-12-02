/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridCoordinate;

public final class PasteDataRequest
extends GenericJson {
    @Key
    private GridCoordinate coordinate;
    @Key
    private String data;
    @Key
    private String delimiter;
    @Key
    private Boolean html;
    @Key
    private String type;

    public GridCoordinate getCoordinate() {
        return this.coordinate;
    }

    public PasteDataRequest setCoordinate(GridCoordinate gridCoordinate) {
        this.coordinate = gridCoordinate;
        return this;
    }

    public String getData() {
        return this.data;
    }

    public PasteDataRequest setData(String string) {
        this.data = string;
        return this;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public PasteDataRequest setDelimiter(String string) {
        this.delimiter = string;
        return this;
    }

    public Boolean getHtml() {
        return this.html;
    }

    public PasteDataRequest setHtml(Boolean bl) {
        this.html = bl;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public PasteDataRequest setType(String string) {
        this.type = string;
        return this;
    }

    public PasteDataRequest set(String string, Object object) {
        return (PasteDataRequest)super.set(string, object);
    }

    public PasteDataRequest clone() {
        return (PasteDataRequest)super.clone();
    }
}

