/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc.internal.signature;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.internal.ContentType;

public final class DigitalCertificatePart
extends PackagePart {
    public DigitalCertificatePart() throws InvalidFormatException {
        super(null, null, new ContentType(""));
    }

    public void close() {
    }

    public void flush() {
    }

    protected InputStream getInputStreamImpl() throws IOException {
        return null;
    }

    protected OutputStream getOutputStreamImpl() {
        return null;
    }

    public boolean load(InputStream ios) throws InvalidFormatException {
        return false;
    }

    public boolean save(OutputStream zos) throws OpenXML4JException {
        return false;
    }
}

