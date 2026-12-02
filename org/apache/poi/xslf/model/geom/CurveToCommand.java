/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.awt.geom.GeneralPath;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.PathCommand;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;

public class CurveToCommand
implements PathCommand {
    private String arg1;
    private String arg2;
    private String arg3;
    private String arg4;
    private String arg5;
    private String arg6;

    CurveToCommand(CTAdjPoint2D pt1, CTAdjPoint2D pt2, CTAdjPoint2D pt3) {
        this.arg1 = pt1.getX().toString();
        this.arg2 = pt1.getY().toString();
        this.arg3 = pt2.getX().toString();
        this.arg4 = pt2.getY().toString();
        this.arg5 = pt3.getX().toString();
        this.arg6 = pt3.getY().toString();
    }

    public void execute(GeneralPath path, Context ctx) {
        double x1 = ctx.getValue(this.arg1);
        double y1 = ctx.getValue(this.arg2);
        double x2 = ctx.getValue(this.arg3);
        double y2 = ctx.getValue(this.arg4);
        double x3 = ctx.getValue(this.arg5);
        double y3 = ctx.getValue(this.arg6);
        path.curveTo((float)x1, (float)y1, (float)x2, (float)y2, (float)x3, (float)y3);
    }
}

