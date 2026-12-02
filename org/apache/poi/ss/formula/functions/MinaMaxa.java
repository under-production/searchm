/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.functions.Function;
import org.apache.poi.ss.formula.functions.MathX;
import org.apache.poi.ss.formula.functions.MultiOperandNumericFunction;

public abstract class MinaMaxa
extends MultiOperandNumericFunction {
    public static final Function MAXA = new MinaMaxa(){

        protected double evaluate(double[] values2) {
            return values2.length > 0 ? MathX.max(values2) : 0.0;
        }
    };
    public static final Function MINA = new MinaMaxa(){

        protected double evaluate(double[] values2) {
            return values2.length > 0 ? MathX.min(values2) : 0.0;
        }
    };

    protected MinaMaxa() {
        super(true, true);
    }
}

