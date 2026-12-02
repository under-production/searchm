/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.schema;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaLocalAttribute;

public class SchemaAttributeModelImpl
implements SchemaAttributeModel {
    private Map attrMap = new LinkedHashMap();
    private QNameSet wcSet;
    private int wcProcess;
    private static final SchemaLocalAttribute[] EMPTY_SLA_ARRAY = new SchemaLocalAttribute[0];

    public SchemaAttributeModelImpl() {
        this.wcSet = null;
        this.wcProcess = 0;
    }

    public SchemaAttributeModelImpl(SchemaAttributeModel sam2) {
        if (sam2 == null) {
            this.wcSet = null;
            this.wcProcess = 0;
        } else {
            SchemaLocalAttribute[] attrs = sam2.getAttributes();
            for (int i = 0; i < attrs.length; ++i) {
                this.attrMap.put(attrs[i].getName(), attrs[i]);
            }
            if (sam2.getWildcardProcess() != 0) {
                this.wcSet = sam2.getWildcardSet();
                this.wcProcess = sam2.getWildcardProcess();
            }
        }
    }

    public SchemaLocalAttribute[] getAttributes() {
        return this.attrMap.values().toArray(EMPTY_SLA_ARRAY);
    }

    public SchemaLocalAttribute getAttribute(QName name) {
        return (SchemaLocalAttribute)this.attrMap.get(name);
    }

    public void addAttribute(SchemaLocalAttribute attruse) {
        this.attrMap.put(attruse.getName(), attruse);
    }

    public void removeProhibitedAttribute(QName name) {
        this.attrMap.remove(name);
    }

    public QNameSet getWildcardSet() {
        return this.wcSet == null ? QNameSet.EMPTY : this.wcSet;
    }

    public void setWildcardSet(QNameSet set) {
        this.wcSet = set;
    }

    public int getWildcardProcess() {
        return this.wcProcess;
    }

    public void setWildcardProcess(int proc) {
        this.wcProcess = proc;
    }
}

