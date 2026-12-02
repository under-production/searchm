/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.module.kotlin.KotlinModuleKt;
import com.fasterxml.jackson.module.kotlin.ReflectionCache;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectJvmMapping;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016\u00a2\u0006\u0002\u0010\rJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013*\u00020\u0015H\u0002J\u001e\u0010\u0016\u001a\u0014\u0012\u0006\b\u0001\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0017*\u00020\u0015H\u0002J\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u0018H\u0002\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u0015H\u0002\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u001bH\u0002\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u001e2\u0006\u0010 \u001a\u00020!H\u0002J\f\u0010\"\u001a\u00020\u0007*\u00020#H\u0002J\u0013\u0010$\u001a\u0004\u0018\u00010\u0007*\u00020%H\u0002\u00a2\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2={"Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "context", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "cache", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "nullToEmptyCollection", "", "nullToEmptyMap", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZ)V", "hasRequiredMarker", "m", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean;", "requiredAnnotationOrNullability", "byAnnotation", "byNullability", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "getCorrespondingGetter", "Lkotlin/reflect/KProperty1;", "", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;", "getCorrespondingSetter", "Lkotlin/reflect/KMutableProperty1$Setter;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Ljava/lang/Boolean;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Ljava/lang/Boolean;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/Boolean;", "isGetterLike", "Lkotlin/reflect/KFunction;", "isParameterRequired", "index", "", "isRequired", "Lkotlin/reflect/KType;", "isRequiredByAnnotation", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)Ljava/lang/Boolean;", "isSetterLike", "jackson-module-kotlin"})
public final class KotlinAnnotationIntrospector
extends NopAnnotationIntrospector {
    private final Module.SetupContext context;
    private final ReflectionCache cache;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;

    @Override
    @Nullable
    public Boolean hasRequiredMarker(@NotNull AnnotatedMember m) {
        Intrinsics.checkParameterIsNotNull(m, "m");
        return this.cache.javaMemberIsRequired(m, (Function1<? super AnnotatedMember, Boolean>)new Function1<AnnotatedMember, Boolean>(this, m){
            final /* synthetic */ KotlinAnnotationIntrospector this$0;
            final /* synthetic */ AnnotatedMember $m;

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            @Nullable
            public final Boolean invoke(@NotNull AnnotatedMember it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                try {
                    block5: {
                        block4: {
                            if (!KotlinAnnotationIntrospector.access$getNullToEmptyCollection$p(this.this$0)) break block4;
                            v0 = this.$m.getType();
                            Intrinsics.checkExpressionValueIsNotNull(v0, "m.type");
                            if (!v0.isCollectionLikeType()) break block4;
                            v1 = false;
                            break block5;
                        }
                        if (!KotlinAnnotationIntrospector.access$getNullToEmptyMap$p(this.this$0)) ** GOTO lbl-1000
                        v2 = this.$m.getType();
                        Intrinsics.checkExpressionValueIsNotNull(v2, "m.type");
                        if (v2.isMapLikeType()) {
                            v1 = false;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v3 = this.$m.getMember();
                            Intrinsics.checkExpressionValueIsNotNull(v3, "m.member");
                            v4 = v3.getDeclaringClass();
                            Intrinsics.checkExpressionValueIsNotNull(v4, "m.member.declaringClass");
                            v1 = KotlinModuleKt.isKotlinClass(v4) ? ((var2_2 /* !! */  = this.$m) instanceof AnnotatedField ? KotlinAnnotationIntrospector.access$hasRequiredMarker(this.this$0, (AnnotatedField)this.$m) : (var2_2 /* !! */  instanceof AnnotatedMethod ? KotlinAnnotationIntrospector.access$hasRequiredMarker(this.this$0, (AnnotatedMethod)this.$m) : (var2_2 /* !! */  instanceof AnnotatedParameter ? KotlinAnnotationIntrospector.access$hasRequiredMarker(this.this$0, (AnnotatedParameter)this.$m) : null))) : null;
                        }
                    }
                    var2_2 /* !! */  = v1;
                }
                catch (UnsupportedOperationException ex) {
                    var2_2 /* !! */  = null;
                }
                return var2_2 /* !! */ ;
            }
            {
                this.this$0 = kotlinAnnotationIntrospector;
                this.$m = annotatedMember;
                super(1);
            }
        });
    }

    private final Boolean hasRequiredMarker(@NotNull AnnotatedField $receiver) {
        Member member = $receiver.getMember();
        if (member == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        Annotation[] annotationArray = ((Field)member).getAnnotationsByType(JsonProperty.class);
        Intrinsics.checkExpressionValueIsNotNull(annotationArray, "(member as Field).getAnn\u2026JsonProperty::class.java)");
        JsonProperty jsonProperty = (JsonProperty)ArraysKt.firstOrNull(annotationArray);
        Boolean byAnnotation = jsonProperty != null ? Boolean.valueOf(jsonProperty.required()) : null;
        Member member2 = $receiver.getMember();
        if (member2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        KProperty<?> kProperty = ReflectJvmMapping.getKotlinProperty((Field)member2);
        Boolean byNullability = kProperty != null && (kProperty = kProperty.getReturnType()) != null ? Boolean.valueOf(this.isRequired((KType)((Object)kProperty))) : null;
        return this.requiredAnnotationOrNullability(byAnnotation, byNullability);
    }

    private final Boolean requiredAnnotationOrNullability(Boolean byAnnotation, Boolean byNullability) {
        if (byAnnotation != null && byNullability != null) {
            return byAnnotation != false || byNullability != false;
        }
        if (byNullability != null) {
            return byNullability;
        }
        return byAnnotation;
    }

    private final Boolean isRequiredByAnnotation(@NotNull Method $receiver) {
        Object object = (JsonProperty[])$receiver.getAnnotationsByType(JsonProperty.class);
        return object != null && (object = ArraysKt.firstOrNull(object)) != null ? Boolean.valueOf(object.required()) : null;
    }

    private final Boolean hasRequiredMarker(@NotNull AnnotatedMethod $receiver) {
        KProperty1<? extends Object, Object> paramGetter = this.getCorrespondingGetter($receiver);
        if (paramGetter != null) {
            Method method = ReflectJvmMapping.getJavaGetter((KProperty)paramGetter);
            Boolean byAnnotation = method != null ? this.isRequiredByAnnotation(method) : null;
            return this.requiredAnnotationOrNullability(byAnnotation, this.isRequired(paramGetter.getReturnType()));
        }
        KMutableProperty1.Setter<? extends Object, Object> paramSetter = this.getCorrespondingSetter($receiver);
        if (paramSetter != null) {
            Method method = ReflectJvmMapping.getJavaMethod((KFunction)paramSetter);
            Boolean byAnnotation = method != null ? this.isRequiredByAnnotation(method) : null;
            return this.requiredAnnotationOrNullability(byAnnotation, this.isParameterRequired((KFunction)paramSetter, 1));
        }
        Method method = $receiver.getMember();
        Intrinsics.checkExpressionValueIsNotNull(method, "this.member");
        KFunction<?> method2 = ReflectJvmMapping.getKotlinFunction(method);
        if (method2 != null) {
            Boolean byAnnotation;
            Method method3 = ReflectJvmMapping.getJavaMethod(method2);
            Boolean bl = byAnnotation = method3 != null ? this.isRequiredByAnnotation(method3) : null;
            if (this.isGetterLike(method2)) {
                return this.requiredAnnotationOrNullability(byAnnotation, this.isRequired(method2.getReturnType()));
            }
            if (this.isSetterLike(method2)) {
                return this.requiredAnnotationOrNullability(byAnnotation, this.isParameterRequired(method2, 1));
            }
        }
        return null;
    }

    private final boolean isGetterLike(@NotNull KFunction<?> $receiver) {
        return $receiver.getParameters().size() == 1;
    }

    private final boolean isSetterLike(@NotNull KFunction<?> $receiver) {
        return $receiver.getParameters().size() == 2 && Intrinsics.areEqual($receiver.getReturnType(), KClassifiers.createType$default(Reflection.getOrCreateKotlinClass(Unit.class), null, false, null, 7, null));
    }

    private final KProperty1<? extends Object, Object> getCorrespondingGetter(@NotNull AnnotatedMethod $receiver) {
        Object v2;
        block1: {
            Iterable iterable;
            Method method = $receiver.getMember();
            Intrinsics.checkExpressionValueIsNotNull(method, "member");
            Class<?> clazz = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(clazz, "member.declaringClass");
            Iterable iterable2 = iterable = (Iterable)KClasses.getDeclaredMemberProperties(JvmClassMappingKt.getKotlinClass(clazz));
            for (Object t : iterable2) {
                KProperty1 it = (KProperty1)t;
                if (!Intrinsics.areEqual(ReflectJvmMapping.getJavaMethod(it.getGetter()), $receiver.getMember())) continue;
                v2 = t;
                break block1;
            }
            v2 = null;
        }
        return v2;
    }

    private final KMutableProperty1.Setter<? extends Object, Object> getCorrespondingSetter(@NotNull AnnotatedMethod $receiver) {
        KProperty1 mutableProperty;
        KProperty1 kProperty1;
        Object v3;
        block2: {
            Iterable iterable;
            Method method = $receiver.getMember();
            Intrinsics.checkExpressionValueIsNotNull(method, "member");
            Class<?> clazz = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(clazz, "member.declaringClass");
            Iterable iterable2 = iterable = (Iterable)KClasses.getDeclaredMemberProperties(JvmClassMappingKt.getKotlinClass(clazz));
            for (Object t : iterable2) {
                KProperty1 it = (KProperty1)t;
                KProperty1 kProperty12 = it;
                boolean bl = kProperty12 instanceof KMutableProperty1 ? Intrinsics.areEqual(ReflectJvmMapping.getJavaSetter((KMutableProperty)((Object)it)), $receiver.getMember()) : false;
                if (!bl) continue;
                v3 = t;
                break block2;
            }
            v3 = null;
        }
        if (!((kProperty1 = (mutableProperty = (KProperty1)v3)) instanceof KMutableProperty1)) {
            kProperty1 = null;
        }
        KMutableProperty1 kMutableProperty1 = (KMutableProperty1)kProperty1;
        return kMutableProperty1 != null ? kMutableProperty1.getSetter() : null;
    }

    private final Boolean hasRequiredMarker(@NotNull AnnotatedParameter $receiver) {
        Boolean bl;
        Member member = $receiver.getMember();
        JsonProperty jsonProperty = $receiver.getAnnotation(JsonProperty.class);
        Boolean byAnnotation = jsonProperty != null ? Boolean.valueOf(jsonProperty.required()) : null;
        Member member2 = member;
        if (member2 instanceof Constructor) {
            KFunction kFunction = ReflectJvmMapping.getKotlinFunction((Constructor)member);
            bl = kFunction != null ? Boolean.valueOf(this.isParameterRequired(kFunction, $receiver.getIndex())) : null;
        } else if (member2 instanceof Method) {
            KFunction<?> kFunction = ReflectJvmMapping.getKotlinFunction((Method)member);
            bl = kFunction != null ? Boolean.valueOf(this.isParameterRequired(kFunction, $receiver.getIndex())) : null;
        } else {
            bl = null;
        }
        Boolean byNullability = bl;
        return this.requiredAnnotationOrNullability(byAnnotation, byNullability);
    }

    private final boolean isParameterRequired(@NotNull KFunction<?> $receiver, int index) {
        KParameter param = $receiver.getParameters().get(index);
        KType paramType = param.getType();
        Type javaType = ReflectJvmMapping.getJavaType(paramType);
        Type type2 = javaType;
        boolean isPrimitive = type2 instanceof Class ? ((Class)javaType).isPrimitive() : false;
        return !paramType.isMarkedNullable() && !param.isOptional() && (!isPrimitive || this.context.isEnabled(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES));
    }

    private final boolean isRequired(@NotNull KType $receiver) {
        return !$receiver.isMarkedNullable();
    }

    public KotlinAnnotationIntrospector(@NotNull Module.SetupContext context, @NotNull ReflectionCache cache, boolean nullToEmptyCollection, boolean nullToEmptyMap) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        this.context = context;
        this.cache = cache;
        this.nullToEmptyCollection = nullToEmptyCollection;
        this.nullToEmptyMap = nullToEmptyMap;
    }

    public static final /* synthetic */ boolean access$getNullToEmptyCollection$p(KotlinAnnotationIntrospector $this) {
        return $this.nullToEmptyCollection;
    }

    public static final /* synthetic */ boolean access$getNullToEmptyMap$p(KotlinAnnotationIntrospector $this) {
        return $this.nullToEmptyMap;
    }

    @Nullable
    public static final /* synthetic */ Boolean access$hasRequiredMarker(KotlinAnnotationIntrospector $this, @NotNull AnnotatedField $receiver) {
        return $this.hasRequiredMarker($receiver);
    }

    @Nullable
    public static final /* synthetic */ Boolean access$hasRequiredMarker(KotlinAnnotationIntrospector $this, @NotNull AnnotatedMethod $receiver) {
        return $this.hasRequiredMarker($receiver);
    }

    @Nullable
    public static final /* synthetic */ Boolean access$hasRequiredMarker(KotlinAnnotationIntrospector $this, @NotNull AnnotatedParameter $receiver) {
        return $this.hasRequiredMarker($receiver);
    }
}

