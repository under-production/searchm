/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionProperties;
import com.google.api.services.sheets.v4.model.RowData;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class GridData
extends GenericJson {
    @Key
    private List<DimensionProperties> columnMetadata;
    @Key
    private List<RowData> rowData;
    @Key
    private List<DimensionProperties> rowMetadata;
    @Key
    private Integer startColumn;
    @Key
    private Integer startRow;

    public List<DimensionProperties> getColumnMetadata() {
        return this.columnMetadata;
    }

    public GridData setColumnMetadata(List<DimensionProperties> list) {
        this.columnMetadata = list;
        return this;
    }

    public List<RowData> getRowData() {
        return this.rowData;
    }

    public GridData setRowData(List<RowData> list) {
        this.rowData = list;
        return this;
    }

    public List<DimensionProperties> getRowMetadata() {
        return this.rowMetadata;
    }

    public GridData setRowMetadata(List<DimensionProperties> list) {
        this.rowMetadata = list;
        return this;
    }

    public Integer getStartColumn() {
        return this.startColumn;
    }

    public GridData setStartColumn(Integer n) {
        this.startColumn = n;
        return this;
    }

    public Integer getStartRow() {
        return this.startRow;
    }

    public GridData setStartRow(Integer n) {
        this.startRow = n;
        return this;
    }

    @Override
    public GridData set(String string, Object object) {
        return (GridData)super.set(string, object);
    }

    @Override
    public GridData clone() {
        return (GridData)super.clone();
    }

    static {
        Data.nullOf(DimensionProperties.class);
        Data.nullOf(RowData.class);
        Data.nullOf(DimensionProperties.class);
    }
}

