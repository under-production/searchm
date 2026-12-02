/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import java.util.Calendar;
import java.util.Date;
import org.apache.poi.ss.formula.FormulaParseException;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;

public interface Cell {
    public static final int CELL_TYPE_NUMERIC = 0;
    public static final int CELL_TYPE_STRING = 1;
    public static final int CELL_TYPE_FORMULA = 2;
    public static final int CELL_TYPE_BLANK = 3;
    public static final int CELL_TYPE_BOOLEAN = 4;
    public static final int CELL_TYPE_ERROR = 5;

    public int getColumnIndex();

    public int getRowIndex();

    public Sheet getSheet();

    public Row getRow();

    public void setCellType(int var1);

    public int getCellType();

    public int getCachedFormulaResultType();

    public void setCellValue(double var1);

    public void setCellValue(Date var1);

    public void setCellValue(Calendar var1);

    public void setCellValue(RichTextString var1);

    public void setCellValue(String var1);

    public void setCellFormula(String var1) throws FormulaParseException;

    public String getCellFormula();

    public double getNumericCellValue();

    public Date getDateCellValue();

    public RichTextString getRichStringCellValue();

    public String getStringCellValue();

    public void setCellValue(boolean var1);

    public void setCellErrorValue(byte var1);

    public boolean getBooleanCellValue();

    public byte getErrorCellValue();

    public void setCellStyle(CellStyle var1);

    public CellStyle getCellStyle();

    public void setAsActiveCell();

    public void setCellComment(Comment var1);

    public Comment getCellComment();

    public void removeCellComment();

    public Hyperlink getHyperlink();

    public void setHyperlink(Hyperlink var1);

    public CellRangeAddress getArrayFormulaRange();

    public boolean isPartOfArrayFormulaGroup();
}

