/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.util.regex.Matcher;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.Expression;

public class PinExpression
implements Expression {
    private String arg1;
    private String arg2;
    private String arg3;

    PinExpression(Matcher m) {
        this.arg1 = m.group(1);
        this.arg2 = m.group(2);
        this.arg3 = m.group(3);
    }

    public double evaluate(Context ctx) {
        double x = ctx.getValue(this.arg1);
        double y = ctx.getValue(this.arg2);
        double z = ctx.getValue(this.arg3);
        if (y < x) {
            return x;
        }
        if (y > z) {
            return z;
        }
        return y;
    }
}

