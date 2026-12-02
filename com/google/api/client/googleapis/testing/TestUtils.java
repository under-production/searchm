/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.testing;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class TestUtils {
    private static final String UTF_8 = "UTF-8";

    public static Map<String, String> parseQuery(String query) throws IOException {
        HashMap<String, String> map2 = new HashMap<String, String>();
        Iterable<String> entries = Splitter.on('&').split(query);
        for (String entry : entries) {
            ArrayList<String> sides = Lists.newArrayList(Splitter.on('=').split(entry));
            if (sides.size() != 2) {
                throw new IOException("Invalid Query String");
            }
            String key = URLDecoder.decode((String)sides.get(0), UTF_8);
            String value = URLDecoder.decode((String)sides.get(1), UTF_8);
            map2.put(key, value);
        }
        return map2;
    }

    private TestUtils() {
    }
}

