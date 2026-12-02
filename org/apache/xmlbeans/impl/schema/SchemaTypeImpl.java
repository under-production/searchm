/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.schema;

import java.lang.reflect.Constructor;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.InterfaceExtension;
import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.QNameSetBuilder;
import org.apache.xmlbeans.SchemaAnnotation;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaComponent;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaStringEnumEntry;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeElementSequencer;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem;
import org.apache.xmlbeans.impl.schema.SchemaContainer;
import org.apache.xmlbeans.impl.schema.SchemaLocalElementImpl;
import org.apache.xmlbeans.impl.schema.SchemaPropertyImpl;
import org.apache.xmlbeans.impl.schema.SchemaTypeVisitorImpl;
import org.apache.xmlbeans.impl.schema.StscState;
import org.apache.xmlbeans.impl.schema.XmlValueRef;
import org.apache.xmlbeans.impl.values.StringEnumValue;
import org.apache.xmlbeans.impl.values.TypeStoreUser;
import org.apache.xmlbeans.impl.values.TypeStoreUserFactory;
import org.apache.xmlbeans.impl.values.XmlAnySimpleTypeImpl;
import org.apache.xmlbeans.impl.values.XmlAnySimpleTypeRestriction;
import org.apache.xmlbeans.impl.values.XmlAnyTypeImpl;
import org.apache.xmlbeans.impl.values.XmlAnyUriImpl;
import org.apache.xmlbeans.impl.values.XmlAnyUriRestriction;
import org.apache.xmlbeans.impl.values.XmlBase64BinaryImpl;
import org.apache.xmlbeans.impl.values.XmlBase64BinaryRestriction;
import org.apache.xmlbeans.impl.values.XmlBooleanImpl;
import org.apache.xmlbeans.impl.values.XmlBooleanRestriction;
import org.apache.xmlbeans.impl.values.XmlByteImpl;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.values.XmlDateImpl;
import org.apache.xmlbeans.impl.values.XmlDateTimeImpl;
import org.apache.xmlbeans.impl.values.XmlDecimalImpl;
import org.apache.xmlbeans.impl.values.XmlDecimalRestriction;
import org.apache.xmlbeans.impl.values.XmlDoubleImpl;
import org.apache.xmlbeans.impl.values.XmlDoubleRestriction;
import org.apache.xmlbeans.impl.values.XmlDurationImpl;
import org.apache.xmlbeans.impl.values.XmlEntitiesImpl;
import org.apache.xmlbeans.impl.values.XmlEntityImpl;
import org.apache.xmlbeans.impl.values.XmlFloatImpl;
import org.apache.xmlbeans.impl.values.XmlFloatRestriction;
import org.apache.xmlbeans.impl.values.XmlGDayImpl;
import org.apache.xmlbeans.impl.values.XmlGMonthDayImpl;
import org.apache.xmlbeans.impl.values.XmlGMonthImpl;
import org.apache.xmlbeans.impl.values.XmlGYearImpl;
import org.apache.xmlbeans.impl.values.XmlGYearMonthImpl;
import org.apache.xmlbeans.impl.values.XmlHexBinaryImpl;
import org.apache.xmlbeans.impl.values.XmlHexBinaryRestriction;
import org.apache.xmlbeans.impl.values.XmlIdImpl;
import org.apache.xmlbeans.impl.values.XmlIdRefImpl;
import org.apache.xmlbeans.impl.values.XmlIdRefsImpl;
import org.apache.xmlbeans.impl.values.XmlIntImpl;
import org.apache.xmlbeans.impl.values.XmlIntRestriction;
import org.apache.xmlbeans.impl.values.XmlIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlIntegerRestriction;
import org.apache.xmlbeans.impl.values.XmlLanguageImpl;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.values.XmlLongImpl;
import org.apache.xmlbeans.impl.values.XmlLongRestriction;
import org.apache.xmlbeans.impl.values.XmlNCNameImpl;
import org.apache.xmlbeans.impl.values.XmlNameImpl;
import org.apache.xmlbeans.impl.values.XmlNegativeIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlNmTokenImpl;
import org.apache.xmlbeans.impl.values.XmlNmTokensImpl;
import org.apache.xmlbeans.impl.values.XmlNonNegativeIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlNonPositiveIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlNormalizedStringImpl;
import org.apache.xmlbeans.impl.values.XmlNotationImpl;
import org.apache.xmlbeans.impl.values.XmlNotationRestriction;
import org.apache.xmlbeans.impl.values.XmlObjectBase;
import org.apache.xmlbeans.impl.values.XmlPositiveIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlQNameImpl;
import org.apache.xmlbeans.impl.values.XmlQNameRestriction;
import org.apache.xmlbeans.impl.values.XmlShortImpl;
import org.apache.xmlbeans.impl.values.XmlStringEnumeration;
import org.apache.xmlbeans.impl.values.XmlStringImpl;
import org.apache.xmlbeans.impl.values.XmlStringRestriction;
import org.apache.xmlbeans.impl.values.XmlTimeImpl;
import org.apache.xmlbeans.impl.values.XmlTokenImpl;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;
import org.apache.xmlbeans.impl.values.XmlUnsignedByteImpl;
import org.apache.xmlbeans.impl.values.XmlUnsignedIntImpl;
import org.apache.xmlbeans.impl.values.XmlUnsignedLongImpl;
import org.apache.xmlbeans.impl.values.XmlUnsignedShortImpl;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;

public final class SchemaTypeImpl
implements SchemaType,
TypeStoreUserFactory {
    private QName _name;
    private SchemaAnnotation _annotation;
    private int _resolvePhase;
    private static final int UNRESOLVED = 0;
    private static final int RESOLVING_SGS = 1;
    private static final int RESOLVED_SGS = 2;
    private static final int RESOLVING = 3;
    private static final int RESOLVED = 4;
    private static final int JAVAIZING = 5;
    private static final int JAVAIZED = 6;
    private SchemaType.Ref _outerSchemaTypeRef;
    private volatile SchemaComponent.Ref _containerFieldRef;
    private volatile SchemaField _containerField;
    private volatile int _containerFieldCode;
    private volatile int _containerFieldIndex;
    private volatile QName[] _groupReferenceContext;
    private SchemaType.Ref[] _anonymousTyperefs;
    private boolean _isDocumentType;
    private boolean _isAttributeType;
    private boolean _isCompiled;
    private String _shortJavaName;
    private String _fullJavaName;
    private String _shortJavaImplName;
    private String _fullJavaImplName;
    private InterfaceExtension[] _interfaces;
    private PrePostExtension _prepost;
    private volatile Class _javaClass;
    private volatile Class _javaEnumClass;
    private volatile Class _javaImplClass;
    private volatile Constructor _javaImplConstructor;
    private volatile Constructor _javaImplConstructor2;
    private volatile boolean _implNotAvailable;
    private volatile Object _userData;
    private final Object[] _ctrArgs = new Object[]{this};
    private SchemaContainer _container;
    private String _filename;
    private SchemaParticle _contentModel;
    private volatile SchemaLocalElement[] _localElts;
    private volatile Map _eltToIndexMap;
    private volatile Map _attrToIndexMap;
    private Map _propertyModelByElementName;
    private Map _propertyModelByAttributeName;
    private boolean _hasAllContent;
    private boolean _orderSensitive;
    private QNameSet _typedWildcardElements;
    private QNameSet _typedWildcardAttributes;
    private boolean _hasWildcardElements;
    private boolean _hasWildcardAttributes;
    private Set _validSubstitutions = Collections.EMPTY_SET;
    private int _complexTypeVariety;
    private SchemaAttributeModel _attributeModel;
    private int _builtinTypeCode;
    private int _simpleTypeVariety;
    private boolean _isSimpleType;
    private SchemaType.Ref _baseTyperef;
    private int _baseDepth;
    private int _derivationType;
    private SchemaType.Ref _contentBasedOnTyperef;
    private XmlValueRef[] _facetArray;
    private boolean[] _fixedFacetArray;
    private int _ordered;
    private boolean _isFinite;
    private boolean _isBounded;
    private boolean _isNumeric;
    private boolean _abs;
    private boolean _finalExt;
    private boolean _finalRest;
    private boolean _finalList;
    private boolean _finalUnion;
    private boolean _blockExt;
    private boolean _blockRest;
    private int _whiteSpaceRule;
    private boolean _hasPatterns;
    private RegularExpression[] _patterns;
    private XmlValueRef[] _enumerationValues;
    private SchemaType.Ref _baseEnumTyperef;
    private boolean _stringEnumEnsured;
    private volatile Map _lookupStringEnum;
    private volatile List _listOfStringEnum;
    private volatile Map _lookupStringEnumEntry;
    private SchemaStringEnumEntry[] _stringEnumEntries;
    private SchemaType.Ref _listItemTyperef;
    private boolean _isUnionOfLists;
    private SchemaType.Ref[] _unionMemberTyperefs;
    private int _anonymousUnionMemberOrdinal;
    private volatile SchemaType[] _unionConstituentTypes;
    private volatile SchemaType[] _unionSubTypes;
    private volatile SchemaType _unionCommonBaseType;
    private SchemaType.Ref _primitiveTypeRef;
    private int _decimalSize;
    private volatile boolean _unloaded;
    private QName _sg;
    private List _sgMembers = new ArrayList();
    private static final SchemaProperty[] NO_PROPERTIES;
    private XmlObject _parseObject;
    private String _parseTNS;
    private String _elemFormDefault;
    private String _attFormDefault;
    private boolean _chameleon;
    private boolean _redefinition;
    private SchemaType.Ref _selfref = new SchemaType.Ref(this);
    static final /* synthetic */ boolean $assertionsDisabled;

    public boolean isUnloaded() {
        return this._unloaded;
    }

    public void finishLoading() {
        this._unloaded = false;
    }

    SchemaTypeImpl(SchemaContainer container) {
        this._container = container;
    }

    SchemaTypeImpl(SchemaContainer container, boolean unloaded) {
        this._container = container;
        this._unloaded = unloaded;
        if (unloaded) {
            this.finishQuick();
        }
    }

    public boolean isSGResolved() {
        return this._resolvePhase >= 2;
    }

    public boolean isSGResolving() {
        return this._resolvePhase >= 1;
    }

    public boolean isResolved() {
        return this._resolvePhase >= 4;
    }

    public boolean isResolving() {
        return this._resolvePhase == 3;
    }

    public boolean isUnjavaized() {
        return this._resolvePhase < 6;
    }

    public boolean isJavaized() {
        return this._resolvePhase == 6;
    }

    public void startResolvingSGs() {
        if (this._resolvePhase != 0) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 1;
    }

    public void finishResolvingSGs() {
        if (this._resolvePhase != 1) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 2;
    }

    public void startResolving() {
        if (this._isDocumentType && this._resolvePhase != 2 || !this._isDocumentType && this._resolvePhase != 0) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 3;
    }

    public void finishResolving() {
        if (this._resolvePhase != 3) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 4;
    }

    public void startJavaizing() {
        if (this._resolvePhase != 4) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 5;
    }

    public void finishJavaizing() {
        if (this._resolvePhase != 5) {
            throw new IllegalStateException();
        }
        this._resolvePhase = 6;
    }

    private void finishQuick() {
        this._resolvePhase = 6;
    }

    private void assertUnresolved() {
        if (this._resolvePhase != 0 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    private void assertSGResolving() {
        if (this._resolvePhase != 1 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    private void assertSGResolved() {
        if (this._resolvePhase != 2 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    private void assertResolving() {
        if (this._resolvePhase != 3 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    private void assertResolved() {
        if (this._resolvePhase != 4 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    private void assertJavaizing() {
        if (this._resolvePhase != 5 && !this._unloaded) {
            throw new IllegalStateException();
        }
    }

    public QName getName() {
        return this._name;
    }

    public void setName(QName name) {
        this.assertUnresolved();
        this._name = name;
    }

    public String getSourceName() {
        if (this._filename != null) {
            return this._filename;
        }
        if (this.getOuterType() != null) {
            return this.getOuterType().getSourceName();
        }
        SchemaField field = this.getContainerField();
        if (field != null) {
            if (field instanceof SchemaGlobalElement) {
                return ((SchemaGlobalElement)field).getSourceName();
            }
            if (field instanceof SchemaGlobalAttribute) {
                return ((SchemaGlobalAttribute)field).getSourceName();
            }
        }
        return null;
    }

    public void setFilename(String filename) {
        this.assertUnresolved();
        this._filename = filename;
    }

    public int getComponentType() {
        return 0;
    }

    public boolean isAnonymousType() {
        return this._name == null;
    }

    public boolean isDocumentType() {
        return this._isDocumentType;
    }

    public boolean isAttributeType() {
        return this._isAttributeType;
    }

    public QName getDocumentElementName() {
        SchemaParticle sp;
        if (this._isDocumentType && (sp = this.getContentModel()) != null) {
            return sp.getName();
        }
        return null;
    }

    public QName getAttributeTypeAttributeName() {
        SchemaLocalAttribute[] slaArray;
        SchemaAttributeModel sam2;
        if (this._isAttributeType && (sam2 = this.getAttributeModel()) != null && (slaArray = sam2.getAttributes()) != null && slaArray.length > 0) {
            SchemaLocalAttribute sla = slaArray[0];
            return sla.getName();
        }
        return null;
    }

    public void setAnnotation(SchemaAnnotation ann) {
        this.assertUnresolved();
        this._annotation = ann;
    }

    public SchemaAnnotation getAnnotation() {
        return this._annotation;
    }

    public void setDocumentType(boolean isDocument) {
        this.assertUnresolved();
        this._isDocumentType = isDocument;
    }

    public void setAttributeType(boolean isAttribute) {
        this.assertUnresolved();
        this._isAttributeType = isAttribute;
    }

    public int getContentType() {
        return this._complexTypeVariety;
    }

    public void setComplexTypeVariety(int complexTypeVariety) {
        this.assertResolving();
        this._complexTypeVariety = complexTypeVariety;
    }

    public SchemaTypeElementSequencer getElementSequencer() {
        if (this._complexTypeVariety == 0) {
            return new SequencerImpl(null);
        }
        return new SequencerImpl(new SchemaTypeVisitorImpl(this._contentModel));
    }

    void setAbstractFinal(boolean abs, boolean finalExt, boolean finalRest, boolean finalList, boolean finalUnion) {
        this.assertResolving();
        this._abs = abs;
        this._finalExt = finalExt;
        this._finalRest = finalRest;
        this._finalList = finalList;
        this._finalUnion = finalUnion;
    }

    void setSimpleFinal(boolean finalRest, boolean finalList, boolean finalUnion) {
        this.assertResolving();
        this._finalRest = finalRest;
        this._finalList = finalList;
        this._finalUnion = finalUnion;
    }

    void setBlock(boolean blockExt, boolean blockRest) {
        this.assertResolving();
        this._blockExt = blockExt;
        this._blockRest = blockRest;
    }

    public boolean blockRestriction() {
        return this._blockRest;
    }

    public boolean blockExtension() {
        return this._blockExt;
    }

    public boolean isAbstract() {
        return this._abs;
    }

    public boolean finalExtension() {
        return this._finalExt;
    }

    public boolean finalRestriction() {
        return this._finalRest;
    }

    public boolean finalList() {
        return this._finalList;
    }

    public boolean finalUnion() {
        return this._finalUnion;
    }

    public synchronized SchemaField getContainerField() {
        if (this._containerFieldCode != -1) {
            SchemaType outer = this.getOuterType();
            this._containerField = this._containerFieldCode == 0 ? (this._containerFieldRef == null ? null : (SchemaField)((Object)this._containerFieldRef.getComponent())) : (this._containerFieldCode == 1 ? outer.getAttributeModel().getAttributes()[this._containerFieldIndex] : ((SchemaTypeImpl)outer).getLocalElementByIndex(this._containerFieldIndex));
            this._containerFieldCode = -1;
        }
        return this._containerField;
    }

    public void setContainerField(SchemaField field) {
        this.assertUnresolved();
        this._containerField = field;
        this._containerFieldCode = -1;
    }

    public void setContainerFieldRef(SchemaComponent.Ref ref) {
        this.assertUnresolved();
        this._containerFieldRef = ref;
        this._containerFieldCode = 0;
    }

    public void setContainerFieldIndex(short code, int index) {
        this.assertUnresolved();
        this._containerFieldCode = code;
        this._containerFieldIndex = index;
    }

    void setGroupReferenceContext(QName[] groupNames) {
        this.assertUnresolved();
        this._groupReferenceContext = groupNames;
    }

    QName[] getGroupReferenceContext() {
        return this._groupReferenceContext;
    }

    public SchemaType getOuterType() {
        return this._outerSchemaTypeRef == null ? null : this._outerSchemaTypeRef.get();
    }

    public void setOuterSchemaTypeRef(SchemaType.Ref typeref) {
        this.assertUnresolved();
        this._outerSchemaTypeRef = typeref;
    }

    public boolean isCompiled() {
        return this._isCompiled;
    }

    public void setCompiled(boolean f) {
        this.assertJavaizing();
        this._isCompiled = f;
    }

    public boolean isSkippedAnonymousType() {
        return this._outerSchemaTypeRef.get().getBaseType() == this || this._outerSchemaTypeRef.get().getContentBasedOnType() == this;
    }

    public String getShortJavaName() {
        return this._shortJavaName;
    }

    public void setShortJavaName(String name) {
        this.assertResolved();
        this._shortJavaName = name;
        SchemaType outer = this._outerSchemaTypeRef.get();
        while (outer.getFullJavaName() == null) {
            outer = outer.getOuterType();
        }
        this._fullJavaName = outer.getFullJavaName() + "$" + this._shortJavaName;
    }

    public String getFullJavaName() {
        return this._fullJavaName;
    }

    public void setFullJavaName(String name) {
        this.assertResolved();
        this._fullJavaName = name;
        int index = Math.max(this._fullJavaName.lastIndexOf(36), this._fullJavaName.lastIndexOf(46)) + 1;
        this._shortJavaName = this._fullJavaName.substring(index);
    }

    public void setShortJavaImplName(String name) {
        this.assertResolved();
        this._shortJavaImplName = name;
        SchemaType outer = this._outerSchemaTypeRef.get();
        while (outer.getFullJavaImplName() == null) {
            outer = outer.getOuterType();
        }
        this._fullJavaImplName = outer.getFullJavaImplName() + "$" + this._shortJavaImplName;
    }

    public void setFullJavaImplName(String name) {
        this.assertResolved();
        this._fullJavaImplName = name;
        int index = Math.max(this._fullJavaImplName.lastIndexOf(36), this._fullJavaImplName.lastIndexOf(46)) + 1;
        this._shortJavaImplName = this._fullJavaImplName.substring(index);
    }

    public String getFullJavaImplName() {
        return this._fullJavaImplName;
    }

    public String getShortJavaImplName() {
        return this._shortJavaImplName;
    }

    public void setInterfaceExtensions(InterfaceExtension[] interfaces) {
        this.assertResolved();
        this._interfaces = interfaces;
    }

    public InterfaceExtension[] getInterfaceExtensions() {
        return this._interfaces;
    }

    public void setPrePostExtension(PrePostExtension prepost) {
        this.assertResolved();
        this._prepost = prepost;
    }

    public PrePostExtension getPrePostExtension() {
        return this._prepost;
    }

    public Object getUserData() {
        return this._userData;
    }

    public void setUserData(Object data2) {
        this._userData = data2;
    }

    SchemaContainer getContainer() {
        return this._container;
    }

    void setContainer(SchemaContainer container) {
        this._container = container;
    }

    public SchemaTypeSystem getTypeSystem() {
        return this._container.getTypeSystem();
    }

    public SchemaParticle getContentModel() {
        return this._contentModel;
    }

    private static void buildEltList(List eltList, SchemaParticle contentModel) {
        if (contentModel == null) {
            return;
        }
        switch (contentModel.getParticleType()) {
            case 4: {
                eltList.add(contentModel);
                return;
            }
            case 1: 
            case 2: 
            case 3: {
                for (int i = 0; i < contentModel.countOfParticleChild(); ++i) {
                    SchemaTypeImpl.buildEltList(eltList, contentModel.getParticleChild(i));
                }
                return;
            }
        }
    }

    private void buildLocalElts() {
        ArrayList eltList = new ArrayList();
        SchemaTypeImpl.buildEltList(eltList, this._contentModel);
        this._localElts = eltList.toArray(new SchemaLocalElement[eltList.size()]);
    }

    public SchemaLocalElement getLocalElementByIndex(int i) {
        SchemaLocalElement[] elts = this._localElts;
        if (elts == null) {
            this.buildLocalElts();
            elts = this._localElts;
        }
        return elts[i];
    }

    public int getIndexForLocalElement(SchemaLocalElement elt) {
        HashMap<SchemaLocalElement, Integer> localEltMap = this._eltToIndexMap;
        if (localEltMap == null) {
            if (this._localElts == null) {
                this.buildLocalElts();
            }
            localEltMap = new HashMap<SchemaLocalElement, Integer>();
            for (int i = 0; i < this._localElts.length; ++i) {
                localEltMap.put(this._localElts[i], new Integer(i));
            }
            this._eltToIndexMap = localEltMap;
        }
        return (Integer)localEltMap.get(elt);
    }

    public int getIndexForLocalAttribute(SchemaLocalAttribute attr) {
        HashMap<SchemaLocalAttribute, Integer> localAttrMap = this._attrToIndexMap;
        if (localAttrMap == null) {
            localAttrMap = new HashMap<SchemaLocalAttribute, Integer>();
            SchemaLocalAttribute[] attrs = this._attributeModel.getAttributes();
            for (int i = 0; i < attrs.length; ++i) {
                localAttrMap.put(attrs[i], new Integer(i));
            }
            this._attrToIndexMap = localAttrMap;
        }
        return (Integer)localAttrMap.get(attr);
    }

    public SchemaAttributeModel getAttributeModel() {
        return this._attributeModel;
    }

    public SchemaProperty[] getProperties() {
        if (this._propertyModelByElementName == null) {
            return this.getAttributeProperties();
        }
        if (this._propertyModelByAttributeName == null) {
            return this.getElementProperties();
        }
        ArrayList list = new ArrayList();
        list.addAll(this._propertyModelByElementName.values());
        list.addAll(this._propertyModelByAttributeName.values());
        return list.toArray(new SchemaProperty[list.size()]);
    }

    public SchemaProperty[] getDerivedProperties() {
        SchemaType baseType = this.getBaseType();
        if (baseType == null) {
            return this.getProperties();
        }
        ArrayList results = new ArrayList();
        if (this._propertyModelByElementName != null) {
            results.addAll(this._propertyModelByElementName.values());
        }
        if (this._propertyModelByAttributeName != null) {
            results.addAll(this._propertyModelByAttributeName.values());
        }
        Iterator it = results.iterator();
        while (it.hasNext()) {
            SchemaProperty prop = (SchemaProperty)it.next();
            SchemaProperty baseProp = prop.isAttribute() ? baseType.getAttributeProperty(prop.getName()) : baseType.getElementProperty(prop.getName());
            if (baseProp == null || !SchemaTypeImpl.eq(prop.getMinOccurs(), baseProp.getMinOccurs()) || !SchemaTypeImpl.eq(prop.getMaxOccurs(), baseProp.getMaxOccurs()) || prop.hasNillable() != baseProp.hasNillable() || !SchemaTypeImpl.eq(prop.getDefaultText(), baseProp.getDefaultText())) continue;
            it.remove();
        }
        return results.toArray(new SchemaProperty[results.size()]);
    }

    private static boolean eq(BigInteger a, BigInteger b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return a.equals(b);
    }

    private static boolean eq(String a, String b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return a.equals(b);
    }

    public SchemaProperty[] getElementProperties() {
        if (this._propertyModelByElementName == null) {
            return NO_PROPERTIES;
        }
        return this._propertyModelByElementName.values().toArray(new SchemaProperty[this._propertyModelByElementName.size()]);
    }

    public SchemaProperty[] getAttributeProperties() {
        if (this._propertyModelByAttributeName == null) {
            return NO_PROPERTIES;
        }
        return this._propertyModelByAttributeName.values().toArray(new SchemaProperty[this._propertyModelByAttributeName.size()]);
    }

    public SchemaProperty getElementProperty(QName eltName) {
        return this._propertyModelByElementName == null ? null : (SchemaProperty)this._propertyModelByElementName.get(eltName);
    }

    public SchemaProperty getAttributeProperty(QName attrName) {
        return this._propertyModelByAttributeName == null ? null : (SchemaProperty)this._propertyModelByAttributeName.get(attrName);
    }

    public boolean hasAllContent() {
        return this._hasAllContent;
    }

    public boolean isOrderSensitive() {
        return this._orderSensitive;
    }

    public void setOrderSensitive(boolean sensitive) {
        this.assertJavaizing();
        this._orderSensitive = sensitive;
    }

    public void setContentModel(SchemaParticle contentModel, SchemaAttributeModel attrModel, Map propertyModelByElementName, Map propertyModelByAttributeName, boolean isAll) {
        this.assertResolving();
        this._contentModel = contentModel;
        this._attributeModel = attrModel;
        this._propertyModelByElementName = propertyModelByElementName;
        this._propertyModelByAttributeName = propertyModelByAttributeName;
        this._hasAllContent = isAll;
        if (this._propertyModelByElementName != null) {
            this._validSubstitutions = new LinkedHashSet();
            Collection eltProps = this._propertyModelByElementName.values();
            Iterator it = eltProps.iterator();
            while (it.hasNext()) {
                SchemaProperty prop = (SchemaProperty)it.next();
                QName[] names = prop.acceptedNames();
                for (int i = 0; i < names.length; ++i) {
                    if (this._propertyModelByElementName.containsKey(names[i])) continue;
                    this._validSubstitutions.add(names[i]);
                }
            }
        }
    }

    private boolean containsElements() {
        return this.getContentType() == 3 || this.getContentType() == 4;
    }

    public boolean hasAttributeWildcards() {
        return this._hasWildcardAttributes;
    }

    public boolean hasElementWildcards() {
        return this._hasWildcardElements;
    }

    public boolean isValidSubstitution(QName name) {
        return this._validSubstitutions.contains(name);
    }

    public SchemaType getElementType(QName eltName, QName xsiType, SchemaTypeLoader wildcardTypeLoader) {
        SchemaType itype;
        if (this.isSimpleType() || !this.containsElements() || this.isNoType()) {
            return BuiltinSchemaTypeSystem.ST_NO_TYPE;
        }
        SchemaType type2 = null;
        SchemaProperty prop = (SchemaProperty)this._propertyModelByElementName.get(eltName);
        if (prop != null) {
            type2 = prop.getType();
        } else {
            if (wildcardTypeLoader == null) {
                return BuiltinSchemaTypeSystem.ST_NO_TYPE;
            }
            if (this._typedWildcardElements.contains(eltName) || this._validSubstitutions.contains(eltName)) {
                SchemaGlobalElement elt = wildcardTypeLoader.findElement(eltName);
                if (elt == null) {
                    return BuiltinSchemaTypeSystem.ST_NO_TYPE;
                }
                type2 = elt.getType();
            } else if (type2 == null) {
                return BuiltinSchemaTypeSystem.ST_NO_TYPE;
            }
        }
        if (xsiType != null && wildcardTypeLoader != null && (itype = wildcardTypeLoader.findType(xsiType)) != null && type2.isAssignableFrom(itype)) {
            return itype;
        }
        return type2;
    }

    public SchemaType getAttributeType(QName attrName, SchemaTypeLoader wildcardTypeLoader) {
        if (this.isSimpleType() || this.isNoType()) {
            return BuiltinSchemaTypeSystem.ST_NO_TYPE;
        }
        if (this.isURType()) {
            return BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        SchemaProperty prop = (SchemaProperty)this._propertyModelByAttributeName.get(attrName);
        if (prop != null) {
            return prop.getType();
        }
        if (!this._typedWildcardAttributes.contains(attrName) || wildcardTypeLoader == null) {
            return BuiltinSchemaTypeSystem.ST_NO_TYPE;
        }
        SchemaGlobalAttribute attr = wildcardTypeLoader.findAttribute(attrName);
        if (attr == null) {
            return BuiltinSchemaTypeSystem.ST_NO_TYPE;
        }
        return attr.getType();
    }

    public XmlObject createElementType(QName eltName, QName xsiType, SchemaTypeLoader wildcardTypeLoader) {
        SchemaType type2 = null;
        SchemaProperty prop = null;
        if (this.isSimpleType() || !this.containsElements() || this.isNoType()) {
            type2 = BuiltinSchemaTypeSystem.ST_NO_TYPE;
        } else {
            SchemaType itype;
            prop = (SchemaProperty)this._propertyModelByElementName.get(eltName);
            if (prop != null) {
                type2 = prop.getType();
            } else if (this._typedWildcardElements.contains(eltName) || this._validSubstitutions.contains(eltName)) {
                SchemaGlobalElement elt = wildcardTypeLoader.findElement(eltName);
                if (elt != null) {
                    type2 = elt.getType();
                    SchemaType docType = wildcardTypeLoader.findDocumentType(eltName);
                    if (docType != null) {
                        prop = docType.getElementProperty(eltName);
                    }
                } else {
                    type2 = BuiltinSchemaTypeSystem.ST_NO_TYPE;
                }
            } else if (type2 == null) {
                type2 = BuiltinSchemaTypeSystem.ST_NO_TYPE;
            }
            if (xsiType != null && (itype = wildcardTypeLoader.findType(xsiType)) != null && type2.isAssignableFrom(itype)) {
                type2 = itype;
            }
        }
        if (type2 != null) {
            return type2.createUnattachedNode(prop);
        }
        return null;
    }

    public XmlObject createAttributeType(QName attrName, SchemaTypeLoader wildcardTypeLoader) {
        SchemaGlobalAttribute attr;
        SchemaTypeImpl type2 = null;
        SchemaProperty prop = null;
        type2 = this.isSimpleType() || this.isNoType() ? BuiltinSchemaTypeSystem.ST_NO_TYPE : (this.isURType() ? BuiltinSchemaTypeSystem.ST_ANY_SIMPLE : ((prop = (SchemaProperty)this._propertyModelByAttributeName.get(attrName)) != null ? (SchemaTypeImpl)prop.getType() : (!this._typedWildcardAttributes.contains(attrName) ? BuiltinSchemaTypeSystem.ST_NO_TYPE : ((attr = wildcardTypeLoader.findAttribute(attrName)) != null ? (SchemaTypeImpl)attr.getType() : BuiltinSchemaTypeSystem.ST_NO_TYPE))));
        if (type2 != null) {
            return type2.createUnattachedNode(prop);
        }
        return null;
    }

    public void setWildcardSummary(QNameSet elementSet, boolean haswcElt, QNameSet attributeSet, boolean haswcAtt) {
        this.assertResolving();
        this._typedWildcardElements = elementSet;
        this._hasWildcardElements = haswcElt;
        this._typedWildcardAttributes = attributeSet;
        this._hasWildcardAttributes = haswcAtt;
    }

    public SchemaType[] getAnonymousTypes() {
        SchemaType[] result = new SchemaType[this._anonymousTyperefs.length];
        for (int i = 0; i < result.length; ++i) {
            result[i] = this._anonymousTyperefs[i].get();
        }
        return result;
    }

    public void setAnonymousTypeRefs(SchemaType.Ref[] anonymousTyperefs) {
        this._anonymousTyperefs = anonymousTyperefs;
    }

    private static SchemaType[] staCopy(SchemaType[] a) {
        if (a == null) {
            return null;
        }
        SchemaType[] result = new SchemaType[a.length];
        System.arraycopy(a, 0, result, 0, a.length);
        return result;
    }

    private static boolean[] boaCopy(boolean[] a) {
        if (a == null) {
            return null;
        }
        boolean[] result = new boolean[a.length];
        System.arraycopy(a, 0, result, 0, a.length);
        return result;
    }

    public void setSimpleTypeVariety(int variety) {
        this.assertResolving();
        this._simpleTypeVariety = variety;
    }

    public int getSimpleVariety() {
        return this._simpleTypeVariety;
    }

    public boolean isURType() {
        return this._builtinTypeCode == 1 || this._builtinTypeCode == 2;
    }

    public boolean isNoType() {
        return this == BuiltinSchemaTypeSystem.ST_NO_TYPE;
    }

    public boolean isSimpleType() {
        return this._isSimpleType;
    }

    public void setSimpleType(boolean f) {
        this.assertUnresolved();
        this._isSimpleType = f;
    }

    public boolean isUnionOfLists() {
        return this._isUnionOfLists;
    }

    public void setUnionOfLists(boolean f) {
        this.assertResolving();
        this._isUnionOfLists = f;
    }

    public SchemaType getPrimitiveType() {
        return this._primitiveTypeRef == null ? null : this._primitiveTypeRef.get();
    }

    public void setPrimitiveTypeRef(SchemaType.Ref typeref) {
        this.assertResolving();
        this._primitiveTypeRef = typeref;
    }

    public int getDecimalSize() {
        return this._decimalSize;
    }

    public void setDecimalSize(int bits) {
        this.assertResolving();
        this._decimalSize = bits;
    }

    public SchemaType getBaseType() {
        return this._baseTyperef == null ? null : this._baseTyperef.get();
    }

    public void setBaseTypeRef(SchemaType.Ref typeref) {
        this.assertResolving();
        this._baseTyperef = typeref;
    }

    public int getBaseDepth() {
        return this._baseDepth;
    }

    public void setBaseDepth(int depth) {
        this.assertResolving();
        this._baseDepth = depth;
    }

    public SchemaType getContentBasedOnType() {
        return this._contentBasedOnTyperef == null ? null : this._contentBasedOnTyperef.get();
    }

    public void setContentBasedOnTypeRef(SchemaType.Ref typeref) {
        this.assertResolving();
        this._contentBasedOnTyperef = typeref;
    }

    public int getDerivationType() {
        return this._derivationType;
    }

    public void setDerivationType(int type2) {
        this.assertResolving();
        this._derivationType = type2;
    }

    public SchemaType getListItemType() {
        return this._listItemTyperef == null ? null : this._listItemTyperef.get();
    }

    public void setListItemTypeRef(SchemaType.Ref typeref) {
        this.assertResolving();
        this._listItemTyperef = typeref;
    }

    public SchemaType[] getUnionMemberTypes() {
        SchemaType[] result = new SchemaType[this._unionMemberTyperefs == null ? 0 : this._unionMemberTyperefs.length];
        for (int i = 0; i < result.length; ++i) {
            result[i] = this._unionMemberTyperefs[i].get();
        }
        return result;
    }

    public void setUnionMemberTypeRefs(SchemaType.Ref[] typerefs) {
        this.assertResolving();
        this._unionMemberTyperefs = typerefs;
    }

    public int getAnonymousUnionMemberOrdinal() {
        return this._anonymousUnionMemberOrdinal;
    }

    public void setAnonymousUnionMemberOrdinal(int i) {
        this.assertUnresolved();
        this._anonymousUnionMemberOrdinal = i;
    }

    public synchronized SchemaType[] getUnionConstituentTypes() {
        if (this._unionCommonBaseType == null) {
            this.computeFlatUnionModel();
        }
        return SchemaTypeImpl.staCopy(this._unionConstituentTypes);
    }

    private void setUnionConstituentTypes(SchemaType[] types) {
        this._unionConstituentTypes = types;
    }

    public synchronized SchemaType[] getUnionSubTypes() {
        if (this._unionCommonBaseType == null) {
            this.computeFlatUnionModel();
        }
        return SchemaTypeImpl.staCopy(this._unionSubTypes);
    }

    private void setUnionSubTypes(SchemaType[] types) {
        this._unionSubTypes = types;
    }

    public synchronized SchemaType getUnionCommonBaseType() {
        if (this._unionCommonBaseType == null) {
            this.computeFlatUnionModel();
        }
        return this._unionCommonBaseType;
    }

    private void setUnionCommonBaseType(SchemaType type2) {
        this._unionCommonBaseType = type2;
    }

    private void computeFlatUnionModel() {
        if (this.getSimpleVariety() != 2) {
            throw new IllegalStateException("Operation is only supported on union types");
        }
        LinkedHashSet<SchemaType> constituentMemberTypes = new LinkedHashSet<SchemaType>();
        LinkedHashSet<SchemaType> allSubTypes = new LinkedHashSet<SchemaType>();
        SchemaType commonBaseType = null;
        allSubTypes.add(this);
        block5: for (int i = 0; i < this._unionMemberTyperefs.length; ++i) {
            SchemaTypeImpl mImpl = (SchemaTypeImpl)this._unionMemberTyperefs[i].get();
            switch (mImpl.getSimpleVariety()) {
                case 3: {
                    constituentMemberTypes.add(mImpl);
                    allSubTypes.add(mImpl);
                    commonBaseType = mImpl.getCommonBaseType(commonBaseType);
                    continue block5;
                }
                case 2: {
                    constituentMemberTypes.addAll(Arrays.asList(mImpl.getUnionConstituentTypes()));
                    allSubTypes.addAll(Arrays.asList(mImpl.getUnionSubTypes()));
                    SchemaType otherCommonBaseType = mImpl.getUnionCommonBaseType();
                    if (otherCommonBaseType == null) continue block5;
                    commonBaseType = otherCommonBaseType.getCommonBaseType(commonBaseType);
                    continue block5;
                }
                case 1: {
                    constituentMemberTypes.add(mImpl);
                    allSubTypes.add(mImpl);
                    commonBaseType = mImpl.getCommonBaseType(commonBaseType);
                    continue block5;
                }
                default: {
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    continue block5;
                }
            }
        }
        this.setUnionConstituentTypes(constituentMemberTypes.toArray(StscState.EMPTY_ST_ARRAY));
        this.setUnionSubTypes(allSubTypes.toArray(StscState.EMPTY_ST_ARRAY));
        this.setUnionCommonBaseType(commonBaseType);
    }

    public QName getSubstitutionGroup() {
        return this._sg;
    }

    public void setSubstitutionGroup(QName sg) {
        this.assertSGResolving();
        this._sg = sg;
    }

    public void addSubstitutionGroupMember(QName member) {
        this.assertSGResolved();
        this._sgMembers.add(member);
    }

    public QName[] getSubstitutionGroupMembers() {
        QName[] result = new QName[this._sgMembers.size()];
        return this._sgMembers.toArray(result);
    }

    public int getWhiteSpaceRule() {
        return this._whiteSpaceRule;
    }

    public void setWhiteSpaceRule(int ws) {
        this.assertResolving();
        this._whiteSpaceRule = ws;
    }

    public XmlAnySimpleType getFacet(int facetCode) {
        if (this._facetArray == null) {
            return null;
        }
        XmlValueRef ref = this._facetArray[facetCode];
        if (ref == null) {
            return null;
        }
        return ref.get();
    }

    public boolean isFacetFixed(int facetCode) {
        return this._fixedFacetArray[facetCode];
    }

    public XmlAnySimpleType[] getBasicFacets() {
        XmlAnySimpleType[] result = new XmlAnySimpleType[12];
        for (int i = 0; i <= 11; ++i) {
            result[i] = this.getFacet(i);
        }
        return result;
    }

    public boolean[] getFixedFacets() {
        return SchemaTypeImpl.boaCopy(this._fixedFacetArray);
    }

    public void setBasicFacets(XmlValueRef[] values2, boolean[] fixed) {
        this.assertResolving();
        this._facetArray = values2;
        this._fixedFacetArray = fixed;
    }

    public int ordered() {
        return this._ordered;
    }

    public void setOrdered(int ordering) {
        this.assertResolving();
        this._ordered = ordering;
    }

    public boolean isBounded() {
        return this._isBounded;
    }

    public void setBounded(boolean f) {
        this.assertResolving();
        this._isBounded = f;
    }

    public boolean isFinite() {
        return this._isFinite;
    }

    public void setFinite(boolean f) {
        this.assertResolving();
        this._isFinite = f;
    }

    public boolean isNumeric() {
        return this._isNumeric;
    }

    public void setNumeric(boolean f) {
        this.assertResolving();
        this._isNumeric = f;
    }

    public boolean hasPatternFacet() {
        return this._hasPatterns;
    }

    public void setPatternFacet(boolean hasPatterns) {
        this.assertResolving();
        this._hasPatterns = hasPatterns;
    }

    public boolean matchPatternFacet(String s) {
        if (!this._hasPatterns) {
            return true;
        }
        if (this._patterns != null && this._patterns.length > 0) {
            int i;
            for (i = 0; i < this._patterns.length && !this._patterns[i].matches(s); ++i) {
            }
            if (i >= this._patterns.length) {
                return false;
            }
        }
        return this.getBaseType().matchPatternFacet(s);
    }

    public String[] getPatterns() {
        if (this._patterns == null) {
            return new String[0];
        }
        String[] patterns = new String[this._patterns.length];
        for (int i = 0; i < this._patterns.length; ++i) {
            patterns[i] = this._patterns[i].getPattern();
        }
        return patterns;
    }

    public RegularExpression[] getPatternExpressions() {
        if (this._patterns == null) {
            return new RegularExpression[0];
        }
        RegularExpression[] result = new RegularExpression[this._patterns.length];
        System.arraycopy(this._patterns, 0, result, 0, this._patterns.length);
        return result;
    }

    public void setPatterns(RegularExpression[] list) {
        this.assertResolving();
        this._patterns = list;
    }

    public XmlAnySimpleType[] getEnumerationValues() {
        if (this._enumerationValues == null) {
            return null;
        }
        XmlAnySimpleType[] result = new XmlAnySimpleType[this._enumerationValues.length];
        for (int i = 0; i < result.length; ++i) {
            XmlValueRef ref = this._enumerationValues[i];
            result[i] = ref == null ? null : ref.get();
        }
        return result;
    }

    public void setEnumerationValues(XmlValueRef[] a) {
        this.assertResolving();
        this._enumerationValues = a;
    }

    public StringEnumAbstractBase enumForString(String s) {
        this.ensureStringEnumInfo();
        if (this._lookupStringEnum == null) {
            return null;
        }
        return (StringEnumAbstractBase)this._lookupStringEnum.get(s);
    }

    public StringEnumAbstractBase enumForInt(int i) {
        this.ensureStringEnumInfo();
        if (this._listOfStringEnum == null || i < 0 || i >= this._listOfStringEnum.size()) {
            return null;
        }
        return (StringEnumAbstractBase)this._listOfStringEnum.get(i);
    }

    public SchemaStringEnumEntry enumEntryForString(String s) {
        this.ensureStringEnumInfo();
        if (this._lookupStringEnumEntry == null) {
            return null;
        }
        return (SchemaStringEnumEntry)this._lookupStringEnumEntry.get(s);
    }

    public SchemaType getBaseEnumType() {
        return this._baseEnumTyperef == null ? null : this._baseEnumTyperef.get();
    }

    public void setBaseEnumTypeRef(SchemaType.Ref baseEnumTyperef) {
        this._baseEnumTyperef = baseEnumTyperef;
    }

    public SchemaStringEnumEntry[] getStringEnumEntries() {
        if (this._stringEnumEntries == null) {
            return null;
        }
        SchemaStringEnumEntry[] result = new SchemaStringEnumEntry[this._stringEnumEntries.length];
        System.arraycopy(this._stringEnumEntries, 0, result, 0, result.length);
        return result;
    }

    public void setStringEnumEntries(SchemaStringEnumEntry[] sEnums) {
        this.assertJavaizing();
        this._stringEnumEntries = sEnums;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ensureStringEnumInfo() {
        StringEnumAbstractBase enumVal;
        if (this._stringEnumEnsured) {
            return;
        }
        SchemaStringEnumEntry[] sEnums = this._stringEnumEntries;
        if (sEnums == null) {
            this._stringEnumEnsured = true;
            return;
        }
        HashMap<String, StringEnumAbstractBase> lookupStringEnum = new HashMap<String, StringEnumAbstractBase>(sEnums.length);
        ArrayList<StringEnumAbstractBase> listOfStringEnum = new ArrayList<StringEnumAbstractBase>(sEnums.length + 1);
        HashMap<String, SchemaStringEnumEntry> lookupStringEnumEntry = new HashMap<String, SchemaStringEnumEntry>(sEnums.length);
        for (int i = 0; i < sEnums.length; ++i) {
            lookupStringEnumEntry.put(sEnums[i].getString(), sEnums[i]);
        }
        Class jc = this._baseEnumTyperef.get().getEnumJavaClass();
        if (jc != null) {
            try {
                StringEnumAbstractBase.Table table = (StringEnumAbstractBase.Table)jc.getField("table").get(null);
                for (int i = 0; i < sEnums.length; ++i) {
                    int j = sEnums[i].getIntValue();
                    enumVal = table.forInt(j);
                    lookupStringEnum.put(sEnums[i].getString(), enumVal);
                    while (listOfStringEnum.size() <= j) {
                        listOfStringEnum.add(null);
                    }
                    listOfStringEnum.set(j, enumVal);
                }
            }
            catch (Exception e) {
                System.err.println("Something wrong: could not locate enum table for " + jc);
                jc = null;
                lookupStringEnum.clear();
                listOfStringEnum.clear();
            }
        }
        if (jc == null) {
            for (int i = 0; i < sEnums.length; ++i) {
                int j = sEnums[i].getIntValue();
                String s = sEnums[i].getString();
                enumVal = new StringEnumValue(s, j);
                lookupStringEnum.put(s, enumVal);
                while (listOfStringEnum.size() <= j) {
                    listOfStringEnum.add(null);
                }
                listOfStringEnum.set(j, enumVal);
            }
        }
        SchemaTypeImpl schemaTypeImpl = this;
        synchronized (schemaTypeImpl) {
            if (!this._stringEnumEnsured) {
                this._lookupStringEnum = lookupStringEnum;
                this._listOfStringEnum = listOfStringEnum;
                this._lookupStringEnumEntry = lookupStringEnumEntry;
            }
        }
        schemaTypeImpl = this;
        synchronized (schemaTypeImpl) {
            this._stringEnumEnsured = true;
        }
    }

    public boolean hasStringEnumValues() {
        return this._stringEnumEntries != null;
    }

    public void copyEnumerationValues(SchemaTypeImpl baseImpl) {
        this.assertResolving();
        this._enumerationValues = baseImpl._enumerationValues;
        this._baseEnumTyperef = baseImpl._baseEnumTyperef;
    }

    public int getBuiltinTypeCode() {
        return this._builtinTypeCode;
    }

    public void setBuiltinTypeCode(int builtinTypeCode) {
        this.assertResolving();
        this._builtinTypeCode = builtinTypeCode;
    }

    synchronized void assignJavaElementSetterModel() {
        SchemaProperty[] eltProps = this.getElementProperties();
        SchemaParticle contentModel = this.getContentModel();
        HashMap state = new HashMap();
        QNameSet allContents = SchemaTypeImpl.computeAllContainedElements(contentModel, state);
        for (int i = 0; i < eltProps.length; ++i) {
            SchemaPropertyImpl sImpl = (SchemaPropertyImpl)eltProps[i];
            QNameSet nde = SchemaTypeImpl.computeNondelimitingElements(sImpl.getName(), contentModel, state);
            QNameSetBuilder builder = new QNameSetBuilder(allContents);
            builder.removeAll(nde);
            sImpl.setJavaSetterDelimiter(builder.toQNameSet());
        }
    }

    private static QNameSet computeNondelimitingElements(QName target, SchemaParticle contentModel, Map state) {
        QNameSet allContents = SchemaTypeImpl.computeAllContainedElements(contentModel, state);
        if (!allContents.contains(target)) {
            return QNameSet.EMPTY;
        }
        if (contentModel.getMaxOccurs() == null || contentModel.getMaxOccurs().compareTo(BigInteger.ONE) > 0) {
            return allContents;
        }
        switch (contentModel.getParticleType()) {
            default: {
                return allContents;
            }
            case 5: {
                return QNameSet.singleton(target);
            }
            case 2: {
                QNameSetBuilder builder = new QNameSetBuilder();
                for (int i = 0; i < contentModel.countOfParticleChild(); ++i) {
                    QNameSet childContents = SchemaTypeImpl.computeAllContainedElements(contentModel.getParticleChild(i), state);
                    if (!childContents.contains(target)) continue;
                    builder.addAll(SchemaTypeImpl.computeNondelimitingElements(target, contentModel.getParticleChild(i), state));
                }
                return builder.toQNameSet();
            }
            case 3: 
        }
        QNameSetBuilder builder = new QNameSetBuilder();
        boolean seenTarget = false;
        int i = contentModel.countOfParticleChild();
        while (i > 0) {
            QNameSet childContents = SchemaTypeImpl.computeAllContainedElements(contentModel.getParticleChild(--i), state);
            if (seenTarget) {
                builder.addAll(childContents);
                continue;
            }
            if (!childContents.contains(target)) continue;
            builder.addAll(SchemaTypeImpl.computeNondelimitingElements(target, contentModel.getParticleChild(i), state));
            seenTarget = true;
        }
        return builder.toQNameSet();
    }

    private static QNameSet computeAllContainedElements(SchemaParticle contentModel, Map state) {
        QNameSet result = (QNameSet)state.get(contentModel);
        if (result != null) {
            return result;
        }
        switch (contentModel.getParticleType()) {
            default: {
                QNameSetBuilder builder = new QNameSetBuilder();
                for (int i = 0; i < contentModel.countOfParticleChild(); ++i) {
                    builder.addAll(SchemaTypeImpl.computeAllContainedElements(contentModel.getParticleChild(i), state));
                }
                result = builder.toQNameSet();
                break;
            }
            case 5: {
                result = contentModel.getWildcardSet();
                break;
            }
            case 4: {
                result = ((SchemaLocalElementImpl)contentModel).acceptedStartNames();
            }
        }
        state.put(contentModel, result);
        return result;
    }

    public Class getJavaClass() {
        if (this._javaClass == null && this.getFullJavaName() != null) {
            try {
                this._javaClass = Class.forName(this.getFullJavaName(), false, this.getTypeSystem().getClassLoader());
            }
            catch (ClassNotFoundException e) {
                this._javaClass = null;
            }
        }
        return this._javaClass;
    }

    public Class getJavaImplClass() {
        if (this._implNotAvailable) {
            return null;
        }
        if (this._javaImplClass == null) {
            try {
                if (this.getFullJavaImplName() != null) {
                    this._javaImplClass = Class.forName(this.getFullJavaImplName(), false, this.getTypeSystem().getClassLoader());
                } else {
                    this._implNotAvailable = true;
                }
            }
            catch (ClassNotFoundException e) {
                this._implNotAvailable = true;
            }
        }
        return this._javaImplClass;
    }

    public Constructor getJavaImplConstructor() {
        if (this._javaImplConstructor == null && !this._implNotAvailable) {
            Class impl = this.getJavaImplClass();
            if (impl == null) {
                return null;
            }
            try {
                this._javaImplConstructor = impl.getConstructor(SchemaType.class);
            }
            catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        return this._javaImplConstructor;
    }

    public Constructor getJavaImplConstructor2() {
        if (this._javaImplConstructor2 == null && !this._implNotAvailable) {
            Class impl = this.getJavaImplClass();
            if (impl == null) {
                return null;
            }
            try {
                this._javaImplConstructor2 = impl.getDeclaredConstructor(SchemaType.class, Boolean.TYPE);
            }
            catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        return this._javaImplConstructor2;
    }

    public Class getEnumJavaClass() {
        if (this._javaEnumClass == null) {
            try {
                this._javaEnumClass = Class.forName(this.getBaseEnumType().getFullJavaName() + "$Enum", false, this.getTypeSystem().getClassLoader());
            }
            catch (ClassNotFoundException e) {
                this._javaEnumClass = null;
            }
        }
        return this._javaEnumClass;
    }

    public void setJavaClass(Class javaClass) {
        this.assertResolved();
        this._javaClass = javaClass;
        this.setFullJavaName(javaClass.getName());
    }

    public boolean isPrimitiveType() {
        return this.getBuiltinTypeCode() >= 2 && this.getBuiltinTypeCode() <= 21;
    }

    public boolean isBuiltinType() {
        return this.getBuiltinTypeCode() != 0;
    }

    public XmlObject createUnwrappedNode() {
        XmlObject result = this.createUnattachedNode(null);
        return result;
    }

    public TypeStoreUser createTypeStoreUser() {
        return (TypeStoreUser)((Object)this.createUnattachedNode(null));
    }

    public XmlAnySimpleType newValidatingValue(Object obj) {
        return this.newValue(obj, true);
    }

    public XmlAnySimpleType newValue(Object obj) {
        return this.newValue(obj, false);
    }

    public XmlAnySimpleType newValue(Object obj, boolean validateOnSet) {
        if (!this.isSimpleType() && this.getContentType() != 2) {
            throw new XmlValueOutOfRangeException();
        }
        XmlObjectBase result = (XmlObjectBase)this.createUnattachedNode(null);
        if (validateOnSet) {
            result.setValidateOnSet();
        }
        if (obj instanceof XmlObject) {
            result.set_newValue((XmlObject)obj);
        } else {
            result.objectSet(obj);
        }
        result.check_dated();
        result.setImmutable();
        return (XmlAnySimpleType)((Object)result);
    }

    private XmlObject createUnattachedNode(SchemaProperty prop) {
        XmlObject result = null;
        if (!this.isBuiltinType() && !this.isNoType()) {
            Constructor ctr = this.getJavaImplConstructor();
            if (ctr != null) {
                try {
                    return (XmlObject)ctr.newInstance(this._ctrArgs);
                }
                catch (Exception e) {
                    System.out.println("Exception trying to instantiate impl class.");
                    e.printStackTrace();
                }
            }
        } else {
            result = this.createBuiltinInstance();
        }
        SchemaType sType = this;
        while (result == null) {
            result = sType.createUnattachedSubclass(this);
            sType = sType.getBaseType();
        }
        ((XmlObjectBase)result).init_flags(prop);
        return result;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private XmlObject createUnattachedSubclass(SchemaType sType) {
        if (this.isBuiltinType()) return this.createBuiltinSubclass(sType);
        if (this.isNoType()) return this.createBuiltinSubclass(sType);
        Constructor ctr = this.getJavaImplConstructor2();
        if (ctr == null) return null;
        boolean accessible = ctr.isAccessible();
        try {
            ctr.setAccessible(true);
            try {
                XmlObject xmlObject = (XmlObject)ctr.newInstance(sType, sType.isSimpleType() ? Boolean.FALSE : Boolean.TRUE);
                return xmlObject;
            }
            catch (Exception e) {
                System.out.println("Exception trying to instantiate impl class.");
                e.printStackTrace();
                return null;
            }
            finally {
                try {
                    ctr.setAccessible(accessible);
                }
                catch (SecurityException se) {}
            }
        }
        catch (Exception e2) {
            System.out.println("Exception trying to instantiate impl class.");
            e2.printStackTrace();
        }
        return null;
    }

    private XmlObject createBuiltinInstance() {
        switch (this.getBuiltinTypeCode()) {
            case 0: {
                return new XmlAnyTypeImpl(BuiltinSchemaTypeSystem.ST_NO_TYPE);
            }
            case 1: {
                return new XmlAnyTypeImpl();
            }
            case 2: {
                return new XmlAnySimpleTypeImpl();
            }
            case 3: {
                return new XmlBooleanImpl();
            }
            case 4: {
                return new XmlBase64BinaryImpl();
            }
            case 5: {
                return new XmlHexBinaryImpl();
            }
            case 6: {
                return new XmlAnyUriImpl();
            }
            case 7: {
                return new XmlQNameImpl();
            }
            case 8: {
                return new XmlNotationImpl();
            }
            case 9: {
                return new XmlFloatImpl();
            }
            case 10: {
                return new XmlDoubleImpl();
            }
            case 11: {
                return new XmlDecimalImpl();
            }
            case 12: {
                return new XmlStringImpl();
            }
            case 13: {
                return new XmlDurationImpl();
            }
            case 14: {
                return new XmlDateTimeImpl();
            }
            case 15: {
                return new XmlTimeImpl();
            }
            case 16: {
                return new XmlDateImpl();
            }
            case 17: {
                return new XmlGYearMonthImpl();
            }
            case 18: {
                return new XmlGYearImpl();
            }
            case 19: {
                return new XmlGMonthDayImpl();
            }
            case 20: {
                return new XmlGDayImpl();
            }
            case 21: {
                return new XmlGMonthImpl();
            }
            case 22: {
                return new XmlIntegerImpl();
            }
            case 23: {
                return new XmlLongImpl();
            }
            case 24: {
                return new XmlIntImpl();
            }
            case 25: {
                return new XmlShortImpl();
            }
            case 26: {
                return new XmlByteImpl();
            }
            case 27: {
                return new XmlNonPositiveIntegerImpl();
            }
            case 28: {
                return new XmlNegativeIntegerImpl();
            }
            case 29: {
                return new XmlNonNegativeIntegerImpl();
            }
            case 30: {
                return new XmlPositiveIntegerImpl();
            }
            case 31: {
                return new XmlUnsignedLongImpl();
            }
            case 32: {
                return new XmlUnsignedIntImpl();
            }
            case 33: {
                return new XmlUnsignedShortImpl();
            }
            case 34: {
                return new XmlUnsignedByteImpl();
            }
            case 35: {
                return new XmlNormalizedStringImpl();
            }
            case 36: {
                return new XmlTokenImpl();
            }
            case 37: {
                return new XmlNameImpl();
            }
            case 38: {
                return new XmlNCNameImpl();
            }
            case 39: {
                return new XmlLanguageImpl();
            }
            case 40: {
                return new XmlIdImpl();
            }
            case 41: {
                return new XmlIdRefImpl();
            }
            case 42: {
                return new XmlIdRefsImpl();
            }
            case 43: {
                return new XmlEntityImpl();
            }
            case 44: {
                return new XmlEntitiesImpl();
            }
            case 45: {
                return new XmlNmTokenImpl();
            }
            case 46: {
                return new XmlNmTokensImpl();
            }
        }
        throw new IllegalStateException("Unrecognized builtin type: " + this.getBuiltinTypeCode());
    }

    private XmlObject createBuiltinSubclass(SchemaType sType) {
        boolean complex = !sType.isSimpleType();
        switch (this.getBuiltinTypeCode()) {
            case 0: {
                return new XmlAnyTypeImpl(BuiltinSchemaTypeSystem.ST_NO_TYPE);
            }
            case 1: 
            case 2: {
                switch (sType.getSimpleVariety()) {
                    case 0: {
                        return new XmlComplexContentImpl(sType);
                    }
                    case 1: {
                        return new XmlAnySimpleTypeRestriction(sType, complex);
                    }
                    case 3: {
                        return new XmlListImpl(sType, complex);
                    }
                    case 2: {
                        return new XmlUnionImpl(sType, complex);
                    }
                }
                throw new IllegalStateException();
            }
            case 3: {
                return new XmlBooleanRestriction(sType, complex);
            }
            case 4: {
                return new XmlBase64BinaryRestriction(sType, complex);
            }
            case 5: {
                return new XmlHexBinaryRestriction(sType, complex);
            }
            case 6: {
                return new XmlAnyUriRestriction(sType, complex);
            }
            case 7: {
                return new XmlQNameRestriction(sType, complex);
            }
            case 8: {
                return new XmlNotationRestriction(sType, complex);
            }
            case 9: {
                return new XmlFloatRestriction(sType, complex);
            }
            case 10: {
                return new XmlDoubleRestriction(sType, complex);
            }
            case 11: {
                return new XmlDecimalRestriction(sType, complex);
            }
            case 12: {
                if (sType.hasStringEnumValues()) {
                    return new XmlStringEnumeration(sType, complex);
                }
                return new XmlStringRestriction(sType, complex);
            }
            case 13: {
                return new XmlDurationImpl(sType, complex);
            }
            case 14: {
                return new XmlDateTimeImpl(sType, complex);
            }
            case 15: {
                return new XmlTimeImpl(sType, complex);
            }
            case 16: {
                return new XmlDateImpl(sType, complex);
            }
            case 17: {
                return new XmlGYearMonthImpl(sType, complex);
            }
            case 18: {
                return new XmlGYearImpl(sType, complex);
            }
            case 19: {
                return new XmlGMonthDayImpl(sType, complex);
            }
            case 20: {
                return new XmlGDayImpl(sType, complex);
            }
            case 21: {
                return new XmlGMonthImpl(sType, complex);
            }
            case 22: {
                return new XmlIntegerRestriction(sType, complex);
            }
            case 23: {
                return new XmlLongRestriction(sType, complex);
            }
            case 24: {
                return new XmlIntRestriction(sType, complex);
            }
            case 25: {
                return new XmlShortImpl(sType, complex);
            }
            case 26: {
                return new XmlByteImpl(sType, complex);
            }
            case 27: {
                return new XmlNonPositiveIntegerImpl(sType, complex);
            }
            case 28: {
                return new XmlNegativeIntegerImpl(sType, complex);
            }
            case 29: {
                return new XmlNonNegativeIntegerImpl(sType, complex);
            }
            case 30: {
                return new XmlPositiveIntegerImpl(sType, complex);
            }
            case 31: {
                return new XmlUnsignedLongImpl(sType, complex);
            }
            case 32: {
                return new XmlUnsignedIntImpl(sType, complex);
            }
            case 33: {
                return new XmlUnsignedShortImpl(sType, complex);
            }
            case 34: {
                return new XmlUnsignedByteImpl(sType, complex);
            }
            case 35: {
                return new XmlNormalizedStringImpl(sType, complex);
            }
            case 36: {
                return new XmlTokenImpl(sType, complex);
            }
            case 37: {
                return new XmlNameImpl(sType, complex);
            }
            case 38: {
                return new XmlNCNameImpl(sType, complex);
            }
            case 39: {
                return new XmlLanguageImpl(sType, complex);
            }
            case 40: {
                return new XmlIdImpl(sType, complex);
            }
            case 41: {
                return new XmlIdRefImpl(sType, complex);
            }
            case 42: {
                return new XmlIdRefsImpl(sType, complex);
            }
            case 43: {
                return new XmlEntityImpl(sType, complex);
            }
            case 44: {
                return new XmlEntitiesImpl(sType, complex);
            }
            case 45: {
                return new XmlNmTokenImpl(sType, complex);
            }
            case 46: {
                return new XmlNmTokensImpl(sType, complex);
            }
        }
        throw new IllegalStateException("Unrecognized builtin type: " + this.getBuiltinTypeCode());
    }

    public SchemaType getCommonBaseType(SchemaType type2) {
        if (this == BuiltinSchemaTypeSystem.ST_ANY_TYPE || type2 == null || type2.isNoType()) {
            return this;
        }
        if (type2 == BuiltinSchemaTypeSystem.ST_ANY_TYPE || this.isNoType()) {
            return type2;
        }
        SchemaTypeImpl sImpl1 = (SchemaTypeImpl)type2;
        while (sImpl1.getBaseDepth() > this.getBaseDepth()) {
            sImpl1 = (SchemaTypeImpl)sImpl1.getBaseType();
        }
        SchemaTypeImpl sImpl2 = this;
        while (sImpl2.getBaseDepth() > sImpl1.getBaseDepth()) {
            sImpl2 = (SchemaTypeImpl)sImpl2.getBaseType();
        }
        while (!sImpl1.equals(sImpl2)) {
            sImpl1 = (SchemaTypeImpl)sImpl1.getBaseType();
            sImpl2 = (SchemaTypeImpl)sImpl2.getBaseType();
            if (!($assertionsDisabled || sImpl1 != null && sImpl2 != null)) {
                throw new AssertionError();
            }
        }
        return sImpl1;
    }

    public boolean isAssignableFrom(SchemaType type2) {
        int depth;
        if (type2 == null || type2.isNoType()) {
            return true;
        }
        if (this.isNoType()) {
            return false;
        }
        if (this.getSimpleVariety() == 2) {
            SchemaType[] members2 = this.getUnionMemberTypes();
            for (int i = 0; i < members2.length; ++i) {
                if (!members2[i].isAssignableFrom(type2)) continue;
                return true;
            }
        }
        if ((depth = ((SchemaTypeImpl)type2).getBaseDepth() - this.getBaseDepth()) < 0) {
            return false;
        }
        while (depth > 0) {
            type2 = type2.getBaseType();
            --depth;
        }
        return type2.equals(this);
    }

    public String toString() {
        String prefix;
        if (this.getName() != null) {
            return "T=" + QNameHelper.pretty(this.getName());
        }
        if (this.isDocumentType()) {
            return "D=" + QNameHelper.pretty(this.getDocumentElementName());
        }
        if (this.isAttributeType()) {
            return "R=" + QNameHelper.pretty(this.getAttributeTypeAttributeName());
        }
        if (this.getContainerField() != null) {
            prefix = (this.getContainerField().getName().getNamespaceURI().length() > 0 ? (this.getContainerField().isAttribute() ? "Q=" : "E=") : (this.getContainerField().isAttribute() ? "A=" : "U=")) + this.getContainerField().getName().getLocalPart();
            if (this.getOuterType() == null) {
                return prefix + "@" + this.getContainerField().getName().getNamespaceURI();
            }
        } else {
            if (this.isNoType()) {
                return "N=";
            }
            if (this.getOuterType() == null) {
                return "noouter";
            }
            prefix = this.getOuterType().getBaseType() == this ? "B=" : (this.getOuterType().getContentBasedOnType() == this ? "S=" : (this.getOuterType().getSimpleVariety() == 3 ? "I=" : (this.getOuterType().getSimpleVariety() == 2 ? "M=" + this.getAnonymousUnionMemberOrdinal() : "strange=")));
        }
        return prefix + "|" + this.getOuterType().toString();
    }

    public void setParseContext(XmlObject parseObject, String targetNamespace, boolean chameleon, String elemFormDefault, String attFormDefault, boolean redefinition) {
        this._parseObject = parseObject;
        this._parseTNS = targetNamespace;
        this._chameleon = chameleon;
        this._elemFormDefault = elemFormDefault;
        this._attFormDefault = attFormDefault;
        this._redefinition = redefinition;
    }

    public XmlObject getParseObject() {
        return this._parseObject;
    }

    public String getTargetNamespace() {
        return this._parseTNS;
    }

    public boolean isChameleon() {
        return this._chameleon;
    }

    public String getElemFormDefault() {
        return this._elemFormDefault;
    }

    public String getAttFormDefault() {
        return this._attFormDefault;
    }

    public String getChameleonNamespace() {
        return this._chameleon ? this._parseTNS : null;
    }

    public boolean isRedefinition() {
        return this._redefinition;
    }

    public SchemaType.Ref getRef() {
        return this._selfref;
    }

    public SchemaComponent.Ref getComponentRef() {
        return this.getRef();
    }

    public QNameSet qnameSetForWildcardElements() {
        SchemaParticle model = this.getContentModel();
        QNameSetBuilder wildcardSet = new QNameSetBuilder();
        SchemaTypeImpl.computeWildcardSet(model, wildcardSet);
        QNameSetBuilder qnsb = new QNameSetBuilder(wildcardSet);
        SchemaProperty[] props = this.getElementProperties();
        for (int i = 0; i < props.length; ++i) {
            SchemaProperty prop = props[i];
            qnsb.remove(prop.getName());
        }
        return qnsb.toQNameSet();
    }

    private static void computeWildcardSet(SchemaParticle model, QNameSetBuilder result) {
        if (model.getParticleType() == 5) {
            QNameSet cws = model.getWildcardSet();
            result.addAll(cws);
            return;
        }
        for (int i = 0; i < model.countOfParticleChild(); ++i) {
            SchemaParticle child = model.getParticleChild(i);
            SchemaTypeImpl.computeWildcardSet(child, result);
        }
    }

    public QNameSet qnameSetForWildcardAttributes() {
        SchemaAttributeModel model = this.getAttributeModel();
        QNameSet wildcardSet = model.getWildcardSet();
        if (wildcardSet == null) {
            return QNameSet.EMPTY;
        }
        QNameSetBuilder qnsb = new QNameSetBuilder(wildcardSet);
        SchemaProperty[] props = this.getAttributeProperties();
        for (int i = 0; i < props.length; ++i) {
            SchemaProperty prop = props[i];
            qnsb.remove(prop.getName());
        }
        return qnsb.toQNameSet();
    }

    static {
        $assertionsDisabled = !SchemaTypeImpl.class.desiredAssertionStatus();
        NO_PROPERTIES = new SchemaProperty[0];
    }

    private static class SequencerImpl
    implements SchemaTypeElementSequencer {
        private SchemaTypeVisitorImpl _visitor;

        private SequencerImpl(SchemaTypeVisitorImpl visitor2) {
            this._visitor = visitor2;
        }

        public boolean next(QName elementName) {
            if (this._visitor == null) {
                return false;
            }
            return this._visitor.visit(elementName);
        }

        public boolean peek(QName elementName) {
            if (this._visitor == null) {
                return false;
            }
            return this._visitor.testValid(elementName);
        }
    }
}

