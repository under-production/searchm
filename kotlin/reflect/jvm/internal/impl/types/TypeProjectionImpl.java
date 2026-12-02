/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionBase;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

public class TypeProjectionImpl
extends TypeProjectionBase {
    private final Variance projection;
    private final KotlinType type;

    public TypeProjectionImpl(@NotNull Variance projection, @NotNull KotlinType type2) {
        this.projection = projection;
        this.type = type2;
    }

    public TypeProjectionImpl(@NotNull KotlinType type2) {
        this(Variance.INVARIANT, type2);
    }

    @Override
    @NotNull
    public Variance getProjectionKind() {
        return this.projection;
    }

    @Override
    @NotNull
    public KotlinType getType() {
        return this.type;
    }

    @Override
    public boolean isStarProjection() {
        return false;
    }
}

