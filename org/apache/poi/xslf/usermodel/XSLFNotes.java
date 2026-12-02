/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.io.IOException;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xslf.usermodel.XSLFNotesMaster;
import org.apache.poi.xslf.usermodel.XSLFSheet;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesSlide;
import org.openxmlformats.schemas.presentationml.x2006.main.NotesDocument;

public final class XSLFNotes
extends XSLFSheet {
    private CTNotesSlide _notes;

    XSLFNotes() {
        this._notes = XSLFNotes.prototype();
        this.setCommonSlideData(this._notes.getCSld());
    }

    XSLFNotes(PackagePart part, PackageRelationship rel) throws IOException, XmlException {
        super(part, rel);
        NotesDocument doc = NotesDocument.Factory.parse(this.getPackagePart().getInputStream());
        this._notes = doc.getNotes();
        this.setCommonSlideData(this._notes.getCSld());
    }

    private static CTNotesSlide prototype() {
        CTNotesSlide ctNotes = CTNotesSlide.Factory.newInstance();
        CTCommonSlideData cSld = ctNotes.addNewCSld();
        return ctNotes;
    }

    public CTNotesSlide getXmlObject() {
        return this._notes;
    }

    protected String getRootElementName() {
        return "notes";
    }

    public XSLFNotesMaster getMasterSheet() {
        for (POIXMLDocumentPart p : this.getRelations()) {
            if (!(p instanceof XSLFNotesMaster)) continue;
            return (XSLFNotesMaster)p;
        }
        return null;
    }
}

