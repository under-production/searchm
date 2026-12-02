/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.visitor;

import java.util.HashMap;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JMethod;
import org.apache.xmlbeans.impl.jam.JProperty;
import org.apache.xmlbeans.impl.jam.internal.elements.PropertyImpl;
import org.apache.xmlbeans.impl.jam.mutable.MClass;
import org.apache.xmlbeans.impl.jam.visitor.MVisitor;

public class PropertyInitializer
extends MVisitor {
    public void visit(MClass clazz) {
        this.addProperties(clazz, true);
        this.addProperties(clazz, false);
    }

    private void addProperties(MClass clazz, boolean declared) {
        JMethod[] methods2 = declared ? clazz.getDeclaredMethods() : clazz.getMethods();
        HashMap<String, JProperty> name2prop = new HashMap<String, JProperty>();
        for (int i = 0; i < methods2.length; ++i) {
            JProperty prop;
            String name = methods2[i].getSimpleName();
            if (name.startsWith("get") && name.length() > 3 || name.startsWith("is") && name.length() > 2) {
                JClass typ = methods2[i].getReturnType();
                if (typ == null || methods2[i].getParameters().length > 0) continue;
                prop = (JProperty)name2prop.get(name = name.startsWith("get") ? name.substring(3) : name.substring(2));
                if (prop == null) {
                    prop = declared ? clazz.addNewDeclaredProperty(name, methods2[i], null) : clazz.addNewProperty(name, methods2[i], null);
                    name2prop.put(name, prop);
                } else if (((Object)typ).equals(prop.getType())) {
                    ((PropertyImpl)prop).setGetter(methods2[i]);
                }
            }
            if (!name.startsWith("set") || name.length() <= 3 || methods2[i].getParameters().length != 1) continue;
            JClass type2 = methods2[i].getParameters()[0].getType();
            prop = (JProperty)name2prop.get(name = name.substring(3));
            if (prop == null) {
                prop = declared ? clazz.addNewDeclaredProperty(name, null, methods2[i]) : clazz.addNewProperty(name, null, methods2[i]);
                name2prop.put(name, prop);
                continue;
            }
            if (!((Object)type2).equals(prop.getType())) continue;
            ((PropertyImpl)prop).setSetter(methods2[i]);
        }
    }
}

