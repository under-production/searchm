/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.PivotFilterCriteria;
import com.google.api.services.sheets.v4.model.PivotGroup;
import com.google.api.services.sheets.v4.model.PivotValue;
import java.util.List;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class PivotTable
extends GenericJson {
    @Key
    private List<PivotGroup> columns;
    @Key
    private Map<String, PivotFilterCriteria> criteria;
    @Key
    private List<PivotGroup> rows;
    @Key
    private GridRange source;
    @Key
    private String valueLayout;
    @Key
    private List<PivotValue> values;

    public List<PivotGroup> getColumns() {
        return this.columns;
    }

    public PivotTable setColumns(List<PivotGroup> list) {
        this.columns = list;
        return this;
    }

    public Map<String, PivotFilterCriteria> getCriteria() {
        return this.criteria;
    }

    public PivotTable setCriteria(Map<String, PivotFilterCriteria> map2) {
        this.criteria = map2;
        return this;
    }

    public List<PivotGroup> getRows() {
        return this.rows;
    }

    public PivotTable setRows(List<PivotGroup> list) {
        this.rows = list;
        return this;
    }

    public GridRange getSource() {
        return this.source;
    }

    public PivotTable setSource(GridRange gridRange) {
        this.source = gridRange;
        return this;
    }

    public String getValueLayout() {
        return this.valueLayout;
    }

    public PivotTable setValueLayout(String string) {
        this.valueLayout = string;
        return this;
    }

    public List<PivotValue> getValues() {
        return this.values;
    }

    public PivotTable setValues(List<PivotValue> list) {
        this.values = list;
        return this;
    }

    @Override
    public PivotTable set(String string, Object object) {
        return (PivotTable)super.set(string, object);
    }

    @Override
    public PivotTable clone() {
        return (PivotTable)super.clone();
    }

    static {
        Data.nullOf(PivotGroup.class);
        Data.nullOf(PivotFilterCriteria.class);
        Data.nullOf(PivotGroup.class);
        Data.nullOf(PivotValue.class);
    }
}

