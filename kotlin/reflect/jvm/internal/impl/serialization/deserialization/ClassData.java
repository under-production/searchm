/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;

public final class ClassData {
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final ProtoBuf.Class classProto;
    @NotNull
    private final SourceElement sourceElement;

    public ClassData(@NotNull NameResolver nameResolver, @NotNull ProtoBuf.Class classProto, @NotNull SourceElement sourceElement) {
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(classProto, "classProto");
        Intrinsics.checkParameterIsNotNull(sourceElement, "sourceElement");
        this.nameResolver = nameResolver;
        this.classProto = classProto;
        this.sourceElement = sourceElement;
    }

    @NotNull
    public final NameResolver component1() {
        return this.nameResolver;
    }

    @NotNull
    public final ProtoBuf.Class component2() {
        return this.classProto;
    }

    @NotNull
    public final SourceElement component3() {
        return this.sourceElement;
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.nameResolver + ", classProto=" + this.classProto + ", sourceElement=" + this.sourceElement + ")";
    }

    public int hashCode() {
        NameResolver nameResolver = this.nameResolver;
        ProtoBuf.Class clazz = this.classProto;
        SourceElement sourceElement = this.sourceElement;
        return ((nameResolver != null ? nameResolver.hashCode() : 0) * 31 + (clazz != null ? clazz.hashCode() : 0)) * 31 + (sourceElement != null ? sourceElement.hashCode() : 0);
    }

    public boolean equals(Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof ClassData)) break block3;
                ClassData classData = (ClassData)object;
                if (!Intrinsics.areEqual(this.nameResolver, classData.nameResolver) || !Intrinsics.areEqual(this.classProto, classData.classProto) || !Intrinsics.areEqual(this.sourceElement, classData.sourceElement)) break block3;
            }
            return true;
        }
        return false;
    }
}

