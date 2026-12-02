/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.util;

import java.util.HashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class CellUtil {
    public static final String ALIGNMENT = "alignment";
    public static final String BORDER_BOTTOM = "borderBottom";
    public static final String BORDER_LEFT = "borderLeft";
    public static final String BORDER_RIGHT = "borderRight";
    public static final String BORDER_TOP = "borderTop";
    public static final String BOTTOM_BORDER_COLOR = "bottomBorderColor";
    public static final String DATA_FORMAT = "dataFormat";
    public static final String FILL_BACKGROUND_COLOR = "fillBackgroundColor";
    public static final String FILL_FOREGROUND_COLOR = "fillForegroundColor";
    public static final String FILL_PATTERN = "fillPattern";
    public static final String FONT = "font";
    public static final String HIDDEN = "hidden";
    public static final String INDENTION = "indention";
    public static final String LEFT_BORDER_COLOR = "leftBorderColor";
    public static final String LOCKED = "locked";
    public static final String RIGHT_BORDER_COLOR = "rightBorderColor";
    public static final String ROTATION = "rotation";
    public static final String TOP_BORDER_COLOR = "topBorderColor";
    public static final String VERTICAL_ALIGNMENT = "verticalAlignment";
    public static final String WRAP_TEXT = "wrapText";
    private static UnicodeMapping[] unicodeMappings = new UnicodeMapping[]{CellUtil.um("alpha", "\u03b1"), CellUtil.um("beta", "\u03b2"), CellUtil.um("gamma", "\u03b3"), CellUtil.um("delta", "\u03b4"), CellUtil.um("epsilon", "\u03b5"), CellUtil.um("zeta", "\u03b6"), CellUtil.um("eta", "\u03b7"), CellUtil.um("theta", "\u03b8"), CellUtil.um("iota", "\u03b9"), CellUtil.um("kappa", "\u03ba"), CellUtil.um("lambda", "\u03bb"), CellUtil.um("mu", "\u03bc"), CellUtil.um("nu", "\u03bd"), CellUtil.um("xi", "\u03be"), CellUtil.um("omicron", "\u03bf")};

    private CellUtil() {
    }

    public static Row getRow(int rowIndex, Sheet sheet) {
        Row row = sheet.getRow(rowIndex);
        if (row == null) {
            row = sheet.createRow(rowIndex);
        }
        return row;
    }

    public static Cell getCell(Row row, int columnIndex) {
        Cell cell = row.getCell(columnIndex);
        if (cell == null) {
            cell = row.createCell(columnIndex);
        }
        return cell;
    }

    public static Cell createCell(Row row, int column, String value, CellStyle style) {
        Cell cell = CellUtil.getCell(row, column);
        cell.setCellValue(cell.getRow().getSheet().getWorkbook().getCreationHelper().createRichTextString(value));
        if (style != null) {
            cell.setCellStyle(style);
        }
        return cell;
    }

    public static Cell createCell(Row row, int column, String value) {
        return CellUtil.createCell(row, column, value, null);
    }

    public static void setAlignment(Cell cell, Workbook workbook, short align) {
        CellUtil.setCellStyleProperty(cell, workbook, ALIGNMENT, align);
    }

    public static void setFont(Cell cell, Workbook workbook, Font font) {
        CellUtil.setCellStyleProperty(cell, workbook, FONT, font.getIndex());
    }

    public static void setCellStyleProperty(Cell cell, Workbook workbook, String propertyName, Object propertyValue) {
        CellStyle originalStyle = cell.getCellStyle();
        CellStyle newStyle = null;
        Map<String, Object> values2 = CellUtil.getFormatProperties(originalStyle);
        values2.put(propertyName, propertyValue);
        short numberCellStyles = workbook.getNumCellStyles();
        for (short i = 0; i < numberCellStyles; i = (short)(i + 1)) {
            CellStyle wbStyle = workbook.getCellStyleAt(i);
            Map<String, Object> wbStyleMap = CellUtil.getFormatProperties(wbStyle);
            if (!((Object)wbStyleMap).equals(values2)) continue;
            newStyle = wbStyle;
            break;
        }
        if (newStyle == null) {
            newStyle = workbook.createCellStyle();
            CellUtil.setFormatProperties(newStyle, workbook, values2);
        }
        cell.setCellStyle(newStyle);
    }

    private static Map<String, Object> getFormatProperties(CellStyle style) {
        HashMap<String, Object> properties2 = new HashMap<String, Object>();
        CellUtil.putShort(properties2, ALIGNMENT, style.getAlignment());
        CellUtil.putShort(properties2, BORDER_BOTTOM, style.getBorderBottom());
        CellUtil.putShort(properties2, BORDER_LEFT, style.getBorderLeft());
        CellUtil.putShort(properties2, BORDER_RIGHT, style.getBorderRight());
        CellUtil.putShort(properties2, BORDER_TOP, style.getBorderTop());
        CellUtil.putShort(properties2, BOTTOM_BORDER_COLOR, style.getBottomBorderColor());
        CellUtil.putShort(properties2, DATA_FORMAT, style.getDataFormat());
        CellUtil.putShort(properties2, FILL_BACKGROUND_COLOR, style.getFillBackgroundColor());
        CellUtil.putShort(properties2, FILL_FOREGROUND_COLOR, style.getFillForegroundColor());
        CellUtil.putShort(properties2, FILL_PATTERN, style.getFillPattern());
        CellUtil.putShort(properties2, FONT, style.getFontIndex());
        CellUtil.putBoolean(properties2, HIDDEN, style.getHidden());
        CellUtil.putShort(properties2, INDENTION, style.getIndention());
        CellUtil.putShort(properties2, LEFT_BORDER_COLOR, style.getLeftBorderColor());
        CellUtil.putBoolean(properties2, LOCKED, style.getLocked());
        CellUtil.putShort(properties2, RIGHT_BORDER_COLOR, style.getRightBorderColor());
        CellUtil.putShort(properties2, ROTATION, style.getRotation());
        CellUtil.putShort(properties2, TOP_BORDER_COLOR, style.getTopBorderColor());
        CellUtil.putShort(properties2, VERTICAL_ALIGNMENT, style.getVerticalAlignment());
        CellUtil.putBoolean(properties2, WRAP_TEXT, style.getWrapText());
        return properties2;
    }

    private static void setFormatProperties(CellStyle style, Workbook workbook, Map<String, Object> properties2) {
        style.setAlignment(CellUtil.getShort(properties2, ALIGNMENT));
        style.setBorderBottom(CellUtil.getShort(properties2, BORDER_BOTTOM));
        style.setBorderLeft(CellUtil.getShort(properties2, BORDER_LEFT));
        style.setBorderRight(CellUtil.getShort(properties2, BORDER_RIGHT));
        style.setBorderTop(CellUtil.getShort(properties2, BORDER_TOP));
        style.setBottomBorderColor(CellUtil.getShort(properties2, BOTTOM_BORDER_COLOR));
        style.setDataFormat(CellUtil.getShort(properties2, DATA_FORMAT));
        style.setFillBackgroundColor(CellUtil.getShort(properties2, FILL_BACKGROUND_COLOR));
        style.setFillForegroundColor(CellUtil.getShort(properties2, FILL_FOREGROUND_COLOR));
        style.setFillPattern(CellUtil.getShort(properties2, FILL_PATTERN));
        style.setFont(workbook.getFontAt(CellUtil.getShort(properties2, FONT)));
        style.setHidden(CellUtil.getBoolean(properties2, HIDDEN));
        style.setIndention(CellUtil.getShort(properties2, INDENTION));
        style.setLeftBorderColor(CellUtil.getShort(properties2, LEFT_BORDER_COLOR));
        style.setLocked(CellUtil.getBoolean(properties2, LOCKED));
        style.setRightBorderColor(CellUtil.getShort(properties2, RIGHT_BORDER_COLOR));
        style.setRotation(CellUtil.getShort(properties2, ROTATION));
        style.setTopBorderColor(CellUtil.getShort(properties2, TOP_BORDER_COLOR));
        style.setVerticalAlignment(CellUtil.getShort(properties2, VERTICAL_ALIGNMENT));
        style.setWrapText(CellUtil.getBoolean(properties2, WRAP_TEXT));
    }

    private static short getShort(Map<String, Object> properties2, String name) {
        Object value = properties2.get(name);
        if (value instanceof Short) {
            return (Short)value;
        }
        return 0;
    }

    private static boolean getBoolean(Map<String, Object> properties2, String name) {
        Object value = properties2.get(name);
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        return false;
    }

    private static void putShort(Map<String, Object> properties2, String name, short value) {
        properties2.put(name, value);
    }

    private static void putBoolean(Map<String, Object> properties2, String name, boolean value) {
        properties2.put(name, value);
    }

    public static Cell translateUnicodeValues(Cell cell) {
        String s = cell.getRichStringCellValue().getString();
        boolean foundUnicode = false;
        String lowerCaseStr = s.toLowerCase();
        for (int i = 0; i < unicodeMappings.length; ++i) {
            UnicodeMapping entry = unicodeMappings[i];
            String key = entry.entityName;
            if (lowerCaseStr.indexOf(key) == -1) continue;
            s = s.replaceAll(key, entry.resolvedValue);
            foundUnicode = true;
        }
        if (foundUnicode) {
            cell.setCellValue(cell.getRow().getSheet().getWorkbook().getCreationHelper().createRichTextString(s));
        }
        return cell;
    }

    private static UnicodeMapping um(String entityName, String resolvedValue) {
        return new UnicodeMapping(entityName, resolvedValue);
    }

    private static final class UnicodeMapping {
        public final String entityName;
        public final String resolvedValue;

        public UnicodeMapping(String pEntityName, String pResolvedValue) {
            this.entityName = "&" + pEntityName + ";";
            this.resolvedValue = pResolvedValue;
        }
    }
}

