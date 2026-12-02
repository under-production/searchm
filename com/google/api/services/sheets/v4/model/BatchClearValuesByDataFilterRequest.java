/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchClearValuesByDataFilterRequest
extends GenericJson {
    @Key
    private List<DataFilter> dataFilters;

    public List<DataFilter> getDataFilters() {
        return this.dataFilters;
    }

    public BatchClearValuesByDataFilterRequest setDataFilters(List<DataFilter> list) {
        this.dataFilters = list;
        return this;
    }

    @Override
    public BatchClearValuesByDataFilterRequest set(String string, Object object) {
        return (BatchClearValuesByDataFilterRequest)super.set(string, object);
    }

    @Override
    public BatchClearValuesByDataFilterRequest clone() {
        return (BatchClearValuesByDataFilterRequest)super.clone();
    }
}

