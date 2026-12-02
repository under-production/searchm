/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.client.params;

import org.apache.http.annotation.Immutable;

@Immutable
public final class CookiePolicy {
    public static final String BROWSER_COMPATIBILITY = "compatibility";
    public static final String NETSCAPE = "netscape";
    public static final String RFC_2109 = "rfc2109";
    public static final String RFC_2965 = "rfc2965";
    public static final String BEST_MATCH = "best-match";

    private CookiePolicy() {
    }
}

