/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi;

import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLRelation;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;

public abstract class POIXMLFactory {
    public abstract POIXMLDocumentPart createDocumentPart(POIXMLDocumentPart var1, PackageRelationship var2, PackagePart var3);

    public abstract POIXMLDocumentPart newDocumentPart(POIXMLRelation var1);
}

