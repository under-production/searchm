/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BandedRange;
import com.google.api.services.sheets.v4.model.BasicFilter;
import com.google.api.services.sheets.v4.model.ConditionalFormatRule;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import com.google.api.services.sheets.v4.model.EmbeddedChart;
import com.google.api.services.sheets.v4.model.FilterView;
import com.google.api.services.sheets.v4.model.GridData;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.ProtectedRange;
import com.google.api.services.sheets.v4.model.SheetProperties;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class Sheet
extends GenericJson {
    @Key
    private List<BandedRange> bandedRanges;
    @Key
    private BasicFilter basicFilter;
    @Key
    private List<EmbeddedChart> charts;
    @Key
    private List<ConditionalFormatRule> conditionalFormats;
    @Key
    private List<GridData> data;
    @Key
    private List<DeveloperMetadata> developerMetadata;
    @Key
    private List<FilterView> filterViews;
    @Key
    private List<GridRange> merges;
    @Key
    private SheetProperties properties;
    @Key
    private List<ProtectedRange> protectedRanges;

    public List<BandedRange> getBandedRanges() {
        return this.bandedRanges;
    }

    public Sheet setBandedRanges(List<BandedRange> list) {
        this.bandedRanges = list;
        return this;
    }

    public BasicFilter getBasicFilter() {
        return this.basicFilter;
    }

    public Sheet setBasicFilter(BasicFilter basicFilter) {
        this.basicFilter = basicFilter;
        return this;
    }

    public List<EmbeddedChart> getCharts() {
        return this.charts;
    }

    public Sheet setCharts(List<EmbeddedChart> list) {
        this.charts = list;
        return this;
    }

    public List<ConditionalFormatRule> getConditionalFormats() {
        return this.conditionalFormats;
    }

    public Sheet setConditionalFormats(List<ConditionalFormatRule> list) {
        this.conditionalFormats = list;
        return this;
    }

    public List<GridData> getData() {
        return this.data;
    }

    public Sheet setData(List<GridData> list) {
        this.data = list;
        return this;
    }

    public List<DeveloperMetadata> getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public Sheet setDeveloperMetadata(List<DeveloperMetadata> list) {
        this.developerMetadata = list;
        return this;
    }

    public List<FilterView> getFilterViews() {
        return this.filterViews;
    }

    public Sheet setFilterViews(List<FilterView> list) {
        this.filterViews = list;
        return this;
    }

    public List<GridRange> getMerges() {
        return this.merges;
    }

    public Sheet setMerges(List<GridRange> list) {
        this.merges = list;
        return this;
    }

    public SheetProperties getProperties() {
        return this.properties;
    }

    public Sheet setProperties(SheetProperties sheetProperties) {
        this.properties = sheetProperties;
        return this;
    }

    public List<ProtectedRange> getProtectedRanges() {
        return this.protectedRanges;
    }

    public Sheet setProtectedRanges(List<ProtectedRange> list) {
        this.protectedRanges = list;
        return this;
    }

    @Override
    public Sheet set(String string, Object object) {
        return (Sheet)super.set(string, object);
    }

    @Override
    public Sheet clone() {
        return (Sheet)super.clone();
    }

    static {
        Data.nullOf(BandedRange.class);
        Data.nullOf(EmbeddedChart.class);
        Data.nullOf(ConditionalFormatRule.class);
        Data.nullOf(GridData.class);
        Data.nullOf(DeveloperMetadata.class);
        Data.nullOf(FilterView.class);
        Data.nullOf(GridRange.class);
        Data.nullOf(ProtectedRange.class);
    }
}

