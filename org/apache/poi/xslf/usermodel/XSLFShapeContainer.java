/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import org.apache.poi.xslf.usermodel.XSLFAutoShape;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFFreeformShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFTextBox;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface XSLFShapeContainer
extends Iterable<XSLFShape> {
    public XSLFAutoShape createAutoShape();

    public XSLFFreeformShape createFreeform();

    public XSLFTextBox createTextBox();

    public XSLFConnectorShape createConnector();

    public XSLFGroupShape createGroup();

    public XSLFPictureShape createPicture(int var1);

    public XSLFShape[] getShapes();

    public boolean removeShape(XSLFShape var1);

    public void clear();
}

