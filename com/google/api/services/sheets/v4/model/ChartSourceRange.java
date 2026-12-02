/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class ChartSourceRange
extends GenericJson {
    @Key
    private List<GridRange> sources;

    public List<GridRange> getSources() {
        return this.sources;
    }

    public ChartSourceRange setSources(List<GridRange> list) {
        this.sources = list;
        return this;
    }

    @Override
    public ChartSourceRange set(String string, Object object) {
        return (ChartSourceRange)super.set(string, object);
    }

    @Override
    public ChartSourceRange clone() {
        return (ChartSourceRange)super.clone();
    }

    static {
        Data.nullOf(GridRange.class);
    }
}

