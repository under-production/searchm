/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.client.entity;

import java.io.UnsupportedEncodingException;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.entity.StringEntity;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@NotThreadSafe
public class UrlEncodedFormEntity
extends StringEntity {
    public UrlEncodedFormEntity(List<? extends NameValuePair> parameters2, String encoding) throws UnsupportedEncodingException {
        super(URLEncodedUtils.format(parameters2, encoding), encoding);
        this.setContentType("application/x-www-form-urlencoded; charset=" + (encoding != null ? encoding : "ISO-8859-1"));
    }

    public UrlEncodedFormEntity(List<? extends NameValuePair> parameters2) throws UnsupportedEncodingException {
        this(parameters2, "ISO-8859-1");
    }
}

