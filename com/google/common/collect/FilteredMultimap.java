/*
 * Decompiled with CFR 0.152.
 */
package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Predicate;
import com.google.common.collect.Multimap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@GwtCompatible
interface FilteredMultimap<K, V>
extends Multimap<K, V> {
    public Multimap<K, V> unfiltered();

    public Predicate<? super Map.Entry<K, V>> entryPredicate();
}

