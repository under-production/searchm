/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.apache.poi.xslf.usermodel.DrawingTableRow;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTable;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

public class DrawingTable {
    private final CTTable table;

    public DrawingTable(CTTable table) {
        this.table = table;
    }

    public DrawingTableRow[] getRows() {
        List<CTTableRow> ctTableRows = this.table.getTrList();
        DrawingTableRow[] o = new DrawingTableRow[ctTableRows.size()];
        for (int i = 0; i < o.length; ++i) {
            o[i] = new DrawingTableRow(ctTableRows.get(i));
        }
        return o;
    }
}

