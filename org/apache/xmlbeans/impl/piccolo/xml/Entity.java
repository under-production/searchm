/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.piccolo.xml;

import java.io.IOException;
import java.io.Reader;
import org.apache.xmlbeans.impl.piccolo.util.RecursionException;
import org.xml.sax.SAXException;

public interface Entity {
    public boolean isOpen();

    public void open() throws IOException, SAXException, RecursionException;

    public void close() throws IOException;

    public String getPublicID();

    public String getSystemID();

    public boolean isStandalone();

    public void setStandalone(boolean var1);

    public boolean isInternal();

    public boolean isParsed();

    public String getDeclaredEncoding();

    public boolean isStandaloneDeclared();

    public String getXMLVersion();

    public Reader getReader();

    public String stringValue();

    public char[] charArrayValue();
}

