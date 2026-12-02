/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class NamedRange
extends GenericJson {
    @Key
    private String name;
    @Key
    private String namedRangeId;
    @Key
    private GridRange range;

    public String getName() {
        return this.name;
    }

    public NamedRange setName(String string) {
        this.name = string;
        return this;
    }

    public String getNamedRangeId() {
        return this.namedRangeId;
    }

    public NamedRange setNamedRangeId(String string) {
        this.namedRangeId = string;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public NamedRange setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public NamedRange set(String string, Object object) {
        return (NamedRange)super.set(string, object);
    }

    public NamedRange clone() {
        return (NamedRange)super.clone();
    }
}

