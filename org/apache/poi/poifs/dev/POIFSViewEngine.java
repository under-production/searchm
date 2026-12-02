/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.dev;

import java.io.IOException;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.poifs.dev.POIFSViewable;

public class POIFSViewEngine {
    private static final String _EOL = System.getProperty("line.separator");

    public static List inspectViewable(Object viewable, boolean drilldown, int indentLevel, String indentString) {
        ArrayList<String> objects = new ArrayList<String>();
        if (viewable instanceof POIFSViewable) {
            POIFSViewable inspected = (POIFSViewable)viewable;
            objects.add(POIFSViewEngine.indent(indentLevel, indentString, inspected.getShortDescription()));
            if (drilldown) {
                if (inspected.preferArray()) {
                    Object[] data2 = inspected.getViewableArray();
                    for (int j = 0; j < data2.length; ++j) {
                        objects.addAll(POIFSViewEngine.inspectViewable(data2[j], drilldown, indentLevel + 1, indentString));
                    }
                } else {
                    Iterator iter = inspected.getViewableIterator();
                    while (iter.hasNext()) {
                        objects.addAll(POIFSViewEngine.inspectViewable(iter.next(), drilldown, indentLevel + 1, indentString));
                    }
                }
            }
        } else {
            objects.add(POIFSViewEngine.indent(indentLevel, indentString, viewable.toString()));
        }
        return objects;
    }

    private static String indent(int indentLevel, String indentString, String data2) {
        StringBuffer finalBuffer = new StringBuffer();
        StringBuffer indentPrefix = new StringBuffer();
        for (int j = 0; j < indentLevel; ++j) {
            indentPrefix.append(indentString);
        }
        LineNumberReader reader = new LineNumberReader(new StringReader(data2));
        try {
            String line = reader.readLine();
            while (line != null) {
                finalBuffer.append(indentPrefix).append(line).append(_EOL);
                line = reader.readLine();
            }
        }
        catch (IOException e) {
            finalBuffer.append(indentPrefix).append(e.getMessage()).append(_EOL);
        }
        return finalBuffer.toString();
    }
}

