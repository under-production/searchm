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
import net.hbr.MercariSearchIndexItemResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ%\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\tH\u00c6\u0003JN\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006#"}, d2={"Lnet/hbr/MercariSearchIndexResponse;", "", "result", "", "data", "", "Lnet/hbr/MercariSearchIndexItemResponse;", "meta", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;[Lnet/hbr/MercariSearchIndexItemResponse;Ljava/util/HashMap;)V", "getData", "()[Lnet/hbr/MercariSearchIndexItemResponse;", "setData", "([Lnet/hbr/MercariSearchIndexItemResponse;)V", "[Lnet/hbr/MercariSearchIndexItemResponse;", "getMeta", "()Ljava/util/HashMap;", "setMeta", "(Ljava/util/HashMap;)V", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;[Lnet/hbr/MercariSearchIndexItemResponse;Ljava/util/HashMap;)Lnet/hbr/MercariSearchIndexResponse;", "equals", "", "other", "hashCode", "", "toString", "mercariResearchExcel"})
public final class MercariSearchIndexResponse {
    @NotNull
    private String result;
    @NotNull
    private MercariSearchIndexItemResponse[] data;
    @NotNull
    private HashMap<String, Object> meta;

    @NotNull
    public final String getResult() {
        return this.result;
    }

    public final void setResult(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.result = string;
    }

    @NotNull
    public final MercariSearchIndexItemResponse[] getData() {
        return this.data;
    }

    public final void setData(@NotNull MercariSearchIndexItemResponse[] mercariSearchIndexItemResponseArray) {
        Intrinsics.checkParameterIsNotNull(mercariSearchIndexItemResponseArray, "<set-?>");
        this.data = mercariSearchIndexItemResponseArray;
    }

    @NotNull
    public final HashMap<String, Object> getMeta() {
        return this.meta;
    }

    public final void setMeta(@NotNull HashMap<String, Object> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.meta = hashMap;
    }

    public MercariSearchIndexResponse(@NotNull String result, @NotNull MercariSearchIndexItemResponse[] data2, @NotNull HashMap<String, Object> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(data2, "data");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        this.result = result;
        this.data = data2;
        this.meta = meta;
    }

    public /* synthetic */ MercariSearchIndexResponse(String string, MercariSearchIndexItemResponse[] mercariSearchIndexItemResponseArray, HashMap hashMap, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            mercariSearchIndexItemResponseArray = new MercariSearchIndexItemResponse[]{};
        }
        if ((n & 4) != 0) {
            hashMap = MapsKt.hashMapOf(TuplesKt.to("", ""));
        }
        this(string, mercariSearchIndexItemResponseArray, hashMap);
    }

    public MercariSearchIndexResponse() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final String component1() {
        return this.result;
    }

    @NotNull
    public final MercariSearchIndexItemResponse[] component2() {
        return this.data;
    }

    @NotNull
    public final HashMap<String, Object> component3() {
        return this.meta;
    }

    @NotNull
    public final MercariSearchIndexResponse copy(@NotNull String result, @NotNull MercariSearchIndexItemResponse[] data2, @NotNull HashMap<String, Object> meta) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(data2, "data");
        Intrinsics.checkParameterIsNotNull(meta, "meta");
        return new MercariSearchIndexResponse(result, data2, meta);
    }

    @NotNull
    public static /* synthetic */ MercariSearchIndexResponse copy$default(MercariSearchIndexResponse mercariSearchIndexResponse, String string, MercariSearchIndexItemResponse[] mercariSearchIndexItemResponseArray, HashMap hashMap, int n, Object object) {
        if ((n & 1) != 0) {
            string = mercariSearchIndexResponse.result;
        }
        if ((n & 2) != 0) {
            mercariSearchIndexItemResponseArray = mercariSearchIndexResponse.data;
        }
        if ((n & 4) != 0) {
            hashMap = mercariSearchIndexResponse.meta;
        }
        return mercariSearchIndexResponse.copy(string, mercariSearchIndexItemResponseArray, hashMap);
    }

    @NotNull
    public String toString() {
        return "MercariSearchIndexResponse(result=" + this.result + ", data=" + Arrays.toString(this.data) + ", meta=" + this.meta + ")";
    }

    public int hashCode() {
        String string = this.result;
        HashMap<String, Object> hashMap = this.meta;
        return ((string != null ? string.hashCode() : 0) * 31 + (this.data != null ? Arrays.hashCode(this.data) : 0)) * 31 + (hashMap != null ? ((Object)hashMap).hashCode() : 0);
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof MercariSearchIndexResponse)) break block3;
                MercariSearchIndexResponse mercariSearchIndexResponse = (MercariSearchIndexResponse)object;
                if (!Intrinsics.areEqual(this.result, mercariSearchIndexResponse.result) || !Intrinsics.areEqual(this.data, mercariSearchIndexResponse.data) || !Intrinsics.areEqual(this.meta, mercariSearchIndexResponse.meta)) break block3;
            }
            return true;
        }
        return false;
    }
}

