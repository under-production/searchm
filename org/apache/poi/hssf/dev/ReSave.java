/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.dev;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.hssf.usermodel.HSSFPatriarch;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class ReSave {
    public static void main(String[] args) throws Exception {
        boolean initDrawing = false;
        for (String arg : args) {
            if (arg.equals("-dg")) {
                initDrawing = true;
                continue;
            }
            System.out.print("reading " + arg + "...");
            FileInputStream is = new FileInputStream(arg);
            HSSFWorkbook wb = new HSSFWorkbook(is);
            is.close();
            System.out.println("done");
            for (int i = 0; i < wb.getNumberOfSheets(); ++i) {
                HSSFSheet sheet = wb.getSheetAt(i);
                if (!initDrawing) continue;
                HSSFPatriarch dg = sheet.getDrawingPatriarch();
            }
            String outputFile = arg.replace(".xls", "-saved.xls");
            System.out.print("saving to " + outputFile + "...");
            FileOutputStream out = new FileOutputStream(outputFile);
            wb.write(out);
            out.close();
            System.out.println("done");
        }
    }
}

