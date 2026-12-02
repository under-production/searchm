/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.functions;

import java.util.GregorianCalendar;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.Fixed0ArgFunction;
import org.apache.poi.ss.usermodel.DateUtil;

public final class Today
extends Fixed0ArgFunction {
    public ValueEval evaluate(int srcRowIndex, int srcColumnIndex) {
        GregorianCalendar now = new GregorianCalendar();
        now.set(now.get(1), now.get(2), now.get(5), 0, 0, 0);
        now.set(14, 0);
        return new NumberEval(DateUtil.getExcelDate(now.getTime()));
    }
}

