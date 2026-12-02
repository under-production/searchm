/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.hbr.merror;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ%\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tH\u00c6\u0003JN\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001d"}, d2={"Lnet/hbr/mres;", "", "result", "", "errors", "", "Lnet/hbr/merror;", "meta", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;[Lnet/hbr/merror;Ljava/util/HashMap;)V", "getErrors", "()[Lnet/hbr/merror;", "[Lnet/hbr/merror;", "getMeta", "()Ljava/util/HashMap;", "getResult", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;[Lnet/hbr/merror;Ljava/util/HashMap;)Lnet/hbr/mres;", "equals", "", "other", "hashCode", "", "toString", "mercariResearchExcel"})
public final class mres {
    @NotNull
    private final String result;
    @NotNull
    private final merror[] errors;
    @NotNull
    private final HashMap<String, String> meta;

    @NotNull
    public final String getResult() {
        return this.result;
    }

    @NotNull
    public final merror[] getErrors() {
        return this.errors;
    }

    @NotNull
    public final HashMap<String, String> getMeta() {
        return this.meta;
    }

    public mres(@NotNull String result, @NotNull merror[] errors, @NotNull HashMap<String, String> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(errors, "errors");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        this.result = result;
        this.errors = errors;
        this.meta = meta;
    }

    public /* synthetic */ mres(String string, merror[] merrorArray, HashMap hashMap, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            merrorArray = new merror[]{new merror(null, null, 3, null)};
        }
        if ((n & 4) != 0) {
            hashMap = MapsKt.hashMapOf(TuplesKt.to("", ""));
        }
        this(string, merrorArray, hashMap);
    }

    public mres() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final String component1() {
        return this.result;
    }

    @NotNull
    public final merror[] component2() {
        return this.errors;
    }

    @NotNull
    public final HashMap<String, String> component3() {
        return this.meta;
    }

    @NotNull
    public final mres copy(@NotNull String result, @NotNull merror[] errors, @NotNull HashMap<String, String> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(errors, "errors");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        return new mres(result, errors, meta);
    }

    @NotNull
    public static /* synthetic */ mres copy$default(mres mres2, String string, merror[] merrorArray, HashMap hashMap, int n, Object object) {
        if ((n & 1) != 0) {
            string = mres2.result;
        }
        if ((n & 2) != 0) {
            merrorArray = mres2.errors;
        }
        if ((n & 4) != 0) {
            hashMap = mres2.meta;
        }
        return mres2.copy(string, merrorArray, hashMap);
    }

    @NotNull
    public String toString() {
        return "mres(result=" + this.result + ", errors=" + Arrays.toString(this.errors) + ", meta=" + this.meta + ")";
    }

    public int hashCode() {
        String string = this.result;
        HashMap<String, String> hashMap = this.meta;
        return ((string != null ? string.hashCode() : 0) * 31 + (this.errors != null ? Arrays.hashCode(this.errors) : 0)) * 31 + (hashMap != null ? ((Object)hashMap).hashCode() : 0);
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof mres)) break block3;
                mres mres2 = (mres)object;
                if (!Intrinsics.areEqual(this.result, mres2.result) || !Intrinsics.areEqual(this.errors, mres2.errors) || !Intrinsics.areEqual(this.meta, mres2.meta)) break block3;
            }
            return true;
        }
        return false;
    }
}

