/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.FilterCriteria;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.SortSpec;
import java.util.List;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BasicFilter
extends GenericJson {
    @Key
    private Map<String, FilterCriteria> criteria;
    @Key
    private GridRange range;
    @Key
    private List<SortSpec> sortSpecs;

    public Map<String, FilterCriteria> getCriteria() {
        return this.criteria;
    }

    public BasicFilter setCriteria(Map<String, FilterCriteria> map2) {
        this.criteria = map2;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public BasicFilter setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public List<SortSpec> getSortSpecs() {
        return this.sortSpecs;
    }

    public BasicFilter setSortSpecs(List<SortSpec> list) {
        this.sortSpecs = list;
        return this;
    }

    @Override
    public BasicFilter set(String string, Object object) {
        return (BasicFilter)super.set(string, object);
    }

    @Override
    public BasicFilter clone() {
        return (BasicFilter)super.clone();
    }
}

