/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.Guide;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;

public class AdjustValue
extends Guide {
    public AdjustValue(CTGeomGuide gd) {
        super(gd.getName(), gd.getFmla());
    }

    public double evaluate(Context ctx) {
        String name = this.getName();
        Guide adj = ctx.getAdjustValue(name);
        if (adj != null) {
            return adj.evaluate(ctx);
        }
        return super.evaluate(ctx);
    }
}

