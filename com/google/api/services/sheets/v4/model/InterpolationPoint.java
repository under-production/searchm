/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;

public final class InterpolationPoint
extends GenericJson {
    @Key
    private Color color;
    @Key
    private String type;
    @Key
    private String value;

    public Color getColor() {
        return this.color;
    }

    public InterpolationPoint setColor(Color color) {
        this.color = color;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public InterpolationPoint setType(String string) {
        this.type = string;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public InterpolationPoint setValue(String string) {
        this.value = string;
        return this;
    }

    public InterpolationPoint set(String string, Object object) {
        return (InterpolationPoint)super.set(string, object);
    }

    public InterpolationPoint clone() {
        return (InterpolationPoint)super.clone();
    }
}

