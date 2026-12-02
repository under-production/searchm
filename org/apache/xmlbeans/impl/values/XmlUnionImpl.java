/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.values;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.GDate;
import org.apache.xmlbeans.GDateSpecification;
import org.apache.xmlbeans.GDuration;
import org.apache.xmlbeans.GDurationSpecification;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.schema.SchemaTypeImpl;
import org.apache.xmlbeans.impl.values.NamespaceContext;
import org.apache.xmlbeans.impl.values.NamespaceManager;
import org.apache.xmlbeans.impl.values.XmlObjectBase;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;

public class XmlUnionImpl
extends XmlObjectBase
implements XmlAnySimpleType {
    private SchemaType _schemaType;
    private XmlAnySimpleType _value;
    private String _textvalue = "";
    private static final int JAVA_NUMBER = 47;
    private static final int JAVA_DATE = 48;
    private static final int JAVA_CALENDAR = 49;
    private static final int JAVA_BYTEARRAY = 50;
    private static final int JAVA_LIST = 51;
    static final /* synthetic */ boolean $assertionsDisabled;

    public XmlUnionImpl(SchemaType type2, boolean complex) {
        this._schemaType = type2;
        this.initComplexType(complex, false);
    }

    public SchemaType schemaType() {
        return this._schemaType;
    }

    public SchemaType instanceType() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).instanceType();
    }

    protected String compute_text(NamespaceManager nsm) {
        return this._textvalue;
    }

    protected boolean is_defaultable_ws(String v) {
        try {
            XmlAnySimpleType savedValue = this._value;
            this.set_text(v);
            this._value = savedValue;
            return false;
        }
        catch (XmlValueOutOfRangeException e) {
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void set_text(String s) {
        if (!this._schemaType.matchPatternFacet(s) && this._validateOnSet()) {
            throw new XmlValueOutOfRangeException("cvc-datatype-valid.1.1", new Object[]{"string", s, QNameHelper.readable(this._schemaType)});
        }
        String original = this._textvalue;
        this._textvalue = s;
        SchemaType[] members2 = this._schemaType.getUnionConstituentTypes();
        if (!$assertionsDisabled && members2 == null) {
            throw new AssertionError();
        }
        boolean pushed = false;
        if (this.has_store()) {
            NamespaceContext.push(new NamespaceContext(this.get_store()));
            pushed = true;
        }
        try {
            boolean validate = true;
            while (validate || !this._validateOnSet()) {
                for (int i = 0; i < members2.length; ++i) {
                    try {
                        XmlAnySimpleType newval = ((SchemaTypeImpl)members2[i]).newValue(s, validate);
                        if (!XmlUnionImpl.check(newval, this._schemaType)) continue;
                        this._value = newval;
                        return;
                    }
                    catch (XmlValueOutOfRangeException e) {
                        continue;
                    }
                    catch (Exception e) {
                        throw new RuntimeException("Troublesome union exception caused by unexpected " + e, e);
                    }
                }
                if (!validate) {
                    break;
                }
                validate = false;
            }
        }
        finally {
            if (pushed) {
                NamespaceContext.pop();
            }
        }
        this._textvalue = original;
        throw new XmlValueOutOfRangeException("cvc-datatype-valid.1.2.3", new Object[]{s, QNameHelper.readable(this._schemaType)});
    }

    protected void set_nil() {
        this._value = null;
        this._textvalue = null;
    }

    protected int get_wscanon_rule() {
        return 1;
    }

    public float floatValue() {
        this.check_dated();
        return this._value == null ? 0.0f : ((SimpleValue)((Object)this._value)).floatValue();
    }

    public double doubleValue() {
        this.check_dated();
        return this._value == null ? 0.0 : ((SimpleValue)((Object)this._value)).doubleValue();
    }

    public BigDecimal bigDecimalValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).bigDecimalValue();
    }

    public BigInteger bigIntegerValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).bigIntegerValue();
    }

    public byte byteValue() {
        this.check_dated();
        return this._value == null ? (byte)0 : ((SimpleValue)((Object)this._value)).byteValue();
    }

    public short shortValue() {
        this.check_dated();
        return this._value == null ? (short)0 : ((SimpleValue)((Object)this._value)).shortValue();
    }

    public int intValue() {
        this.check_dated();
        return this._value == null ? 0 : ((SimpleValue)((Object)this._value)).intValue();
    }

    public long longValue() {
        this.check_dated();
        return this._value == null ? 0L : ((SimpleValue)((Object)this._value)).longValue();
    }

    public byte[] byteArrayValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).byteArrayValue();
    }

    public boolean booleanValue() {
        this.check_dated();
        return this._value == null ? false : ((SimpleValue)((Object)this._value)).booleanValue();
    }

    public Calendar calendarValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).calendarValue();
    }

    public Date dateValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).dateValue();
    }

    public GDate gDateValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).gDateValue();
    }

    public GDuration gDurationValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).gDurationValue();
    }

    public QName qNameValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).qNameValue();
    }

    public List listValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).listValue();
    }

    public List xlistValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).xlistValue();
    }

    public StringEnumAbstractBase enumValue() {
        this.check_dated();
        return this._value == null ? null : ((SimpleValue)((Object)this._value)).enumValue();
    }

    public String stringValue() {
        this.check_dated();
        return this._value == null ? null : this._value.stringValue();
    }

    static boolean lexical_overlap(int source, int target) {
        if (source == target) {
            return true;
        }
        if (source == 2 || target == 2 || source == 12 || target == 12 || source == 6 || target == 6) {
            return true;
        }
        switch (source) {
            case 3: {
                switch (target) {
                    case 7: 
                    case 8: {
                        return true;
                    }
                }
                return false;
            }
            case 4: {
                switch (target) {
                    case 3: 
                    case 5: 
                    case 7: 
                    case 8: 
                    case 9: 
                    case 10: 
                    case 11: 
                    case 13: 
                    case 18: {
                        return true;
                    }
                }
                return false;
            }
            case 5: {
                switch (target) {
                    case 3: 
                    case 4: 
                    case 7: 
                    case 8: 
                    case 9: 
                    case 10: 
                    case 11: 
                    case 18: {
                        return true;
                    }
                }
                return false;
            }
            case 7: 
            case 8: {
                switch (target) {
                    case 3: 
                    case 4: 
                    case 5: 
                    case 7: 
                    case 8: 
                    case 13: {
                        return true;
                    }
                }
                return false;
            }
            case 9: 
            case 10: 
            case 11: 
            case 18: {
                switch (target) {
                    case 4: 
                    case 5: 
                    case 9: 
                    case 10: 
                    case 11: 
                    case 18: {
                        return true;
                    }
                }
                return false;
            }
            case 13: {
                switch (target) {
                    case 4: 
                    case 7: 
                    case 8: {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    private static boolean logical_overlap(SchemaType type2, int javacode) {
        if (!$assertionsDisabled && type2.getSimpleVariety() == 2) {
            throw new AssertionError();
        }
        if (javacode <= 46) {
            if (type2.getSimpleVariety() != 1) {
                return false;
            }
            return type2.getPrimitiveType().getBuiltinTypeCode() == javacode;
        }
        switch (javacode) {
            case 47: {
                if (type2.getSimpleVariety() != 1) {
                    return false;
                }
                switch (type2.getPrimitiveType().getBuiltinTypeCode()) {
                    case 9: 
                    case 10: 
                    case 11: 
                    case 18: 
                    case 20: 
                    case 21: {
                        return true;
                    }
                }
                return false;
            }
            case 48: {
                if (type2.getSimpleVariety() != 1) {
                    return false;
                }
                switch (type2.getPrimitiveType().getBuiltinTypeCode()) {
                    case 14: 
                    case 16: {
                        return true;
                    }
                }
                return false;
            }
            case 49: {
                if (type2.getSimpleVariety() != 1) {
                    return false;
                }
                switch (type2.getPrimitiveType().getBuiltinTypeCode()) {
                    case 14: 
                    case 15: 
                    case 16: 
                    case 17: 
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: {
                        return true;
                    }
                }
                return false;
            }
            case 50: {
                if (type2.getSimpleVariety() != 1) {
                    return false;
                }
                switch (type2.getPrimitiveType().getBuiltinTypeCode()) {
                    case 4: 
                    case 5: {
                        return true;
                    }
                }
                return false;
            }
            case 51: {
                return type2.getSimpleVariety() == 3;
            }
        }
        if (!$assertionsDisabled) {
            throw new AssertionError((Object)"missing case");
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void set_primitive(int typecode, Object val) {
        SchemaType[] members2 = this._schemaType.getUnionConstituentTypes();
        if (!$assertionsDisabled && members2 == null) {
            throw new AssertionError();
        }
        boolean pushed = false;
        if (this.has_store()) {
            NamespaceContext.push(new NamespaceContext(this.get_store()));
            pushed = true;
        }
        try {
            boolean validate = true;
            while (validate || !this._validateOnSet()) {
                for (int i = 0; i < members2.length; ++i) {
                    XmlAnySimpleType newval;
                    if (!XmlUnionImpl.logical_overlap(members2[i], typecode)) continue;
                    try {
                        newval = ((SchemaTypeImpl)members2[i]).newValue(val, validate);
                    }
                    catch (XmlValueOutOfRangeException e) {
                        continue;
                    }
                    catch (Exception e) {
                        if (!$assertionsDisabled) {
                            throw new AssertionError((Object)("Unexpected " + e));
                        }
                        continue;
                    }
                    this._value = newval;
                    this._textvalue = this._value.stringValue();
                    return;
                }
                if (!validate) {
                    break;
                }
                validate = false;
            }
        }
        finally {
            if (pushed) {
                NamespaceContext.pop();
            }
        }
        throw new XmlValueOutOfRangeException("cvc-datatype-valid.1.2.3", new Object[]{val.toString(), QNameHelper.readable(this._schemaType)});
    }

    protected void set_boolean(boolean v) {
        this.set_primitive(3, new Boolean(v));
    }

    protected void set_byte(byte v) {
        this.set_primitive(47, new Byte(v));
    }

    protected void set_short(short v) {
        this.set_primitive(47, new Short(v));
    }

    protected void set_int(int v) {
        this.set_primitive(47, new Integer(v));
    }

    protected void set_long(long v) {
        this.set_primitive(47, new Long(v));
    }

    protected void set_float(float v) {
        this.set_primitive(47, new Float(v));
    }

    protected void set_double(double v) {
        this.set_primitive(47, new Double(v));
    }

    protected void set_ByteArray(byte[] b) {
        this.set_primitive(50, b);
    }

    protected void set_hex(byte[] b) {
        this.set_primitive(50, b);
    }

    protected void set_b64(byte[] b) {
        this.set_primitive(50, b);
    }

    protected void set_BigInteger(BigInteger v) {
        this.set_primitive(47, v);
    }

    protected void set_BigDecimal(BigDecimal v) {
        this.set_primitive(47, v);
    }

    protected void set_QName(QName v) {
        this.set_primitive(7, v);
    }

    protected void set_Calendar(Calendar c) {
        this.set_primitive(49, c);
    }

    protected void set_Date(Date d) {
        this.set_primitive(48, d);
    }

    protected void set_GDate(GDateSpecification d) {
        int btc = d.getBuiltinTypeCode();
        if (btc <= 0) {
            throw new XmlValueOutOfRangeException();
        }
        this.set_primitive(btc, d);
    }

    protected void set_GDuration(GDurationSpecification d) {
        this.set_primitive(13, d);
    }

    protected void set_enum(StringEnumAbstractBase e) {
        this.set_primitive(12, e);
    }

    protected void set_list(List v) {
        this.set_primitive(51, v);
    }

    protected void set_xmlfloat(XmlObject v) {
        this.set_primitive(9, v);
    }

    protected void set_xmldouble(XmlObject v) {
        this.set_primitive(10, v);
    }

    protected void set_xmldecimal(XmlObject v) {
        this.set_primitive(11, v);
    }

    protected void set_xmlduration(XmlObject v) {
        this.set_primitive(13, v);
    }

    protected void set_xmldatetime(XmlObject v) {
        this.set_primitive(14, v);
    }

    protected void set_xmltime(XmlObject v) {
        this.set_primitive(15, v);
    }

    protected void set_xmldate(XmlObject v) {
        this.set_primitive(16, v);
    }

    protected void set_xmlgyearmonth(XmlObject v) {
        this.set_primitive(17, v);
    }

    protected void set_xmlgyear(XmlObject v) {
        this.set_primitive(18, v);
    }

    protected void set_xmlgmonthday(XmlObject v) {
        this.set_primitive(19, v);
    }

    protected void set_xmlgday(XmlObject v) {
        this.set_primitive(20, v);
    }

    protected void set_xmlgmonth(XmlObject v) {
        this.set_primitive(21, v);
    }

    private static boolean check(XmlObject v, SchemaType sType) {
        XmlAnySimpleType[] vals = sType.getEnumerationValues();
        if (vals != null) {
            for (int i = 0; i < vals.length; ++i) {
                if (!vals[i].valueEquals(v)) continue;
                return true;
            }
            return false;
        }
        return true;
    }

    protected boolean equal_to(XmlObject xmlobj) {
        return this._value.valueEquals(xmlobj);
    }

    protected int value_hash_code() {
        return this._value.hashCode();
    }

    protected void validate_simpleval(String lexical, ValidationContext ctx) {
        try {
            this.check_dated();
        }
        catch (Exception e) {
            ctx.invalid("union", new Object[]{"'" + lexical + "' does not match any of the member types for " + QNameHelper.readable(this.schemaType())});
            return;
        }
        if (this._value == null) {
            ctx.invalid("union", new Object[]{"'" + lexical + "' does not match any of the member types for " + QNameHelper.readable(this.schemaType())});
            return;
        }
        ((XmlObjectBase)((Object)this._value)).validate_simpleval(lexical, ctx);
    }

    static {
        $assertionsDisabled = !XmlUnionImpl.class.desiredAssertionStatus();
    }
}

