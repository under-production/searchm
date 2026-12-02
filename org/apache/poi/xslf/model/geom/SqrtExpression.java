/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.util.regex.Matcher;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.Expression;

public class SqrtExpression
implements Expression {
    private String arg;

    SqrtExpression(Matcher m) {
        this.arg = m.group(1);
    }

    public double evaluate(Context ctx) {
        double val = ctx.getValue(this.arg);
        return Math.sqrt(val);
    }
}

