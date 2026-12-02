/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.msv.datatype.xsd.XSDatatype
 */
package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.XSDatatype;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.datatype.DatatypeElementFactory;

class NamedTypeResolver {
    protected Map complexTypeMap = new HashMap();
    protected Map simpleTypeMap = new HashMap();
    protected Map typedElementMap = new HashMap();
    protected Map elementFactoryMap = new HashMap();
    protected DocumentFactory documentFactory;

    NamedTypeResolver(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    void registerComplexType(QName type2, DocumentFactory factory) {
        this.complexTypeMap.put(type2, factory);
    }

    void registerSimpleType(QName type2, XSDatatype datatype) {
        this.simpleTypeMap.put(type2, datatype);
    }

    void registerTypedElement(Element element, QName type2, DocumentFactory parentFactory) {
        this.typedElementMap.put(element, type2);
        this.elementFactoryMap.put(element, parentFactory);
    }

    void resolveElementTypes() {
        Iterator iterator2 = this.typedElementMap.keySet().iterator();
        while (iterator2.hasNext()) {
            Element element = (Element)iterator2.next();
            QName elementQName = this.getQNameOfSchemaElement(element);
            QName type2 = (QName)this.typedElementMap.get(element);
            if (this.complexTypeMap.containsKey(type2)) {
                DocumentFactory factory = (DocumentFactory)this.complexTypeMap.get(type2);
                elementQName.setDocumentFactory(factory);
                continue;
            }
            if (!this.simpleTypeMap.containsKey(type2)) continue;
            XSDatatype datatype = (XSDatatype)this.simpleTypeMap.get(type2);
            DocumentFactory factory = (DocumentFactory)this.elementFactoryMap.get(element);
            if (!(factory instanceof DatatypeElementFactory)) continue;
            ((DatatypeElementFactory)factory).setChildElementXSDatatype(elementQName, datatype);
        }
    }

    void resolveNamedTypes() {
        this.resolveElementTypes();
    }

    private QName getQNameOfSchemaElement(Element element) {
        String name = element.attributeValue("name");
        return this.getQName(name);
    }

    private QName getQName(String name) {
        return this.documentFactory.createQName(name);
    }
}

