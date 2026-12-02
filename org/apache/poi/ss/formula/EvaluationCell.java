/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula;

import org.apache.poi.ss.formula.EvaluationSheet;

public interface EvaluationCell {
    public Object getIdentityKey();

    public EvaluationSheet getSheet();

    public int getRowIndex();

    public int getColumnIndex();

    public int getCellType();

    public double getNumericCellValue();

    public String getStringCellValue();

    public boolean getBooleanCellValue();

    public int getErrorCellValue();

    public int getCachedFormulaResultType();
}

