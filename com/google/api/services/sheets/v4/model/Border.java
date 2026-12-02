/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;

public final class Border
extends GenericJson {
    @Key
    private Color color;
    @Key
    private String style;
    @Key
    private Integer width;

    public Color getColor() {
        return this.color;
    }

    public Border setColor(Color color) {
        this.color = color;
        return this;
    }

    public String getStyle() {
        return this.style;
    }

    public Border setStyle(String string) {
        this.style = string;
        return this;
    }

    public Integer getWidth() {
        return this.width;
    }

    public Border setWidth(Integer n) {
        this.width = n;
        return this;
    }

    public Border set(String string, Object object) {
        return (Border)super.set(string, object);
    }

    public Border clone() {
        return (Border)super.clone();
    }
}

