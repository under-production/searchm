/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExceptionUtilsKt {
    @NotNull
    public static final RuntimeException rethrow(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        throw e;
    }

    public static final boolean isProcessCanceledException(@NotNull Throwable $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Class<?> klass = $receiver.getClass();
        while (!Intrinsics.areEqual(klass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            if (klass.getSuperclass() != null) continue;
            return false;
        }
        return true;
    }
}

