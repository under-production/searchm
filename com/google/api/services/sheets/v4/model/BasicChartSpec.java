/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BasicChartAxis;
import com.google.api.services.sheets.v4.model.BasicChartDomain;
import com.google.api.services.sheets.v4.model.BasicChartSeries;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BasicChartSpec
extends GenericJson {
    @Key
    private List<BasicChartAxis> axis;
    @Key
    private String chartType;
    @Key
    private String compareMode;
    @Key
    private List<BasicChartDomain> domains;
    @Key
    private Integer headerCount;
    @Key
    private Boolean interpolateNulls;
    @Key
    private String legendPosition;
    @Key
    private Boolean lineSmoothing;
    @Key
    private List<BasicChartSeries> series;
    @Key
    private String stackedType;
    @Key
    private Boolean threeDimensional;

    public List<BasicChartAxis> getAxis() {
        return this.axis;
    }

    public BasicChartSpec setAxis(List<BasicChartAxis> list) {
        this.axis = list;
        return this;
    }

    public String getChartType() {
        return this.chartType;
    }

    public BasicChartSpec setChartType(String string) {
        this.chartType = string;
        return this;
    }

    public String getCompareMode() {
        return this.compareMode;
    }

    public BasicChartSpec setCompareMode(String string) {
        this.compareMode = string;
        return this;
    }

    public List<BasicChartDomain> getDomains() {
        return this.domains;
    }

    public BasicChartSpec setDomains(List<BasicChartDomain> list) {
        this.domains = list;
        return this;
    }

    public Integer getHeaderCount() {
        return this.headerCount;
    }

    public BasicChartSpec setHeaderCount(Integer n) {
        this.headerCount = n;
        return this;
    }

    public Boolean getInterpolateNulls() {
        return this.interpolateNulls;
    }

    public BasicChartSpec setInterpolateNulls(Boolean bl) {
        this.interpolateNulls = bl;
        return this;
    }

    public String getLegendPosition() {
        return this.legendPosition;
    }

    public BasicChartSpec setLegendPosition(String string) {
        this.legendPosition = string;
        return this;
    }

    public Boolean getLineSmoothing() {
        return this.lineSmoothing;
    }

    public BasicChartSpec setLineSmoothing(Boolean bl) {
        this.lineSmoothing = bl;
        return this;
    }

    public List<BasicChartSeries> getSeries() {
        return this.series;
    }

    public BasicChartSpec setSeries(List<BasicChartSeries> list) {
        this.series = list;
        return this;
    }

    public String getStackedType() {
        return this.stackedType;
    }

    public BasicChartSpec setStackedType(String string) {
        this.stackedType = string;
        return this;
    }

    public Boolean getThreeDimensional() {
        return this.threeDimensional;
    }

    public BasicChartSpec setThreeDimensional(Boolean bl) {
        this.threeDimensional = bl;
        return this;
    }

    @Override
    public BasicChartSpec set(String string, Object object) {
        return (BasicChartSpec)super.set(string, object);
    }

    @Override
    public BasicChartSpec clone() {
        return (BasicChartSpec)super.clone();
    }
}

