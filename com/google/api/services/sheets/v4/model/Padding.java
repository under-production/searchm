/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class Padding
extends GenericJson {
    @Key
    private Integer bottom;
    @Key
    private Integer left;
    @Key
    private Integer right;
    @Key
    private Integer top;

    public Integer getBottom() {
        return this.bottom;
    }

    public Padding setBottom(Integer n) {
        this.bottom = n;
        return this;
    }

    public Integer getLeft() {
        return this.left;
    }

    public Padding setLeft(Integer n) {
        this.left = n;
        return this;
    }

    public Integer getRight() {
        return this.right;
    }

    public Padding setRight(Integer n) {
        this.right = n;
        return this;
    }

    public Integer getTop() {
        return this.top;
    }

    public Padding setTop(Integer n) {
        this.top = n;
        return this;
    }

    public Padding set(String string, Object object) {
        return (Padding)super.set(string, object);
    }

    public Padding clone() {
        return (Padding)super.clone();
    }
}

