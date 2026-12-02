/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.PivotGroupRule;
import com.google.api.services.sheets.v4.model.PivotGroupSortValueBucket;
import com.google.api.services.sheets.v4.model.PivotGroupValueMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class PivotGroup
extends GenericJson {
    @Key
    private PivotGroupRule groupRule;
    @Key
    private String label;
    @Key
    private Boolean repeatHeadings;
    @Key
    private Boolean showTotals;
    @Key
    private String sortOrder;
    @Key
    private Integer sourceColumnOffset;
    @Key
    private PivotGroupSortValueBucket valueBucket;
    @Key
    private List<PivotGroupValueMetadata> valueMetadata;

    public PivotGroupRule getGroupRule() {
        return this.groupRule;
    }

    public PivotGroup setGroupRule(PivotGroupRule pivotGroupRule) {
        this.groupRule = pivotGroupRule;
        return this;
    }

    public String getLabel() {
        return this.label;
    }

    public PivotGroup setLabel(String string) {
        this.label = string;
        return this;
    }

    public Boolean getRepeatHeadings() {
        return this.repeatHeadings;
    }

    public PivotGroup setRepeatHeadings(Boolean bl) {
        this.repeatHeadings = bl;
        return this;
    }

    public Boolean getShowTotals() {
        return this.showTotals;
    }

    public PivotGroup setShowTotals(Boolean bl) {
        this.showTotals = bl;
        return this;
    }

    public String getSortOrder() {
        return this.sortOrder;
    }

    public PivotGroup setSortOrder(String string) {
        this.sortOrder = string;
        return this;
    }

    public Integer getSourceColumnOffset() {
        return this.sourceColumnOffset;
    }

    public PivotGroup setSourceColumnOffset(Integer n) {
        this.sourceColumnOffset = n;
        return this;
    }

    public PivotGroupSortValueBucket getValueBucket() {
        return this.valueBucket;
    }

    public PivotGroup setValueBucket(PivotGroupSortValueBucket pivotGroupSortValueBucket) {
        this.valueBucket = pivotGroupSortValueBucket;
        return this;
    }

    public List<PivotGroupValueMetadata> getValueMetadata() {
        return this.valueMetadata;
    }

    public PivotGroup setValueMetadata(List<PivotGroupValueMetadata> list) {
        this.valueMetadata = list;
        return this;
    }

    @Override
    public PivotGroup set(String string, Object object) {
        return (PivotGroup)super.set(string, object);
    }

    @Override
    public PivotGroup clone() {
        return (PivotGroup)super.clone();
    }
}

