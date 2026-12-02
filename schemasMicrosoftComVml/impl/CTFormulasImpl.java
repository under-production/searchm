/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  schemasMicrosoftComVml.impl.CTFormulasImpl$1FList
 */
package schemasMicrosoftComVml.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import schemasMicrosoftComVml.CTF;
import schemasMicrosoftComVml.CTFormulas;
import schemasMicrosoftComVml.impl.CTFormulasImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTFormulasImpl
extends XmlComplexContentImpl
implements CTFormulas {
    private static final QName F$0 = new QName("urn:schemas-microsoft-com:vml", "f");

    public CTFormulasImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTF> getFList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new FList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTF[] getFArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(F$0, arrayList);
            CTF[] cTFArray = new CTF[arrayList.size()];
            arrayList.toArray(cTFArray);
            return cTFArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTF getFArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTF cTF = null;
            cTF = (CTF)((Object)this.get_store().find_element_user(F$0, n));
            if (cTF == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTF;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfFArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(F$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFArray(CTF[] cTFArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTFArray, F$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFArray(int n, CTF cTF) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTF cTF2 = null;
            cTF2 = (CTF)((Object)this.get_store().find_element_user(F$0, n));
            if (cTF2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTF2.set(cTF);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTF insertNewF(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTF cTF = null;
            cTF = (CTF)((Object)this.get_store().insert_element_user(F$0, n));
            return cTF;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTF addNewF() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTF cTF = null;
            cTF = (CTF)((Object)this.get_store().add_element_user(F$0));
            return cTF;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeF(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(F$0, n);
        }
    }
}

