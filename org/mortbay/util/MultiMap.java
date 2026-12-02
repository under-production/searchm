/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.util;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mortbay.util.LazyList;

public class MultiMap
extends HashMap
implements Cloneable {
    public MultiMap() {
    }

    public MultiMap(int size) {
        super(size);
    }

    public MultiMap(Map map2) {
        super(map2.size() * 3 / 2);
        this.putAll(map2);
    }

    public List getValues(Object name) {
        return LazyList.getList(super.get(name), true);
    }

    public Object getValue(Object name, int i) {
        Object l = super.get(name);
        if (i == 0 && LazyList.size(l) == 0) {
            return null;
        }
        return LazyList.get(l, i);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String getString(Object name) {
        StringBuffer values2;
        Object l = super.get(name);
        switch (LazyList.size(l)) {
            case 0: {
                return null;
            }
            case 1: {
                Object o = LazyList.get(l, 0);
                return o == null ? null : o.toString();
            }
        }
        StringBuffer stringBuffer = values2 = new StringBuffer(128);
        synchronized (stringBuffer) {
            for (int i = 0; i < LazyList.size(l); ++i) {
                Object e = LazyList.get(l, i);
                if (e == null) continue;
                if (values2.length() > 0) {
                    values2.append(',');
                }
                values2.append(e.toString());
            }
            return values2.toString();
        }
    }

    public Object get(Object name) {
        Object l = super.get(name);
        switch (LazyList.size(l)) {
            case 0: {
                return null;
            }
            case 1: {
                Object o = LazyList.get(l, 0);
                return o;
            }
        }
        return LazyList.getList(l, true);
    }

    public Object put(Object name, Object value) {
        return super.put(name, LazyList.add(null, value));
    }

    public Object putValues(Object name, List values2) {
        return super.put(name, values2);
    }

    public Object putValues(Object name, String[] values2) {
        Object list = null;
        for (int i = 0; i < values2.length; ++i) {
            list = LazyList.add(list, values2[i]);
        }
        return this.put(name, list);
    }

    public void add(Object name, Object value) {
        Object ln;
        Object lo = super.get(name);
        if (lo != (ln = LazyList.add(lo, value))) {
            super.put(name, ln);
        }
    }

    public void addValues(Object name, List values2) {
        Object ln;
        Object lo = super.get(name);
        if (lo != (ln = LazyList.addCollection(lo, values2))) {
            super.put(name, ln);
        }
    }

    public void addValues(Object name, String[] values2) {
        Object ln;
        Object lo = super.get(name);
        if (lo != (ln = LazyList.addCollection(lo, Arrays.asList(values2)))) {
            super.put(name, ln);
        }
    }

    public boolean removeValue(Object name, Object value) {
        Object lo;
        Object ln = lo = super.get(name);
        int s = LazyList.size(lo);
        if (s > 0) {
            ln = LazyList.remove(lo, value);
            if (ln == null) {
                super.remove(name);
            } else {
                super.put(name, ln);
            }
        }
        return LazyList.size(ln) != s;
    }

    public void putAll(Map m) {
        Iterator i = m.entrySet().iterator();
        boolean multi = m instanceof MultiMap;
        while (i.hasNext()) {
            Map.Entry entry = i.next();
            if (multi) {
                super.put(entry.getKey(), LazyList.clone(entry.getValue()));
                continue;
            }
            this.put(entry.getKey(), entry.getValue());
        }
    }

    public Map toStringArrayMap() {
        HashMap map2 = new HashMap(this.size() * 3 / 2);
        Iterator i = super.entrySet().iterator();
        while (i.hasNext()) {
            Map.Entry entry = i.next();
            Object l = entry.getValue();
            String[] a = LazyList.toStringArray(l);
            map2.put(entry.getKey(), a);
        }
        return map2;
    }

    public Object clone() {
        MultiMap mm = (MultiMap)super.clone();
        Iterator iter = mm.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry entry = iter.next();
            entry.setValue(LazyList.clone(entry.getValue()));
        }
        return mm;
    }
}

