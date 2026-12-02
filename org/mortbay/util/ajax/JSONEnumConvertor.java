/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.util.ajax;

import java.lang.reflect.Method;
import java.util.Map;
import org.mortbay.log.Log;
import org.mortbay.util.Loader;
import org.mortbay.util.ajax.JSON;

public class JSONEnumConvertor
implements JSON.Convertor {
    private boolean _fromJSON;
    private Method _valueOf;

    public JSONEnumConvertor() {
        this(false);
    }

    public JSONEnumConvertor(boolean fromJSON) {
        try {
            Class e = Loader.loadClass(this.getClass(), "java.lang.Enum");
            this._valueOf = e.getMethod("valueOf", Class.class, String.class);
        }
        catch (Exception e) {
            throw new RuntimeException("!Enums", e);
        }
        this._fromJSON = fromJSON;
    }

    public Object fromJSON(Map map2) {
        if (!this._fromJSON) {
            throw new UnsupportedOperationException();
        }
        try {
            Class c = Loader.loadClass(this.getClass(), (String)map2.get("class"));
            return this._valueOf.invoke(null, c, map2.get("value"));
        }
        catch (Exception e) {
            Log.warn(e);
            return null;
        }
    }

    public void toJSON(Object obj, JSON.Output out) {
        if (this._fromJSON) {
            out.addClass(obj.getClass());
            out.add("value", obj.toString());
        } else {
            out.add(obj.toString());
        }
    }
}

