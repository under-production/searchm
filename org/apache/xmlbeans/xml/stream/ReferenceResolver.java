/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.xml.stream;

import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;

public interface ReferenceResolver {
    public XMLInputStream resolve(String var1) throws XMLStreamException;

    public String getId(String var1);
}

