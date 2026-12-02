/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.lang.reflect.Constructor;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.POIXMLFactory;
import org.apache.poi.POIXMLRelation;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.xslf.usermodel.XSLFRelation;

public final class XSLFFactory
extends POIXMLFactory {
    private static final POILogger logger = POILogFactory.getLogger(XSLFFactory.class);
    private static final XSLFFactory inst = new XSLFFactory();

    private XSLFFactory() {
    }

    public static XSLFFactory getInstance() {
        return inst;
    }

    public POIXMLDocumentPart createDocumentPart(POIXMLDocumentPart parent, PackageRelationship rel, PackagePart part) {
        XSLFRelation descriptor2 = XSLFRelation.getInstance(rel.getRelationshipType());
        if (descriptor2 == null || descriptor2.getRelationClass() == null) {
            logger.log(1, "using default POIXMLDocumentPart for " + rel.getRelationshipType());
            return new POIXMLDocumentPart(part, rel);
        }
        try {
            Class<? extends POIXMLDocumentPart> cls = descriptor2.getRelationClass();
            Constructor<? extends POIXMLDocumentPart> constructor = cls.getDeclaredConstructor(PackagePart.class, PackageRelationship.class);
            return constructor.newInstance(part, rel);
        }
        catch (Exception e) {
            throw new POIXMLException(e);
        }
    }

    public POIXMLDocumentPart newDocumentPart(POIXMLRelation descriptor2) {
        try {
            Class<? extends POIXMLDocumentPart> cls = descriptor2.getRelationClass();
            Constructor<? extends POIXMLDocumentPart> constructor = cls.getDeclaredConstructor(new Class[0]);
            return constructor.newInstance(new Object[0]);
        }
        catch (Exception e) {
            throw new POIXMLException(e);
        }
    }
}

