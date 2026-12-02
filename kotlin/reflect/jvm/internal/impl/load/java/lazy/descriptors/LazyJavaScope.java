/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class LazyJavaScope
extends MemberScopeImpl {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
    @NotNull
    private final NotNullLazyValue<DeclaredMemberIndex> declaredMemberIndex;
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    private final NotNullLazyValue functionNamesLazy$delegate;
    private final NotNullLazyValue propertyNamesLazy$delegate;
    private final NotNullLazyValue classNamesLazy$delegate;
    private final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> properties;
    @NotNull
    private final LazyJavaResolverContext c;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    @NotNull
    protected abstract DeclarationDescriptor getOwnerDescriptor();

    @NotNull
    protected final NotNullLazyValue<DeclaredMemberIndex> getDeclaredMemberIndex() {
        return this.declaredMemberIndex;
    }

    @NotNull
    protected abstract DeclaredMemberIndex computeMemberIndex();

    protected abstract void computeNonDeclaredFunctions(@NotNull Collection<SimpleFunctionDescriptor> var1, @NotNull Name var2);

    @Nullable
    protected abstract ReceiverParameterDescriptor getDispatchReceiverParameter();

    protected boolean isVisibleAsFunction(@NotNull JavaMethodDescriptor $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return true;
    }

    @NotNull
    protected abstract MethodSignatureData resolveMethodSignature(@NotNull JavaMethod var1, @NotNull List<? extends TypeParameterDescriptor> var2, @NotNull KotlinType var3, @NotNull List<? extends ValueParameterDescriptor> var4);

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected final JavaMethodDescriptor resolveMethodToFunctionDescriptor(@NotNull JavaMethod method) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        JavaMethodDescriptor functionDescriptorImpl;
        Intrinsics.checkParameterIsNotNull(method, "method");
        Annotations annotations2 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, method);
        JavaMethodDescriptor javaMethodDescriptor = functionDescriptorImpl = JavaMethodDescriptor.createJavaMethod(this.getOwnerDescriptor(), annotations2, method.getName(), this.c.getComponents().getSourceElementFactory().source(method));
        Intrinsics.checkExpressionValueIsNotNull(javaMethodDescriptor, "functionDescriptorImpl");
        LazyJavaResolverContext c = ContextKt.childForMethod$default(this.c, javaMethodDescriptor, method, 0, 4, null);
        Iterable iterable = $receiver$iv = (Iterable)method.getTypeParameters();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            TypeParameterDescriptor typeParameterDescriptor;
            void p;
            JavaTypeParameter javaTypeParameter = (JavaTypeParameter)item$iv$iv;
            Collection collection = destination$iv$iv;
            if (c.getTypeParameterResolver().resolveTypeParameter((JavaTypeParameter)p) == null) {
                Intrinsics.throwNpe();
            }
            collection.add(typeParameterDescriptor);
        }
        List methodTypeParameters = (List)destination$iv$iv;
        ResolvedValueParameters valueParameters = this.resolveValueParameters(c, functionDescriptorImpl, method.getValueParameters());
        KotlinType returnType = this.computeMethodReturnType(method, c);
        MethodSignatureData effectiveSignature = this.resolveMethodSignature(method, methodTypeParameters, returnType, valueParameters.getDescriptors());
        functionDescriptorImpl.initialize(effectiveSignature.getReceiverType(), this.getDispatchReceiverParameter(), effectiveSignature.getTypeParameters(), effectiveSignature.getValueParameters(), effectiveSignature.getReturnType(), Modality.Companion.convertFromFlags(method.isAbstract(), !method.isFinal()), method.getVisibility(), effectiveSignature.getReceiverType() != null ? MapsKt.mapOf(TuplesKt.to(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER, CollectionsKt.first(valueParameters.getDescriptors()))) : MapsKt.emptyMap());
        functionDescriptorImpl.setParameterNamesStatus(effectiveSignature.getHasStableParameterNames(), valueParameters.getHasSynthesizedNames());
        Collection collection = effectiveSignature.getErrors();
        if (!collection.isEmpty()) {
            c.getComponents().getSignaturePropagator().reportSignatureErrors(functionDescriptorImpl, effectiveSignature.getErrors());
        }
        return functionDescriptorImpl;
    }

    @NotNull
    protected final KotlinType computeMethodReturnType(@NotNull JavaMethod method, @NotNull LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(c, "c");
        boolean annotationMethod = method.getContainingClass().isAnnotationType();
        JavaTypeAttributes returnTypeAttrs = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, annotationMethod, null, 2, null);
        return c.getTypeResolver().transformJavaType(method.getReturnType(), returnTypeAttrs);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    protected final ResolvedValueParameters resolveValueParameters(@NotNull LazyJavaResolverContext c, @NotNull FunctionDescriptor function, @NotNull List<? extends JavaValueParameter> jValueParameters) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(function, "function");
        Intrinsics.checkParameterIsNotNull(jValueParameters, "jValueParameters");
        synthesizedNames = false;
        usedNames = new LinkedHashSet<E>();
        var8_7 = $receiver$iv = CollectionsKt.withIndex((Iterable)jValueParameters);
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (T item$iv$iv : $receiver$iv$iv) {
            var12_11 = (IndexedValue)item$iv$iv;
            var26_22 = destination$iv$iv;
            index = $index_javaParameter.component1();
            javaParameter = (JavaValueParameter)$index_javaParameter.component2();
            annotations = LazyJavaAnnotationsKt.resolveAnnotations(c, javaParameter);
            typeUsage = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null);
            v0 = JvmAnnotationNames.PARAMETER_NAME_FQ_NAME;
            Intrinsics.checkExpressionValueIsNotNull(v0, "JvmAnnotationNames.PARAMETER_NAME_FQ_NAME");
            v1 = annotations.findAnnotation(v0);
            if (v1 == null || (v1 = DescriptorUtilsKt.firstArgument((AnnotationDescriptor)v1)) == null) ** GOTO lbl-1000
            var17_16 = v1;
            v2 = $receiver$iv;
            if (!(v2 instanceof StringValue)) {
                v2 = null;
            }
            if ((v1 = (StringValue)v2) != null) {
                v3 = (String)v1.getValue();
            } else lbl-1000:
            // 2 sources

            {
                v3 = parameterName = null;
            }
            if (javaParameter.isVararg()) {
                v4 = javaParameter.getType();
                if (!(v4 instanceof JavaArrayType)) {
                    v4 = null;
                }
                if ((JavaArrayType)v4 == null) {
                    throw (Throwable)new AssertionError((Object)("Vararg parameter should be an array: " + javaParameter));
                }
                outType = c.getTypeResolver().transformArrayType((JavaArrayType)paramType, typeUsage, true);
                v5 /* !! */  = TuplesKt.to(outType, c.getModule().getBuiltIns().getArrayElementType(outType));
            } else {
                v5 /* !! */  = TuplesKt.to(c.getTypeResolver().transformJavaType(javaParameter.getType(), typeUsage), null);
            }
            var21_20 = v5 /* !! */ ;
            $receiver$iv = var21_20.component1();
            varargElementType = var21_20.component2();
            if (Intrinsics.areEqual(function.getName().asString(), "equals") && jValueParameters.size() == 1 && Intrinsics.areEqual(c.getModule().getBuiltIns().getNullableAnyType(), outType)) {
                v6 = Name.identifier("other");
            } else if (parameterName != null && (paramType = (CharSequence)parameterName).length() > 0 && usedNames.add(parameterName)) {
                v6 = Name.identifier(parameterName);
            } else {
                javaName = javaParameter.getName();
                if (javaName == null) {
                    synthesizedNames = true;
                }
                if ((v6 = javaName) == null) {
                    v6 = Name.identifier("" + 'p' + index);
                }
            }
            name = v6;
            v7 = function;
            v8 = name;
            Intrinsics.checkExpressionValueIsNotNull(v8, "name");
            var27_23 = new ValueParameterDescriptorImpl(v7, null, index, annotations, v8, (KotlinType)outType, false, false, false, varargElementType, c.getComponents().getSourceElementFactory().source(javaParameter));
            var26_22.add(var27_23);
        }
        descriptors = CollectionsKt.toList((List)destination$iv$iv);
        return new ResolvedValueParameters(descriptors, synthesizedNames);
    }

    private final Set<Name> getFunctionNamesLazy() {
        return (Set)StorageKt.getValue(this.functionNamesLazy$delegate, (Object)this, $$delegatedProperties[0]);
    }

    private final Set<Name> getPropertyNamesLazy() {
        return (Set)StorageKt.getValue(this.propertyNamesLazy$delegate, (Object)this, $$delegatedProperties[1]);
    }

    @Override
    @NotNull
    public Set<Name> getFunctionNames() {
        return this.getFunctionNamesLazy();
    }

    @Override
    @NotNull
    public Set<Name> getVariableNames() {
        return this.getPropertyNamesLazy();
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

    @NotNull
    protected abstract Set<Name> computeFunctionNames(@NotNull DescriptorKindFilter var1, @Nullable Function1<? super Name, Boolean> var2);

    protected abstract void computeNonDeclaredProperties(@NotNull Name var1, @NotNull Collection<PropertyDescriptor> var2);

    @NotNull
    protected abstract Set<Name> computePropertyNames(@NotNull DescriptorKindFilter var1, @Nullable Function1<? super Name, Boolean> var2);

    private final PropertyDescriptor resolveProperty(JavaField field) {
        KotlinType propertyType;
        PropertyDescriptorImpl propertyDescriptor = this.createPropertyDescriptor(field);
        propertyDescriptor.initialize(null, null);
        KotlinType kotlinType = propertyType = this.getPropertyType(field);
        PropertyDescriptorImpl propertyDescriptorImpl = propertyDescriptor;
        List list = CollectionsKt.emptyList();
        propertyDescriptorImpl.setType(kotlinType, list, this.getDispatchReceiverParameter(), (KotlinType)null);
        if (DescriptorUtils.shouldRecordInitializerForProperty(propertyDescriptor, propertyDescriptor.getType())) {
            propertyDescriptor.setCompileTimeInitializer(this.c.getStorageManager().createNullableLazyValue(new Function0<ConstantValue<?>>(this, field, propertyDescriptor){
                final /* synthetic */ LazyJavaScope this$0;
                final /* synthetic */ JavaField $field;
                final /* synthetic */ PropertyDescriptorImpl $propertyDescriptor;

                @Nullable
                public final ConstantValue<?> invoke() {
                    return this.this$0.getC().getComponents().getJavaPropertyInitializerEvaluator().getInitializerConstant(this.$field, this.$propertyDescriptor);
                }
                {
                    this.this$0 = lazyJavaScope;
                    this.$field = javaField;
                    this.$propertyDescriptor = propertyDescriptorImpl;
                    super(0);
                }
            }));
        }
        this.c.getComponents().getJavaResolverCache().recordField(field, propertyDescriptor);
        return propertyDescriptor;
    }

    private final PropertyDescriptorImpl createPropertyDescriptor(JavaField field) {
        boolean isVar = !field.isFinal();
        Annotations annotations2 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, field);
        JavaPropertyDescriptor javaPropertyDescriptor = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations2, Modality.FINAL, field.getVisibility(), isVar, field.getName(), this.c.getComponents().getSourceElementFactory().source(field), this.isFinalStatic(field));
        Intrinsics.checkExpressionValueIsNotNull(javaPropertyDescriptor, "JavaPropertyDescriptor.c\u2026d.isFinalStatic\n        )");
        return javaPropertyDescriptor;
    }

    private final boolean isFinalStatic(@NotNull JavaField $receiver) {
        return $receiver.isFinal() && $receiver.isStatic();
    }

    private final KotlinType getPropertyType(JavaField field) {
        boolean isNotNullable;
        KotlinType propertyType = this.c.getTypeResolver().transformJavaType(field.getType(), JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null));
        boolean bl = isNotNullable = (KotlinBuiltIns.isPrimitiveType(propertyType) || KotlinBuiltIns.isString(propertyType)) && this.isFinalStatic(field) && field.getHasConstantNotNullInitializer();
        if (isNotNullable) {
            KotlinType kotlinType = TypeUtils.makeNotNullable(propertyType);
            Intrinsics.checkExpressionValueIsNotNull(kotlinType, "TypeUtils.makeNotNullable(propertyType)");
            return kotlinType;
        }
        return propertyType;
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

    @Override
    @NotNull
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return (Collection)this.allDescriptors.invoke();
    }

    @NotNull
    protected final List<DeclarationDescriptor> computeDescriptors(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        Intrinsics.checkParameterIsNotNull(location, "location");
        LinkedHashSet<CallableMemberDescriptor> result = new LinkedHashSet<CallableMemberDescriptor>();
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (Name name : this.computeClassNames(kindFilter, nameFilter)) {
                if (!nameFilter.invoke(name).booleanValue()) continue;
                kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull((Collection)result, this.getContributedClassifier(name, location));
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (Name name : this.computeFunctionNames(kindFilter, nameFilter)) {
                if (!nameFilter.invoke(name).booleanValue()) continue;
                result.addAll(this.getContributedFunctions(name, location));
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (Name name : this.computePropertyNames(kindFilter, nameFilter)) {
                if (!nameFilter.invoke(name).booleanValue()) continue;
                result.addAll(this.getContributedVariables(name, location));
            }
        }
        return CollectionsKt.toList((Iterable)result);
    }

    @NotNull
    protected abstract Set<Name> computeClassNames(@NotNull DescriptorKindFilter var1, @Nullable Function1<? super Name, Boolean> var2);

    @NotNull
    public String toString() {
        return "Lazy scope for " + this.getOwnerDescriptor();
    }

    @NotNull
    protected final LazyJavaResolverContext getC() {
        return this.c;
    }

    public LazyJavaScope(@NotNull LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        this.c = c;
        Function0 function0 = new Function0<List<? extends DeclarationDescriptor>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final List<DeclarationDescriptor> invoke() {
                return this.this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
            }
            {
                this.this$0 = lazyJavaScope;
                super(0);
            }
        };
        StorageManager storageManager = this.c.getStorageManager();
        LazyJavaScope lazyJavaScope = this;
        List list = CollectionsKt.emptyList();
        lazyJavaScope.allDescriptors = storageManager.createRecursionTolerantLazyValue(function0, list);
        this.declaredMemberIndex = this.c.getStorageManager().createLazyValue((Function0)new Function0<DeclaredMemberIndex>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final DeclaredMemberIndex invoke() {
                return this.this$0.computeMemberIndex();
            }
            {
                this.this$0 = lazyJavaScope;
                super(0);
            }
        });
        this.functions = this.c.getStorageManager().createMemoizedFunction((Function1)new Function1<Name, List<? extends SimpleFunctionDescriptor>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final List<SimpleFunctionDescriptor> invoke(@NotNull Name name) {
                Intrinsics.checkParameterIsNotNull(name, "name");
                LinkedHashSet<JavaMethodDescriptor> result = new LinkedHashSet<JavaMethodDescriptor>();
                for (JavaMethod method : ((DeclaredMemberIndex)this.this$0.getDeclaredMemberIndex().invoke()).findMethodsByName(name)) {
                    JavaMethodDescriptor descriptor2 = this.this$0.resolveMethodToFunctionDescriptor(method);
                    if (!this.this$0.isVisibleAsFunction(descriptor2)) continue;
                    this.this$0.getC().getComponents().getJavaResolverCache().recordMethod(method, descriptor2);
                    result.add(descriptor2);
                }
                OverridingUtilsKt.retainMostSpecificInEachOverridableGroup((Collection)result);
                this.this$0.computeNonDeclaredFunctions((Collection<SimpleFunctionDescriptor>)result, name);
                return CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), (Collection)result));
            }
            {
                this.this$0 = lazyJavaScope;
                super(1);
            }
        });
        this.functionNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return this.this$0.computeFunctionNames(DescriptorKindFilter.FUNCTIONS, null);
            }
            {
                this.this$0 = lazyJavaScope;
                super(0);
            }
        });
        this.propertyNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return this.this$0.computePropertyNames(DescriptorKindFilter.VARIABLES, null);
            }
            {
                this.this$0 = lazyJavaScope;
                super(0);
            }
        });
        this.classNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return this.this$0.computeClassNames(DescriptorKindFilter.CLASSIFIERS, null);
            }
            {
                this.this$0 = lazyJavaScope;
                super(0);
            }
        });
        this.properties = this.c.getStorageManager().createMemoizedFunction((Function1)new Function1<Name, List<? extends PropertyDescriptor>>(this){
            final /* synthetic */ LazyJavaScope this$0;

            @NotNull
            public final List<PropertyDescriptor> invoke(@NotNull Name name) {
                Intrinsics.checkParameterIsNotNull(name, "name");
                ArrayList<PropertyDescriptor> properties2 = new ArrayList<PropertyDescriptor>();
                JavaField field = ((DeclaredMemberIndex)this.this$0.getDeclaredMemberIndex().invoke()).findFieldByName(name);
                if (field != null && !field.isEnumEntry()) {
                    properties2.add(LazyJavaScope.access$resolveProperty(this.this$0, field));
                }
                this.this$0.computeNonDeclaredProperties(name, (Collection<PropertyDescriptor>)properties2);
                return DescriptorUtils.isAnnotationClass(this.this$0.getOwnerDescriptor()) ? CollectionsKt.toList((Iterable)properties2) : CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), (Collection)properties2));
            }
            {
                this.this$0 = lazyJavaScope;
                super(1);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ PropertyDescriptor access$resolveProperty(LazyJavaScope $this, @NotNull JavaField field) {
        return $this.resolveProperty(field);
    }

    protected static final class MethodSignatureData {
        @NotNull
        private final KotlinType returnType;
        @Nullable
        private final KotlinType receiverType;
        @NotNull
        private final List<ValueParameterDescriptor> valueParameters;
        @NotNull
        private final List<TypeParameterDescriptor> typeParameters;
        private final boolean hasStableParameterNames;
        @NotNull
        private final List<String> errors;

        @NotNull
        public final KotlinType getReturnType() {
            return this.returnType;
        }

        @Nullable
        public final KotlinType getReceiverType() {
            return this.receiverType;
        }

        @NotNull
        public final List<ValueParameterDescriptor> getValueParameters() {
            return this.valueParameters;
        }

        @NotNull
        public final List<TypeParameterDescriptor> getTypeParameters() {
            return this.typeParameters;
        }

        public final boolean getHasStableParameterNames() {
            return this.hasStableParameterNames;
        }

        @NotNull
        public final List<String> getErrors() {
            return this.errors;
        }

        public MethodSignatureData(@NotNull KotlinType returnType, @Nullable KotlinType receiverType, @NotNull List<? extends ValueParameterDescriptor> valueParameters, @NotNull List<? extends TypeParameterDescriptor> typeParameters2, boolean hasStableParameterNames, @NotNull List<String> errors) {
            Intrinsics.checkParameterIsNotNull(returnType, "returnType");
            Intrinsics.checkParameterIsNotNull(valueParameters, "valueParameters");
            Intrinsics.checkParameterIsNotNull(typeParameters2, "typeParameters");
            Intrinsics.checkParameterIsNotNull(errors, "errors");
            this.returnType = returnType;
            this.receiverType = receiverType;
            this.valueParameters = valueParameters;
            this.typeParameters = typeParameters2;
            this.hasStableParameterNames = hasStableParameterNames;
            this.errors = errors;
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.returnType + ", receiverType=" + this.receiverType + ", valueParameters=" + this.valueParameters + ", typeParameters=" + this.typeParameters + ", hasStableParameterNames=" + this.hasStableParameterNames + ", errors=" + this.errors + ")";
        }

        public int hashCode() {
            KotlinType kotlinType = this.returnType;
            KotlinType kotlinType2 = this.receiverType;
            List<ValueParameterDescriptor> list = this.valueParameters;
            List<TypeParameterDescriptor> list2 = this.typeParameters;
            int n = ((((kotlinType != null ? ((Object)kotlinType).hashCode() : 0) * 31 + (kotlinType2 != null ? ((Object)kotlinType2).hashCode() : 0)) * 31 + (list != null ? ((Object)list).hashCode() : 0)) * 31 + (list2 != null ? ((Object)list2).hashCode() : 0)) * 31;
            int n2 = this.hasStableParameterNames ? 1 : 0;
            if (n2 != 0) {
                n2 = 1;
            }
            List<String> list3 = this.errors;
            return (n + n2) * 31 + (list3 != null ? ((Object)list3).hashCode() : 0);
        }

        public boolean equals(Object object) {
            block3: {
                block2: {
                    if (this == object) break block2;
                    if (!(object instanceof MethodSignatureData)) break block3;
                    MethodSignatureData methodSignatureData = (MethodSignatureData)object;
                    if (!Intrinsics.areEqual(this.returnType, methodSignatureData.returnType) || !Intrinsics.areEqual(this.receiverType, methodSignatureData.receiverType) || !Intrinsics.areEqual(this.valueParameters, methodSignatureData.valueParameters) || !Intrinsics.areEqual(this.typeParameters, methodSignatureData.typeParameters) || !(this.hasStableParameterNames == methodSignatureData.hasStableParameterNames) || !Intrinsics.areEqual(this.errors, methodSignatureData.errors)) break block3;
                }
                return true;
            }
            return false;
        }
    }

    protected static final class ResolvedValueParameters {
        @NotNull
        private final List<ValueParameterDescriptor> descriptors;
        private final boolean hasSynthesizedNames;

        @NotNull
        public final List<ValueParameterDescriptor> getDescriptors() {
            return this.descriptors;
        }

        public final boolean getHasSynthesizedNames() {
            return this.hasSynthesizedNames;
        }

        public ResolvedValueParameters(@NotNull List<? extends ValueParameterDescriptor> descriptors, boolean hasSynthesizedNames) {
            Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
            this.descriptors = descriptors;
            this.hasSynthesizedNames = hasSynthesizedNames;
        }
    }
}

