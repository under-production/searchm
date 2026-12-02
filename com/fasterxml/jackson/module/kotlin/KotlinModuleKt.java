/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0002\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"metadataFqName", "", "isKotlinClass", "", "Ljava/lang/Class;", "jackson-module-kotlin"})
public final class KotlinModuleKt {
    private static final String metadataFqName = "kotlin.Metadata";

    public static final boolean isKotlinClass(@NotNull Class<?> $receiver) {
        boolean bl;
        block1: {
            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
            Annotation[] annotationArray = $receiver.getDeclaredAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(annotationArray, "declaredAnnotations");
            for (Annotation element$iv : annotationArray) {
                Annotation it = element$iv;
                if (!Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)).getName(), metadataFqName)) continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    static {
        metadataFqName = metadataFqName;
    }
}

