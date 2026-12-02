/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.ptg;

import org.apache.poi.ss.formula.ptg.Ptg;

public abstract class ScalarConstantPtg
extends Ptg {
    public final boolean isBaseToken() {
        return true;
    }

    public final byte getDefaultOperandClass() {
        return 32;
    }

    public final String toString() {
        StringBuffer sb = new StringBuffer(64);
        sb.append(this.getClass().getName()).append(" [");
        sb.append(this.toFormulaString());
        sb.append("]");
        return sb.toString();
    }
}

