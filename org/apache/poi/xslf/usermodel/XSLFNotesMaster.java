/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.io.IOException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xslf.usermodel.XSLFSheet;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMaster;
import org.openxmlformats.schemas.presentationml.x2006.main.NotesMasterDocument;

public class XSLFNotesMaster
extends XSLFSheet {
    private CTNotesMaster _slide;

    XSLFNotesMaster() {
        this._slide = CTNotesMaster.Factory.newInstance();
    }

    protected XSLFNotesMaster(PackagePart part, PackageRelationship rel) throws IOException, XmlException {
        super(part, rel);
        NotesMasterDocument doc = NotesMasterDocument.Factory.parse(this.getPackagePart().getInputStream());
        this._slide = doc.getNotesMaster();
        this.setCommonSlideData(this._slide.getCSld());
    }

    public CTNotesMaster getXmlObject() {
        return this._slide;
    }

    protected String getRootElementName() {
        return "notesMaster";
    }

    public XSLFSheet getMasterSheet() {
        return null;
    }
}

