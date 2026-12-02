/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import org.mortbay.io.Buffer;
import org.mortbay.io.BufferCache;
import org.mortbay.log.Log;

public class HttpHeaderValues
extends BufferCache {
    public static final String CLOSE = "close";
    public static final String CHUNKED = "chunked";
    public static final String GZIP = "gzip";
    public static final String IDENTITY = "identity";
    public static final String KEEP_ALIVE = "keep-alive";
    public static final String CONTINUE = "100-continue";
    public static final String PROCESSING = "102-processing";
    public static final String TE = "TE";
    public static final String BYTES = "bytes";
    public static final String NO_CACHE = "no-cache";
    public static final int CLOSE_ORDINAL = 1;
    public static final int CHUNKED_ORDINAL = 2;
    public static final int GZIP_ORDINAL = 3;
    public static final int IDENTITY_ORDINAL = 4;
    public static final int KEEP_ALIVE_ORDINAL = 5;
    public static final int CONTINUE_ORDINAL = 6;
    public static final int PROCESSING_ORDINAL = 7;
    public static final int TE_ORDINAL = 8;
    public static final int BYTES_ORDINAL = 9;
    public static final int NO_CACHE_ORDINAL = 10;
    public static final HttpHeaderValues CACHE = new HttpHeaderValues();
    public static final Buffer CLOSE_BUFFER = CACHE.add("close", 1);
    public static final Buffer CHUNKED_BUFFER = CACHE.add("chunked", 2);
    public static final Buffer GZIP_BUFFER = CACHE.add("gzip", 3);
    public static final Buffer IDENTITY_BUFFER = CACHE.add("identity", 4);
    public static final Buffer KEEP_ALIVE_BUFFER = CACHE.add("keep-alive", 5);
    public static final Buffer CONTINUE_BUFFER = CACHE.add("100-continue", 6);
    public static final Buffer PROCESSING_BUFFER = CACHE.add("102-processing", 7);
    public static final Buffer TE_BUFFER = CACHE.add("TE", 8);
    public static final Buffer BYTES_BUFFER = CACHE.add("bytes", 9);
    public static final Buffer NO_CACHE_BUFFER = CACHE.add("no-cache", 10);

    static {
        int index = 100;
        CACHE.add(GZIP, index++);
        CACHE.add("gzip,deflate", index++);
        CACHE.add("deflate", index++);
        try {
            InputStream ua = HttpHeaderValues.class.getResourceAsStream("/org/mortbay/jetty/useragents");
            if (ua != null) {
                LineNumberReader in = new LineNumberReader(new InputStreamReader(ua));
                String line = in.readLine();
                while (line != null) {
                    CACHE.add(line, index++);
                    line = in.readLine();
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            Log.ignore(e);
        }
    }
}

