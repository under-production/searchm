/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.http;

import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public final class ByteArrayContent
extends AbstractInputStreamContent {
    private final byte[] byteArray;
    private final int offset;
    private final int length;

    public ByteArrayContent(String type2, byte[] array) {
        this(type2, array, 0, array.length);
    }

    public ByteArrayContent(String type2, byte[] array, int offset, int length) {
        super(type2);
        this.byteArray = Preconditions.checkNotNull(array);
        Preconditions.checkArgument(offset >= 0 && length >= 0 && offset + length <= array.length, "offset %s, length %s, array length %s", offset, length, array.length);
        this.offset = offset;
        this.length = length;
    }

    public static ByteArrayContent fromString(String type2, String contentString) {
        return new ByteArrayContent(type2, StringUtils.getBytesUtf8(contentString));
    }

    public long getLength() {
        return this.length;
    }

    public boolean retrySupported() {
        return true;
    }

    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.byteArray, this.offset, this.length);
    }

    public ByteArrayContent setType(String type2) {
        return (ByteArrayContent)super.setType(type2);
    }

    public ByteArrayContent setCloseInputStream(boolean closeInputStream) {
        return (ByteArrayContent)super.setCloseInputStream(closeInputStream);
    }
}

