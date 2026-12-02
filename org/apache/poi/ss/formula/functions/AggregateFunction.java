/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.Fixed2ArgFunction;
import org.apache.poi.ss.formula.functions.Function;
import org.apache.poi.ss.formula.functions.MathX;
import org.apache.poi.ss.formula.functions.MultiOperandNumericFunction;
import org.apache.poi.ss.formula.functions.NumericFunction;
import org.apache.poi.ss.formula.functions.StatsLib;

public abstract class AggregateFunction
extends MultiOperandNumericFunction {
    public static final Function AVEDEV = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return StatsLib.avedev(values2);
        }
    };
    public static final Function AVERAGE = new AggregateFunction(){

        protected double evaluate(double[] values2) throws EvaluationException {
            if (values2.length < 1) {
                throw new EvaluationException(ErrorEval.DIV_ZERO);
            }
            return MathX.average(values2);
        }
    };
    public static final Function DEVSQ = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return StatsLib.devsq(values2);
        }
    };
    public static final Function LARGE = new LargeSmall(true);
    public static final Function MAX = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return values2.length > 0 ? MathX.max(values2) : 0.0;
        }
    };
    public static final Function MEDIAN = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return StatsLib.median(values2);
        }
    };
    public static final Function MIN = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return values2.length > 0 ? MathX.min(values2) : 0.0;
        }
    };
    public static final Function PRODUCT = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return MathX.product(values2);
        }
    };
    public static final Function SMALL = new LargeSmall(false);
    public static final Function STDEV = new AggregateFunction(){

        protected double evaluate(double[] values2) throws EvaluationException {
            if (values2.length < 1) {
                throw new EvaluationException(ErrorEval.DIV_ZERO);
            }
            return StatsLib.stdev(values2);
        }
    };
    public static final Function SUM = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return MathX.sum(values2);
        }
    };
    public static final Function SUMSQ = new AggregateFunction(){

        protected double evaluate(double[] values2) {
            return MathX.sumsq(values2);
        }
    };
    public static final Function VAR = new AggregateFunction(){

        protected double evaluate(double[] values2) throws EvaluationException {
            if (values2.length < 1) {
                throw new EvaluationException(ErrorEval.DIV_ZERO);
            }
            return StatsLib.var(values2);
        }
    };
    public static final Function VARP = new AggregateFunction(){

        protected double evaluate(double[] values2) throws EvaluationException {
            if (values2.length < 1) {
                throw new EvaluationException(ErrorEval.DIV_ZERO);
            }
            return StatsLib.varp(values2);
        }
    };

    protected AggregateFunction() {
        super(false, false);
    }

    static Function subtotalInstance(Function func) {
        final AggregateFunction arg = (AggregateFunction)func;
        return new AggregateFunction(){

            protected double evaluate(double[] values2) throws EvaluationException {
                return arg.evaluate(values2);
            }

            public boolean isSubtotalCounted() {
                return false;
            }
        };
    }

    static final class ValueCollector
    extends MultiOperandNumericFunction {
        private static final ValueCollector instance = new ValueCollector();

        public ValueCollector() {
            super(false, false);
        }

        public static double[] collectValues(ValueEval ... operands) throws EvaluationException {
            return instance.getNumberArray(operands);
        }

        protected double evaluate(double[] values2) {
            throw new IllegalStateException("should not be called");
        }
    }

    private static final class LargeSmall
    extends Fixed2ArgFunction {
        private final boolean _isLarge;

        protected LargeSmall(boolean isLarge) {
            this._isLarge = isLarge;
        }

        public ValueEval evaluate(int srcRowIndex, int srcColumnIndex, ValueEval arg0, ValueEval arg1) {
            double result;
            double dn;
            try {
                ValueEval ve1 = OperandResolver.getSingleValue(arg1, srcRowIndex, srcColumnIndex);
                dn = OperandResolver.coerceValueToDouble(ve1);
            }
            catch (EvaluationException e1) {
                return ErrorEval.VALUE_INVALID;
            }
            if (dn < 1.0) {
                return ErrorEval.NUM_ERROR;
            }
            int k = (int)Math.ceil(dn);
            try {
                double[] ds = ValueCollector.collectValues(arg0);
                if (k > ds.length) {
                    return ErrorEval.NUM_ERROR;
                }
                result = this._isLarge ? StatsLib.kthLargest(ds, k) : StatsLib.kthSmallest(ds, k);
                NumericFunction.checkValue(result);
            }
            catch (EvaluationException e) {
                return e.getErrorEval();
            }
            return new NumberEval(result);
        }
    }
}

