/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

import org.apache.poi.ss.usermodel.charts.AxisPosition;
import org.apache.poi.ss.usermodel.charts.ValueAxis;

public interface ChartAxisFactory {
    public ValueAxis createValueAxis(AxisPosition var1);
}

