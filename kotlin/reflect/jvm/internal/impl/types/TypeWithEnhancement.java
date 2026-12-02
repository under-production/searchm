/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

public interface TypeWithEnhancement {
    @NotNull
    public UnwrappedType getOrigin();

    @NotNull
    public KotlinType getEnhancement();
}

