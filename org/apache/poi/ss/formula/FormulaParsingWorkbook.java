/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.EvaluationName;
import org.apache.poi.ss.formula.ptg.NameXPtg;

public interface FormulaParsingWorkbook {
    public EvaluationName getName(String var1, int var2);

    public NameXPtg getNameXPtg(String var1);

    public int getExternalSheetIndex(String var1);

    public int getExternalSheetIndex(String var1, String var2);

    public SpreadsheetVersion getSpreadsheetVersion();
}

