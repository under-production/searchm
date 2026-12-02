/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model.geom;

import java.awt.geom.GeneralPath;
import org.apache.poi.xslf.model.geom.Context;

public interface PathCommand {
    public void execute(GeneralPath var1, Context var2);
}

