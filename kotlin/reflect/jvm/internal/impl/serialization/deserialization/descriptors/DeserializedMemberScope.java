/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class DeserializedMemberScope
extends MemberScopeImpl {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Map<Name, byte[]> functionProtosBytes;
    private final Map<Name, byte[]> propertyProtosBytes;
    private final Map<Name, byte[]> typeAliasBytes;
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    private final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> properties;
    private final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> typeAliasByName;
    private final NotNullLazyValue functionNamesLazy$delegate;
    private final NotNullLazyValue variableNamesLazy$delegate;
    @NotNull
    private final NotNullLazyValue classNames$delegate;
    @NotNull
    private final DeserializationContext c;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "variableNamesLazy", "getVariableNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;"))};
    }

    /*
     * WARNING - void declaration
     */
    private final Map<Name, byte[]> packToByteArray(@NotNull Map<Name, ? extends Collection<? extends AbstractMessageLite>> $receiver) {
        void $receiver$iv$iv;
        Map<Name, ? extends Collection<? extends AbstractMessageLite>> $receiver$iv;
        Map<Name, ? extends Collection<? extends AbstractMessageLite>> map2 = $receiver$iv = $receiver;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($receiver$iv.size()));
        Iterable $receiver$iv$iv$iv = $receiver$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
            void $receiver$iv$iv2;
            void entry;
            Iterable $receiver$iv2;
            void it$iv$iv;
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            Map map3 = destination$iv$iv;
            Object k = it$iv$iv.getKey();
            Map.Entry entry3 = (Map.Entry)element$iv$iv$iv;
            Object k2 = k;
            Map map4 = map3;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable iterable = $receiver$iv2 = (Iterable)entry.getValue();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv2, 10));
            for (Object item$iv$iv : $receiver$iv$iv2) {
                void proto;
                AbstractMessageLite abstractMessageLite = (AbstractMessageLite)item$iv$iv;
                Collection collection = destination$iv$iv2;
                proto.writeDelimitedTo(byteArrayOutputStream);
                Unit unit = Unit.INSTANCE;
                collection.add(unit);
            }
            List cfr_ignored_0 = (List)destination$iv$iv2;
            byte[] byArray = byteArrayOutputStream.toByteArray();
            map4.put(k2, byArray);
        }
        return destination$iv$iv;
    }

    private final Set<Name> getFunctionNamesLazy() {
        return (Set)StorageKt.getValue(this.functionNamesLazy$delegate, (Object)this, $$delegatedProperties[0]);
    }

    private final Set<Name> getVariableNamesLazy() {
        return (Set)StorageKt.getValue(this.variableNamesLazy$delegate, (Object)this, $$delegatedProperties[1]);
    }

    private final Set<Name> getTypeAliasNames() {
        return this.typeAliasBytes.keySet();
    }

    @NotNull
    public final Set<Name> getClassNames$deserialization() {
        return (Set)StorageKt.getValue(this.classNames$delegate, (Object)this, $$delegatedProperties[2]);
    }

    @Override
    @NotNull
    public Set<Name> getFunctionNames() {
        return this.getFunctionNamesLazy();
    }

    @Override
    @NotNull
    public Set<Name> getVariableNames() {
        return this.getVariableNamesLazy();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Collection<SimpleFunctionDescriptor> computeFunctions(Name name) {
        var2_2 = this;
        var3_3 = this.functionProtosBytes;
        v0 = ProtoBuf.Function.PARSER;
        Intrinsics.checkExpressionValueIsNotNull(v0, "ProtoBuf.Function.PARSER");
        var4_4 = v0;
        var5_5 = this_$iv;
        v1 /* !! */  = (byte[])bytesByName$iv.get(name);
        if (v1 /* !! */  == null) ** GOTO lbl-1000
        it$iv /* !! */  = var6_6 /* !! */  = v1 /* !! */ ;
        inputStream$iv = new ByteArrayInputStream(it$iv /* !! */ );
        v2 = SequencesKt.toList(SequencesKt.generateSequence((Function0)new Function0<M>((ByteArrayInputStream)inputStream$iv, (DeserializedMemberScope)this_$iv, (Parser)parser$iv){
            final /* synthetic */ ByteArrayInputStream $inputStream;
            final /* synthetic */ DeserializedMemberScope this$0;
            final /* synthetic */ Parser $parser$inlined;
            {
                this.$inputStream = byteArrayInputStream;
                this.this$0 = deserializedMemberScope;
                this.$parser$inlined = parser;
                super(0);
            }

            public final M invoke() {
                return (M)((MessageLite)this.$parser$inlined.parseDelimitedFrom(this.$inputStream, this.this$0.getC().getComponents().getExtensionRegistryLite()));
            }
        }));
        v1 /* !! */  = (byte[])v2;
        if (v2 != null) {
            v3 = (Collection)v1 /* !! */ ;
        } else lbl-1000:
        // 2 sources

        {
            v3 = CollectionsKt.emptyList();
        }
        var6_6 /* !! */  = (byte[])v3;
        it$iv /* !! */  = (byte[])((Iterable)protos$iv$iv);
        inputStream$iv = new ArrayList<E>();
        for (T item$iv$iv$iv : $receiver$iv$iv$iv) {
            var11_11 = (ProtoBuf.Function)item$iv$iv$iv;
            var17_12 = destination$iv$iv$iv;
            v4 = this.c.getMemberDeserializer();
            v5 = it;
            Intrinsics.checkExpressionValueIsNotNull(v5, "it");
            var18_13 = v4.loadFunction((ProtoBuf.Function)v5);
            var17_12.add(var18_13);
        }
        descriptors$iv$iv = (ArrayList)destination$iv$iv$iv;
        it = descriptors$iv$iv;
        this.computeNonDeclaredFunctions(name, it);
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(descriptors$iv$iv);
    }

    protected void computeNonDeclaredFunctions(@NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> functions2) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(functions2, "functions");
    }

    @Override
    @NotNull
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        if (!this.getFunctionNames().contains(name)) {
            return CollectionsKt.emptyList();
        }
        return (Collection)this.functions.invoke(name);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Collection<PropertyDescriptor> computeProperties(Name name) {
        var2_2 = this;
        var3_3 = this.propertyProtosBytes;
        v0 = ProtoBuf.Property.PARSER;
        Intrinsics.checkExpressionValueIsNotNull(v0, "ProtoBuf.Property.PARSER");
        var4_4 = v0;
        var5_5 = this_$iv;
        v1 /* !! */  = (byte[])bytesByName$iv.get(name);
        if (v1 /* !! */  == null) ** GOTO lbl-1000
        it$iv /* !! */  = var6_6 /* !! */  = v1 /* !! */ ;
        inputStream$iv = new ByteArrayInputStream(it$iv /* !! */ );
        v2 = SequencesKt.toList(SequencesKt.generateSequence((Function0)new Function0<M>((ByteArrayInputStream)inputStream$iv, (DeserializedMemberScope)this_$iv, (Parser)parser$iv){
            final /* synthetic */ ByteArrayInputStream $inputStream;
            final /* synthetic */ DeserializedMemberScope this$0;
            final /* synthetic */ Parser $parser$inlined;
            {
                this.$inputStream = byteArrayInputStream;
                this.this$0 = deserializedMemberScope;
                this.$parser$inlined = parser;
                super(0);
            }

            public final M invoke() {
                return (M)((MessageLite)this.$parser$inlined.parseDelimitedFrom(this.$inputStream, this.this$0.getC().getComponents().getExtensionRegistryLite()));
            }
        }));
        v1 /* !! */  = (byte[])v2;
        if (v2 != null) {
            v3 = (Collection)v1 /* !! */ ;
        } else lbl-1000:
        // 2 sources

        {
            v3 = CollectionsKt.emptyList();
        }
        var6_6 /* !! */  = (byte[])v3;
        it$iv /* !! */  = (byte[])((Iterable)protos$iv$iv);
        inputStream$iv = new ArrayList<E>();
        for (T item$iv$iv$iv : $receiver$iv$iv$iv) {
            var11_11 = (ProtoBuf.Property)item$iv$iv$iv;
            var17_12 = destination$iv$iv$iv;
            v4 = this.c.getMemberDeserializer();
            v5 = it;
            Intrinsics.checkExpressionValueIsNotNull(v5, "it");
            var18_13 = v4.loadProperty((ProtoBuf.Property)v5);
            var17_12.add(var18_13);
        }
        descriptors$iv$iv = (ArrayList)destination$iv$iv$iv;
        it = descriptors$iv$iv;
        this.computeNonDeclaredProperties(name, it);
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(descriptors$iv$iv);
    }

    protected void computeNonDeclaredProperties(@NotNull Name name, @NotNull Collection<PropertyDescriptor> descriptors) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
    }

    private final TypeAliasDescriptor createTypeAlias(Name name) {
        byte[] byArray = this.typeAliasBytes.get(name);
        if (byArray == null) {
            return null;
        }
        byte[] byteArray = byArray;
        ProtoBuf.TypeAlias typeAlias = ProtoBuf.TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(byteArray), this.c.getComponents().getExtensionRegistryLite());
        if (typeAlias == null) {
            return null;
        }
        ProtoBuf.TypeAlias proto = typeAlias;
        return this.c.getMemberDeserializer().loadTypeAlias(proto);
    }

    @Override
    @NotNull
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        if (!this.getVariableNames().contains(name)) {
            return CollectionsKt.emptyList();
        }
        return (Collection)this.properties.invoke(name);
    }

    @NotNull
    protected final Collection<DeclarationDescriptor> computeDescriptors(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        Intrinsics.checkParameterIsNotNull(location, "location");
        ArrayList result = new ArrayList(0);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getSINGLETON_CLASSIFIERS_MASK())) {
            this.addEnumEntryDescriptors(result, nameFilter);
        }
        this.addFunctionsAndProperties(result, kindFilter, nameFilter, location);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (Name className : this.getClassNames$deserialization()) {
                if (!nameFilter.invoke(className).booleanValue()) continue;
                kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(result, this.deserializeClass(className));
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getTYPE_ALIASES_MASK())) {
            for (Name typeAliasName : this.getTypeAliasNames()) {
                if (!nameFilter.invoke(typeAliasName).booleanValue()) continue;
                kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(result, this.typeAliasByName.invoke(typeAliasName));
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(result);
    }

    private final void addFunctionsAndProperties(Collection<DeclarationDescriptor> result, DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> nameFilter, LookupLocation location) {
        Collection<CallableMemberDescriptor> collection;
        Name it;
        ArrayList<PropertyDescriptor> arrayList;
        Collection names$iv;
        ArrayList<PropertyDescriptor> subResult$iv;
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK())) {
            DeserializedMemberScope deserializedMemberScope = this;
            Collection collection2 = this.getVariableNames();
            subResult$iv = new ArrayList<PropertyDescriptor>();
            for (Name name$iv : names$iv) {
                if (!nameFilter.invoke(name$iv).booleanValue()) continue;
                Name name = name$iv;
                arrayList = subResult$iv;
                collection = this.getContributedVariables(it, location);
                arrayList.addAll(collection);
            }
            List list = subResult$iv;
            MemberComparator.NameAndTypeMemberComparator nameAndTypeMemberComparator = MemberComparator.NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(nameAndTypeMemberComparator, "MemberComparator.NameAnd\u2026MemberComparator.INSTANCE");
            CollectionsKt.sortWith(list, nameAndTypeMemberComparator);
            result.addAll((Collection<DeclarationDescriptor>)subResult$iv);
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK())) {
            DeserializedMemberScope this_$iv = this;
            names$iv = this.getFunctionNames();
            subResult$iv = new ArrayList();
            for (Name name$iv : names$iv) {
                if (!nameFilter.invoke(name$iv).booleanValue()) continue;
                it = name$iv;
                arrayList = subResult$iv;
                collection = this.getContributedFunctions(it, location);
                arrayList.addAll(collection);
            }
            List list = subResult$iv;
            MemberComparator.NameAndTypeMemberComparator nameAndTypeMemberComparator = MemberComparator.NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(nameAndTypeMemberComparator, "MemberComparator.NameAnd\u2026MemberComparator.INSTANCE");
            CollectionsKt.sortWith(list, nameAndTypeMemberComparator);
            result.addAll((Collection<DeclarationDescriptor>)subResult$iv);
        }
    }

    @Override
    @Nullable
    public ClassifierDescriptor getContributedClassifier(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.hasClass(name) ? (ClassifierDescriptor)this.deserializeClass(name) : (this.getTypeAliasNames().contains(name) ? (ClassifierDescriptor)this.typeAliasByName.invoke(name) : null);
    }

    private final ClassDescriptor deserializeClass(Name name) {
        return this.c.getComponents().deserializeClass(this.createClassId(name));
    }

    protected boolean hasClass(@NotNull Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.getClassNames$deserialization().contains(name);
    }

    @NotNull
    protected abstract ClassId createClassId(@NotNull Name var1);

    @NotNull
    protected abstract Set<Name> getNonDeclaredFunctionNames();

    @NotNull
    protected abstract Set<Name> getNonDeclaredVariableNames();

    protected abstract void addEnumEntryDescriptors(@NotNull Collection<DeclarationDescriptor> var1, @NotNull Function1<? super Name, Boolean> var2);

    @NotNull
    protected final DeserializationContext getC() {
        return this.c;
    }

    protected DeserializedMemberScope(@NotNull DeserializationContext c, @NotNull Collection<ProtoBuf.Function> functionList, @NotNull Collection<ProtoBuf.Property> propertyList, @NotNull Collection<ProtoBuf.TypeAlias> typeAliasList, @NotNull Function0<? extends Collection<Name>> classNames2) {
        Map<Object, Object> map2;
        List list$iv$iv$iv;
        ArrayList answer$iv$iv$iv$iv;
        Object value$iv$iv$iv$iv;
        Name key$iv$iv$iv;
        GeneratedMessageLite.ExtendableMessage it;
        int n;
        Object object;
        DeserializedMemberScope this_$iv;
        Map $receiver$iv$iv$iv$iv;
        MessageLite it$iv;
        Iterable $receiver$iv$iv$iv;
        Collection<GeneratedMessageLite.ExtendableMessage> $receiver$iv;
        Iterable $receiver$iv$iv;
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(functionList, "functionList");
        Intrinsics.checkParameterIsNotNull(propertyList, "propertyList");
        Intrinsics.checkParameterIsNotNull(typeAliasList, "typeAliasList");
        Intrinsics.checkParameterIsNotNull(classNames2, "classNames");
        this.c = c;
        Collection<ProtoBuf.Function> collection = functionList;
        DeserializedMemberScope deserializedMemberScope = this;
        DeserializedMemberScope deserializedMemberScope2 = this;
        DeserializedMemberScope deserializedMemberScope3 = this;
        Iterable iterable = $receiver$iv$iv = (Iterable)$receiver$iv;
        Map destination$iv$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
            Object object2;
            it$iv = (MessageLite)element$iv$iv$iv;
            ProtoBuf.Function function = (ProtoBuf.Function)it$iv;
            $receiver$iv$iv$iv$iv = destination$iv$iv$iv;
            object = this_$iv.c.getNameResolver();
            key$iv$iv$iv = NameResolverUtilKt.getName((NameResolver)object, n = ((ProtoBuf.Function)it).getName());
            value$iv$iv$iv$iv = $receiver$iv$iv$iv$iv.get(key$iv$iv$iv);
            if (value$iv$iv$iv$iv == null) {
                answer$iv$iv$iv$iv = new ArrayList();
                $receiver$iv$iv$iv$iv.put(key$iv$iv$iv, answer$iv$iv$iv$iv);
                object2 = answer$iv$iv$iv$iv;
            } else {
                object2 = value$iv$iv$iv$iv;
            }
            list$iv$iv$iv = (List)object2;
            list$iv$iv$iv.add(element$iv$iv$iv);
        }
        object = destination$iv$iv$iv;
        deserializedMemberScope3.functionProtosBytes = deserializedMemberScope2.packToByteArray((Map<Name, ? extends Collection<? extends AbstractMessageLite>>)object);
        $receiver$iv = propertyList;
        this_$iv = this;
        deserializedMemberScope2 = this;
        deserializedMemberScope3 = this;
        $receiver$iv$iv$iv = $receiver$iv$iv = (Iterable)$receiver$iv;
        destination$iv$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
            Object object3;
            it$iv = (MessageLite)element$iv$iv$iv;
            it = (ProtoBuf.Property)it$iv;
            $receiver$iv$iv$iv$iv = destination$iv$iv$iv;
            object = this_$iv.c.getNameResolver();
            key$iv$iv$iv = NameResolverUtilKt.getName((NameResolver)object, n = ((ProtoBuf.Property)it).getName());
            value$iv$iv$iv$iv = $receiver$iv$iv$iv$iv.get(key$iv$iv$iv);
            if (value$iv$iv$iv$iv == null) {
                answer$iv$iv$iv$iv = new ArrayList();
                $receiver$iv$iv$iv$iv.put(key$iv$iv$iv, answer$iv$iv$iv$iv);
                object3 = answer$iv$iv$iv$iv;
            } else {
                object3 = value$iv$iv$iv$iv;
            }
            list$iv$iv$iv = (List)object3;
            list$iv$iv$iv.add(element$iv$iv$iv);
        }
        object = destination$iv$iv$iv;
        deserializedMemberScope3.propertyProtosBytes = deserializedMemberScope2.packToByteArray((Map<Name, ? extends Collection<? extends AbstractMessageLite>>)object);
        DeserializedMemberScope deserializedMemberScope4 = this;
        if (this.c.getComponents().getConfiguration().getTypeAliasesAllowed()) {
            $receiver$iv = typeAliasList;
            this_$iv = this;
            deserializedMemberScope2 = this;
            deserializedMemberScope3 = deserializedMemberScope4;
            $receiver$iv$iv$iv = $receiver$iv$iv = (Iterable)$receiver$iv;
            destination$iv$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
                Object object4;
                it$iv = (MessageLite)element$iv$iv$iv;
                it = (ProtoBuf.TypeAlias)it$iv;
                $receiver$iv$iv$iv$iv = destination$iv$iv$iv;
                object = this_$iv.c.getNameResolver();
                key$iv$iv$iv = NameResolverUtilKt.getName((NameResolver)object, n = ((ProtoBuf.TypeAlias)it).getName());
                value$iv$iv$iv$iv = $receiver$iv$iv$iv$iv.get(key$iv$iv$iv);
                if (value$iv$iv$iv$iv == null) {
                    answer$iv$iv$iv$iv = new ArrayList();
                    $receiver$iv$iv$iv$iv.put(key$iv$iv$iv, answer$iv$iv$iv$iv);
                    object4 = answer$iv$iv$iv$iv;
                } else {
                    object4 = value$iv$iv$iv$iv;
                }
                list$iv$iv$iv = (List)object4;
                list$iv$iv$iv.add(element$iv$iv$iv);
            }
            object = destination$iv$iv$iv;
            deserializedMemberScope4 = deserializedMemberScope3;
            map2 = deserializedMemberScope2.packToByteArray((Map<Name, ? extends Collection<? extends AbstractMessageLite>>)object);
        } else {
            map2 = MapsKt.emptyMap();
        }
        deserializedMemberScope4.typeAliasBytes = map2;
        this.functions = this.c.getStorageManager().createMemoizedFunction((Function1)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this){
            final /* synthetic */ DeserializedMemberScope this$0;

            @NotNull
            public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return DeserializedMemberScope.access$computeFunctions(this.this$0, it);
            }
            {
                this.this$0 = deserializedMemberScope;
                super(1);
            }
        });
        this.properties = this.c.getStorageManager().createMemoizedFunction((Function1)new Function1<Name, Collection<? extends PropertyDescriptor>>(this){
            final /* synthetic */ DeserializedMemberScope this$0;

            @NotNull
            public final Collection<PropertyDescriptor> invoke(@NotNull Name it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return DeserializedMemberScope.access$computeProperties(this.this$0, it);
            }
            {
                this.this$0 = deserializedMemberScope;
                super(1);
            }
        });
        this.typeAliasByName = this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)new Function1<Name, TypeAliasDescriptor>(this){
            final /* synthetic */ DeserializedMemberScope this$0;

            @Nullable
            public final TypeAliasDescriptor invoke(@NotNull Name it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return DeserializedMemberScope.access$createTypeAlias(this.this$0, it);
            }
            {
                this.this$0 = deserializedMemberScope;
                super(1);
            }
        });
        this.functionNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ DeserializedMemberScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return SetsKt.plus(DeserializedMemberScope.access$getFunctionProtosBytes$p(this.this$0).keySet(), (Iterable)this.this$0.getNonDeclaredFunctionNames());
            }
            {
                this.this$0 = deserializedMemberScope;
                super(0);
            }
        });
        this.variableNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ DeserializedMemberScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return SetsKt.plus(DeserializedMemberScope.access$getPropertyProtosBytes$p(this.this$0).keySet(), (Iterable)this.this$0.getNonDeclaredVariableNames());
            }
            {
                this.this$0 = deserializedMemberScope;
                super(0);
            }
        });
        this.classNames$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(classNames2){
            final /* synthetic */ Function0 $classNames;

            @NotNull
            public final Set<Name> invoke() {
                return CollectionsKt.toSet((Iterable)this.$classNames.invoke());
            }
            {
                this.$classNames = function0;
                super(0);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ Collection access$computeFunctions(DeserializedMemberScope $this, @NotNull Name name) {
        return $this.computeFunctions(name);
    }

    @NotNull
    public static final /* synthetic */ Collection access$computeProperties(DeserializedMemberScope $this, @NotNull Name name) {
        return $this.computeProperties(name);
    }

    @Nullable
    public static final /* synthetic */ TypeAliasDescriptor access$createTypeAlias(DeserializedMemberScope $this, @NotNull Name name) {
        return $this.createTypeAlias(name);
    }

    @NotNull
    public static final /* synthetic */ Map access$getFunctionProtosBytes$p(DeserializedMemberScope $this) {
        return $this.functionProtosBytes;
    }

    @NotNull
    public static final /* synthetic */ Map access$getPropertyProtosBytes$p(DeserializedMemberScope $this) {
        return $this.propertyProtosBytes;
    }
}

