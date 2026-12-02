/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

final class AnnotatedSimpleType
extends DelegatingSimpleTypeImpl {
    @NotNull
    private final Annotations annotations;

    @Override
    @NotNull
    public Annotations getAnnotations() {
        return this.annotations;
    }

    public AnnotatedSimpleType(@NotNull SimpleType delegate, @NotNull Annotations annotations2) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Intrinsics.checkParameterIsNotNull(annotations2, "annotations");
        super(delegate);
        this.annotations = annotations2;
    }
}

