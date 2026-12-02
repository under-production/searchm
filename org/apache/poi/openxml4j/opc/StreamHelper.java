/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc;

import java.io.InputStream;
import java.io.OutputStream;
import org.dom4j.Document;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

public final class StreamHelper {
    private StreamHelper() {
    }

    public static boolean saveXmlInStream(Document xmlContent, OutputStream outStream) {
        try {
            OutputFormat outformat = OutputFormat.createPrettyPrint();
            outformat.setEncoding("UTF-8");
            XMLWriter writer = new XMLWriter(outStream, outformat);
            writer.write(xmlContent);
        }
        catch (Exception e) {
            return false;
        }
        return true;
    }

    public static boolean copyStream(InputStream inStream, OutputStream outStream) {
        try {
            int bytesRead;
            byte[] buffer = new byte[1024];
            while ((bytesRead = inStream.read(buffer)) >= 0) {
                outStream.write(buffer, 0, bytesRead);
            }
        }
        catch (Exception e) {
            return false;
        }
        return true;
    }
}

