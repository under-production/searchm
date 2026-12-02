/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class IntMapper<T> {
    private List<T> elements;
    private Map<T, Integer> valueKeyMap;
    private static final int _default_size = 10;

    public IntMapper() {
        this(10);
    }

    public IntMapper(int initialCapacity) {
        this.elements = new ArrayList<T>(initialCapacity);
        this.valueKeyMap = new HashMap<T, Integer>(initialCapacity);
    }

    public boolean add(T value) {
        int index = this.elements.size();
        this.elements.add(value);
        this.valueKeyMap.put(value, index);
        return true;
    }

    public int size() {
        return this.elements.size();
    }

    public T get(int index) {
        return this.elements.get(index);
    }

    public int getIndex(T o) {
        Integer i = this.valueKeyMap.get(o);
        if (i == null) {
            return -1;
        }
        return i;
    }

    public Iterator<T> iterator() {
        return this.elements.iterator();
    }
}

