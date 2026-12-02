/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0006H\u00c6\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\b\u0010*\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f\u00a8\u0006+"}, d2={"Lnet/hbr/SearchCondition;", "", "title", "", "keyword", "onlyNew", "", "onlyFreeShipping", "minPrice", "maxPrice", "onlySold", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)V", "getKeyword", "()Ljava/lang/String;", "setKeyword", "(Ljava/lang/String;)V", "getMaxPrice", "setMaxPrice", "getMinPrice", "setMinPrice", "getOnlyFreeShipping", "()Z", "setOnlyFreeShipping", "(Z)V", "getOnlyNew", "setOnlyNew", "getOnlySold", "setOnlySold", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "mercariResearchExcel"})
public final class SearchCondition {
    @NotNull
    private String title;
    @NotNull
    private String keyword;
    private boolean onlyNew;
    private boolean onlyFreeShipping;
    @NotNull
    private String minPrice;
    @NotNull
    private String maxPrice;
    private boolean onlySold;

    @NotNull
    public String toString() {
        return this.title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.title = string;
    }

    @NotNull
    public final String getKeyword() {
        return this.keyword;
    }

    public final void setKeyword(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.keyword = string;
    }

    public final boolean getOnlyNew() {
        return this.onlyNew;
    }

    public final void setOnlyNew(boolean bl) {
        this.onlyNew = bl;
    }

    public final boolean getOnlyFreeShipping() {
        return this.onlyFreeShipping;
    }

    public final void setOnlyFreeShipping(boolean bl) {
        this.onlyFreeShipping = bl;
    }

    @NotNull
    public final String getMinPrice() {
        return this.minPrice;
    }

    public final void setMinPrice(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.minPrice = string;
    }

    @NotNull
    public final String getMaxPrice() {
        return this.maxPrice;
    }

    public final void setMaxPrice(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.maxPrice = string;
    }

    public final boolean getOnlySold() {
        return this.onlySold;
    }

    public final void setOnlySold(boolean bl) {
        this.onlySold = bl;
    }

    public SearchCondition(@NotNull String title, @NotNull String keyword, boolean onlyNew, boolean onlyFreeShipping, @NotNull String minPrice, @NotNull String maxPrice, boolean onlySold) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(keyword, "keyword");
        Intrinsics.checkParameterIsNotNull(minPrice, "minPrice");
        Intrinsics.checkParameterIsNotNull(maxPrice, "maxPrice");
        this.title = title;
        this.keyword = keyword;
        this.onlyNew = onlyNew;
        this.onlyFreeShipping = onlyFreeShipping;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.onlySold = onlySold;
    }

    public /* synthetic */ SearchCondition(String string, String string2, boolean bl, boolean bl2, String string3, String string4, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        if ((n & 0x10) != 0) {
            string3 = "";
        }
        if ((n & 0x20) != 0) {
            string4 = "";
        }
        if ((n & 0x40) != 0) {
            bl3 = false;
        }
        this(string, string2, bl, bl2, string3, string4, bl3);
    }

    public SearchCondition() {
        this(null, null, false, false, null, null, false, 127, null);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.keyword;
    }

    public final boolean component3() {
        return this.onlyNew;
    }

    public final boolean component4() {
        return this.onlyFreeShipping;
    }

    @NotNull
    public final String component5() {
        return this.minPrice;
    }

    @NotNull
    public final String component6() {
        return this.maxPrice;
    }

    public final boolean component7() {
        return this.onlySold;
    }

    @NotNull
    public final SearchCondition copy(@NotNull String title, @NotNull String keyword, boolean onlyNew, boolean onlyFreeShipping, @NotNull String minPrice, @NotNull String maxPrice, boolean onlySold) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(keyword, "keyword");
        Intrinsics.checkParameterIsNotNull(minPrice, "minPrice");
        Intrinsics.checkParameterIsNotNull(maxPrice, "maxPrice");
        return new SearchCondition(title, keyword, onlyNew, onlyFreeShipping, minPrice, maxPrice, onlySold);
    }

    @NotNull
    public static /* synthetic */ SearchCondition copy$default(SearchCondition searchCondition, String string, String string2, boolean bl, boolean bl2, String string3, String string4, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            string = searchCondition.title;
        }
        if ((n & 2) != 0) {
            string2 = searchCondition.keyword;
        }
        if ((n & 4) != 0) {
            bl = searchCondition.onlyNew;
        }
        if ((n & 8) != 0) {
            bl2 = searchCondition.onlyFreeShipping;
        }
        if ((n & 0x10) != 0) {
            string3 = searchCondition.minPrice;
        }
        if ((n & 0x20) != 0) {
            string4 = searchCondition.maxPrice;
        }
        if ((n & 0x40) != 0) {
            bl3 = searchCondition.onlySold;
        }
        return searchCondition.copy(string, string2, bl, bl2, string3, string4, bl3);
    }

    public int hashCode() {
        String string = this.title;
        String string2 = this.keyword;
        int n = ((string != null ? string.hashCode() : 0) * 31 + (string2 != null ? string2.hashCode() : 0)) * 31;
        int n2 = this.onlyNew ? 1 : 0;
        if (n2 != 0) {
            n2 = 1;
        }
        int n3 = (n + n2) * 31;
        int n4 = this.onlyFreeShipping ? 1 : 0;
        if (n4 != 0) {
            n4 = 1;
        }
        String string3 = this.minPrice;
        String string4 = this.maxPrice;
        int n5 = (((n3 + n4) * 31 + (string3 != null ? string3.hashCode() : 0)) * 31 + (string4 != null ? string4.hashCode() : 0)) * 31;
        int n6 = this.onlySold ? 1 : 0;
        if (n6 != 0) {
            n6 = 1;
        }
        return n5 + n6;
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof SearchCondition)) break block3;
                SearchCondition searchCondition = (SearchCondition)object;
                if (!Intrinsics.areEqual(this.title, searchCondition.title) || !Intrinsics.areEqual(this.keyword, searchCondition.keyword) || !(this.onlyNew == searchCondition.onlyNew) || !(this.onlyFreeShipping == searchCondition.onlyFreeShipping) || !Intrinsics.areEqual(this.minPrice, searchCondition.minPrice) || !Intrinsics.areEqual(this.maxPrice, searchCondition.maxPrice) || !(this.onlySold == searchCondition.onlySold)) break block3;
            }
            return true;
        }
        return false;
    }
}

