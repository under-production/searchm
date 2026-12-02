/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TypeMappingConfiguration<T> {
    @NotNull
    public KotlinType commonSupertype(@NotNull Collection<KotlinType> var1);

    @Nullable
    public T getPredefinedTypeForClass(@NotNull ClassDescriptor var1);

    @Nullable
    public String getPredefinedInternalNameForClass(@NotNull ClassDescriptor var1);

    public void processErrorType(@NotNull KotlinType var1, @NotNull ClassDescriptor var2);

    public boolean releaseCoroutines();
}

