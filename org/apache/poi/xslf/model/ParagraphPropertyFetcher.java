/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model;

import org.apache.poi.xslf.model.PropertyFetcher;
import org.apache.poi.xslf.usermodel.XSLFSimpleShape;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class ParagraphPropertyFetcher<T>
extends PropertyFetcher<T> {
    int _level;

    public ParagraphPropertyFetcher(int level) {
        this._level = level;
    }

    @Override
    public boolean fetch(XSLFSimpleShape shape) {
        XmlObject[] o = shape.getXmlObject().selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//p:txBody/a:lstStyle/a:lvl" + (this._level + 1) + "pPr");
        if (o.length == 1) {
            CTTextParagraphProperties props = (CTTextParagraphProperties)o[0];
            return this.fetch(props);
        }
        return false;
    }

    public abstract boolean fetch(CTTextParagraphProperties var1);
}

