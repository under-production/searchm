/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class TextRotation
extends GenericJson {
    @Key
    private Integer angle;
    @Key
    private Boolean vertical;

    public Integer getAngle() {
        return this.angle;
    }

    public TextRotation setAngle(Integer n) {
        this.angle = n;
        return this;
    }

    public Boolean getVertical() {
        return this.vertical;
    }

    public TextRotation setVertical(Boolean bl) {
        this.vertical = bl;
        return this;
    }

    public TextRotation set(String string, Object object) {
        return (TextRotation)super.set(string, object);
    }

    public TextRotation clone() {
        return (TextRotation)super.clone();
    }
}

