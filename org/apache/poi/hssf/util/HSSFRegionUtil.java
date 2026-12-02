/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.util;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.Region;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;

public final class HSSFRegionUtil {
    private HSSFRegionUtil() {
    }

    private static CellRangeAddress toCRA(org.apache.poi.ss.util.Region region) {
        return org.apache.poi.ss.util.Region.convertToCellRangeAddress(region);
    }

    public static void setBorderLeft(short border, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setBorderLeft((int)border, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setBorderLeft(int border, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setBorderLeft(border, region, sheet, workbook);
    }

    public static void setLeftBorderColor(short color, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setLeftBorderColor((int)color, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setLeftBorderColor(int color, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setLeftBorderColor(color, region, sheet, workbook);
    }

    public static void setBorderRight(short border, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setBorderRight((int)border, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setBorderRight(int border, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setBorderRight(border, region, sheet, workbook);
    }

    public static void setRightBorderColor(short color, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setRightBorderColor((int)color, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setRightBorderColor(int color, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setRightBorderColor(color, region, sheet, workbook);
    }

    public static void setBorderBottom(short border, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setBorderBottom((int)border, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setBorderBottom(int border, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setBorderBottom(border, region, sheet, workbook);
    }

    public static void setBottomBorderColor(short color, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setBottomBorderColor((int)color, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setBottomBorderColor(int color, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setBottomBorderColor(color, region, sheet, workbook);
    }

    public static void setBorderTop(short border, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setBorderTop((int)border, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setBorderTop(int border, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setBorderTop(border, region, sheet, workbook);
    }

    public static void setTopBorderColor(short color, Region region, HSSFSheet sheet, HSSFWorkbook workbook) {
        HSSFRegionUtil.setTopBorderColor((int)color, HSSFRegionUtil.toCRA(region), sheet, workbook);
    }

    public static void setTopBorderColor(int color, CellRangeAddress region, HSSFSheet sheet, HSSFWorkbook workbook) {
        RegionUtil.setTopBorderColor(color, region, sheet, workbook);
    }
}

