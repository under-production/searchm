/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface ZipEntrySource {
    public Enumeration<? extends ZipEntry> getEntries();

    public InputStream getInputStream(ZipEntry var1) throws IOException;

    public void close() throws IOException;
}

