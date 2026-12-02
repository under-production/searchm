/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010(\u001a\u00020\u0007H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J%\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\rH\u00c6\u0003Jv\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\rH\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u000203H\u00d6\u0001J\t\u00104\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R6\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u00065"}, d2={"Lnet/hbr/MercariItemResponse;", "", "id", "", "thumbnails", "", "pager_id", "", "price", "status", "name", "seller", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;[Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "getPager_id", "()J", "setPager_id", "(J)V", "getPrice", "setPrice", "getSeller", "()Ljava/util/HashMap;", "setSeller", "(Ljava/util/HashMap;)V", "getStatus", "setStatus", "getThumbnails", "()[Ljava/lang/String;", "setThumbnails", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;[Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Lnet/hbr/MercariItemResponse;", "equals", "", "other", "hashCode", "", "toString", "mercariResearchExcel"})
public final class MercariItemResponse {
    @NotNull
    private String id;
    @NotNull
    private String[] thumbnails;
    private long pager_id;
    private long price;
    @NotNull
    private String status;
    @NotNull
    private String name;
    @NotNull
    private HashMap<String, Object> seller;

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.id = string;
    }

    @NotNull
    public final String[] getThumbnails() {
        return this.thumbnails;
    }

    public final void setThumbnails(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "<set-?>");
        this.thumbnails = stringArray;
    }

    public final long getPager_id() {
        return this.pager_id;
    }

    public final void setPager_id(long l) {
        this.pager_id = l;
    }

    public final long getPrice() {
        return this.price;
    }

    public final void setPrice(long l) {
        this.price = l;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.status = string;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.name = string;
    }

    @NotNull
    public final HashMap<String, Object> getSeller() {
        return this.seller;
    }

    public final void setSeller(@NotNull HashMap<String, Object> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.seller = hashMap;
    }

    public MercariItemResponse(@NotNull String id, @NotNull String[] thumbnails, long pager_id, long price, @NotNull String status, @NotNull String name, @NotNull HashMap<String, Object> seller) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(thumbnails, "thumbnails");
        Intrinsics.checkParameterIsNotNull(status, "status");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(seller, "seller");
        this.id = id;
        this.thumbnails = thumbnails;
        this.pager_id = pager_id;
        this.price = price;
        this.status = status;
        this.name = name;
        this.seller = seller;
    }

    public /* synthetic */ MercariItemResponse(String string, String[] stringArray, long l, long l2, String string2, String string3, HashMap hashMap, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            stringArray = new String[]{""};
        }
        if ((n & 4) != 0) {
            l = 0L;
        }
        if ((n & 8) != 0) {
            l2 = 0L;
        }
        if ((n & 0x10) != 0) {
            string2 = "";
        }
        if ((n & 0x20) != 0) {
            string3 = "";
        }
        if ((n & 0x40) != 0) {
            hashMap = MapsKt.hashMapOf(TuplesKt.to("", ""));
        }
        this(string, stringArray, l, l2, string2, string3, hashMap);
    }

    public MercariItemResponse() {
        this(null, null, 0L, 0L, null, null, null, 127, null);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String[] component2() {
        return this.thumbnails;
    }

    public final long component3() {
        return this.pager_id;
    }

    public final long component4() {
        return this.price;
    }

    @NotNull
    public final String component5() {
        return this.status;
    }

    @NotNull
    public final String component6() {
        return this.name;
    }

    @NotNull
    public final HashMap<String, Object> component7() {
        return this.seller;
    }

    @NotNull
    public final MercariItemResponse copy(@NotNull String id, @NotNull String[] thumbnails, long pager_id, long price, @NotNull String status, @NotNull String name, @NotNull HashMap<String, Object> seller) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(thumbnails, "thumbnails");
        Intrinsics.checkParameterIsNotNull(status, "status");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(seller, "seller");
        return new MercariItemResponse(id, thumbnails, pager_id, price, status, name, seller);
    }

    @NotNull
    public static /* synthetic */ MercariItemResponse copy$default(MercariItemResponse mercariItemResponse, String string, String[] stringArray, long l, long l2, String string2, String string3, HashMap hashMap, int n, Object object) {
        if ((n & 1) != 0) {
            string = mercariItemResponse.id;
        }
        if ((n & 2) != 0) {
            stringArray = mercariItemResponse.thumbnails;
        }
        if ((n & 4) != 0) {
            l = mercariItemResponse.pager_id;
        }
        if ((n & 8) != 0) {
            l2 = mercariItemResponse.price;
        }
        if ((n & 0x10) != 0) {
            string2 = mercariItemResponse.status;
        }
        if ((n & 0x20) != 0) {
            string3 = mercariItemResponse.name;
        }
        if ((n & 0x40) != 0) {
            hashMap = mercariItemResponse.seller;
        }
        return mercariItemResponse.copy(string, stringArray, l, l2, string2, string3, hashMap);
    }

    @NotNull
    public String toString() {
        return "MercariItemResponse(id=" + this.id + ", thumbnails=" + Arrays.toString(this.thumbnails) + ", pager_id=" + this.pager_id + ", price=" + this.price + ", status=" + this.status + ", name=" + this.name + ", seller=" + this.seller + ")";
    }

    public int hashCode() {
        String string = this.id;
        String string2 = this.status;
        String string3 = this.name;
        HashMap<String, Object> hashMap = this.seller;
        return ((((((string != null ? string.hashCode() : 0) * 31 + (this.thumbnails != null ? Arrays.hashCode(this.thumbnails) : 0)) * 31 + Long.hashCode(this.pager_id)) * 31 + Long.hashCode(this.price)) * 31 + (string2 != null ? string2.hashCode() : 0)) * 31 + (string3 != null ? string3.hashCode() : 0)) * 31 + (hashMap != null ? ((Object)hashMap).hashCode() : 0);
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof MercariItemResponse)) break block3;
                MercariItemResponse mercariItemResponse = (MercariItemResponse)object;
                if (!Intrinsics.areEqual(this.id, mercariItemResponse.id) || !Intrinsics.areEqual(this.thumbnails, mercariItemResponse.thumbnails) || !(this.pager_id == mercariItemResponse.pager_id) || !(this.price == mercariItemResponse.price) || !Intrinsics.areEqual(this.status, mercariItemResponse.status) || !Intrinsics.areEqual(this.name, mercariItemResponse.name) || !Intrinsics.areEqual(this.seller, mercariItemResponse.seller)) break block3;
            }
            return true;
        }
        return false;
    }
}

