/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;

public final class MemberSignature {
    @NotNull
    private final String signature;
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final String getSignature$descriptors_jvm() {
        return this.signature;
    }

    private MemberSignature(String signature2) {
        this.signature = signature2;
    }

    public /* synthetic */ MemberSignature(@NotNull String signature2, DefaultConstructorMarker $constructor_marker) {
        this(signature2);
    }

    public String toString() {
        return "MemberSignature(signature=" + this.signature + ")";
    }

    public int hashCode() {
        String string = this.signature;
        return string != null ? string.hashCode() : 0;
    }

    public boolean equals(Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof MemberSignature)) break block3;
                MemberSignature memberSignature = (MemberSignature)object;
                if (!Intrinsics.areEqual(this.signature, memberSignature.signature)) break block3;
            }
            return true;
        }
        return false;
    }

    public static final class Companion {
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethod(@NotNull NameResolver nameResolver, @NotNull JvmProtoBuf.JvmMethodSignature signature2) {
            Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
            Intrinsics.checkParameterIsNotNull(signature2, "signature");
            return this.fromMethodNameAndDesc(nameResolver.getString(signature2.getName()), nameResolver.getString(signature2.getDesc()));
        }

        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodNameAndDesc(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodNameAndDesc(@NotNull String namePlusDesc) {
            Intrinsics.checkParameterIsNotNull(namePlusDesc, "namePlusDesc");
            return new MemberSignature(namePlusDesc, null);
        }

        @JvmStatic
        @NotNull
        public final MemberSignature fromFieldNameAndDesc(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            return new MemberSignature(name + "#" + desc, null);
        }

        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodSignatureAndParameterIndex(@NotNull MemberSignature signature2, int index) {
            Intrinsics.checkParameterIsNotNull(signature2, "signature");
            return new MemberSignature(signature2.getSignature$descriptors_jvm() + "@" + index, null);
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

