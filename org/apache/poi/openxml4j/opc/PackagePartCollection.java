/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc;

import java.util.ArrayList;
import java.util.TreeMap;
import org.apache.poi.openxml4j.exceptions.InvalidOperationException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackagePartName;
import org.apache.poi.openxml4j.opc.PackagingURIHelper;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class PackagePartCollection
extends TreeMap<PackagePartName, PackagePart> {
    private static final long serialVersionUID = 2515031135957635515L;
    private ArrayList<String> registerPartNameStr = new ArrayList();

    @Override
    public Object clone() {
        return super.clone();
    }

    @Override
    public PackagePart put(PackagePartName partName, PackagePart part) {
        String[] segments = partName.getURI().toASCIIString().split(PackagingURIHelper.FORWARD_SLASH_STRING);
        StringBuffer concatSeg = new StringBuffer();
        for (String seg : segments) {
            if (!seg.equals("")) {
                concatSeg.append(PackagingURIHelper.FORWARD_SLASH_CHAR);
            }
            concatSeg.append(seg);
            if (!this.registerPartNameStr.contains(concatSeg.toString())) continue;
            throw new InvalidOperationException("You can't add a part with a part name derived from another part ! [M1.11]");
        }
        this.registerPartNameStr.add(partName.getName());
        return super.put(partName, part);
    }

    @Override
    public PackagePart remove(Object key) {
        if (key instanceof PackagePartName) {
            this.registerPartNameStr.remove(((PackagePartName)key).getName());
        }
        return (PackagePart)super.remove(key);
    }
}

