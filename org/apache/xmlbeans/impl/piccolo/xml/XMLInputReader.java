/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.piccolo.xml;

import java.io.IOException;
import java.io.Reader;
import org.apache.xmlbeans.impl.piccolo.xml.XMLDeclParser;

public abstract class XMLInputReader
extends Reader {
    private String xmlVersion = null;
    private boolean xmlStandaloneDeclared = false;
    private boolean xmlStandalone = false;
    private String xmlDeclaredEncoding = null;
    private XMLDeclParser parser = new XMLDeclParser();

    protected void resetInput() {
        this.xmlDeclaredEncoding = null;
        this.xmlVersion = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
    }

    protected int parseXMLDeclaration(char[] cbuf, int offset, int length) throws IOException {
        this.parser.reset(cbuf, offset, length);
        if (this.parser.parse() == 1) {
            this.xmlVersion = this.parser.getXMLVersion();
            this.xmlStandalone = this.parser.isXMLStandalone();
            this.xmlStandaloneDeclared = this.parser.isXMLStandaloneDeclared();
            this.xmlDeclaredEncoding = this.parser.getXMLEncoding();
            return this.parser.getCharsRead();
        }
        return 0;
    }

    public String getXMLVersion() {
        return this.xmlVersion;
    }

    public boolean isXMLStandalone() {
        return this.xmlStandalone;
    }

    public boolean isXMLStandaloneDeclared() {
        return this.xmlStandaloneDeclared;
    }

    public String getXMLDeclaredEncoding() {
        return this.xmlDeclaredEncoding;
    }
}

