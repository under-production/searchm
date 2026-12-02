/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;

public interface JavaEnumValueAnnotationArgument
extends JavaAnnotationArgument {
    @Nullable
    public ClassId getEnumClassId();

    @Nullable
    public Name getEntryName();
}

