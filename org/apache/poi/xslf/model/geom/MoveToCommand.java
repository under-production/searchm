/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.awt.geom.GeneralPath;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.PathCommand;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;

public class MoveToCommand
implements PathCommand {
    private String arg1;
    private String arg2;

    MoveToCommand(CTAdjPoint2D pt) {
        this.arg1 = pt.getX().toString();
        this.arg2 = pt.getY().toString();
    }

    MoveToCommand(String s1, String s2) {
        this.arg1 = s1;
        this.arg2 = s2;
    }

    public void execute(GeneralPath path, Context ctx) {
        double x = ctx.getValue(this.arg1);
        double y = ctx.getValue(this.arg2);
        path.moveTo((float)x, (float)y);
    }
}

