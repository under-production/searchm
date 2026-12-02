/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.eval;

import org.apache.poi.ss.formula.eval.ValueEval;

public final class BlankEval
implements ValueEval {
    public static final BlankEval instance;
    public static final BlankEval INSTANCE;

    private BlankEval() {
    }

    static {
        INSTANCE = instance = new BlankEval();
    }
}

