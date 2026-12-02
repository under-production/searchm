/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc.internal;

import java.util.Hashtable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public final class ContentType {
    private String type;
    private String subType;
    private Hashtable<String, String> parameters;
    private static final Pattern patternMediaType;

    public ContentType(String contentType) throws InvalidFormatException {
        Matcher mMediaType = patternMediaType.matcher(contentType);
        if (!mMediaType.matches()) {
            throw new InvalidFormatException("The specified content type '" + contentType + "' is not compliant with RFC 2616: malformed content type.");
        }
        if (mMediaType.groupCount() >= 2) {
            this.type = mMediaType.group(1);
            this.subType = mMediaType.group(2);
            this.parameters = new Hashtable(1);
            for (int i = 4; i <= mMediaType.groupCount() && mMediaType.group(i) != null; i += 2) {
                this.parameters.put(mMediaType.group(i), mMediaType.group(i + 1));
            }
        }
    }

    public final String toString() {
        StringBuffer retVal = new StringBuffer();
        retVal.append(this.getType());
        retVal.append("/");
        retVal.append(this.getSubType());
        return retVal.toString();
    }

    public boolean equals(Object obj) {
        return !(obj instanceof ContentType) || this.toString().equalsIgnoreCase(obj.toString());
    }

    public int hashCode() {
        return this.toString().hashCode();
    }

    public String getSubType() {
        return this.subType;
    }

    public String getType() {
        return this.type;
    }

    public String getParameters(String key) {
        return this.parameters.get(key);
    }

    static {
        String token = "[\\x21-\\x7E&&[^\\(\\)<>@,;:\\\\/\"\\[\\]\\?={}\\x20\\x09]]";
        patternMediaType = Pattern.compile("^(" + token + "+)/(" + token + "+)$");
    }
}

