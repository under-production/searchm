/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.AnnotationDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.NullDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.StringDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.ValueParameterData;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeAndDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementInfo;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.platform.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignatureEnhancement {
    private final AnnotationTypeQualifierResolver annotationTypeQualifierResolver;
    private final Jsr305State jsr305State;

    /*
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final NullabilityQualifierWithMigrationStatus extractNullabilityTypeFromArgument(@NotNull AnnotationDescriptor $receiver) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
        block7: {
            ConstantValue<?> constantValue = DescriptorUtilsKt.firstArgument($receiver);
            if (!(constantValue instanceof EnumValue)) {
                constantValue = null;
            }
            EnumValue enumValue = (EnumValue)constantValue;
            if (enumValue == null) return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null);
            EnumValue enumValue2 = enumValue;
            String string = enumValue2.getEnumEntryName().asString();
            switch (string.hashCode()) {
                case 73135176: {
                    if (!string.equals("MAYBE")) return null;
                    break;
                }
                case 74175084: {
                    if (!string.equals("NEVER")) return null;
                    break;
                }
                case 433141802: {
                    if (!string.equals("UNKNOWN")) return null;
                    break block7;
                }
                case 1933739535: {
                    if (!string.equals("ALWAYS")) return null;
                    nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null);
                    return nullabilityQualifierWithMigrationStatus;
                }
            }
            nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null);
            return nullabilityQualifierWithMigrationStatus;
        }
        nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
        return nullabilityQualifierWithMigrationStatus;
        return null;
    }

    @Nullable
    public final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkParameterIsNotNull(annotationDescriptor, "annotationDescriptor");
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = this.extractNullabilityFromKnownAnnotations(annotationDescriptor);
        if (nullabilityQualifierWithMigrationStatus != null) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2;
            NullabilityQualifierWithMigrationStatus it = nullabilityQualifierWithMigrationStatus2 = nullabilityQualifierWithMigrationStatus;
            return it;
        }
        AnnotationDescriptor annotationDescriptor2 = this.annotationTypeQualifierResolver.resolveTypeQualifierAnnotation(annotationDescriptor);
        if (annotationDescriptor2 == null) {
            return null;
        }
        AnnotationDescriptor typeQualifierAnnotation = annotationDescriptor2;
        ReportLevel jsr305State = this.annotationTypeQualifierResolver.resolveJsr305AnnotationState(annotationDescriptor);
        if (jsr305State.isIgnore()) {
            return null;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus3 = this.extractNullabilityFromKnownAnnotations(typeQualifierAnnotation);
        return nullabilityQualifierWithMigrationStatus3 != null ? NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatus3, null, jsr305State.isWarning(), 1, null) : null;
    }

    private final NullabilityQualifierWithMigrationStatus extractNullabilityFromKnownAnnotations(AnnotationDescriptor annotationDescriptor) {
        FqName fqName2 = annotationDescriptor.getFqName();
        if (fqName2 == null) {
            return null;
        }
        FqName annotationFqName = fqName2;
        return JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(annotationFqName) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null) : (JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(annotationFqName) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION()) ? this.extractNullabilityTypeFromArgument(annotationDescriptor) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations() ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations() ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, true) : (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, true) : null))))));
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(@NotNull LazyJavaResolverContext c, @NotNull Collection<? extends D> platformSignatures) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(platformSignatures, "platformSignatures");
        Iterable iterable = $receiver$iv = (Iterable)platformSignatures;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void it;
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor)item$iv$iv;
            Collection collection = destination$iv$iv;
            void var13_10 = this.enhanceSignature(it, c);
            collection.add(var13_10);
        }
        return (List)destination$iv$iv;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final <D extends CallableMemberDescriptor> D enhanceSignature(@NotNull D $receiver, LazyJavaResolverContext c) {
        block32: {
            block31: {
                block30: {
                    if (!($receiver instanceof JavaCallableMemberDescriptor)) {
                        return $receiver;
                    }
                    if (((JavaCallableMemberDescriptor)$receiver).getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                        v0 = ((JavaCallableMemberDescriptor)$receiver).getOriginal();
                        Intrinsics.checkExpressionValueIsNotNull(v0, "original");
                        if (v0.getOverriddenDescriptors().size() == 1) {
                            return $receiver;
                        }
                    }
                    memberContext = ContextKt.copyWithNewDefaultTypeQualifiers(c, $receiver.getAnnotations());
                    if (!($receiver instanceof JavaPropertyDescriptor)) ** GOTO lbl-1000
                    v1 = ((JavaPropertyDescriptor)$receiver).getGetter();
                    if (v1 == null) ** GOTO lbl-1000
                    if (!v1.isDefault()) {
                        v2 = ((JavaPropertyDescriptor)$receiver).getGetter();
                        if (v2 == null) {
                            Intrinsics.throwNpe();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(v2, "getter!!");
                        v3 /* !! */  = v2;
                    } else lbl-1000:
                    // 3 sources

                    {
                        v3 /* !! */  = annotationOwnerForMember = $receiver;
                    }
                    if (((JavaCallableMemberDescriptor)$receiver).getExtensionReceiverParameter() != null) {
                        var6_5 = annotationOwnerForMember;
                        var22_6 /* !! */  = $receiver;
                        var21_7 = this;
                        v4 = $receiver$iv;
                        if (!(v4 instanceof FunctionDescriptor)) {
                            v4 = null;
                        }
                        var23_8 = v4;
                        v5 = var23_8;
                        v6 = SignatureParts.enhance$default(var21_7.partsForValueParameter(var22_6 /* !! */ , v5 != null ? v5.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER) : null, memberContext, enhanceSignature.receiverTypeEnhancement.1.INSTANCE), null, 1, null);
                    } else {
                        v6 = receiverTypeEnhancement = null;
                    }
                    if (!((v7 = $receiver) instanceof JavaMethodDescriptor)) {
                        v7 = null;
                    }
                    if ((v8 = (JavaMethodDescriptor)v7) == null) ** GOTO lbl-1000
                    $i$f$safeAs = v8;
                    $receiver = $i$f$safeAs;
                    v9 = $receiver.getContainingDeclaration();
                    if (v9 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    }
                    v10 = (ClassDescriptor)v9;
                    v11 = MethodSignatureMappingKt.computeJvmDescriptor$default($receiver, false, 1, null);
                    Intrinsics.checkExpressionValueIsNotNull(v11, "this.computeJvmDescriptor()");
                    v8 = SignatureBuildingComponents.INSTANCE.signature(v10, v11);
                    if (v8 != null) {
                        signature = $i$f$safeAs = v8;
                        v12 = PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(signature);
                    } else lbl-1000:
                    // 2 sources

                    {
                        v12 = null;
                    }
                    v13 = predefinedEnhancementInfo = v12;
                    if (v13 != null) {
                        $i$f$safeAs = v13;
                        it = $i$f$safeAs;
                        v14 = $i$a$2$let = it.getParametersInfo().size() == ((JavaCallableMemberDescriptor)$receiver).getValueParameters().size();
                        if (_Assertions.ENABLED && !$i$a$2$let) {
                            var10_14 = "Predefined enhancement info for " + $receiver + " has " + it.getParametersInfo().size() + ", but " + ((JavaCallableMemberDescriptor)$receiver).getValueParameters().size() + " expected";
                            throw (Throwable)new AssertionError((Object)var10_14);
                        }
                    }
                    v15 = annotationOwnerForMember.getValueParameters();
                    Intrinsics.checkExpressionValueIsNotNull(v15, "annotationOwnerForMember.valueParameters");
                    $i$a$2$let = $receiver$iv = (Iterable)v15;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                    for (T item$iv$iv : $receiver$iv$iv) {
                        var13_18 = (ValueParameterDescriptor)item$iv$iv;
                        var21_7 = destination$iv$iv;
                        enhancementResult = this.partsForValueParameter($receiver, (ValueParameterDescriptor)p, memberContext, (Function1<? super CallableMemberDescriptor, ? extends KotlinType>)new Function1<CallableMemberDescriptor, KotlinType>((ValueParameterDescriptor)p){
                            final /* synthetic */ ValueParameterDescriptor $p;

                            @NotNull
                            public final KotlinType invoke(@NotNull CallableMemberDescriptor it) {
                                Intrinsics.checkParameterIsNotNull(it, "it");
                                ValueParameterDescriptor valueParameterDescriptor = it.getValueParameters().get(this.$p.getIndex());
                                Intrinsics.checkExpressionValueIsNotNull(valueParameterDescriptor, "it.valueParameters[p.index]");
                                KotlinType kotlinType = valueParameterDescriptor.getType();
                                Intrinsics.checkExpressionValueIsNotNull(kotlinType, "it.valueParameters[p.index].type");
                                return kotlinType;
                            }
                            {
                                this.$p = valueParameterDescriptor;
                                super(1);
                            }
                        }).enhance((v16 = predefinedEnhancementInfo) != null && (v16 = v16.getParametersInfo()) != null ? (TypeEnhancementInfo)CollectionsKt.getOrNull(v16, p.getIndex()) : null);
                        if (enhancementResult.getWereChanges()) {
                            v17 = enhancementResult.getType();
                        } else {
                            v18 = p;
                            Intrinsics.checkExpressionValueIsNotNull(v18, "p");
                            v19 = v18.getType();
                            v17 = v19;
                            Intrinsics.checkExpressionValueIsNotNull(v19, "p.type");
                        }
                        actualType = v17;
                        v20 = p;
                        Intrinsics.checkExpressionValueIsNotNull(v20, "p");
                        hasDefaultValue = this.hasDefaultValueInAnnotation((ValueParameterDescriptor)v20, actualType);
                        wereChanges = enhancementResult.getWereChanges() != false || hasDefaultValue != p.declaresDefaultValue();
                        var22_6 /* !! */  = new ValueParameterEnhancementResult(enhancementResult.getType(), hasDefaultValue, wereChanges);
                        var21_7.add(var22_6 /* !! */ );
                    }
                    valueParameterEnhancements = (List)destination$iv$iv;
                    $receiver$iv$iv = $receiver;
                    var25_23 = memberContext;
                    var24_24 = true;
                    var23_8 = annotationOwnerForMember;
                    var22_6 /* !! */  = $receiver;
                    var21_7 = this;
                    v21 = $receiver$iv;
                    if (!(v21 instanceof PropertyDescriptor)) {
                        v21 = null;
                    }
                    v22 = var26_26 = (PropertyDescriptor)v21;
                    if (v22 == null) ** GOTO lbl-1000
                    if (JavaDescriptorUtilKt.isJavaField(v22)) {
                        v23 = AnnotationTypeQualifierResolver.QualifierApplicabilityType.FIELD;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v23 = AnnotationTypeQualifierResolver.QualifierApplicabilityType.METHOD_RETURN_TYPE;
                    }
                    v24 = predefinedEnhancementInfo;
                    returnTypeEnhancement = super.parts(var22_6 /* !! */ , (Annotated)var23_8, var24_24, var25_23, v23, enhanceSignature.returnTypeEnhancement.1.INSTANCE).enhance(v24 != null ? v24.getReturnTypeInfo() : null);
                    v25 = receiverTypeEnhancement;
                    if (v25 != null && v25.getWereChanges()) break block31;
                    if (returnTypeEnhancement.getWereChanges()) break block31;
                    $receiver$iv = valueParameterEnhancements;
                    if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                        v26 = false;
                    } else {
                        for (E element$iv : $receiver$iv) {
                            it = (ValueParameterEnhancementResult)element$iv;
                            if (!it.getWereChanges()) continue;
                            v26 = true;
                            break block30;
                        }
                        v26 = false;
                    }
                }
                if (!v26) break block32;
            }
            v27 = receiverTypeEnhancement;
            $receiver$iv = valueParameterEnhancements;
            var22_6 /* !! */  = v27 != null ? v27.getType() : null;
            var21_7 = (JavaCallableMemberDescriptor)$receiver;
            $i$f$safeAs = $receiver$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (T item$iv$iv : $receiver$iv$iv) {
                $i$f$any = (ValueParameterEnhancementResult)item$iv$iv;
                var23_8 = destination$iv$iv;
                var24_25 = new ValueParameterData(it.getType(), it.getHasDefaultValue());
                var23_8.add(var24_25);
            }
            var23_8 = (List)destination$iv$iv;
            v28 = var21_7.enhance((KotlinType)var22_6 /* !! */ , (List<ValueParameterData>)var23_8, returnTypeEnhancement.getType());
            if (v28 == null) {
                throw new TypeCastException("null cannot be cast to non-null type D");
            }
            return (D)v28;
        }
        return $receiver;
    }

    private final boolean hasDefaultValueInAnnotation(@NotNull ValueParameterDescriptor $receiver, KotlinType type2) {
        boolean bl;
        AnnotationDefaultValue defaultValue = UtilKt.getDefaultValueFromAnnotation($receiver);
        AnnotationDefaultValue annotationDefaultValue = defaultValue;
        if (annotationDefaultValue instanceof StringDefaultValue) {
            bl = UtilsKt.lexicalCastFrom(type2, ((StringDefaultValue)defaultValue).getValue()) != null;
        } else if (Intrinsics.areEqual(annotationDefaultValue, NullDefaultValue.INSTANCE)) {
            bl = TypeUtils.acceptsNullable(type2);
        } else if (annotationDefaultValue == null) {
            bl = $receiver.declaresDefaultValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return bl && $receiver.getOverriddenDescriptors().isEmpty();
    }

    private final SignatureParts partsForValueParameter(@NotNull CallableMemberDescriptor $receiver, ValueParameterDescriptor parameterDescriptor, LazyJavaResolverContext methodContext, Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        Object object;
        boolean bl;
        Annotated annotated;
        CallableMemberDescriptor callableMemberDescriptor;
        SignatureEnhancement signatureEnhancement;
        block3: {
            block2: {
                signatureEnhancement = this;
                callableMemberDescriptor = $receiver;
                annotated = parameterDescriptor;
                bl = false;
                object = parameterDescriptor;
                if (object == null) break block2;
                ValueParameterDescriptor valueParameterDescriptor = object;
                boolean bl2 = bl;
                Annotated annotated2 = annotated;
                CallableMemberDescriptor callableMemberDescriptor2 = callableMemberDescriptor;
                SignatureEnhancement signatureEnhancement2 = signatureEnhancement;
                ValueParameterDescriptor it = valueParameterDescriptor;
                LazyJavaResolverContext lazyJavaResolverContext = ContextKt.copyWithNewDefaultTypeQualifiers(methodContext, it.getAnnotations());
                signatureEnhancement = signatureEnhancement2;
                callableMemberDescriptor = callableMemberDescriptor2;
                annotated = annotated2;
                bl = bl2;
                object = lazyJavaResolverContext;
                if (object != null) break block3;
            }
            object = methodContext;
        }
        return signatureEnhancement.parts(callableMemberDescriptor, annotated, bl, (LazyJavaResolverContext)object, AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER, collector);
    }

    /*
     * WARNING - void declaration
     */
    private final SignatureParts parts(@NotNull CallableMemberDescriptor $receiver, Annotated typeContainer, boolean isCovariant, LazyJavaResolverContext containerContext, AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType, Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        Collection<KotlinType> collection;
        void $receiver$iv$iv;
        void $receiver$iv;
        Collection<? extends CallableMemberDescriptor> collection2 = $receiver.getOverriddenDescriptors();
        Intrinsics.checkExpressionValueIsNotNull(collection2, "this.overriddenDescriptors");
        Iterable iterable = collection2;
        KotlinType kotlinType = collector.invoke($receiver);
        Annotated annotated = typeContainer;
        SignatureEnhancement signatureEnhancement = this;
        void var8_11 = $receiver$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void it;
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor)item$iv$iv;
            collection = destination$iv$iv;
            void v1 = it;
            Intrinsics.checkExpressionValueIsNotNull(v1, "it");
            KotlinType kotlinType2 = collector.invoke((CallableMemberDescriptor)v1);
            collection.add(kotlinType2);
        }
        collection = (List)destination$iv$iv;
        AnnotationTypeQualifierResolver.QualifierApplicabilityType qualifierApplicabilityType = containerApplicabilityType;
        LazyJavaResolverContext lazyJavaResolverContext = ContextKt.copyWithNewDefaultTypeQualifiers(containerContext, collector.invoke($receiver).getAnnotations());
        boolean bl = isCovariant;
        Collection collection3 = collection;
        KotlinType kotlinType3 = kotlinType;
        Annotated annotated2 = annotated;
        SignatureEnhancement signatureEnhancement2 = signatureEnhancement;
        return signatureEnhancement2.new SignatureParts(annotated2, kotlinType3, collection3, bl, lazyJavaResolverContext, qualifierApplicabilityType);
    }

    public SignatureEnhancement(@NotNull AnnotationTypeQualifierResolver annotationTypeQualifierResolver, @NotNull Jsr305State jsr305State) {
        Intrinsics.checkParameterIsNotNull(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkParameterIsNotNull(jsr305State, "jsr305State");
        this.annotationTypeQualifierResolver = annotationTypeQualifierResolver;
        this.jsr305State = jsr305State;
    }

    private final class SignatureParts {
        private final Annotated typeContainer;
        private final KotlinType fromOverride;
        private final Collection<KotlinType> fromOverridden;
        private final boolean isCovariant;
        private final LazyJavaResolverContext containerContext;
        private final AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType;

        private final boolean isForVarargParameter() {
            Annotated $receiver$iv = this.typeContainer;
            Annotated annotated = $receiver$iv;
            if (!(annotated instanceof ValueParameterDescriptor)) {
                annotated = null;
            }
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)annotated;
            return (valueParameterDescriptor != null ? valueParameterDescriptor.getVarargElementType() : null) != null;
        }

        @NotNull
        public final PartEnhancementResult enhance(@Nullable TypeEnhancementInfo predefined) {
            PartEnhancementResult partEnhancementResult;
            Function1<Integer, JavaTypeQualifiers> qualifiersWithPredefined;
            Function1<Integer, JavaTypeQualifiers> function1;
            Function1<Integer, JavaTypeQualifiers> function12;
            Object object;
            Function1<Integer, JavaTypeQualifiers> qualifiers = this.computeIndexedQualifiersForOverride();
            TypeEnhancementInfo typeEnhancementInfo = predefined;
            if (typeEnhancementInfo != null) {
                object = typeEnhancementInfo;
                TypeEnhancementInfo it = object;
                function12 = new Function1<Integer, JavaTypeQualifiers>(predefined, qualifiers){
                    final /* synthetic */ TypeEnhancementInfo $predefined$inlined;
                    final /* synthetic */ Function1 $qualifiers$inlined;
                    {
                        this.$predefined$inlined = typeEnhancementInfo;
                        this.$qualifiers$inlined = function1;
                        super(1);
                    }

                    @NotNull
                    public final JavaTypeQualifiers invoke(int index) {
                        JavaTypeQualifiers javaTypeQualifiers = this.$predefined$inlined.getMap().get(index);
                        if (javaTypeQualifiers == null) {
                            javaTypeQualifiers = (JavaTypeQualifiers)this.$qualifiers$inlined.invoke(index);
                        }
                        return javaTypeQualifiers;
                    }
                };
            } else {
                function12 = null;
            }
            if ((function1 = (qualifiersWithPredefined = function12)) == null) {
                function1 = qualifiers;
            }
            KotlinType kotlinType = TypeEnhancementKt.enhance(this.fromOverride, (Function1<? super Integer, JavaTypeQualifiers>)function1);
            if (kotlinType != null) {
                Object enhanced = object = kotlinType;
                partEnhancementResult = new PartEnhancementResult((KotlinType)enhanced, true);
            } else {
                partEnhancementResult = new PartEnhancementResult(this.fromOverride, false);
            }
            return partEnhancementResult;
        }

        @NotNull
        public static /* bridge */ /* synthetic */ PartEnhancementResult enhance$default(SignatureParts signatureParts, TypeEnhancementInfo typeEnhancementInfo, int n, Object object) {
            if ((n & 1) != 0) {
                typeEnhancementInfo = null;
            }
            return signatureParts.enhance(typeEnhancementInfo);
        }

        /*
         * WARNING - void declaration
         */
        private final JavaTypeQualifiers extractQualifiers(@NotNull KotlinType $receiver) {
            void lower;
            Pair<SimpleType, SimpleType> pair;
            if (FlexibleTypesKt.isFlexible($receiver)) {
                FlexibleType flexibleType;
                FlexibleType it = flexibleType = FlexibleTypesKt.asFlexibleType($receiver);
                pair = new Pair<SimpleType, SimpleType>(it.getLowerBound(), it.getUpperBound());
            } else {
                pair = new Pair<SimpleType, SimpleType>((SimpleType)$receiver, (SimpleType)$receiver);
            }
            Pair<SimpleType, SimpleType> pair2 = pair;
            KotlinType kotlinType = (KotlinType)pair2.component1();
            KotlinType upper = pair2.component2();
            JavaToKotlinClassMap mapping = JavaToKotlinClassMap.INSTANCE;
            return new JavaTypeQualifiers(lower.isMarkedNullable() ? NullabilityQualifier.NULLABLE : (!upper.isMarkedNullable() ? NullabilityQualifier.NOT_NULL : null), mapping.isReadOnly((KotlinType)lower) ? MutabilityQualifier.READ_ONLY : (mapping.isMutable(upper) ? MutabilityQualifier.MUTABLE : null), $receiver.unwrap() instanceof NotNullTypeParameter, false, 8, null);
        }

        private final JavaTypeQualifiers extractQualifiersFromAnnotations(@NotNull KotlinType $receiver, boolean isHeadTypeConstructor, JavaTypeQualifiers defaultQualifiersForType) {
            NullabilityQualifierWithMigrationStatus nullabilityInfo;
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
            JavaTypeQualifiers defaultTypeQualifier;
            JavaTypeQualifiers javaTypeQualifiers;
            Annotations composedAnnotation = isHeadTypeConstructor && this.typeContainer != null ? AnnotationsKt.composeAnnotations(this.typeContainer.getAnnotations(), $receiver.getAnnotations()) : $receiver.getAnnotations();
            Function2 ifPresent$ = new Function2<List<? extends FqName>, T, T>(composedAnnotation){
                final /* synthetic */ Annotations $composedAnnotation;

                @Nullable
                public final <T> T invoke(@NotNull List<FqName> $receiver, @NotNull T qualifier) {
                    boolean bl;
                    block3: {
                        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
                        Intrinsics.checkParameterIsNotNull(qualifier, "qualifier");
                        Iterable $receiver$iv = $receiver;
                        if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                            bl = false;
                        } else {
                            for (T element$iv : $receiver$iv) {
                                FqName it = (FqName)element$iv;
                                if (!(this.$composedAnnotation.findAnnotation(it) != null)) continue;
                                bl = true;
                                break block3;
                            }
                            bl = false;
                        }
                    }
                    return (T)(bl ? qualifier : null);
                }
                {
                    this.$composedAnnotation = annotations2;
                    super(2);
                }
            };
            extractQualifiersFromAnnotations.2 uniqueNotNull$ = extractQualifiersFromAnnotations.2.INSTANCE;
            if (isHeadTypeConstructor) {
                JavaTypeQualifiersByElementType javaTypeQualifiersByElementType = this.containerContext.getDefaultTypeQualifiers();
                javaTypeQualifiers = javaTypeQualifiersByElementType != null ? javaTypeQualifiersByElementType.get(this.containerApplicabilityType) : null;
            } else {
                javaTypeQualifiers = defaultTypeQualifier = defaultQualifiersForType;
            }
            if ((nullabilityQualifierWithMigrationStatus = this.extractNullability(composedAnnotation)) == null) {
                Object object = defaultTypeQualifier;
                if (object != null && (object = object.getNullability()) != null) {
                    Object object2;
                    Object it = object2 = object;
                    nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(defaultTypeQualifier.getNullability(), defaultTypeQualifier.isNullabilityQualifierForWarning$descriptors_jvm());
                } else {
                    nullabilityQualifierWithMigrationStatus = null;
                }
            }
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2 = nullabilityInfo = nullabilityQualifierWithMigrationStatus;
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus3 = nullabilityInfo;
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus4 = nullabilityInfo;
            return new JavaTypeQualifiers(nullabilityQualifierWithMigrationStatus2 != null ? nullabilityQualifierWithMigrationStatus2.getQualifier() : null, uniqueNotNull$.invoke(ifPresent$.invoke(JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS(), MutabilityQualifier.READ_ONLY), ifPresent$.invoke(JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS(), MutabilityQualifier.MUTABLE)), (nullabilityQualifierWithMigrationStatus3 != null ? nullabilityQualifierWithMigrationStatus3.getQualifier() : null) == NullabilityQualifier.NOT_NULL && TypeUtilsKt.isTypeParameter($receiver), nullabilityQualifierWithMigrationStatus4 != null && nullabilityQualifierWithMigrationStatus4.isForWarningOnly());
        }

        /*
         * WARNING - void declaration
         */
        private final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull Annotations $receiver) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
            block1: {
                void $receiver$iv;
                Iterable iterable = $receiver;
                SignatureEnhancement signatureEnhancement = SignatureEnhancement.this;
                for (Object element$iv : $receiver$iv) {
                    AnnotationDescriptor p1 = (AnnotationDescriptor)element$iv;
                    NullabilityQualifierWithMigrationStatus result$iv = signatureEnhancement.extractNullability(p1);
                    if (result$iv == null) continue;
                    nullabilityQualifierWithMigrationStatus = result$iv;
                    break block1;
                }
                nullabilityQualifierWithMigrationStatus = null;
            }
            return nullabilityQualifierWithMigrationStatus;
        }

        /*
         * Unable to fully structure code
         */
        private final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiersForOverride() {
            block9: {
                var3_2 = $receiver$iv = (Iterable)this.fromOverridden;
                destination$iv$iv = (JavaTypeQualifiers[])new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (T item$iv$iv : $receiver$iv$iv) {
                    var7_11 = (KotlinType)item$iv$iv;
                    var32_7 = destination$iv$iv;
                    var33_8 = this.toIndexed(it);
                    var32_7.add(var33_8);
                }
                indexedFromSupertypes = (List)destination$iv$iv;
                indexedThisType = this.toIndexed(this.fromOverride);
                if (!this.isCovariant) ** GOTO lbl-1000
                $receiver$iv = this.fromOverridden;
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    v0 = false;
                } else {
                    for (T element$iv : $receiver$iv) {
                        it = (KotlinType)element$iv;
                        if (!(KotlinTypeChecker.DEFAULT.equalTypes(it, this.fromOverride) == false)) continue;
                        v0 = true;
                        break block9;
                    }
                    v0 = false;
                }
            }
            if (v0) {
                v1 = true;
            } else lbl-1000:
            // 2 sources

            {
                v1 = false;
            }
            onlyHeadTypeConstructor = v1;
            treeSize = onlyHeadTypeConstructor != false ? 1 : indexedThisType.size();
            result$iv = new JavaTypeQualifiers[treeSize];
            it = 0;
            var8_14 = result$iv.length;
            while (it < var8_14) {
                $i$f$any = i$iv;
                var33_9 = i$iv;
                var32_7 = result$iv;
                isHeadTypeConstructor = index == false;
                v2 = var11_18 = isHeadTypeConstructor != false || onlyHeadTypeConstructor == false;
                if (_Assertions.ENABLED && !var11_18) {
                    var12_19 = "Only head type constructors should be computed";
                    throw (Throwable)new AssertionError(var12_19);
                }
                var12_19 = indexedThisType.get((int)index);
                var11_17 = var12_19.component1();
                defaultQualifiers = var12_19.component2();
                var15_22 = $receiver$iv = (Iterable)indexedFromSupertypes;
                destination$iv$iv = new ArrayList<E>();
                $receiver$iv$iv$iv = $receiver$iv$iv;
                var18_25 = $receiver$iv$iv$iv.iterator();
                while (var18_25.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var18_25.next();
                    it = (List)element$iv$iv;
                    v3 = (TypeAndDefaultQualifiers)CollectionsKt.getOrNull(it, (int)index);
                    v4 = v3 != null ? v3.getType() : null;
                    if (v4 == null) continue;
                    it$iv$iv = var22_29 = v4;
                    destination$iv$iv.add(it$iv$iv);
                }
                verticalSlice = (List)destination$iv$iv;
                var32_7[var33_9] = var34_31 = this.computeQualifiersForOverride((KotlinType)qualifiers, verticalSlice, defaultQualifiers, isHeadTypeConstructor);
                ++i$iv;
            }
            computedResult = result$iv;
            return new Function1<Integer, JavaTypeQualifiers>(computedResult){
                final /* synthetic */ JavaTypeQualifiers[] $computedResult;

                @NotNull
                public final JavaTypeQualifiers invoke(int index) {
                    JavaTypeQualifiers javaTypeQualifiers;
                    JavaTypeQualifiers[] javaTypeQualifiersArray = this.$computedResult;
                    if (index >= 0 && index <= ArraysKt.getLastIndex(javaTypeQualifiersArray)) {
                        javaTypeQualifiers = javaTypeQualifiersArray[index];
                    } else {
                        int it = index;
                        javaTypeQualifiers = JavaTypeQualifiers.Companion.getNONE();
                    }
                    return javaTypeQualifiers;
                }
                {
                    this.$computedResult = javaTypeQualifiersArray;
                    super(1);
                }
            };
        }

        private final List<TypeAndDefaultQualifiers> toIndexed(@NotNull KotlinType $receiver) {
            ArrayList list = new ArrayList(1);
            Function2<KotlinType, LazyJavaResolverContext, Unit> add$ = new Function2<KotlinType, LazyJavaResolverContext, Unit>(list){
                final /* synthetic */ ArrayList $list;

                public final void invoke(@NotNull KotlinType type2, @NotNull LazyJavaResolverContext ownerContext) {
                    Intrinsics.checkParameterIsNotNull(type2, "type");
                    Intrinsics.checkParameterIsNotNull(ownerContext, "ownerContext");
                    LazyJavaResolverContext c = ContextKt.copyWithNewDefaultTypeQualifiers(ownerContext, type2.getAnnotations());
                    JavaTypeQualifiersByElementType javaTypeQualifiersByElementType = c.getDefaultTypeQualifiers();
                    this.$list.add(new TypeAndDefaultQualifiers(type2, javaTypeQualifiersByElementType != null ? javaTypeQualifiersByElementType.get(AnnotationTypeQualifierResolver.QualifierApplicabilityType.TYPE_USE) : null));
                    for (TypeProjection arg : type2.getArguments()) {
                        if (arg.isStarProjection()) {
                            KotlinType kotlinType = arg.getType();
                            Intrinsics.checkExpressionValueIsNotNull(kotlinType, "arg.type");
                            this.$list.add(new TypeAndDefaultQualifiers(kotlinType, null));
                            continue;
                        }
                        KotlinType kotlinType = arg.getType();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "arg.type");
                        this.invoke(kotlinType, c);
                    }
                }
                {
                    this.$list = arrayList;
                    super(2);
                }
            };
            add$.invoke($receiver, this.containerContext);
            return list;
        }

        /*
         * Unable to fully structure code
         * Could not resolve type clashes
         */
        private final JavaTypeQualifiers computeQualifiersForOverride(@NotNull KotlinType $receiver, Collection<? extends KotlinType> fromSupertypes, JavaTypeQualifiers defaultQualifiersForType, boolean isHeadTypeConstructor) {
            block12: {
                var7_6 = $receiver$iv = (Iterable)fromSupertypes;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (T item$iv$iv : $receiver$iv$iv) {
                    var11_10 = (KotlinType)item$iv$iv;
                    var25_11 = destination$iv$iv /* !! */ ;
                    var26_12 = this.extractQualifiers((KotlinType)it);
                    var25_11.add(var26_12);
                }
                superQualifiers = (List)destination$iv$iv /* !! */ ;
                $receiver$iv = superQualifiers;
                destination$iv$iv /* !! */  = $receiver$iv;
                destination$iv$iv = new ArrayList<E>();
                $receiver$iv$iv$iv = $receiver$iv$iv;
                for (T element$iv$iv$iv : $receiver$iv$iv$iv) {
                    element$iv$iv /* !! */  = element$iv$iv$iv /* !! */ ;
                    it = (JavaTypeQualifiers)element$iv$iv /* !! */ ;
                    if (it.getMutability() == null) continue;
                    it$iv$iv = var16_18;
                    destination$iv$iv.add(it$iv$iv);
                }
                mutabilityFromSupertypes = CollectionsKt.toSet((List)destination$iv$iv);
                $receiver$iv = superQualifiers;
                destination$iv$iv = $receiver$iv;
                destination$iv$iv = new ArrayList<E>();
                $receiver$iv$iv$iv = $receiver$iv$iv;
                for (E element$iv$iv$iv : $receiver$iv$iv$iv) {
                    element$iv$iv /* !! */  = element$iv$iv$iv /* !! */ ;
                    it /* !! */  = (JavaTypeQualifiers)element$iv$iv /* !! */ ;
                    if (it /* !! */ .getNullability() == null) continue;
                    it$iv$iv = it$iv$iv;
                    destination$iv$iv.add(it$iv$iv);
                }
                nullabilityFromSupertypes = CollectionsKt.toSet((List)destination$iv$iv);
                $receiver$iv$iv = fromSupertypes;
                destination$iv$iv = $receiver$iv;
                destination$iv$iv = new ArrayList<E>();
                $receiver$iv$iv$iv = $receiver$iv$iv;
                for (E element$iv$iv$iv : $receiver$iv$iv$iv) {
                    element$iv$iv = element$iv$iv$iv /* !! */ ;
                    it = (KotlinType)element$iv$iv;
                    if (this.extractQualifiers(TypeWithEnhancementKt.unwrapEnhancement(it)).getNullability() == null) continue;
                    it$iv$iv = var18_23;
                    destination$iv$iv.add(it$iv$iv);
                }
                nullabilityFromSupertypesWithWarning = CollectionsKt.toSet((List)destination$iv$iv);
                own = this.extractQualifiersFromAnnotations($receiver, isHeadTypeConstructor, defaultQualifiersForType);
                destination$iv$iv = own;
                it = destination$iv$iv;
                v0 = it.isNullabilityQualifierForWarning$descriptors_jvm() == false != false ? destination$iv$iv : null;
                ownNullability = v0 != null ? v0.getNullability() : null;
                ownNullabilityForWarning = own.getNullability();
                isCovariantPosition = this.isCovariant != false && isHeadTypeConstructor != false;
                v1 = SignatureEnhancementKt.access$select(nullabilityFromSupertypes, ownNullability, isCovariantPosition);
                if (v1 != null) {
                    element$iv$iv$iv /* !! */  = v1;
                    it /* !! */  = element$iv$iv$iv /* !! */ ;
                    v2 = !(this.isForVarargParameter() != false && isHeadTypeConstructor != false && it /* !! */  == NullabilityQualifier.NULLABLE) ? (NullabilityQualifier)element$iv$iv$iv /* !! */  : null;
                } else {
                    v2 = null;
                }
                nullability = v2;
                mutability = (MutabilityQualifier)SignatureEnhancementKt.access$select(mutabilityFromSupertypes, (Object)MutabilityQualifier.MUTABLE, (Object)MutabilityQualifier.READ_ONLY, (Object)own.getMutability(), isCovariantPosition);
                v3 = canChange = ownNullabilityForWarning != ownNullability || (Intrinsics.areEqual(nullabilityFromSupertypesWithWarning, nullabilityFromSupertypes) ^ true) != false;
                if (own.isNotNullTypeParameter$descriptors_jvm()) ** GOTO lbl-1000
                $receiver$iv = superQualifiers;
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    v4 = false;
                } else {
                    for (E element$iv : $receiver$iv) {
                        it = (JavaTypeQualifiers)element$iv;
                        if (!it.isNotNullTypeParameter$descriptors_jvm()) continue;
                        v4 = true;
                        break block12;
                    }
                    v4 = false;
                }
            }
            if (v4) lbl-1000:
            // 2 sources

            {
                v5 = true;
            } else {
                v5 = isAnyNonNullTypeParameter = false;
            }
            if (nullability == null && canChange) {
                nullabilityWithWarning = SignatureEnhancementKt.access$select(nullabilityFromSupertypesWithWarning, ownNullabilityForWarning, isCovariantPosition);
                return SignatureEnhancementKt.access$createJavaTypeQualifiers(nullabilityWithWarning, mutability, true, isAnyNonNullTypeParameter);
            }
            return SignatureEnhancementKt.access$createJavaTypeQualifiers(nullability, mutability, nullability == null, isAnyNonNullTypeParameter);
        }

        public SignatureParts(@Nullable Annotated typeContainer, @NotNull KotlinType fromOverride, @NotNull Collection<? extends KotlinType> fromOverridden, boolean isCovariant, @NotNull LazyJavaResolverContext containerContext, @NotNull AnnotationTypeQualifierResolver.QualifierApplicabilityType containerApplicabilityType) {
            Intrinsics.checkParameterIsNotNull(fromOverride, "fromOverride");
            Intrinsics.checkParameterIsNotNull(fromOverridden, "fromOverridden");
            Intrinsics.checkParameterIsNotNull(containerContext, "containerContext");
            Intrinsics.checkParameterIsNotNull((Object)containerApplicabilityType, "containerApplicabilityType");
            this.typeContainer = typeContainer;
            this.fromOverride = fromOverride;
            this.fromOverridden = fromOverridden;
            this.isCovariant = isCovariant;
            this.containerContext = containerContext;
            this.containerApplicabilityType = containerApplicabilityType;
        }
    }

    private static class PartEnhancementResult {
        @NotNull
        private final KotlinType type;
        private final boolean wereChanges;

        @NotNull
        public final KotlinType getType() {
            return this.type;
        }

        public final boolean getWereChanges() {
            return this.wereChanges;
        }

        public PartEnhancementResult(@NotNull KotlinType type2, boolean wereChanges) {
            Intrinsics.checkParameterIsNotNull(type2, "type");
            this.type = type2;
            this.wereChanges = wereChanges;
        }
    }

    private static final class ValueParameterEnhancementResult
    extends PartEnhancementResult {
        private final boolean hasDefaultValue;

        public final boolean getHasDefaultValue() {
            return this.hasDefaultValue;
        }

        public ValueParameterEnhancementResult(@NotNull KotlinType type2, boolean hasDefaultValue, boolean wereChanges) {
            Intrinsics.checkParameterIsNotNull(type2, "type");
            super(type2, wereChanges);
            this.hasDefaultValue = hasDefaultValue;
        }
    }
}

