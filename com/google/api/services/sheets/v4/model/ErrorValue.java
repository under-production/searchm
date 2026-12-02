/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class ErrorValue
extends GenericJson {
    @Key
    private String message;
    @Key
    private String type;

    public String getMessage() {
        return this.message;
    }

    public ErrorValue setMessage(String string) {
        this.message = string;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public ErrorValue setType(String string) {
        this.type = string;
        return this;
    }

    public ErrorValue set(String string, Object object) {
        return (ErrorValue)super.set(string, object);
    }

    public ErrorValue clone() {
        return (ErrorValue)super.clone();
    }
}

