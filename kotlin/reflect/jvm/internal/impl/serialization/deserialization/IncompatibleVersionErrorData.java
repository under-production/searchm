/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;

public final class IncompatibleVersionErrorData<T extends BinaryVersion> {
    @NotNull
    private final T actualVersion;
    @NotNull
    private final T expectedVersion;
    @NotNull
    private final String filePath;
    @NotNull
    private final ClassId classId;

    public IncompatibleVersionErrorData(@NotNull T actualVersion, @NotNull T expectedVersion, @NotNull String filePath, @NotNull ClassId classId) {
        Intrinsics.checkParameterIsNotNull(actualVersion, "actualVersion");
        Intrinsics.checkParameterIsNotNull(expectedVersion, "expectedVersion");
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        this.actualVersion = actualVersion;
        this.expectedVersion = expectedVersion;
        this.filePath = filePath;
        this.classId = classId;
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.actualVersion + ", expectedVersion=" + this.expectedVersion + ", filePath=" + this.filePath + ", classId=" + this.classId + ")";
    }

    public int hashCode() {
        T t = this.actualVersion;
        T t2 = this.expectedVersion;
        String string = this.filePath;
        ClassId classId = this.classId;
        return (((t != null ? t.hashCode() : 0) * 31 + (t2 != null ? t2.hashCode() : 0)) * 31 + (string != null ? string.hashCode() : 0)) * 31 + (classId != null ? ((Object)classId).hashCode() : 0);
    }

    public boolean equals(Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof IncompatibleVersionErrorData)) break block3;
                IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData)object;
                if (!Intrinsics.areEqual(this.actualVersion, incompatibleVersionErrorData.actualVersion) || !Intrinsics.areEqual(this.expectedVersion, incompatibleVersionErrorData.expectedVersion) || !Intrinsics.areEqual(this.filePath, incompatibleVersionErrorData.filePath) || !Intrinsics.areEqual(this.classId, incompatibleVersionErrorData.classId)) break block3;
            }
            return true;
        }
        return false;
    }
}

