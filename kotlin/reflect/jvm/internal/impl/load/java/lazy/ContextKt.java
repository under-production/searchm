/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaTypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.NullabilityQualifierWithApplicability;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContextKt {
    @NotNull
    public static final LazyJavaResolverContext child(@NotNull LazyJavaResolverContext $receiver, @NotNull TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext($receiver.getComponents(), typeParameterResolver, $receiver.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(@NotNull LazyJavaResolverContext $receiver, @NotNull Annotations additionalAnnotations) {
        EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus> enumMap;
        void $receiver$iv$iv;
        void $receiver$iv;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(additionalAnnotations, "additionalAnnotations");
        if ($receiver.getComponents().getAnnotationTypeQualifierResolver().getDisabled()) {
            return $receiver.getDefaultTypeQualifiers();
        }
        Iterable iterable = additionalAnnotations;
        Object object = $receiver;
        NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability3 = $receiver$iv;
        Collection destination$iv$iv = new ArrayList();
        void $receiver$iv$iv$iv = $receiver$iv$iv;
        for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
            NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability2;
            Object element$iv$iv = element$iv$iv$iv;
            AnnotationDescriptor p1 = (AnnotationDescriptor)element$iv$iv;
            if (ContextKt.extractDefaultNullabilityQualifier((LazyJavaResolverContext)object, p1) == null) continue;
            NullabilityQualifierWithApplicability it$iv$iv = nullabilityQualifierWithApplicability2;
            destination$iv$iv.add(it$iv$iv);
        }
        List nullabilityQualifiersWithApplicability = (List)destination$iv$iv;
        if (nullabilityQualifiersWithApplicability.isEmpty()) {
            return $receiver.getDefaultTypeQualifiers();
        }
        Object object2 = $receiver.getDefaultTypeQualifiers();
        if (object2 != null && (object2 = ((JavaTypeQualifiersByElementType)object2).getNullabilityQualifiers$descriptors_jvm()) != null) {
            Object p1 = object = object2;
            enumMap = new EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus>((EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus>)p1);
        } else {
            enumMap = new EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus>(AnnotationTypeQualifierResolver.QualifierApplicabilityType.class);
        }
        EnumMap<AnnotationTypeQualifierResolver.QualifierApplicabilityType, NullabilityQualifierWithMigrationStatus> nullabilityQualifiersByType = enumMap;
        boolean wasUpdate = false;
        for (NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability3 : nullabilityQualifiersWithApplicability) {
            NullabilityQualifierWithMigrationStatus nullability = nullabilityQualifierWithApplicability3.component1();
            Collection<AnnotationTypeQualifierResolver.QualifierApplicabilityType> applicableTo = nullabilityQualifierWithApplicability3.component2();
            for (AnnotationTypeQualifierResolver.QualifierApplicabilityType applicabilityType : applicableTo) {
                Map map2 = nullabilityQualifiersByType;
                NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = nullability;
                map2.put(applicabilityType, nullabilityQualifierWithMigrationStatus);
                wasUpdate = true;
            }
        }
        return !wasUpdate ? $receiver.getDefaultTypeQualifiers() : new JavaTypeQualifiersByElementType(nullabilityQualifiersByType);
    }

    /*
     * WARNING - void declaration
     */
    private static final NullabilityQualifierWithApplicability extractDefaultNullabilityQualifier(@NotNull LazyJavaResolverContext $receiver, AnnotationDescriptor annotationDescriptor) {
        void typeQualifier;
        ReportLevel jsr305State;
        AnnotationTypeQualifierResolver typeQualifierResolver = $receiver.getComponents().getAnnotationTypeQualifierResolver();
        NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability = typeQualifierResolver.resolveQualifierBuiltInDefaultAnnotation(annotationDescriptor);
        if (nullabilityQualifierWithApplicability != null) {
            NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability2;
            NullabilityQualifierWithApplicability it = nullabilityQualifierWithApplicability2 = nullabilityQualifierWithApplicability;
            return it;
        }
        AnnotationTypeQualifierResolver.TypeQualifierWithApplicability typeQualifierWithApplicability = typeQualifierResolver.resolveTypeQualifierDefaultAnnotation(annotationDescriptor);
        if (typeQualifierWithApplicability == null) {
            return null;
        }
        AnnotationTypeQualifierResolver.TypeQualifierWithApplicability $i$a$1$let = typeQualifierWithApplicability;
        AnnotationDescriptor annotationDescriptor2 = $i$a$1$let.component1();
        List<AnnotationTypeQualifierResolver.QualifierApplicabilityType> applicability = $i$a$1$let.component2();
        ReportLevel reportLevel = typeQualifierResolver.resolveJsr305CustomState(annotationDescriptor);
        if (reportLevel == null) {
            reportLevel = jsr305State = typeQualifierResolver.resolveJsr305AnnotationState((AnnotationDescriptor)typeQualifier);
        }
        if (jsr305State.isIgnore()) {
            return null;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = $receiver.getComponents().getSignatureEnhancement().extractNullability((AnnotationDescriptor)typeQualifier);
        if (nullabilityQualifierWithMigrationStatus == null || (nullabilityQualifierWithMigrationStatus = NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatus, null, jsr305State.isWarning(), 1, null)) == null) {
            return null;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifier = nullabilityQualifierWithMigrationStatus;
        return new NullabilityQualifierWithApplicability(nullabilityQualifier, (Collection<? extends AnnotationTypeQualifierResolver.QualifierApplicabilityType>)applicability);
    }

    @NotNull
    public static final LazyJavaResolverContext replaceComponents(@NotNull LazyJavaResolverContext $receiver, @NotNull JavaResolverComponents components) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(components, "components");
        return new LazyJavaResolverContext(components, $receiver.getTypeParameterResolver(), $receiver.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    private static final LazyJavaResolverContext child(@NotNull LazyJavaResolverContext $receiver, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset, Lazy<JavaTypeQualifiersByElementType> delegateForTypeQualifiers) {
        TypeParameterResolver typeParameterResolver;
        JavaResolverComponents javaResolverComponents = $receiver.getComponents();
        JavaTypeParameterListOwner javaTypeParameterListOwner = typeParameterOwner;
        if (javaTypeParameterListOwner != null) {
            JavaTypeParameterListOwner javaTypeParameterListOwner2 = javaTypeParameterListOwner;
            JavaResolverComponents javaResolverComponents2 = javaResolverComponents;
            JavaTypeParameterListOwner it = javaTypeParameterListOwner2;
            LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver = new LazyJavaTypeParameterResolver($receiver, containingDeclaration, it, typeParametersIndexOffset);
            javaResolverComponents = javaResolverComponents2;
            typeParameterResolver = lazyJavaTypeParameterResolver;
        } else {
            typeParameterResolver = $receiver.getTypeParameterResolver();
        }
        Lazy<JavaTypeQualifiersByElementType> lazy = delegateForTypeQualifiers;
        TypeParameterResolver typeParameterResolver2 = typeParameterResolver;
        JavaResolverComponents javaResolverComponents3 = javaResolverComponents;
        return new LazyJavaResolverContext(javaResolverComponents3, typeParameterResolver2, lazy);
    }

    @NotNull
    public static final LazyJavaResolverContext childForMethod(@NotNull LazyJavaResolverContext $receiver, @NotNull DeclarationDescriptor containingDeclaration, @NotNull JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(typeParameterOwner, "typeParameterOwner");
        return ContextKt.child($receiver, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, $receiver.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    @NotNull
    public static /* bridge */ /* synthetic */ LazyJavaResolverContext childForMethod$default(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return ContextKt.childForMethod(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, n);
    }

    @NotNull
    public static final LazyJavaResolverContext childForClassOrPackage(@NotNull LazyJavaResolverContext $receiver, @NotNull ClassOrPackageFragmentDescriptor containingDeclaration, @Nullable JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        return ContextKt.child($receiver, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)new Function0<JavaTypeQualifiersByElementType>($receiver, containingDeclaration){
            final /* synthetic */ LazyJavaResolverContext receiver$0;
            final /* synthetic */ ClassOrPackageFragmentDescriptor $containingDeclaration;

            @Nullable
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.computeNewDefaultTypeQualifiers(this.receiver$0, this.$containingDeclaration.getAnnotations());
            }
            {
                this.receiver$0 = lazyJavaResolverContext;
                this.$containingDeclaration = classOrPackageFragmentDescriptor;
                super(0);
            }
        }));
    }

    @NotNull
    public static /* bridge */ /* synthetic */ LazyJavaResolverContext childForClassOrPackage$default(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            javaTypeParameterListOwner = null;
        }
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return ContextKt.childForClassOrPackage(lazyJavaResolverContext, classOrPackageFragmentDescriptor, javaTypeParameterListOwner, n);
    }

    @NotNull
    public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(@NotNull LazyJavaResolverContext $receiver, @NotNull Annotations additionalAnnotations) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? $receiver : new LazyJavaResolverContext($receiver.getComponents(), $receiver.getTypeParameterResolver(), LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)new Function0<JavaTypeQualifiersByElementType>($receiver, additionalAnnotations){
            final /* synthetic */ LazyJavaResolverContext receiver$0;
            final /* synthetic */ Annotations $additionalAnnotations;

            @Nullable
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.computeNewDefaultTypeQualifiers(this.receiver$0, this.$additionalAnnotations);
            }
            {
                this.receiver$0 = lazyJavaResolverContext;
                this.$additionalAnnotations = annotations2;
                super(0);
            }
        }));
    }
}

