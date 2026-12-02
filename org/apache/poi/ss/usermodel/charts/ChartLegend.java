/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

import org.apache.poi.ss.usermodel.charts.LegendPosition;
import org.apache.poi.ss.usermodel.charts.ManuallyPositionable;

public interface ChartLegend
extends ManuallyPositionable {
    public LegendPosition getPosition();

    public void setPosition(LegendPosition var1);
}

