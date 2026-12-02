/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;

public class CTFontSchemeImpl
extends XmlComplexContentImpl
implements CTFontScheme {
    private static final QName MAJORFONT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "majorFont");
    private static final QName MINORFONT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "minorFont");
    private static final QName EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    private static final QName NAME$6 = new QName("", "name");

    public CTFontSchemeImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontCollection getMajorFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection = null;
            cTFontCollection = (CTFontCollection)((Object)this.get_store().find_element_user(MAJORFONT$0, 0));
            if (cTFontCollection == null) {
                return null;
            }
            return cTFontCollection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMajorFont(CTFontCollection cTFontCollection) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection2 = null;
            cTFontCollection2 = (CTFontCollection)((Object)this.get_store().find_element_user(MAJORFONT$0, 0));
            if (cTFontCollection2 == null) {
                cTFontCollection2 = (CTFontCollection)((Object)this.get_store().add_element_user(MAJORFONT$0));
            }
            cTFontCollection2.set(cTFontCollection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontCollection addNewMajorFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection = null;
            cTFontCollection = (CTFontCollection)((Object)this.get_store().add_element_user(MAJORFONT$0));
            return cTFontCollection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontCollection getMinorFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection = null;
            cTFontCollection = (CTFontCollection)((Object)this.get_store().find_element_user(MINORFONT$2, 0));
            if (cTFontCollection == null) {
                return null;
            }
            return cTFontCollection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMinorFont(CTFontCollection cTFontCollection) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection2 = null;
            cTFontCollection2 = (CTFontCollection)((Object)this.get_store().find_element_user(MINORFONT$2, 0));
            if (cTFontCollection2 == null) {
                cTFontCollection2 = (CTFontCollection)((Object)this.get_store().add_element_user(MINORFONT$2));
            }
            cTFontCollection2.set(cTFontCollection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontCollection addNewMinorFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontCollection cTFontCollection = null;
            cTFontCollection = (CTFontCollection)((Object)this.get_store().add_element_user(MINORFONT$2));
            return cTFontCollection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeArtExtensionList getExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList = null;
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$4, 0);
            if (cTOfficeArtExtensionList == null) {
                return null;
            }
            return cTOfficeArtExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EXTLST$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setExtLst(CTOfficeArtExtensionList cTOfficeArtExtensionList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList2 = null;
            cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$4, 0);
            if (cTOfficeArtExtensionList2 == null) {
                cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$4);
            }
            cTOfficeArtExtensionList2.set((XmlObject)cTOfficeArtExtensionList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeArtExtensionList addNewExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList = null;
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$4);
            return cTOfficeArtExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EXTLST$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String getName() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(NAME$6));
            if (simpleValue == null) {
                return null;
            }
            return simpleValue.getStringValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public XmlString xgetName() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlString xmlString = null;
            xmlString = (XmlString)((Object)this.get_store().find_attribute_user(NAME$6));
            return xmlString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setName(String string) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(NAME$6));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(NAME$6));
            }
            simpleValue.setStringValue(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetName(XmlString xmlString) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlString xmlString2 = null;
            xmlString2 = (XmlString)((Object)this.get_store().find_attribute_user(NAME$6));
            if (xmlString2 == null) {
                xmlString2 = (XmlString)((Object)this.get_store().add_attribute_user(NAME$6));
            }
            xmlString2.set(xmlString);
        }
    }
}

