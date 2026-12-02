/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BooleanRule;
import com.google.api.services.sheets.v4.model.GradientRule;
import com.google.api.services.sheets.v4.model.GridRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class ConditionalFormatRule
extends GenericJson {
    @Key
    private BooleanRule booleanRule;
    @Key
    private GradientRule gradientRule;
    @Key
    private List<GridRange> ranges;

    public BooleanRule getBooleanRule() {
        return this.booleanRule;
    }

    public ConditionalFormatRule setBooleanRule(BooleanRule booleanRule) {
        this.booleanRule = booleanRule;
        return this;
    }

    public GradientRule getGradientRule() {
        return this.gradientRule;
    }

    public ConditionalFormatRule setGradientRule(GradientRule gradientRule) {
        this.gradientRule = gradientRule;
        return this;
    }

    public List<GridRange> getRanges() {
        return this.ranges;
    }

    public ConditionalFormatRule setRanges(List<GridRange> list) {
        this.ranges = list;
        return this;
    }

    @Override
    public ConditionalFormatRule set(String string, Object object) {
        return (ConditionalFormatRule)super.set(string, object);
    }

    @Override
    public ConditionalFormatRule clone() {
        return (ConditionalFormatRule)super.clone();
    }
}

