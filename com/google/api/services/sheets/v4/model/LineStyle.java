/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class LineStyle
extends GenericJson {
    @Key
    private String type;
    @Key
    private Integer width;

    public String getType() {
        return this.type;
    }

    public LineStyle setType(String string) {
        this.type = string;
        return this;
    }

    public Integer getWidth() {
        return this.width;
    }

    public LineStyle setWidth(Integer n) {
        this.width = n;
        return this;
    }

    public LineStyle set(String string, Object object) {
        return (LineStyle)super.set(string, object);
    }

    public LineStyle clone() {
        return (LineStyle)super.clone();
    }
}

