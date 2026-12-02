/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import java.util.Iterator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Sheet;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface Row
extends Iterable<Cell> {
    public static final MissingCellPolicy RETURN_NULL_AND_BLANK = new MissingCellPolicy();
    public static final MissingCellPolicy RETURN_BLANK_AS_NULL = new MissingCellPolicy();
    public static final MissingCellPolicy CREATE_NULL_AS_BLANK = new MissingCellPolicy();

    public Cell createCell(int var1);

    public Cell createCell(int var1, int var2);

    public void removeCell(Cell var1);

    public void setRowNum(int var1);

    public int getRowNum();

    public Cell getCell(int var1);

    public Cell getCell(int var1, MissingCellPolicy var2);

    public short getFirstCellNum();

    public short getLastCellNum();

    public int getPhysicalNumberOfCells();

    public void setHeight(short var1);

    public void setZeroHeight(boolean var1);

    public boolean getZeroHeight();

    public void setHeightInPoints(float var1);

    public short getHeight();

    public float getHeightInPoints();

    public boolean isFormatted();

    public CellStyle getRowStyle();

    public void setRowStyle(CellStyle var1);

    public Iterator<Cell> cellIterator();

    public Sheet getSheet();

    public static final class MissingCellPolicy {
        private static int NEXT_ID = 1;
        public final int id = NEXT_ID++;

        private MissingCellPolicy() {
        }
    }
}

