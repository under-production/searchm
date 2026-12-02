/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultValue;
import org.jetbrains.annotations.NotNull;

public final class EnumEntry
extends JavaDefaultValue {
    @NotNull
    private final ClassDescriptor descriptor;

    public EnumEntry(@NotNull ClassDescriptor descriptor2) {
        Intrinsics.checkParameterIsNotNull(descriptor2, "descriptor");
        super(null);
        this.descriptor = descriptor2;
    }
}

