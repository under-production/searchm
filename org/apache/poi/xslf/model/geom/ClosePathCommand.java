/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.awt.geom.GeneralPath;
import org.apache.poi.xslf.model.geom.Context;
import org.apache.poi.xslf.model.geom.PathCommand;

public class ClosePathCommand
implements PathCommand {
    ClosePathCommand() {
    }

    public void execute(GeneralPath path, Context ctx) {
        path.closePath();
    }
}

