/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula;

import org.apache.poi.ss.formula.EvaluationCell;
import org.apache.poi.ss.formula.EvaluationName;
import org.apache.poi.ss.formula.EvaluationSheet;
import org.apache.poi.ss.formula.ptg.NamePtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.udf.UDFFinder;

public interface EvaluationWorkbook {
    public String getSheetName(int var1);

    public int getSheetIndex(EvaluationSheet var1);

    public int getSheetIndex(String var1);

    public EvaluationSheet getSheet(int var1);

    public ExternalSheet getExternalSheet(int var1);

    public int convertFromExternSheetIndex(int var1);

    public ExternalName getExternalName(int var1, int var2);

    public EvaluationName getName(NamePtg var1);

    public EvaluationName getName(String var1, int var2);

    public String resolveNameXText(NameXPtg var1);

    public Ptg[] getFormulaTokens(EvaluationCell var1);

    public UDFFinder getUDFFinder();

    public static class ExternalName {
        private final String _nameName;
        private final int _nameNumber;
        private final int _ix;

        public ExternalName(String nameName, int nameNumber, int ix) {
            this._nameName = nameName;
            this._nameNumber = nameNumber;
            this._ix = ix;
        }

        public String getName() {
            return this._nameName;
        }

        public int getNumber() {
            return this._nameNumber;
        }

        public int getIx() {
            return this._ix;
        }
    }

    public static class ExternalSheet {
        private final String _workbookName;
        private final String _sheetName;

        public ExternalSheet(String workbookName, String sheetName) {
            this._workbookName = workbookName;
            this._sheetName = sheetName;
        }

        public String getWorkbookName() {
            return this._workbookName;
        }

        public String getSheetName() {
            return this._sheetName;
        }
    }
}

