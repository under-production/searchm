/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class HttpMediaType {
    private static final Pattern TYPE_REGEX = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");
    private static final Pattern TOKEN_REGEX = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");
    private static final Pattern FULL_MEDIA_TYPE_REGEX;
    private static final Pattern PARAMETER_REGEX;
    private String type = "application";
    private String subType = "octet-stream";
    private final SortedMap<String, String> parameters = new TreeMap<String, String>();
    private String cachedBuildResult;

    public HttpMediaType(String type2, String subType) {
        this.setType(type2);
        this.setSubType(subType);
    }

    public HttpMediaType(String mediaType) {
        this.fromString(mediaType);
    }

    public HttpMediaType setType(String type2) {
        Preconditions.checkArgument(TYPE_REGEX.matcher(type2).matches(), "Type contains reserved characters");
        this.type = type2;
        this.cachedBuildResult = null;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public HttpMediaType setSubType(String subType) {
        Preconditions.checkArgument(TYPE_REGEX.matcher(subType).matches(), "Subtype contains reserved characters");
        this.subType = subType;
        this.cachedBuildResult = null;
        return this;
    }

    public String getSubType() {
        return this.subType;
    }

    private HttpMediaType fromString(String combinedType) {
        Matcher matcher = FULL_MEDIA_TYPE_REGEX.matcher(combinedType);
        Preconditions.checkArgument(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        this.setType(matcher.group(1));
        this.setSubType(matcher.group(2));
        String params = matcher.group(3);
        if (params != null) {
            matcher = PARAMETER_REGEX.matcher(params);
            while (matcher.find()) {
                String key = matcher.group(1);
                String value = matcher.group(3);
                if (value == null) {
                    value = matcher.group(2);
                }
                this.setParameter(key, value);
            }
        }
        return this;
    }

    public HttpMediaType setParameter(String name, String value) {
        if (value == null) {
            this.removeParameter(name);
            return this;
        }
        Preconditions.checkArgument(TOKEN_REGEX.matcher(name).matches(), "Name contains reserved characters");
        this.cachedBuildResult = null;
        this.parameters.put(name.toLowerCase(), value);
        return this;
    }

    public String getParameter(String name) {
        return (String)this.parameters.get(name.toLowerCase());
    }

    public HttpMediaType removeParameter(String name) {
        this.cachedBuildResult = null;
        this.parameters.remove(name.toLowerCase());
        return this;
    }

    public void clearParameters() {
        this.cachedBuildResult = null;
        this.parameters.clear();
    }

    public Map<String, String> getParameters() {
        return Collections.unmodifiableMap(this.parameters);
    }

    static boolean matchesToken(String value) {
        return TOKEN_REGEX.matcher(value).matches();
    }

    private static String quoteString(String unquotedString) {
        String escapedString = unquotedString.replace("\\", "\\\\");
        escapedString = escapedString.replace("\"", "\\\"");
        String string = String.valueOf(String.valueOf(escapedString));
        return new StringBuilder(2 + string.length()).append("\"").append(string).append("\"").toString();
    }

    public String build() {
        if (this.cachedBuildResult != null) {
            return this.cachedBuildResult;
        }
        StringBuilder str = new StringBuilder();
        str.append(this.type);
        str.append('/');
        str.append(this.subType);
        if (this.parameters != null) {
            for (Map.Entry<String, String> entry : this.parameters.entrySet()) {
                String value = entry.getValue();
                str.append("; ");
                str.append(entry.getKey());
                str.append("=");
                str.append(!HttpMediaType.matchesToken(value) ? HttpMediaType.quoteString(value) : value);
            }
        }
        this.cachedBuildResult = str.toString();
        return this.cachedBuildResult;
    }

    public String toString() {
        return this.build();
    }

    public boolean equalsIgnoreParameters(HttpMediaType mediaType) {
        return mediaType != null && this.getType().equalsIgnoreCase(mediaType.getType()) && this.getSubType().equalsIgnoreCase(mediaType.getSubType());
    }

    public static boolean equalsIgnoreParameters(String mediaTypeA, String mediaTypeB) {
        return mediaTypeA == null && mediaTypeB == null || mediaTypeA != null && mediaTypeB != null && new HttpMediaType(mediaTypeA).equalsIgnoreParameters(new HttpMediaType(mediaTypeB));
    }

    public HttpMediaType setCharsetParameter(Charset charset) {
        this.setParameter("charset", charset == null ? null : charset.name());
        return this;
    }

    public Charset getCharsetParameter() {
        String value = this.getParameter("charset");
        return value == null ? null : Charset.forName(value);
    }

    public int hashCode() {
        return this.build().hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpMediaType)) {
            return false;
        }
        HttpMediaType otherType = (HttpMediaType)obj;
        return this.equalsIgnoreParameters(otherType) && this.parameters.equals(otherType.parameters);
    }

    static {
        String typeOrKey = "[^\\s/=;\"]+";
        String wholeParameterSection = ";.*";
        String string = String.valueOf(String.valueOf(typeOrKey));
        String string2 = String.valueOf(String.valueOf(typeOrKey));
        String string3 = String.valueOf(String.valueOf(wholeParameterSection));
        FULL_MEDIA_TYPE_REGEX = Pattern.compile(new StringBuilder(14 + string.length() + string2.length() + string3.length()).append("\\s*(").append(string).append(")/(").append(string2).append(")").append("\\s*(").append(string3).append(")?").toString(), 32);
        String quotedParameterValue = "\"([^\"]*)\"";
        String unquotedParameterValue = "[^\\s;\"]*";
        String string4 = String.valueOf(String.valueOf(quotedParameterValue));
        String string5 = String.valueOf(String.valueOf(unquotedParameterValue));
        String parameterValue = new StringBuilder(1 + string4.length() + string5.length()).append(string4).append("|").append(string5).toString();
        String string6 = String.valueOf(String.valueOf(typeOrKey));
        String string7 = String.valueOf(String.valueOf(parameterValue));
        PARAMETER_REGEX = Pattern.compile(new StringBuilder(12 + string6.length() + string7.length()).append("\\s*;\\s*(").append(string6).append(")").append("=(").append(string7).append(")").toString());
    }
}

