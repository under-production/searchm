/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

import org.apache.poi.ss.usermodel.charts.AxisCrossBetween;
import org.apache.poi.ss.usermodel.charts.ChartAxis;

public interface ValueAxis
extends ChartAxis {
    public AxisCrossBetween getCrossBetween();

    public void setCrossBetween(AxisCrossBetween var1);
}

