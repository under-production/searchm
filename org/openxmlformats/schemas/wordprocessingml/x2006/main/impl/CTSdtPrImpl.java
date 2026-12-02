/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDataBinding
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLock
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPlaceholder
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtComboBox
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDate
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDropDownList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtText
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1AliasList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1BibliographyList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1CitationList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1ComboBoxList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1DataBindingList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1DateList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1DocPartListList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1DocPartObjList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1DropDownListList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1EquationList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1GroupList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1IdList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1LockList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1PictureList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1PlaceholderList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1RPrList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1RichTextList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1ShowingPlcHdrList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1TagList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1TemporaryList
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl$1TextList
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDataBinding;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPlaceholder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtComboBox;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDate;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDocPart;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDropDownList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSdtPrImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTSdtPrImpl
extends XmlComplexContentImpl
implements CTSdtPr {
    private static final QName RPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
    private static final QName ALIAS$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "alias");
    private static final QName LOCK$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lock");
    private static final QName PLACEHOLDER$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "placeholder");
    private static final QName SHOWINGPLCHDR$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "showingPlcHdr");
    private static final QName DATABINDING$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dataBinding");
    private static final QName TEMPORARY$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "temporary");
    private static final QName ID$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
    private static final QName TAG$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tag");
    private static final QName EQUATION$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "equation");
    private static final QName COMBOBOX$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "comboBox");
    private static final QName DATE$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "date");
    private static final QName DOCPARTOBJ$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartObj");
    private static final QName DOCPARTLIST$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartList");
    private static final QName DROPDOWNLIST$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dropDownList");
    private static final QName PICTURE$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "picture");
    private static final QName RICHTEXT$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "richText");
    private static final QName TEXT$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "text");
    private static final QName CITATION$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "citation");
    private static final QName GROUP$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "group");
    private static final QName BIBLIOGRAPHY$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bibliography");

    public CTSdtPrImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTRPr> getRPrList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RPrList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRPr[] getRPrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(RPR$0, arrayList);
            CTRPr[] cTRPrArray = new CTRPr[arrayList.size()];
            arrayList.toArray(cTRPrArray);
            return cTRPrArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRPr getRPrArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRPr cTRPr = null;
            cTRPr = (CTRPr)((Object)this.get_store().find_element_user(RPR$0, n));
            if (cTRPr == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTRPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRPrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RPR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRPrArray(CTRPr[] cTRPrArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTRPrArray, RPR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRPrArray(int n, CTRPr cTRPr) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRPr cTRPr2 = null;
            cTRPr2 = (CTRPr)((Object)this.get_store().find_element_user(RPR$0, n));
            if (cTRPr2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTRPr2.set(cTRPr);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRPr insertNewRPr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRPr cTRPr = null;
            cTRPr = (CTRPr)((Object)this.get_store().insert_element_user(RPR$0, n));
            return cTRPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRPr addNewRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRPr cTRPr = null;
            cTRPr = (CTRPr)((Object)this.get_store().add_element_user(RPR$0));
            return cTRPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRPr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RPR$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTString> getAliasList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AliasList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString[] getAliasArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ALIAS$2, arrayList);
            CTString[] cTStringArray = new CTString[arrayList.size()];
            arrayList.toArray(cTStringArray);
            return cTStringArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString getAliasArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().find_element_user(ALIAS$2, n));
            if (cTString == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAliasArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ALIAS$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAliasArray(CTString[] cTStringArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTStringArray, ALIAS$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAliasArray(int n, CTString cTString) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString2 = null;
            cTString2 = (CTString)((Object)this.get_store().find_element_user(ALIAS$2, n));
            if (cTString2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTString2.set(cTString);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString insertNewAlias(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().insert_element_user(ALIAS$2, n));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString addNewAlias() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().add_element_user(ALIAS$2));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAlias(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ALIAS$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTLock> getLockList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LockList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLock[] getLockArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LOCK$4, arrayList);
            CTLock[] cTLockArray = new CTLock[arrayList.size()];
            arrayList.toArray(cTLockArray);
            return cTLockArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLock getLockArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLock cTLock = null;
            cTLock = (CTLock)this.get_store().find_element_user(LOCK$4, n);
            if (cTLock == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTLock;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLockArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LOCK$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLockArray(CTLock[] cTLockArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTLockArray, LOCK$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLockArray(int n, CTLock cTLock) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLock cTLock2 = null;
            cTLock2 = (CTLock)this.get_store().find_element_user(LOCK$4, n);
            if (cTLock2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTLock2.set((XmlObject)cTLock);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLock insertNewLock(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLock cTLock = null;
            cTLock = (CTLock)this.get_store().insert_element_user(LOCK$4, n);
            return cTLock;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLock addNewLock() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLock cTLock = null;
            cTLock = (CTLock)this.get_store().add_element_user(LOCK$4);
            return cTLock;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLock(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LOCK$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPlaceholder> getPlaceholderList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new PlaceholderList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPlaceholder[] getPlaceholderArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(PLACEHOLDER$6, arrayList);
            CTPlaceholder[] cTPlaceholderArray = new CTPlaceholder[arrayList.size()];
            arrayList.toArray(cTPlaceholderArray);
            return cTPlaceholderArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPlaceholder getPlaceholderArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPlaceholder cTPlaceholder = null;
            cTPlaceholder = (CTPlaceholder)this.get_store().find_element_user(PLACEHOLDER$6, n);
            if (cTPlaceholder == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPlaceholder;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfPlaceholderArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PLACEHOLDER$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPlaceholderArray(CTPlaceholder[] cTPlaceholderArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTPlaceholderArray, PLACEHOLDER$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPlaceholderArray(int n, CTPlaceholder cTPlaceholder) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPlaceholder cTPlaceholder2 = null;
            cTPlaceholder2 = (CTPlaceholder)this.get_store().find_element_user(PLACEHOLDER$6, n);
            if (cTPlaceholder2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPlaceholder2.set((XmlObject)cTPlaceholder);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPlaceholder insertNewPlaceholder(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPlaceholder cTPlaceholder = null;
            cTPlaceholder = (CTPlaceholder)this.get_store().insert_element_user(PLACEHOLDER$6, n);
            return cTPlaceholder;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPlaceholder addNewPlaceholder() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPlaceholder cTPlaceholder = null;
            cTPlaceholder = (CTPlaceholder)this.get_store().add_element_user(PLACEHOLDER$6);
            return cTPlaceholder;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removePlaceholder(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PLACEHOLDER$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTOnOff> getShowingPlcHdrList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ShowingPlcHdrList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff[] getShowingPlcHdrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SHOWINGPLCHDR$8, arrayList);
            CTOnOff[] cTOnOffArray = new CTOnOff[arrayList.size()];
            arrayList.toArray(cTOnOffArray);
            return cTOnOffArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff getShowingPlcHdrArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(SHOWINGPLCHDR$8, n));
            if (cTOnOff == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfShowingPlcHdrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SHOWINGPLCHDR$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShowingPlcHdrArray(CTOnOff[] cTOnOffArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTOnOffArray, SHOWINGPLCHDR$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShowingPlcHdrArray(int n, CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(SHOWINGPLCHDR$8, n));
            if (cTOnOff2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff insertNewShowingPlcHdr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().insert_element_user(SHOWINGPLCHDR$8, n));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff addNewShowingPlcHdr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(SHOWINGPLCHDR$8));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeShowingPlcHdr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SHOWINGPLCHDR$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTDataBinding> getDataBindingList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DataBindingList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDataBinding[] getDataBindingArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DATABINDING$10, arrayList);
            CTDataBinding[] cTDataBindingArray = new CTDataBinding[arrayList.size()];
            arrayList.toArray(cTDataBindingArray);
            return cTDataBindingArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDataBinding getDataBindingArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDataBinding cTDataBinding = null;
            cTDataBinding = (CTDataBinding)this.get_store().find_element_user(DATABINDING$10, n);
            if (cTDataBinding == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTDataBinding;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDataBindingArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DATABINDING$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDataBindingArray(CTDataBinding[] cTDataBindingArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTDataBindingArray, DATABINDING$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDataBindingArray(int n, CTDataBinding cTDataBinding) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDataBinding cTDataBinding2 = null;
            cTDataBinding2 = (CTDataBinding)this.get_store().find_element_user(DATABINDING$10, n);
            if (cTDataBinding2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTDataBinding2.set((XmlObject)cTDataBinding);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDataBinding insertNewDataBinding(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDataBinding cTDataBinding = null;
            cTDataBinding = (CTDataBinding)this.get_store().insert_element_user(DATABINDING$10, n);
            return cTDataBinding;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDataBinding addNewDataBinding() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDataBinding cTDataBinding = null;
            cTDataBinding = (CTDataBinding)this.get_store().add_element_user(DATABINDING$10);
            return cTDataBinding;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDataBinding(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DATABINDING$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTOnOff> getTemporaryList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TemporaryList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff[] getTemporaryArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TEMPORARY$12, arrayList);
            CTOnOff[] cTOnOffArray = new CTOnOff[arrayList.size()];
            arrayList.toArray(cTOnOffArray);
            return cTOnOffArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff getTemporaryArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(TEMPORARY$12, n));
            if (cTOnOff == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTemporaryArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TEMPORARY$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTemporaryArray(CTOnOff[] cTOnOffArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTOnOffArray, TEMPORARY$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTemporaryArray(int n, CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(TEMPORARY$12, n));
            if (cTOnOff2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff insertNewTemporary(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().insert_element_user(TEMPORARY$12, n));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOnOff addNewTemporary() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(TEMPORARY$12));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTemporary(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TEMPORARY$12, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTDecimalNumber> getIdList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new IdList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDecimalNumber[] getIdArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ID$14, arrayList);
            CTDecimalNumber[] cTDecimalNumberArray = new CTDecimalNumber[arrayList.size()];
            arrayList.toArray(cTDecimalNumberArray);
            return cTDecimalNumberArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDecimalNumber getIdArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().find_element_user(ID$14, n));
            if (cTDecimalNumber == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfIdArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ID$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setIdArray(CTDecimalNumber[] cTDecimalNumberArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTDecimalNumberArray, ID$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setIdArray(int n, CTDecimalNumber cTDecimalNumber) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber2 = null;
            cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().find_element_user(ID$14, n));
            if (cTDecimalNumber2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTDecimalNumber2.set(cTDecimalNumber);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDecimalNumber insertNewId(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().insert_element_user(ID$14, n));
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDecimalNumber addNewId() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().add_element_user(ID$14));
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeId(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ID$14, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTString> getTagList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TagList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString[] getTagArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TAG$16, arrayList);
            CTString[] cTStringArray = new CTString[arrayList.size()];
            arrayList.toArray(cTStringArray);
            return cTStringArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString getTagArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().find_element_user(TAG$16, n));
            if (cTString == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTagArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TAG$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTagArray(CTString[] cTStringArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTStringArray, TAG$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTagArray(int n, CTString cTString) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString2 = null;
            cTString2 = (CTString)((Object)this.get_store().find_element_user(TAG$16, n));
            if (cTString2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTString2.set(cTString);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString insertNewTag(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().insert_element_user(TAG$16, n));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTString addNewTag() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().add_element_user(TAG$16));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTag(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TAG$16, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getEquationList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new EquationList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getEquationArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(EQUATION$18, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getEquationArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(EQUATION$18, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfEquationArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EQUATION$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setEquationArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, EQUATION$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setEquationArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(EQUATION$18, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewEquation(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(EQUATION$18, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewEquation() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(EQUATION$18));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeEquation(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EQUATION$18, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtComboBox> getComboBoxList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ComboBoxList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtComboBox[] getComboBoxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(COMBOBOX$20, arrayList);
            CTSdtComboBox[] cTSdtComboBoxArray = new CTSdtComboBox[arrayList.size()];
            arrayList.toArray(cTSdtComboBoxArray);
            return cTSdtComboBoxArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtComboBox getComboBoxArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtComboBox cTSdtComboBox = null;
            cTSdtComboBox = (CTSdtComboBox)this.get_store().find_element_user(COMBOBOX$20, n);
            if (cTSdtComboBox == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtComboBox;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfComboBoxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(COMBOBOX$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setComboBoxArray(CTSdtComboBox[] cTSdtComboBoxArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSdtComboBoxArray, COMBOBOX$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setComboBoxArray(int n, CTSdtComboBox cTSdtComboBox) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtComboBox cTSdtComboBox2 = null;
            cTSdtComboBox2 = (CTSdtComboBox)this.get_store().find_element_user(COMBOBOX$20, n);
            if (cTSdtComboBox2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtComboBox2.set((XmlObject)cTSdtComboBox);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtComboBox insertNewComboBox(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtComboBox cTSdtComboBox = null;
            cTSdtComboBox = (CTSdtComboBox)this.get_store().insert_element_user(COMBOBOX$20, n);
            return cTSdtComboBox;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtComboBox addNewComboBox() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtComboBox cTSdtComboBox = null;
            cTSdtComboBox = (CTSdtComboBox)this.get_store().add_element_user(COMBOBOX$20);
            return cTSdtComboBox;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeComboBox(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(COMBOBOX$20, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtDate> getDateList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DateList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDate[] getDateArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DATE$22, arrayList);
            CTSdtDate[] cTSdtDateArray = new CTSdtDate[arrayList.size()];
            arrayList.toArray(cTSdtDateArray);
            return cTSdtDateArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDate getDateArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDate cTSdtDate = null;
            cTSdtDate = (CTSdtDate)this.get_store().find_element_user(DATE$22, n);
            if (cTSdtDate == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtDate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDateArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DATE$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDateArray(CTSdtDate[] cTSdtDateArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSdtDateArray, DATE$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDateArray(int n, CTSdtDate cTSdtDate) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDate cTSdtDate2 = null;
            cTSdtDate2 = (CTSdtDate)this.get_store().find_element_user(DATE$22, n);
            if (cTSdtDate2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtDate2.set((XmlObject)cTSdtDate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDate insertNewDate(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDate cTSdtDate = null;
            cTSdtDate = (CTSdtDate)this.get_store().insert_element_user(DATE$22, n);
            return cTSdtDate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDate addNewDate() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDate cTSdtDate = null;
            cTSdtDate = (CTSdtDate)this.get_store().add_element_user(DATE$22);
            return cTSdtDate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDate(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DATE$22, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtDocPart> getDocPartObjList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DocPartObjList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart[] getDocPartObjArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DOCPARTOBJ$24, arrayList);
            CTSdtDocPart[] cTSdtDocPartArray = new CTSdtDocPart[arrayList.size()];
            arrayList.toArray(cTSdtDocPartArray);
            return cTSdtDocPartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart getDocPartObjArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().find_element_user(DOCPARTOBJ$24, n));
            if (cTSdtDocPart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDocPartObjArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DOCPARTOBJ$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDocPartObjArray(CTSdtDocPart[] cTSdtDocPartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTSdtDocPartArray, DOCPARTOBJ$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDocPartObjArray(int n, CTSdtDocPart cTSdtDocPart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart2 = null;
            cTSdtDocPart2 = (CTSdtDocPart)((Object)this.get_store().find_element_user(DOCPARTOBJ$24, n));
            if (cTSdtDocPart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtDocPart2.set(cTSdtDocPart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart insertNewDocPartObj(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().insert_element_user(DOCPARTOBJ$24, n));
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart addNewDocPartObj() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().add_element_user(DOCPARTOBJ$24));
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDocPartObj(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DOCPARTOBJ$24, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtDocPart> getDocPartListList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DocPartListList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart[] getDocPartListArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DOCPARTLIST$26, arrayList);
            CTSdtDocPart[] cTSdtDocPartArray = new CTSdtDocPart[arrayList.size()];
            arrayList.toArray(cTSdtDocPartArray);
            return cTSdtDocPartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart getDocPartListArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().find_element_user(DOCPARTLIST$26, n));
            if (cTSdtDocPart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDocPartListArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DOCPARTLIST$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDocPartListArray(CTSdtDocPart[] cTSdtDocPartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTSdtDocPartArray, DOCPARTLIST$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDocPartListArray(int n, CTSdtDocPart cTSdtDocPart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart2 = null;
            cTSdtDocPart2 = (CTSdtDocPart)((Object)this.get_store().find_element_user(DOCPARTLIST$26, n));
            if (cTSdtDocPart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtDocPart2.set(cTSdtDocPart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart insertNewDocPartList(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().insert_element_user(DOCPARTLIST$26, n));
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDocPart addNewDocPartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDocPart cTSdtDocPart = null;
            cTSdtDocPart = (CTSdtDocPart)((Object)this.get_store().add_element_user(DOCPARTLIST$26));
            return cTSdtDocPart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDocPartList(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DOCPARTLIST$26, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtDropDownList> getDropDownListList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DropDownListList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDropDownList[] getDropDownListArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DROPDOWNLIST$28, arrayList);
            CTSdtDropDownList[] cTSdtDropDownListArray = new CTSdtDropDownList[arrayList.size()];
            arrayList.toArray(cTSdtDropDownListArray);
            return cTSdtDropDownListArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDropDownList getDropDownListArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDropDownList cTSdtDropDownList = null;
            cTSdtDropDownList = (CTSdtDropDownList)this.get_store().find_element_user(DROPDOWNLIST$28, n);
            if (cTSdtDropDownList == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtDropDownList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDropDownListArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DROPDOWNLIST$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDropDownListArray(CTSdtDropDownList[] cTSdtDropDownListArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSdtDropDownListArray, DROPDOWNLIST$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDropDownListArray(int n, CTSdtDropDownList cTSdtDropDownList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDropDownList cTSdtDropDownList2 = null;
            cTSdtDropDownList2 = (CTSdtDropDownList)this.get_store().find_element_user(DROPDOWNLIST$28, n);
            if (cTSdtDropDownList2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtDropDownList2.set((XmlObject)cTSdtDropDownList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDropDownList insertNewDropDownList(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDropDownList cTSdtDropDownList = null;
            cTSdtDropDownList = (CTSdtDropDownList)this.get_store().insert_element_user(DROPDOWNLIST$28, n);
            return cTSdtDropDownList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtDropDownList addNewDropDownList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtDropDownList cTSdtDropDownList = null;
            cTSdtDropDownList = (CTSdtDropDownList)this.get_store().add_element_user(DROPDOWNLIST$28);
            return cTSdtDropDownList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDropDownList(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DROPDOWNLIST$28, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getPictureList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new PictureList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getPictureArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(PICTURE$30, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getPictureArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(PICTURE$30, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfPictureArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PICTURE$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPictureArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, PICTURE$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPictureArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(PICTURE$30, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewPicture(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(PICTURE$30, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewPicture() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(PICTURE$30));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removePicture(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PICTURE$30, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getRichTextList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RichTextList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getRichTextArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(RICHTEXT$32, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getRichTextArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(RICHTEXT$32, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRichTextArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RICHTEXT$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRichTextArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, RICHTEXT$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRichTextArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(RICHTEXT$32, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewRichText(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(RICHTEXT$32, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewRichText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(RICHTEXT$32));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRichText(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RICHTEXT$32, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSdtText> getTextList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TextList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtText[] getTextArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TEXT$34, arrayList);
            CTSdtText[] cTSdtTextArray = new CTSdtText[arrayList.size()];
            arrayList.toArray(cTSdtTextArray);
            return cTSdtTextArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtText getTextArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtText cTSdtText = null;
            cTSdtText = (CTSdtText)this.get_store().find_element_user(TEXT$34, n);
            if (cTSdtText == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSdtText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTextArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TEXT$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTextArray(CTSdtText[] cTSdtTextArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSdtTextArray, TEXT$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTextArray(int n, CTSdtText cTSdtText) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtText cTSdtText2 = null;
            cTSdtText2 = (CTSdtText)this.get_store().find_element_user(TEXT$34, n);
            if (cTSdtText2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSdtText2.set((XmlObject)cTSdtText);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtText insertNewText(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtText cTSdtText = null;
            cTSdtText = (CTSdtText)this.get_store().insert_element_user(TEXT$34, n);
            return cTSdtText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSdtText addNewText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtText cTSdtText = null;
            cTSdtText = (CTSdtText)this.get_store().add_element_user(TEXT$34);
            return cTSdtText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeText(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TEXT$34, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getCitationList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CitationList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getCitationArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CITATION$36, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getCitationArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(CITATION$36, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCitationArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CITATION$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCitationArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, CITATION$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCitationArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(CITATION$36, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewCitation(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(CITATION$36, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewCitation() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(CITATION$36));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCitation(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CITATION$36, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getGroupList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GroupList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getGroupArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GROUP$38, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getGroupArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(GROUP$38, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGroupArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GROUP$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGroupArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, GROUP$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGroupArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(GROUP$38, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewGroup(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(GROUP$38, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewGroup() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(GROUP$38));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGroup(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GROUP$38, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTEmpty> getBibliographyList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BibliographyList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty[] getBibliographyArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BIBLIOGRAPHY$40, arrayList);
            CTEmpty[] cTEmptyArray = new CTEmpty[arrayList.size()];
            arrayList.toArray(cTEmptyArray);
            return cTEmptyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty getBibliographyArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().find_element_user(BIBLIOGRAPHY$40, n));
            if (cTEmpty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBibliographyArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BIBLIOGRAPHY$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBibliographyArray(CTEmpty[] cTEmptyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTEmptyArray, BIBLIOGRAPHY$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBibliographyArray(int n, CTEmpty cTEmpty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty2 = null;
            cTEmpty2 = (CTEmpty)((Object)this.get_store().find_element_user(BIBLIOGRAPHY$40, n));
            if (cTEmpty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTEmpty2.set(cTEmpty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty insertNewBibliography(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().insert_element_user(BIBLIOGRAPHY$40, n));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTEmpty addNewBibliography() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEmpty cTEmpty = null;
            cTEmpty = (CTEmpty)((Object)this.get_store().add_element_user(BIBLIOGRAPHY$40));
            return cTEmpty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBibliography(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BIBLIOGRAPHY$40, n);
        }
    }
}

