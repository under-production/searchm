/*
 * Decompiled with CFR 0.152.
 */
package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.reflect.TypeToken;
import java.util.Map;
import javax.annotation.Nullable;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Beta
public interface TypeToInstanceMap<B>
extends Map<TypeToken<? extends B>, B> {
    @Nullable
    public <T extends B> T getInstance(Class<T> var1);

    @Nullable
    public <T extends B> T putInstance(Class<T> var1, @Nullable T var2);

    @Nullable
    public <T extends B> T getInstance(TypeToken<T> var1);

    @Nullable
    public <T extends B> T putInstance(TypeToken<T> var1, @Nullable T var2);
}

