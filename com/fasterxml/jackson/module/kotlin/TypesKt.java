/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.KTypesJvm;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000\u001a\u0014\u0010\u0000\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0004H\u0000\u00a8\u0006\u0005"}, d2={"erasedType", "Ljava/lang/Class;", "", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "jackson-module-kotlin"})
public final class TypesKt {
    @NotNull
    public static final Class<Object> erasedType(@NotNull Type $receiver) {
        Class<Object> clazz;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Type type2 = $receiver;
        if (type2 instanceof Class) {
            clazz = (Class<Object>)$receiver;
        } else if (type2 instanceof ParameterizedType) {
            Type type3 = ((ParameterizedType)$receiver).getRawType();
            Intrinsics.checkExpressionValueIsNotNull(type3, "this.getRawType()");
            clazz = TypesKt.erasedType(type3);
        } else if (type2 instanceof GenericArrayType) {
            Object testArray;
            Type type4 = ((GenericArrayType)$receiver).getGenericComponentType();
            Intrinsics.checkExpressionValueIsNotNull(type4, "this.getGenericComponentType()");
            Class<Object> elementType = TypesKt.erasedType(type4);
            Object object = testArray = Array.newInstance(elementType, 0);
            Intrinsics.checkExpressionValueIsNotNull(object, "testArray");
            clazz = object.getClass();
        } else {
            if (type2 instanceof TypeVariable) {
                throw (Throwable)new IllegalStateException("Not sure what to do here yet");
            }
            if (type2 instanceof WildcardType) {
                Type type5 = ((WildcardType)$receiver).getUpperBounds()[0];
                Intrinsics.checkExpressionValueIsNotNull(type5, "this.getUpperBounds()[0]");
                clazz = TypesKt.erasedType(type5);
            } else {
                throw (Throwable)new IllegalStateException("Should not get here.");
            }
        }
        return clazz;
    }

    @NotNull
    public static final Class<? extends Object> erasedType(@NotNull KType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure($receiver));
    }
}

