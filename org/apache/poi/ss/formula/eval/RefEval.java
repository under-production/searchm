/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.eval;

import org.apache.poi.ss.formula.eval.AreaEval;
import org.apache.poi.ss.formula.eval.ValueEval;

public interface RefEval
extends ValueEval {
    public ValueEval getInnerValueEval();

    public int getColumn();

    public int getRow();

    public AreaEval offset(int var1, int var2, int var3, int var4);
}

