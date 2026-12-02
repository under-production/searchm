/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.BorderFormatting;
import org.apache.poi.ss.usermodel.FontFormatting;
import org.apache.poi.ss.usermodel.PatternFormatting;

public interface ConditionalFormattingRule {
    public static final byte CONDITION_TYPE_CELL_VALUE_IS = 1;
    public static final byte CONDITION_TYPE_FORMULA = 2;

    public BorderFormatting createBorderFormatting();

    public BorderFormatting getBorderFormatting();

    public FontFormatting createFontFormatting();

    public FontFormatting getFontFormatting();

    public PatternFormatting createPatternFormatting();

    public PatternFormatting getPatternFormatting();

    public byte getConditionType();

    public byte getComparisonOperation();

    public String getFormula1();

    public String getFormula2();
}

