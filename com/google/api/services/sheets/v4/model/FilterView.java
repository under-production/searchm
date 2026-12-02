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
public final class FilterView
extends GenericJson {
    @Key
    private Map<String, FilterCriteria> criteria;
    @Key
    private Integer filterViewId;
    @Key
    private String namedRangeId;
    @Key
    private GridRange range;
    @Key
    private List<SortSpec> sortSpecs;
    @Key
    private String title;

    public Map<String, FilterCriteria> getCriteria() {
        return this.criteria;
    }

    public FilterView setCriteria(Map<String, FilterCriteria> map2) {
        this.criteria = map2;
        return this;
    }

    public Integer getFilterViewId() {
        return this.filterViewId;
    }

    public FilterView setFilterViewId(Integer n) {
        this.filterViewId = n;
        return this;
    }

    public String getNamedRangeId() {
        return this.namedRangeId;
    }

    public FilterView setNamedRangeId(String string) {
        this.namedRangeId = string;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public FilterView setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public List<SortSpec> getSortSpecs() {
        return this.sortSpecs;
    }

    public FilterView setSortSpecs(List<SortSpec> list) {
        this.sortSpecs = list;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public FilterView setTitle(String string) {
        this.title = string;
        return this;
    }

    @Override
    public FilterView set(String string, Object object) {
        return (FilterView)super.set(string, object);
    }

    @Override
    public FilterView clone() {
        return (FilterView)super.clone();
    }
}

