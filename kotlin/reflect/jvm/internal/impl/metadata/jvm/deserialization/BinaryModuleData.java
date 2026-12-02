/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class BinaryModuleData {
    @NotNull
    private final List<String> annotations;

    public BinaryModuleData(@NotNull List<String> annotations2) {
        Intrinsics.checkParameterIsNotNull(annotations2, "annotations");
        this.annotations = annotations2;
    }
}

