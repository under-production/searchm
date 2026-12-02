/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.eval;

import org.apache.poi.ss.formula.eval.RefEval;

public abstract class RefEvalBase
implements RefEval {
    private final int _rowIndex;
    private final int _columnIndex;

    protected RefEvalBase(int rowIndex, int columnIndex) {
        this._rowIndex = rowIndex;
        this._columnIndex = columnIndex;
    }

    public final int getRow() {
        return this._rowIndex;
    }

    public final int getColumn() {
        return this._columnIndex;
    }
}

