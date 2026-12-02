/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationWithTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotationsWithPossibleTargets;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotationsWithPossibleTargets;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MemberDeserializer {
    private final AnnotationDeserializer annotationDeserializer;
    private final DeserializationContext c;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final PropertyDescriptor loadProperty(@NotNull ProtoBuf.Property proto) {
        block22: {
            block21: {
                block20: {
                    block19: {
                        Intrinsics.checkParameterIsNotNull(proto, "proto");
                        flags = proto.hasFlags() != false ? proto.getFlags() : this.loadOldFlags(proto.getOldFlags());
                        v0 = this.c.getContainingDeclaration();
                        v1 = this.getAnnotations(proto, flags, AnnotatedCallableKind.PROPERTY);
                        v2 = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags));
                        v3 = ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(flags));
                        Intrinsics.checkExpressionValueIsNotNull(v3, "ProtoEnumFlags.visibilit\u2026gs.VISIBILITY.get(flags))");
                        v4 = Flags.IS_VAR.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v4, "Flags.IS_VAR.get(flags)");
                        v5 = v4;
                        v6 = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
                        v7 = ProtoEnumFlags.INSTANCE.memberKind(Flags.MEMBER_KIND.get(flags));
                        v8 = Flags.IS_LATEINIT.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v8, "Flags.IS_LATEINIT.get(flags)");
                        v9 = v8;
                        v10 = Flags.IS_CONST.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v10, "Flags.IS_CONST.get(flags)");
                        v11 = v10;
                        v12 = Flags.IS_EXTERNAL_PROPERTY.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v12, "Flags.IS_EXTERNAL_PROPERTY.get(flags)");
                        v13 = v12;
                        v14 = Flags.IS_DELEGATED.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v14, "Flags.IS_DELEGATED.get(flags)");
                        v15 = v14;
                        v16 = Flags.IS_EXPECT_PROPERTY.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v16, "Flags.IS_EXPECT_PROPERTY.get(flags)");
                        property = new DeserializedPropertyDescriptor(v0, null, v1, v2, v3, v5, v6, v7, v9, v11, v13, v15, v16, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
                        v17 = property;
                        v18 = proto.getTypeParameterList();
                        Intrinsics.checkExpressionValueIsNotNull(v18, "proto.typeParameterList");
                        local = DeserializationContext.childContext$default(this.c, v17, v18, null, null, 12, null);
                        v19 = hasGetter = Flags.HAS_GETTER.get(flags);
                        Intrinsics.checkExpressionValueIsNotNull(v19, "hasGetter");
                        receiverAnnotations = v19 != false && ProtoTypeTableUtilKt.hasReceiver(proto) != false ? MemberDeserializer.getReceiverParameterAnnotations$default(this, proto, AnnotatedCallableKind.PROPERTY_GETTER, null, 4, null) : Annotations.Companion.getEMPTY();
                        v20 = property;
                        v21 = TypeDeserializer.type$default(local.getTypeDeserializer(), ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable()), null, 2, null);
                        v22 = local.getTypeDeserializer().getOwnTypeParameters();
                        v23 = this.getDispatchReceiverParameter();
                        v24 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
                        if (v24 != null) {
                            var7_7 = v24;
                            var20_8 = v23;
                            var19_9 /* !! */  = v22;
                            var18_10 /* !! */  = v21;
                            var17_11 = v20;
                            it = var7_7;
                            var21_15 = local.getTypeDeserializer().type(it, receiverAnnotations);
                            v20 = var17_11;
                            v21 = var18_10 /* !! */ ;
                            v22 = var19_9 /* !! */ ;
                            v23 = var20_8;
                            v25 = var21_15;
                        } else {
                            v25 = null;
                        }
                        v20.setType(v21, v22, v23, v25);
                        if (!hasGetter.booleanValue()) break block19;
                        getterFlags = proto.getGetterFlags();
                        if (!proto.hasGetterFlags()) ** GOTO lbl-1000
                        v26 = Flags.IS_NOT_DEFAULT.get(getterFlags);
                        Intrinsics.checkExpressionValueIsNotNull(v26, "Flags.IS_NOT_DEFAULT.get(getterFlags)");
                        if (v26.booleanValue()) {
                            v27 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v27 = isNotDefault = false;
                        }
                        if (!proto.hasGetterFlags()) ** GOTO lbl-1000
                        v28 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
                        Intrinsics.checkExpressionValueIsNotNull(v28, "Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags)");
                        if (v28.booleanValue()) {
                            v29 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v29 = isExternal = false;
                        }
                        if (!proto.hasGetterFlags()) ** GOTO lbl-1000
                        v30 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
                        Intrinsics.checkExpressionValueIsNotNull(v30, "Flags.IS_INLINE_ACCESSOR.get(getterFlags)");
                        if (v30.booleanValue()) {
                            v31 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v31 = false;
                        }
                        isInline = v31;
                        annotations = this.getAnnotations(proto, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
                        if (isNotDefault) {
                            v32 = new PropertyGetterDescriptorImpl(property, annotations, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(getterFlags)), isNotDefault == false, isExternal, isInline, property.getKind(), null, SourceElement.NO_SOURCE);
                        } else {
                            v33 = DescriptorFactory.createDefaultGetter(property, annotations);
                            v32 = v33;
                            Intrinsics.checkExpressionValueIsNotNull(v33, "DescriptorFactory.create\u2026er(property, annotations)");
                        }
                        getter = v32;
                        getter.initialize(property.getReturnType());
                        v34 = getter;
                        break block20;
                    }
                    v34 = null;
                }
                getter = v34;
                v35 = Flags.HAS_SETTER.get(flags);
                Intrinsics.checkExpressionValueIsNotNull(v35, "Flags.HAS_SETTER.get(flags)");
                if (!v35.booleanValue()) break block21;
                setterFlags = proto.getSetterFlags();
                if (!proto.hasSetterFlags()) ** GOTO lbl-1000
                v36 = Flags.IS_NOT_DEFAULT.get(setterFlags);
                Intrinsics.checkExpressionValueIsNotNull(v36, "Flags.IS_NOT_DEFAULT.get(setterFlags)");
                if (v36.booleanValue()) {
                    v37 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v37 = isNotDefault = false;
                }
                if (!proto.hasSetterFlags()) ** GOTO lbl-1000
                v38 = Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags);
                Intrinsics.checkExpressionValueIsNotNull(v38, "Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags)");
                if (v38.booleanValue()) {
                    v39 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v39 = isExternal = false;
                }
                if (!proto.hasGetterFlags()) ** GOTO lbl-1000
                v40 = Flags.IS_INLINE_ACCESSOR.get(setterFlags);
                Intrinsics.checkExpressionValueIsNotNull(v40, "Flags.IS_INLINE_ACCESSOR.get(setterFlags)");
                if (v40.booleanValue()) {
                    v41 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v41 = false;
                }
                isInline = v41;
                annotations = this.getAnnotations(proto, setterFlags, AnnotatedCallableKind.PROPERTY_SETTER);
                if (isNotDefault) {
                    setter = new PropertySetterDescriptorImpl(property, annotations, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(setterFlags)), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(setterFlags)), isNotDefault == false, isExternal, isInline, property.getKind(), null, SourceElement.NO_SOURCE);
                    var18_10 /* !! */  = setter;
                    var17_11 = local;
                    var19_9 /* !! */  = CollectionsKt.emptyList();
                    setterLocal = DeserializationContext.childContext$default((DeserializationContext)var17_11, (DeclarationDescriptor)var18_10 /* !! */ , var19_9 /* !! */ , null, null, 12, null);
                    valueParameters = setterLocal.getMemberDeserializer().valueParameters(CollectionsKt.listOf(proto.getSetterValueParameter()), proto, AnnotatedCallableKind.PROPERTY_SETTER);
                    setter.initialize(CollectionsKt.single(valueParameters));
                    v42 = setter;
                } else {
                    v43 = DescriptorFactory.createDefaultSetter(property, annotations);
                    v42 = v43;
                    Intrinsics.checkExpressionValueIsNotNull(v43, "DescriptorFactory.create\u2026er(property, annotations)");
                }
                break block22;
            }
            v42 = null;
        }
        setter = v42;
        v44 = Flags.HAS_CONSTANT.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(v44, "Flags.HAS_CONSTANT.get(flags)");
        if (v44.booleanValue()) {
            property.setCompileTimeInitializer(this.c.getStorageManager().createNullableLazyValue((Function0)new Function0<ConstantValue<?>>(this, proto, property){
                final /* synthetic */ MemberDeserializer this$0;
                final /* synthetic */ ProtoBuf.Property $proto;
                final /* synthetic */ DeserializedPropertyDescriptor $property;

                @Nullable
                public final ConstantValue<?> invoke() {
                    ProtoContainer protoContainer = MemberDeserializer.access$asProtoContainer(this.this$0, MemberDeserializer.access$getC$p(this.this$0).getContainingDeclaration());
                    if (protoContainer == null) {
                        Intrinsics.throwNpe();
                    }
                    ProtoContainer container = protoContainer;
                    AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>, AnnotationWithTarget> annotationAndConstantLoader = MemberDeserializer.access$getC$p(this.this$0).getComponents().getAnnotationAndConstantLoader();
                    KotlinType kotlinType = this.$property.getReturnType();
                    Intrinsics.checkExpressionValueIsNotNull(kotlinType, "property.returnType");
                    return annotationAndConstantLoader.loadPropertyConstant(container, this.$proto, kotlinType);
                }
                {
                    this.this$0 = memberDeserializer;
                    this.$proto = property;
                    this.$property = deserializedPropertyDescriptor;
                    super(0);
                }
            }));
        }
        property.initialize(getter, setter);
        return property;
    }

    private final int loadOldFlags(int oldFlags) {
        int lowSixBits = oldFlags & 0x3F;
        int rest = oldFlags >> 8 << 6;
        return lowSixBits + rest;
    }

    @NotNull
    public final SimpleFunctionDescriptor loadFunction(@NotNull ProtoBuf.Function proto) {
        KotlinType kotlinType;
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        int flags = proto.hasFlags() ? proto.getFlags() : this.loadOldFlags(proto.getOldFlags());
        Annotations annotations2 = this.getAnnotations(proto, flags, AnnotatedCallableKind.FUNCTION);
        Annotations receiverAnnotations = ProtoTypeTableUtilKt.hasReceiver(proto) ? MemberDeserializer.getReceiverParameterAnnotations$default(this, proto, AnnotatedCallableKind.FUNCTION, null, 4, null) : Annotations.Companion.getEMPTY();
        DeserializedSimpleFunctionDescriptor function = new DeserializedSimpleFunctionDescriptor(this.c.getContainingDeclaration(), null, annotations2, NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName()), ProtoEnumFlags.INSTANCE.memberKind(Flags.MEMBER_KIND.get(flags)), proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), null, 1024, null);
        DeclarationDescriptor declarationDescriptor = function;
        List<ProtoBuf.TypeParameter> list = proto.getTypeParameterList();
        Intrinsics.checkExpressionValueIsNotNull(list, "proto.typeParameterList");
        DeserializationContext local = DeserializationContext.childContext$default(this.c, declarationDescriptor, list, null, null, 12, null);
        DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = function;
        ProtoBuf.Type type2 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
        if (type2 != null) {
            ProtoBuf.Type type3 = type2;
            DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor2 = deserializedSimpleFunctionDescriptor;
            ProtoBuf.Type it = type3;
            KotlinType kotlinType2 = local.getTypeDeserializer().type(it, receiverAnnotations);
            deserializedSimpleFunctionDescriptor = deserializedSimpleFunctionDescriptor2;
            kotlinType = kotlinType2;
        } else {
            kotlinType = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor = this.getDispatchReceiverParameter();
        List<TypeParameterDescriptor> list2 = local.getTypeDeserializer().getOwnTypeParameters();
        MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        List<ProtoBuf.ValueParameter> list3 = proto.getValueParameterList();
        Intrinsics.checkExpressionValueIsNotNull(list3, "proto.valueParameterList");
        deserializedSimpleFunctionDescriptor.initialize(kotlinType, receiverParameterDescriptor, list2, memberDeserializer.valueParameters(list3, proto, AnnotatedCallableKind.FUNCTION), TypeDeserializer.type$default(local.getTypeDeserializer(), ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable()), null, 2, null), ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags)), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(flags)), MapsKt.emptyMap());
        Boolean bl = Flags.IS_OPERATOR.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl, "Flags.IS_OPERATOR.get(flags)");
        function.setOperator(bl);
        Boolean bl2 = Flags.IS_INFIX.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl2, "Flags.IS_INFIX.get(flags)");
        function.setInfix(bl2);
        Boolean bl3 = Flags.IS_EXTERNAL_FUNCTION.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl3, "Flags.IS_EXTERNAL_FUNCTION.get(flags)");
        function.setExternal(bl3);
        Boolean bl4 = Flags.IS_INLINE.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl4, "Flags.IS_INLINE.get(flags)");
        function.setInline(bl4);
        Boolean bl5 = Flags.IS_TAILREC.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl5, "Flags.IS_TAILREC.get(flags)");
        function.setTailrec(bl5);
        Boolean bl6 = Flags.IS_SUSPEND.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl6, "Flags.IS_SUSPEND.get(flags)");
        function.setSuspend(bl6);
        Boolean bl7 = Flags.IS_EXPECT_FUNCTION.get(flags);
        Intrinsics.checkExpressionValueIsNotNull(bl7, "Flags.IS_EXPECT_FUNCTION.get(flags)");
        function.setExpect(bl7);
        Pair<FunctionDescriptor.UserDataKey<?>, Object> mapValueForContract = this.c.getComponents().getContractDeserializer().deserializeContractFromFunction(proto, function, this.c.getTypeTable(), this.c.getTypeDeserializer());
        if (mapValueForContract != null) {
            function.putInUserDataMap(mapValueForContract.getFirst(), mapValueForContract.getSecond());
        }
        return function;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final TypeAliasDescriptor loadTypeAlias(@NotNull ProtoBuf.TypeAlias proto) {
        Collection<AnnotationDescriptor> collection;
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        List<ProtoBuf.Annotation> list = proto.getAnnotationList();
        Intrinsics.checkExpressionValueIsNotNull(list, "proto.annotationList");
        Iterable iterable = $receiver$iv = (Iterable)list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void it;
            ProtoBuf.Annotation annotation = (ProtoBuf.Annotation)item$iv$iv;
            collection = destination$iv$iv;
            void v1 = it;
            Intrinsics.checkExpressionValueIsNotNull(v1, "it");
            AnnotationDescriptor annotationDescriptor = this.annotationDeserializer.deserializeAnnotation((ProtoBuf.Annotation)v1, this.c.getNameResolver());
            collection.add(annotationDescriptor);
        }
        collection = (List)destination$iv$iv;
        List list2 = collection;
        AnnotationsImpl annotations2 = new AnnotationsImpl(list2);
        Visibility visibility = ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(proto.getFlags()));
        StorageManager storageManager = this.c.getStorageManager();
        DeclarationDescriptor declarationDescriptor = this.c.getContainingDeclaration();
        Annotations annotations3 = annotations2;
        Name name = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
        Visibility visibility2 = visibility;
        Intrinsics.checkExpressionValueIsNotNull(visibility2, "visibility");
        DeserializedTypeAliasDescriptor typeAlias = new DeserializedTypeAliasDescriptor(storageManager, declarationDescriptor, annotations3, name, visibility2, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
        DeclarationDescriptor declarationDescriptor2 = typeAlias;
        List<ProtoBuf.TypeParameter> list3 = proto.getTypeParameterList();
        Intrinsics.checkExpressionValueIsNotNull(list3, "proto.typeParameterList");
        DeserializationContext local = DeserializationContext.childContext$default(this.c, declarationDescriptor2, list3, null, null, 12, null);
        typeAlias.initialize(local.getTypeDeserializer().getOwnTypeParameters(), TypeDeserializer.simpleType$default(local.getTypeDeserializer(), ProtoTypeTableUtilKt.underlyingType(proto, this.c.getTypeTable()), null, 2, null), TypeDeserializer.simpleType$default(local.getTypeDeserializer(), ProtoTypeTableUtilKt.expandedType(proto, this.c.getTypeTable()), null, 2, null));
        return typeAlias;
    }

    private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
        DeclarationDescriptor declarationDescriptor = this.c.getContainingDeclaration();
        if (!(declarationDescriptor instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
        return classDescriptor != null ? classDescriptor.getThisAsReceiverParameter() : null;
    }

    @NotNull
    public final ClassConstructorDescriptor loadConstructor(@NotNull ProtoBuf.Constructor proto, boolean isPrimary) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        DeclarationDescriptor declarationDescriptor = this.c.getContainingDeclaration();
        if (declarationDescriptor == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        ClassDescriptor classDescriptor = (ClassDescriptor)declarationDescriptor;
        DeserializedClassConstructorDescriptor descriptor2 = new DeserializedClassConstructorDescriptor(classDescriptor, null, this.getAnnotations(proto, proto.getFlags(), AnnotatedCallableKind.FUNCTION), isPrimary, CallableMemberDescriptor.Kind.DECLARATION, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), null, 1024, null);
        DeclarationDescriptor declarationDescriptor2 = descriptor2;
        DeserializationContext deserializationContext = this.c;
        List list = CollectionsKt.emptyList();
        DeserializationContext local = DeserializationContext.childContext$default(deserializationContext, declarationDescriptor2, list, null, null, 12, null);
        MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        List<ProtoBuf.ValueParameter> list2 = proto.getValueParameterList();
        Intrinsics.checkExpressionValueIsNotNull(list2, "proto.valueParameterList");
        descriptor2.initialize(memberDeserializer.valueParameters(list2, proto, AnnotatedCallableKind.FUNCTION), ProtoEnumFlags.INSTANCE.visibility(Flags.VISIBILITY.get(proto.getFlags())));
        descriptor2.setReturnType(classDescriptor.getDefaultType());
        return descriptor2;
    }

    private final Annotations getAnnotations(MessageLite proto, int flags, AnnotatedCallableKind kind) {
        if (!Flags.HAS_ANNOTATIONS.get(flags).booleanValue()) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotationsWithPossibleTargets(this.c.getStorageManager(), (Function0<? extends List<AnnotationWithTarget>>)new Function0<List<? extends AnnotationWithTarget>>(this, proto, kind){
            final /* synthetic */ MemberDeserializer this$0;
            final /* synthetic */ MessageLite $proto;
            final /* synthetic */ AnnotatedCallableKind $kind;

            @NotNull
            public final List<AnnotationWithTarget> invoke() {
                Object object;
                List<T> list;
                ProtoContainer protoContainer;
                ProtoContainer protoContainer2 = MemberDeserializer.access$asProtoContainer(this.this$0, MemberDeserializer.access$getC$p(this.this$0).getContainingDeclaration());
                if (protoContainer2 != null) {
                    ProtoContainer it = protoContainer = protoContainer2;
                    list = CollectionsKt.toList((Iterable)MemberDeserializer.access$getC$p(this.this$0).getComponents().getAnnotationAndConstantLoader().loadCallableAnnotations(it, this.$proto, this.$kind));
                } else {
                    list = null;
                }
                if ((object = (protoContainer = list)) == null) {
                    object = CollectionsKt.emptyList();
                }
                return object;
            }
            {
                this.this$0 = memberDeserializer;
                this.$proto = messageLite;
                this.$kind = annotatedCallableKind;
                super(0);
            }
        });
    }

    private final Annotations getReceiverParameterAnnotations(MessageLite proto, AnnotatedCallableKind kind, AnnotatedCallableKind receiverTargetedKind) {
        return new DeserializedAnnotationsWithPossibleTargets(this.c.getStorageManager(), (Function0<? extends List<AnnotationWithTarget>>)new Function0<List<? extends AnnotationWithTarget>>(this, proto, receiverTargetedKind){
            final /* synthetic */ MemberDeserializer this$0;
            final /* synthetic */ MessageLite $proto;
            final /* synthetic */ AnnotatedCallableKind $receiverTargetedKind;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final List<AnnotationWithTarget> invoke() {
                Object object;
                List<T> list;
                ProtoContainer protoContainer;
                ProtoContainer protoContainer2 = MemberDeserializer.access$asProtoContainer(this.this$0, MemberDeserializer.access$getC$p(this.this$0).getContainingDeclaration());
                if (protoContainer2 != null) {
                    void $receiver$iv$iv;
                    ProtoContainer it = protoContainer = protoContainer2;
                    Iterable $receiver$iv = MemberDeserializer.access$getC$p(this.this$0).getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(it, this.$proto, this.$receiverTargetedKind);
                    Iterable iterable = $receiver$iv;
                    Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                    for (T item$iv$iv : $receiver$iv$iv) {
                        void it2;
                        AnnotationDescriptor annotationDescriptor = (AnnotationDescriptor)item$iv$iv;
                        Collection collection = destination$iv$iv;
                        AnnotationWithTarget annotationWithTarget = new AnnotationWithTarget((AnnotationDescriptor)it2, AnnotationUseSiteTarget.RECEIVER);
                        collection.add(annotationWithTarget);
                    }
                    list = CollectionsKt.toList((List)destination$iv$iv);
                } else {
                    list = null;
                }
                if ((object = (protoContainer = list)) == null) {
                    object = CollectionsKt.emptyList();
                }
                return object;
            }
            {
                this.this$0 = memberDeserializer;
                this.$proto = messageLite;
                this.$receiverTargetedKind = annotatedCallableKind;
                super(0);
            }
        });
    }

    static /* bridge */ /* synthetic */ Annotations getReceiverParameterAnnotations$default(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, AnnotatedCallableKind annotatedCallableKind2, int n, Object object) {
        if ((n & 4) != 0) {
            annotatedCallableKind2 = annotatedCallableKind;
        }
        return memberDeserializer.getReceiverParameterAnnotations(messageLite, annotatedCallableKind, annotatedCallableKind2);
    }

    /*
     * Unable to fully structure code
     */
    private final List<ValueParameterDescriptor> valueParameters(List<ProtoBuf.ValueParameter> valueParameters, MessageLite callable, AnnotatedCallableKind kind) {
        v0 = this.c.getContainingDeclaration();
        if (v0 == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        }
        callableDescriptor = (CallableDescriptor)v0;
        v1 = callableDescriptor.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(v1, "callableDescriptor.containingDeclaration");
        containerOfCallable = this.asProtoContainer(v1);
        var7_7 = $receiver$iv = (Iterable)valueParameters;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        index$iv$iv = 0;
        for (T item$iv$iv : $receiver$iv$iv) {
            v2 = index$iv$iv++;
            var12_12 = (ProtoBuf.ValueParameter)item$iv$iv;
            var13_13 = v2;
            var34_28 = destination$iv$iv;
            v3 = flags = proto.hasFlags() != false ? proto.getFlags() : 0;
            if (containerOfCallable == null) ** GOTO lbl-1000
            v4 = Flags.HAS_ANNOTATIONS.get(flags);
            Intrinsics.checkExpressionValueIsNotNull(v4, "Flags.HAS_ANNOTATIONS.get(flags)");
            if (v4.booleanValue()) {
                v5 = new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new Function0<List<? extends AnnotationDescriptor>>((int)i, (ProtoBuf.ValueParameter)proto, this, containerOfCallable, callable, kind, callableDescriptor){
                    final /* synthetic */ int $i;
                    final /* synthetic */ ProtoBuf.ValueParameter $proto;
                    final /* synthetic */ MemberDeserializer this$0;
                    final /* synthetic */ ProtoContainer $containerOfCallable$inlined;
                    final /* synthetic */ MessageLite $callable$inlined;
                    final /* synthetic */ AnnotatedCallableKind $kind$inlined;
                    final /* synthetic */ CallableDescriptor $callableDescriptor$inlined;
                    {
                        this.$i = n;
                        this.$proto = valueParameter;
                        this.this$0 = memberDeserializer;
                        this.$containerOfCallable$inlined = protoContainer;
                        this.$callable$inlined = messageLite;
                        this.$kind$inlined = annotatedCallableKind;
                        this.$callableDescriptor$inlined = callableDescriptor;
                        super(0);
                    }

                    @NotNull
                    public final List<AnnotationDescriptor> invoke() {
                        return CollectionsKt.toList((Iterable)MemberDeserializer.access$getC$p(this.this$0).getComponents().getAnnotationAndConstantLoader().loadValueParameterAnnotations(this.$containerOfCallable$inlined, this.$callable$inlined, this.$kind$inlined, this.$i, this.$proto));
                    }
                });
            } else lbl-1000:
            // 2 sources

            {
                v5 = Annotations.Companion.getEMPTY();
            }
            annotations = v5;
            v6 = callableDescriptor;
            v7 = null;
            v8 = i;
            v9 = annotations;
            v10 = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
            v11 = TypeDeserializer.type$default(this.c.getTypeDeserializer(), ProtoTypeTableUtilKt.type((ProtoBuf.ValueParameter)proto, this.c.getTypeTable()), null, 2, null);
            v12 = Flags.DECLARES_DEFAULT_VALUE.get(flags);
            Intrinsics.checkExpressionValueIsNotNull(v12, "Flags.DECLARES_DEFAULT_VALUE.get(flags)");
            v13 = v12;
            v14 = Flags.IS_CROSSINLINE.get(flags);
            Intrinsics.checkExpressionValueIsNotNull(v14, "Flags.IS_CROSSINLINE.get(flags)");
            v15 = v14;
            v16 = Flags.IS_NOINLINE.get(flags);
            Intrinsics.checkExpressionValueIsNotNull(v16, "Flags.IS_NOINLINE.get(flags)");
            v17 = v16;
            if (ProtoTypeTableUtilKt.varargElementType((ProtoBuf.ValueParameter)proto, this.c.getTypeTable()) != null) {
                var17_17 = v17;
                var18_18 = v15;
                var19_19 = v13;
                var20_20 = v11;
                var21_21 = v10;
                var22_22 = v9;
                var23_23 = v8;
                var24_24 = v7;
                var25_25 = v6;
                it = var16_16;
                var29_27 = TypeDeserializer.type$default(this.c.getTypeDeserializer(), it, null, 2, null);
                v6 = var25_25;
                v7 = var24_24;
                v8 = var23_23;
                v9 = var22_22;
                v10 = var21_21;
                v11 = var20_20;
                v13 = var19_19;
                v15 = var18_18;
                v17 = var17_17;
                v18 = var29_27;
            } else {
                v18 = null;
            }
            Intrinsics.checkExpressionValueIsNotNull(SourceElement.NO_SOURCE, "SourceElement.NO_SOURCE");
            var37_31 = v18;
            var38_32 = v17;
            var39_33 = v15;
            var40_34 = v13;
            var41_35 = v11;
            var42_36 = v10;
            var43_37 = v9;
            var44_38 = v8;
            var45_39 = v7;
            var46_40 = v6;
            var35_29 = new ValueParameterDescriptorImpl(var46_40, var45_39, (int)var44_38, var43_37, var42_36, var41_35, var40_34, var39_33, var38_32, var37_31, var36_30);
            var34_28.add(var35_29);
        }
        return CollectionsKt.toList((List)destination$iv$iv);
    }

    private final ProtoContainer asProtoContainer(@NotNull DeclarationDescriptor $receiver) {
        DeclarationDescriptor declarationDescriptor = $receiver;
        return declarationDescriptor instanceof PackageFragmentDescriptor ? (ProtoContainer)new ProtoContainer.Package(((PackageFragmentDescriptor)$receiver).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource()) : (declarationDescriptor instanceof DeserializedClassDescriptor ? (ProtoContainer)((DeserializedClassDescriptor)$receiver).getThisAsProtoContainer$deserialization() : null);
    }

    public MemberDeserializer(@NotNull DeserializationContext c) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        this.c = c;
        this.annotationDeserializer = new AnnotationDeserializer(this.c.getComponents().getModuleDescriptor(), this.c.getComponents().getNotFoundClasses());
    }

    @Nullable
    public static final /* synthetic */ ProtoContainer access$asProtoContainer(MemberDeserializer $this, @NotNull DeclarationDescriptor $receiver) {
        return $this.asProtoContainer($receiver);
    }

    @NotNull
    public static final /* synthetic */ DeserializationContext access$getC$p(MemberDeserializer $this) {
        return $this.c;
    }
}

