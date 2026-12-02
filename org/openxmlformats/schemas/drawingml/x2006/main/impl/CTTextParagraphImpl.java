/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextParagraphImpl$1BrList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextParagraphImpl$1FldList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextParagraphImpl$1RList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextField;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextParagraphImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTTextParagraphImpl
extends XmlComplexContentImpl
implements CTTextParagraph {
    private static final QName PPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pPr");
    private static final QName R$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "r");
    private static final QName BR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "br");
    private static final QName FLD$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fld");
    private static final QName ENDPARARPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "endParaRPr");

    public CTTextParagraphImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextParagraphProperties getPPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextParagraphProperties cTTextParagraphProperties = null;
            cTTextParagraphProperties = (CTTextParagraphProperties)((Object)this.get_store().find_element_user(PPR$0, 0));
            if (cTTextParagraphProperties == null) {
                return null;
            }
            return cTTextParagraphProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetPPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PPR$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPPr(CTTextParagraphProperties cTTextParagraphProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextParagraphProperties cTTextParagraphProperties2 = null;
            cTTextParagraphProperties2 = (CTTextParagraphProperties)((Object)this.get_store().find_element_user(PPR$0, 0));
            if (cTTextParagraphProperties2 == null) {
                cTTextParagraphProperties2 = (CTTextParagraphProperties)((Object)this.get_store().add_element_user(PPR$0));
            }
            cTTextParagraphProperties2.set(cTTextParagraphProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextParagraphProperties addNewPPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextParagraphProperties cTTextParagraphProperties = null;
            cTTextParagraphProperties = (CTTextParagraphProperties)((Object)this.get_store().add_element_user(PPR$0));
            return cTTextParagraphProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetPPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PPR$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTRegularTextRun> getRList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRegularTextRun[] getRArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(R$2, arrayList);
            CTRegularTextRun[] cTRegularTextRunArray = new CTRegularTextRun[arrayList.size()];
            arrayList.toArray(cTRegularTextRunArray);
            return cTRegularTextRunArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRegularTextRun getRArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRegularTextRun cTRegularTextRun = null;
            cTRegularTextRun = (CTRegularTextRun)((Object)this.get_store().find_element_user(R$2, n));
            if (cTRegularTextRun == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTRegularTextRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(R$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRArray(CTRegularTextRun[] cTRegularTextRunArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTRegularTextRunArray, R$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRArray(int n, CTRegularTextRun cTRegularTextRun) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRegularTextRun cTRegularTextRun2 = null;
            cTRegularTextRun2 = (CTRegularTextRun)((Object)this.get_store().find_element_user(R$2, n));
            if (cTRegularTextRun2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTRegularTextRun2.set(cTRegularTextRun);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRegularTextRun insertNewR(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRegularTextRun cTRegularTextRun = null;
            cTRegularTextRun = (CTRegularTextRun)((Object)this.get_store().insert_element_user(R$2, n));
            return cTRegularTextRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRegularTextRun addNewR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRegularTextRun cTRegularTextRun = null;
            cTRegularTextRun = (CTRegularTextRun)((Object)this.get_store().add_element_user(R$2));
            return cTRegularTextRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeR(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(R$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTextLineBreak> getBrList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BrList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextLineBreak[] getBrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BR$4, arrayList);
            CTTextLineBreak[] cTTextLineBreakArray = new CTTextLineBreak[arrayList.size()];
            arrayList.toArray(cTTextLineBreakArray);
            return cTTextLineBreakArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextLineBreak getBrArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextLineBreak cTTextLineBreak = null;
            cTTextLineBreak = (CTTextLineBreak)((Object)this.get_store().find_element_user(BR$4, n));
            if (cTTextLineBreak == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTextLineBreak;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBrArray(CTTextLineBreak[] cTTextLineBreakArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTextLineBreakArray, BR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBrArray(int n, CTTextLineBreak cTTextLineBreak) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextLineBreak cTTextLineBreak2 = null;
            cTTextLineBreak2 = (CTTextLineBreak)((Object)this.get_store().find_element_user(BR$4, n));
            if (cTTextLineBreak2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTextLineBreak2.set(cTTextLineBreak);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextLineBreak insertNewBr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextLineBreak cTTextLineBreak = null;
            cTTextLineBreak = (CTTextLineBreak)((Object)this.get_store().insert_element_user(BR$4, n));
            return cTTextLineBreak;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextLineBreak addNewBr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextLineBreak cTTextLineBreak = null;
            cTTextLineBreak = (CTTextLineBreak)((Object)this.get_store().add_element_user(BR$4));
            return cTTextLineBreak;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BR$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTextField> getFldList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new FldList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextField[] getFldArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(FLD$6, arrayList);
            CTTextField[] cTTextFieldArray = new CTTextField[arrayList.size()];
            arrayList.toArray(cTTextFieldArray);
            return cTTextFieldArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextField getFldArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextField cTTextField = null;
            cTTextField = (CTTextField)((Object)this.get_store().find_element_user(FLD$6, n));
            if (cTTextField == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTextField;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfFldArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(FLD$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFldArray(CTTextField[] cTTextFieldArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTextFieldArray, FLD$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFldArray(int n, CTTextField cTTextField) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextField cTTextField2 = null;
            cTTextField2 = (CTTextField)((Object)this.get_store().find_element_user(FLD$6, n));
            if (cTTextField2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTextField2.set(cTTextField);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextField insertNewFld(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextField cTTextField = null;
            cTTextField = (CTTextField)((Object)this.get_store().insert_element_user(FLD$6, n));
            return cTTextField;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextField addNewFld() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextField cTTextField = null;
            cTTextField = (CTTextField)((Object)this.get_store().add_element_user(FLD$6));
            return cTTextField;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeFld(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(FLD$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextCharacterProperties getEndParaRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties = null;
            cTTextCharacterProperties = (CTTextCharacterProperties)((Object)this.get_store().find_element_user(ENDPARARPR$8, 0));
            if (cTTextCharacterProperties == null) {
                return null;
            }
            return cTTextCharacterProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetEndParaRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ENDPARARPR$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setEndParaRPr(CTTextCharacterProperties cTTextCharacterProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties2 = null;
            cTTextCharacterProperties2 = (CTTextCharacterProperties)((Object)this.get_store().find_element_user(ENDPARARPR$8, 0));
            if (cTTextCharacterProperties2 == null) {
                cTTextCharacterProperties2 = (CTTextCharacterProperties)((Object)this.get_store().add_element_user(ENDPARARPR$8));
            }
            cTTextCharacterProperties2.set(cTTextCharacterProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextCharacterProperties addNewEndParaRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties = null;
            cTTextCharacterProperties = (CTTextCharacterProperties)((Object)this.get_store().add_element_user(ENDPARARPR$8));
            return cTTextCharacterProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetEndParaRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ENDPARARPR$8, 0);
        }
    }
}

