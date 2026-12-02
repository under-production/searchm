/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import com.fasterxml.jackson.module.kotlin.MissingKotlinParameterException;
import com.fasterxml.jackson.module.kotlin.ReflectionCache;
import com.fasterxml.jackson.module.kotlin.TypesKt;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KCallables;
import kotlin.reflect.jvm.KCallablesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ/\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016\u00a2\u0006\u0002\u0010\u0012J%\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000eH\u0016\u00a2\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\u00020\u0006*\u00020\u000fH\u0002J\f\u0010\u0016\u001a\u00020\u0006*\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/fasterxml/jackson/module/kotlin/KotlinValueInstantiator;", "Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;", "src", "cache", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "nullToEmptyCollection", "", "nullToEmptyMap", "(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZ)V", "createFromObjectWith", "", "ctxt", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "props", "", "Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;", "buffer", "Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;", "(Lcom/fasterxml/jackson/databind/DeserializationContext;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;)Ljava/lang/Object;", "args", "(Lcom/fasterxml/jackson/databind/DeserializationContext;[Ljava/lang/Object;)Ljava/lang/Object;", "hasInjectableValueId", "isPrimitive", "Lkotlin/reflect/KParameter;", "jackson-module-kotlin"})
public final class KotlinValueInstantiator
extends StdValueInstantiator {
    private final ReflectionCache cache;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public Object createFromObjectWith(@NotNull DeserializationContext ctxt, @NotNull SettableBeanProperty[] props, @NotNull PropertyValueBuffer buffer) {
        Object object;
        int isMissingAndRequired;
        Object object2;
        KFunction<Object> kFunction;
        Intrinsics.checkParameterIsNotNull(ctxt, "ctxt");
        Intrinsics.checkParameterIsNotNull(props, "props");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        AnnotatedWithParams annotatedWithParams = this._withArgsCreator;
        if (annotatedWithParams instanceof AnnotatedConstructor) {
            AnnotatedWithParams annotatedWithParams2 = this._withArgsCreator;
            Intrinsics.checkExpressionValueIsNotNull(annotatedWithParams2, "_withArgsCreator");
            AnnotatedElement annotatedElement = annotatedWithParams2.getAnnotated();
            if (annotatedElement == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
            }
            kFunction = this.cache.kotlinFromJava((Constructor)annotatedElement);
        } else if (annotatedWithParams instanceof AnnotatedMethod) {
            AnnotatedWithParams annotatedWithParams3 = this._withArgsCreator;
            Intrinsics.checkExpressionValueIsNotNull(annotatedWithParams3, "_withArgsCreator");
            AnnotatedElement annotatedElement = annotatedWithParams3.getAnnotated();
            if (annotatedElement == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Method");
            }
            kFunction = this.cache.kotlinFromJava((Method)annotatedElement);
        } else {
            StringBuilder stringBuilder = new StringBuilder().append("Expected a constructor or method to create a Kotlin object, instead found ");
            AnnotatedWithParams annotatedWithParams4 = this._withArgsCreator;
            Intrinsics.checkExpressionValueIsNotNull(annotatedWithParams4, "_withArgsCreator");
            throw (Throwable)new IllegalStateException(stringBuilder.append(annotatedWithParams4.getAnnotated().getClass().getName()).toString());
        }
        if (kFunction == null) {
            return super.createFromObjectWith(ctxt, props, buffer);
        }
        KFunction<Object> callable = kFunction;
        if (KCallables.getExtensionReceiverParameter((KCallable)callable) != null) {
            return super.createFromObjectWith(ctxt, props, buffer);
        }
        int propCount = props.length + (KCallables.getInstanceParameter((KCallable)callable) != null ? 1 : 0);
        int numCallableParameters = 0;
        KParameter[] callableParameters = new KParameter[propCount];
        Object[] jsonParamValueList = new Object[propCount];
        if (KCallables.getInstanceParameter((KCallable)callable) != null) {
            Object object3;
            int n;
            Object[] objectArray;
            KClass<? extends Object> possibleCompanion;
            KParameter kParameter = KCallables.getInstanceParameter((KCallable)callable);
            if (kParameter == null) {
                Intrinsics.throwNpe();
            }
            if (!(possibleCompanion = JvmClassMappingKt.getKotlinClass(TypesKt.erasedType(kParameter.getType()))).isCompanion()) {
                return super.createFromObjectWith(ctxt, props, buffer);
            }
            int n2 = numCallableParameters;
            object2 = jsonParamValueList;
            try {
                objectArray = object2;
                n = n2;
                object3 = possibleCompanion.getObjectInstance();
            }
            catch (IllegalAccessException illegalAccessException) {
                void ex;
                AccessibleObject accessibleObject;
                block30: {
                    void $receiver$iv;
                    Class<?> clazz = JvmClassMappingKt.getJavaClass(possibleCompanion).getEnclosingClass();
                    Intrinsics.checkExpressionValueIsNotNull(clazz, "possibleCompanion.java.enclosingClass");
                    Field[] fieldArray = clazz.getFields();
                    Intrinsics.checkExpressionValueIsNotNull(fieldArray, "possibleCompanion.java.enclosingClass.fields");
                    Field[] fieldArray2 = fieldArray;
                    int n3 = ((void)$receiver$iv).length;
                    for (int i = 0; i < n3; ++i) {
                        void element$iv;
                        void it;
                        void v12 = it = (element$iv = $receiver$iv[i]);
                        Intrinsics.checkExpressionValueIsNotNull(v12, "it");
                        if (!Intrinsics.areEqual(v12.getName(), "Companion")) continue;
                        accessibleObject = element$iv;
                        break block30;
                    }
                    accessibleObject = null;
                }
                AccessibleObject accessibleObject2 = accessibleObject;
                objectArray = object2;
                n = n2;
                AccessibleObject companionField = accessibleObject2;
                if (companionField == null) {
                    throw (Throwable)ex;
                }
                boolean accessible = companionField.isAccessible();
                if (!accessible && ctxt.getConfig().isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS) || accessible && ctxt.getConfig().isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS)) {
                    companionField.setAccessible(true);
                }
                Object object4 = ((Field)companionField).get(null);
                if (object4 == null) {
                    throw (Throwable)ex;
                }
                object3 = object4;
            }
            objectArray[n] = object3;
            callableParameters[numCallableParameters] = KCallables.getInstanceParameter((KCallable)callable);
            int n4 = numCallableParameters;
            numCallableParameters = n4 + 1;
        }
        Iterable $receiver$iv = KCallables.getValueParameters((KCallable)callable);
        int index$iv = 0;
        for (Object item$iv : $receiver$iv) {
            Object paramVal;
            void paramDef;
            boolean isMissing;
            SettableBeanProperty jsonProp;
            block31: {
                block33: {
                    block32: {
                        Object object5;
                        int n = index$iv++;
                        KParameter accessible = (KParameter)item$iv;
                        int idx = n;
                        jsonProp = props[idx];
                        boolean bl = isMissing = !buffer.hasParameter(jsonProp);
                        if (isMissing && paramDef.isOptional()) continue;
                        if (!isMissing || this.isPrimitive((KParameter)paramDef) || this.hasInjectableValueId(jsonProp)) {
                            object5 = buffer.getParameter(jsonProp);
                        } else {
                            JsonDeserializer<Object> jsonDeserializer = jsonProp.getValueDeserializer();
                            object5 = paramVal = jsonDeserializer != null ? jsonDeserializer.getNullValue(ctxt) : null;
                        }
                        if (paramVal != null) break block31;
                        if (!this.nullToEmptyCollection) break block32;
                        JavaType javaType = jsonProp.getType();
                        Intrinsics.checkExpressionValueIsNotNull(javaType, "jsonProp.type");
                        if (javaType.isCollectionLikeType()) break block33;
                    }
                    if (!this.nullToEmptyMap) break block31;
                    JavaType javaType = jsonProp.getType();
                    Intrinsics.checkExpressionValueIsNotNull(javaType, "jsonProp.type");
                    if (!javaType.isMapLikeType()) break block31;
                }
                paramVal = new NullsAsEmptyProvider(jsonProp.getValueDeserializer()).getNullValue(ctxt);
            }
            boolean isGenericTypeVar = ReflectJvmMapping.getJavaType(paramDef.getType()) instanceof TypeVariable;
            int n = isMissingAndRequired = paramVal == null && isMissing && jsonProp.isRequired() ? 1 : 0;
            if (isMissingAndRequired != 0 || !isGenericTypeVar && paramVal == null && !paramDef.getType().isMarkedNullable()) {
                JsonMappingException jsonMappingException = new MissingKotlinParameterException((KParameter)paramDef, ctxt.getParser(), "Instantiation of " + this.getValueTypeDesc() + " value failed for JSON property " + jsonProp.getName() + " due to missing (therefore NULL) value for creator parameter " + paramDef.getName() + " which is a non-nullable type");
                Class<?> clazz = this.getValueClass();
                String string = jsonProp.getName();
                Intrinsics.checkExpressionValueIsNotNull(string, "jsonProp.name");
                JsonMappingException jsonMappingException2 = ExtensionsKt.wrapWithPath(jsonMappingException, clazz, string);
                Intrinsics.checkExpressionValueIsNotNull(jsonMappingException2, "MissingKotlinParameterEx\u2026alueClass, jsonProp.name)");
                throw (Throwable)jsonMappingException2;
            }
            jsonParamValueList[numCallableParameters] = paramVal;
            callableParameters[numCallableParameters] = paramDef;
            int n5 = numCallableParameters;
            numCallableParameters = n5 + 1;
        }
        if (numCallableParameters == jsonParamValueList.length && KCallables.getInstanceParameter((KCallable)callable) == null) {
            object = super.createFromObjectWith(ctxt, jsonParamValueList);
        } else {
            void $receiver$iv$iv;
            Object item$iv;
            boolean accessible = KCallablesJvm.isAccessible((KCallable)callable);
            if (!accessible && ctxt.getConfig().isEnabled(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS) || accessible && ctxt.getConfig().isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS)) {
                KCallablesJvm.setAccessible((KCallable)callable, true);
            }
            LinkedHashMap callableParametersByName = new LinkedHashMap();
            KParameter[] $receiver$iv2 = callableParameters;
            item$iv = $receiver$iv2;
            Collection destination$iv$iv = new ArrayList($receiver$iv2.length);
            int index$iv$iv = 0;
            for (void item$iv$iv : $receiver$iv$iv) {
                void paramDef;
                int n = index$iv$iv++;
                void isGenericTypeVar = item$iv$iv;
                isMissingAndRequired = n;
                object2 = destination$iv$iv;
                if (paramDef != null) {
                    void idx;
                    Map map2 = callableParametersByName;
                    Object object6 = jsonParamValueList[idx];
                    map2.put(paramDef, object6);
                }
                Unit unit = Unit.INSTANCE;
                object2.add(unit);
            }
            List cfr_ignored_0 = (List)destination$iv$iv;
            object = callable.callBy(callableParametersByName);
        }
        return object;
    }

    @Override
    @NotNull
    public Object createFromObjectWith(@NotNull DeserializationContext ctxt, @NotNull Object[] args) {
        Intrinsics.checkParameterIsNotNull(ctxt, "ctxt");
        Intrinsics.checkParameterIsNotNull(args, "args");
        Object object = super.createFromObjectWith(ctxt, args);
        Intrinsics.checkExpressionValueIsNotNull(object, "super.createFromObjectWith(ctxt, args)");
        return object;
    }

    private final boolean isPrimitive(@NotNull KParameter $receiver) {
        Type javaType = ReflectJvmMapping.getJavaType($receiver.getType());
        Type type2 = javaType;
        return type2 instanceof Class ? ((Class)javaType).isPrimitive() : false;
    }

    private final boolean hasInjectableValueId(@NotNull SettableBeanProperty $receiver) {
        return $receiver.getInjectableValueId() != null;
    }

    public KotlinValueInstantiator(@NotNull StdValueInstantiator src, @NotNull ReflectionCache cache, boolean nullToEmptyCollection, boolean nullToEmptyMap) {
        Intrinsics.checkParameterIsNotNull(src, "src");
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        super(src);
        this.cache = cache;
        this.nullToEmptyCollection = nullToEmptyCollection;
        this.nullToEmptyMap = nullToEmptyMap;
    }
}

