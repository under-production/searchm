/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  schemasMicrosoftComVml.impl.CTHandlesImpl$1HList
 */
package schemasMicrosoftComVml.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import schemasMicrosoftComVml.CTH;
import schemasMicrosoftComVml.CTHandles;
import schemasMicrosoftComVml.impl.CTHandlesImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTHandlesImpl
extends XmlComplexContentImpl
implements CTHandles {
    private static final QName H$0 = new QName("urn:schemas-microsoft-com:vml", "h");

    public CTHandlesImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTH> getHList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new HList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTH[] getHArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(H$0, arrayList);
            CTH[] cTHArray = new CTH[arrayList.size()];
            arrayList.toArray(cTHArray);
            return cTHArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTH getHArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTH cTH = null;
            cTH = (CTH)((Object)this.get_store().find_element_user(H$0, n));
            if (cTH == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTH;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfHArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(H$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHArray(CTH[] cTHArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTHArray, H$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHArray(int n, CTH cTH) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTH cTH2 = null;
            cTH2 = (CTH)((Object)this.get_store().find_element_user(H$0, n));
            if (cTH2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTH2.set(cTH);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTH insertNewH(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTH cTH = null;
            cTH = (CTH)((Object)this.get_store().insert_element_user(H$0, n));
            return cTH;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTH addNewH() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTH cTH = null;
            cTH = (CTH)((Object)this.get_store().add_element_user(H$0));
            return cTH;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeH(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(H$0, n);
        }
    }
}

