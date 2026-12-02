/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class NameResolverUtilKt {
    @NotNull
    public static final ClassId getClassId(@NotNull NameResolver $receiver, int index) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        ClassId classId = ClassId.fromString($receiver.getQualifiedClassName(index), $receiver.isLocalClassName(index));
        Intrinsics.checkExpressionValueIsNotNull(classId, "ClassId.fromString(getQu\u2026 isLocalClassName(index))");
        return classId;
    }

    @NotNull
    public static final Name getName(@NotNull NameResolver $receiver, int index) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Name name = Name.guessByFirstCharacter($receiver.getString(index));
        Intrinsics.checkExpressionValueIsNotNull(name, "Name.guessByFirstCharacter(getString(index))");
        return name;
    }
}

