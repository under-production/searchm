/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.Expression;
import org.apache.poi.xslf.model.geom.ExpressionParser;
import org.apache.poi.xslf.model.geom.Formula;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;

public class Guide
extends Formula {
    private String name;
    private String fmla;
    private Expression expr;

    public Guide(CTGeomGuide gd) {
        this(gd.getName(), gd.getFmla());
    }

    public Guide(String nm, String fm) {
        this.name = nm;
        this.fmla = fm;
        this.expr = ExpressionParser.parse(fm);
    }

    String getName() {
        return this.name;
    }

    String getFormula() {
        return this.fmla;
    }

    public double evaluate(Context ctx) {
        return this.expr.evaluate(ctx);
    }
}

