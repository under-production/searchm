/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http;

import java.util.Iterator;
import org.apache.http.Header;

public interface HeaderIterator
extends Iterator {
    public boolean hasNext();

    public Header nextHeader();
}

