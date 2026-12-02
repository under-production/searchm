/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.CellData;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class RowData
extends GenericJson {
    @Key
    private List<CellData> values;

    public List<CellData> getValues() {
        return this.values;
    }

    public RowData setValues(List<CellData> list) {
        this.values = list;
        return this;
    }

    @Override
    public RowData set(String string, Object object) {
        return (RowData)super.set(string, object);
    }

    @Override
    public RowData clone() {
        return (RowData)super.clone();
    }

    static {
        Data.nullOf(CellData.class);
    }
}

