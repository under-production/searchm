/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STVerticalAlignRun;

public class CTVerticalAlignFontPropertyImpl
extends XmlComplexContentImpl
implements CTVerticalAlignFontProperty {
    private static final QName VAL$0 = new QName("", "val");

    public CTVerticalAlignFontPropertyImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STVerticalAlignRun.Enum getVal() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(VAL$0));
            if (simpleValue == null) {
                return null;
            }
            return (STVerticalAlignRun.Enum)simpleValue.getEnumValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STVerticalAlignRun xgetVal() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STVerticalAlignRun sTVerticalAlignRun = null;
            sTVerticalAlignRun = (STVerticalAlignRun)((Object)this.get_store().find_attribute_user(VAL$0));
            return sTVerticalAlignRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVal(STVerticalAlignRun.Enum enum_) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(VAL$0));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(VAL$0));
            }
            simpleValue.setEnumValue(enum_);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetVal(STVerticalAlignRun sTVerticalAlignRun) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STVerticalAlignRun sTVerticalAlignRun2 = null;
            sTVerticalAlignRun2 = (STVerticalAlignRun)((Object)this.get_store().find_attribute_user(VAL$0));
            if (sTVerticalAlignRun2 == null) {
                sTVerticalAlignRun2 = (STVerticalAlignRun)((Object)this.get_store().add_attribute_user(VAL$0));
            }
            sTVerticalAlignRun2.set(sTVerticalAlignRun);
        }
    }
}

