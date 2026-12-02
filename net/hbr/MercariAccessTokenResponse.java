/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J%\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006H\u00c6\u0003J%\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006H\u00c6\u0003J_\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00062$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R6\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2={"Lnet/hbr/MercariAccessTokenResponse;", "", "result", "", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "meta", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)V", "getData", "()Ljava/util/HashMap;", "setData", "(Ljava/util/HashMap;)V", "getMeta", "setMeta", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "mercariResearchExcel"})
public final class MercariAccessTokenResponse {
    @NotNull
    private String result;
    @NotNull
    private HashMap<String, String> data;
    @NotNull
    private HashMap<String, String> meta;

    @NotNull
    public final String getResult() {
        return this.result;
    }

    public final void setResult(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.result = string;
    }

    @NotNull
    public final HashMap<String, String> getData() {
        return this.data;
    }

    public final void setData(@NotNull HashMap<String, String> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.data = hashMap;
    }

    @NotNull
    public final HashMap<String, String> getMeta() {
        return this.meta;
    }

    public final void setMeta(@NotNull HashMap<String, String> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.meta = hashMap;
    }

    public MercariAccessTokenResponse(@NotNull String result, @NotNull HashMap<String, String> data2, @NotNull HashMap<String, String> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(data2, "data");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        this.result = result;
        this.data = data2;
        this.meta = meta;
    }

    public /* synthetic */ MercariAccessTokenResponse(String string, HashMap hashMap, HashMap hashMap2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            hashMap = MapsKt.hashMapOf(TuplesKt.to("", ""));
        }
        if ((n & 4) != 0) {
            hashMap2 = MapsKt.hashMapOf(TuplesKt.to("", ""));
        }
        this(string, hashMap, hashMap2);
    }

    public MercariAccessTokenResponse() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final String component1() {
        return this.result;
    }

    @NotNull
    public final HashMap<String, String> component2() {
        return this.data;
    }

    @NotNull
    public final HashMap<String, String> component3() {
        return this.meta;
    }

    @NotNull
    public final MercariAccessTokenResponse copy(@NotNull String result, @NotNull HashMap<String, String> data2, @NotNull HashMap<String, String> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(data2, "data");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        return new MercariAccessTokenResponse(result, data2, meta);
    }

    @NotNull
    public static /* synthetic */ MercariAccessTokenResponse copy$default(MercariAccessTokenResponse mercariAccessTokenResponse, String string, HashMap hashMap, HashMap hashMap2, int n, Object object) {
        if ((n & 1) != 0) {
            string = mercariAccessTokenResponse.result;
        }
        if ((n & 2) != 0) {
            hashMap = mercariAccessTokenResponse.data;
        }
        if ((n & 4) != 0) {
            hashMap2 = mercariAccessTokenResponse.meta;
        }
        return mercariAccessTokenResponse.copy(string, hashMap, hashMap2);
    }

    @NotNull
    public String toString() {
        return "MercariAccessTokenResponse(result=" + this.result + ", data=" + this.data + ", meta=" + this.meta + ")";
    }

    public int hashCode() {
        String string = this.result;
        HashMap<String, String> hashMap = this.data;
        HashMap<String, String> hashMap2 = this.meta;
        return ((string != null ? string.hashCode() : 0) * 31 + (hashMap != null ? ((Object)hashMap).hashCode() : 0)) * 31 + (hashMap2 != null ? ((Object)hashMap2).hashCode() : 0);
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof MercariAccessTokenResponse)) break block3;
                MercariAccessTokenResponse mercariAccessTokenResponse = (MercariAccessTokenResponse)object;
                if (!Intrinsics.areEqual(this.result, mercariAccessTokenResponse.result) || !Intrinsics.areEqual(this.data, mercariAccessTokenResponse.data) || !Intrinsics.areEqual(this.meta, mercariAccessTokenResponse.meta)) break block3;
            }
            return true;
        }
        return false;
    }
}

