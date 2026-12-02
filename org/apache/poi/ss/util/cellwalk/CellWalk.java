/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.util.cellwalk;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.cellwalk.CellHandler;
import org.apache.poi.ss.util.cellwalk.CellWalkContext;

public class CellWalk {
    private Sheet sheet;
    private CellRangeAddress range;
    private boolean traverseEmptyCells;

    public CellWalk(Sheet sheet, CellRangeAddress range) {
        this.sheet = sheet;
        this.range = range;
        this.traverseEmptyCells = false;
    }

    public boolean isTraverseEmptyCells() {
        return this.traverseEmptyCells;
    }

    public void setTraverseEmptyCells(boolean traverseEmptyCells) {
        this.traverseEmptyCells = traverseEmptyCells;
    }

    public void traverse(CellHandler handler) {
        int firstRow = this.range.getFirstRow();
        int lastRow = this.range.getLastRow();
        int firstColumn = this.range.getFirstColumn();
        int lastColumn = this.range.getLastColumn();
        int width = lastColumn - firstColumn + 1;
        SimpleCellWalkContext ctx = new SimpleCellWalkContext();
        Row currentRow = null;
        Cell currentCell = null;
        ctx.rowNumber = firstRow;
        while (ctx.rowNumber <= lastRow) {
            currentRow = this.sheet.getRow(ctx.rowNumber);
            if (currentRow != null) {
                ctx.colNumber = firstColumn;
                while (ctx.colNumber <= lastColumn) {
                    currentCell = currentRow.getCell(ctx.colNumber);
                    if (currentCell != null && (!this.isEmpty(currentCell) || this.traverseEmptyCells)) {
                        ctx.ordinalNumber = (ctx.rowNumber - firstRow) * width + (ctx.colNumber - firstColumn + 1);
                        handler.onCell(currentCell, ctx);
                    }
                    ++ctx.colNumber;
                }
            }
            ++ctx.rowNumber;
        }
    }

    private boolean isEmpty(Cell cell) {
        return cell.getCellType() == 3;
    }

    private class SimpleCellWalkContext
    implements CellWalkContext {
        public long ordinalNumber = 0L;
        public int rowNumber = 0;
        public int colNumber = 0;

        private SimpleCellWalkContext() {
        }

        public long getOrdinalNumber() {
            return this.ordinalNumber;
        }

        public int getRowNumber() {
            return this.rowNumber;
        }

        public int getColumnNumber() {
            return this.colNumber;
        }
    }
}

