/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.apache.poi.xslf.usermodel.DrawingTableCell;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

public class DrawingTableRow {
    private final CTTableRow row;

    public DrawingTableRow(CTTableRow row) {
        this.row = row;
    }

    public DrawingTableCell[] getCells() {
        List<CTTableCell> ctTableCells = this.row.getTcList();
        DrawingTableCell[] o = new DrawingTableCell[ctTableCells.size()];
        for (int i = 0; i < o.length; ++i) {
            o[i] = new DrawingTableCell(ctTableCells.get(i));
        }
        return o;
    }
}

