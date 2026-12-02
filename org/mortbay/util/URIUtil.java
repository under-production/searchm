/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.util;

import java.io.UnsupportedEncodingException;
import org.mortbay.util.StringUtil;
import org.mortbay.util.TypeUtil;

public class URIUtil
implements Cloneable {
    public static final String SLASH = "/";
    public static final String HTTP = "http";
    public static final String HTTP_COLON = "http:";
    public static final String HTTPS = "https";
    public static final String HTTPS_COLON = "https:";
    public static final String __CHARSET = System.getProperty("org.mortbay.util.URI.charset", "UTF-8");

    private URIUtil() {
    }

    public static String encodePath(String path) {
        if (path == null || path.length() == 0) {
            return path;
        }
        StringBuffer buf = URIUtil.encodePath(null, path);
        return buf == null ? path : buf.toString();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static StringBuffer encodePath(StringBuffer buf, String path) {
        if (buf == null) {
            block17: for (int i = 0; i < path.length(); ++i) {
                char c = path.charAt(i);
                switch (c) {
                    case ' ': 
                    case '\"': 
                    case '#': 
                    case '%': 
                    case '\'': 
                    case ';': 
                    case '<': 
                    case '>': 
                    case '?': {
                        buf = new StringBuffer(path.length() << 1);
                        break block17;
                    }
                    default: {
                        continue block17;
                    }
                }
            }
            if (buf == null) {
                return null;
            }
        }
        StringBuffer stringBuffer = buf;
        synchronized (stringBuffer) {
            block18: for (int i = 0; i < path.length(); ++i) {
                char c = path.charAt(i);
                switch (c) {
                    case '%': {
                        buf.append("%25");
                        continue block18;
                    }
                    case '?': {
                        buf.append("%3F");
                        continue block18;
                    }
                    case ';': {
                        buf.append("%3B");
                        continue block18;
                    }
                    case '#': {
                        buf.append("%23");
                        continue block18;
                    }
                    case '\"': {
                        buf.append("%22");
                        continue block18;
                    }
                    case '\'': {
                        buf.append("%27");
                        continue block18;
                    }
                    case '<': {
                        buf.append("%3C");
                        continue block18;
                    }
                    case '>': {
                        buf.append("%3E");
                        continue block18;
                    }
                    case ' ': {
                        buf.append("%20");
                        continue block18;
                    }
                    default: {
                        buf.append(c);
                        continue block18;
                    }
                }
            }
        }
        return buf;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static StringBuffer encodeString(StringBuffer buf, String path, String encode) {
        if (buf == null) {
            for (int i = 0; i < path.length(); ++i) {
                char c = path.charAt(i);
                if (c != '%' && encode.indexOf(c) < 0) continue;
                buf = new StringBuffer(path.length() << 1);
                break;
            }
            if (buf == null) {
                return null;
            }
        }
        StringBuffer stringBuffer = buf;
        synchronized (stringBuffer) {
            for (int i = 0; i < path.length(); ++i) {
                char c = path.charAt(i);
                if (c == '%' || encode.indexOf(c) >= 0) {
                    buf.append('%');
                    StringUtil.append(buf, (byte)(0xFF & c), 16);
                    continue;
                }
                buf.append(c);
            }
        }
        return buf;
    }

    public static String decodePath(String path) {
        if (path == null) {
            return null;
        }
        char[] chars = null;
        int n = 0;
        byte[] bytes = null;
        int b = 0;
        int len = path.length();
        for (int i = 0; i < len; ++i) {
            char c = path.charAt(i);
            if (c == '%' && i + 2 < len) {
                if (chars == null) {
                    chars = new char[len];
                    bytes = new byte[len];
                    path.getChars(0, i, chars, 0);
                }
                bytes[b++] = (byte)(0xFF & TypeUtil.parseInt(path, i + 1, 2, 16));
                i += 2;
                continue;
            }
            if (bytes == null) {
                ++n;
                continue;
            }
            if (b > 0) {
                String s;
                try {
                    s = new String(bytes, 0, b, __CHARSET);
                }
                catch (UnsupportedEncodingException e) {
                    s = new String(bytes, 0, b);
                }
                s.getChars(0, s.length(), chars, n);
                n += s.length();
                b = 0;
            }
            chars[n++] = c;
        }
        if (chars == null) {
            return path;
        }
        if (b > 0) {
            String s;
            try {
                s = new String(bytes, 0, b, __CHARSET);
            }
            catch (UnsupportedEncodingException e) {
                s = new String(bytes, 0, b);
            }
            s.getChars(0, s.length(), chars, n);
            n += s.length();
        }
        return new String(chars, 0, n);
    }

    public static String decodePath(byte[] buf, int offset, int length) {
        byte[] bytes = null;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            byte b = buf[i + offset];
            if (b == 37 && i + 2 < length) {
                b = (byte)(0xFF & TypeUtil.parseInt(buf, i + offset + 1, 2, 16));
                i += 2;
            } else if (bytes == null) {
                ++n;
                continue;
            }
            if (bytes == null) {
                bytes = new byte[length];
                for (int j = 0; j < n; ++j) {
                    bytes[j] = buf[j + offset];
                }
            }
            bytes[n++] = b;
        }
        if (bytes == null) {
            return StringUtil.toString(buf, offset, length, __CHARSET);
        }
        return StringUtil.toString(bytes, 0, n, __CHARSET);
    }

    public static String addPaths(String p1, String p2) {
        if (p1 == null || p1.length() == 0) {
            if (p1 != null && p2 == null) {
                return p1;
            }
            return p2;
        }
        if (p2 == null || p2.length() == 0) {
            return p1;
        }
        int split = p1.indexOf(59);
        if (split < 0) {
            split = p1.indexOf(63);
        }
        if (split == 0) {
            return p2 + p1;
        }
        if (split < 0) {
            split = p1.length();
        }
        StringBuffer buf = new StringBuffer(p1.length() + p2.length() + 2);
        buf.append(p1);
        if (buf.charAt(split - 1) == '/') {
            if (p2.startsWith(SLASH)) {
                buf.deleteCharAt(split - 1);
                buf.insert(split - 1, p2);
            } else {
                buf.insert(split, p2);
            }
        } else if (p2.startsWith(SLASH)) {
            buf.insert(split, p2);
        } else {
            buf.insert(split, '/');
            buf.insert(split + 1, p2);
        }
        return buf.toString();
    }

    public static String parentPath(String p) {
        if (p == null || SLASH.equals(p)) {
            return null;
        }
        int slash = p.lastIndexOf(47, p.length() - 2);
        if (slash >= 0) {
            return p.substring(0, slash + 1);
        }
        return null;
    }

    public static String stripPath(String path) {
        if (path == null) {
            return null;
        }
        int semi = path.indexOf(59);
        if (semi < 0) {
            return path;
        }
        return path.substring(0, semi);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String canonicalPath(String path) {
        if (path == null || path.length() == 0) {
            return path;
        }
        int end = path.length();
        int start2 = path.lastIndexOf(47, end);
        block8: while (end > 0) {
            switch (end - start2) {
                case 2: {
                    if (path.charAt(start2 + 1) == '.') break block8;
                    break;
                }
                case 3: {
                    if (path.charAt(start2 + 1) == '.' && path.charAt(start2 + 2) == '.') break block8;
                }
            }
            end = start2;
            start2 = path.lastIndexOf(47, end - 1);
        }
        if (start2 >= end) {
            return path;
        }
        StringBuffer buf = new StringBuffer(path);
        int delStart = -1;
        int delEnd = -1;
        int skip = 0;
        block9: while (end > 0) {
            switch (end - start2) {
                case 2: {
                    if (buf.charAt(start2 + 1) != '.') {
                        if (skip <= 0 || --skip != 0) break;
                        int n = delStart = start2 >= 0 ? start2 : 0;
                        if (delStart <= 0 || delEnd != buf.length() || buf.charAt(delEnd - 1) != '.') break;
                        ++delStart;
                        break;
                    }
                    if (start2 < 0 && buf.length() > 2 && buf.charAt(1) == '/' && buf.charAt(2) == '/') break;
                    if (delEnd < 0) {
                        delEnd = end;
                    }
                    if ((delStart = start2) < 0 || delStart == 0 && buf.charAt(delStart) == '/') {
                        ++delStart;
                        if (delEnd >= buf.length() || buf.charAt(delEnd) != '/') break;
                        ++delEnd;
                        break;
                    }
                    if (end == buf.length()) {
                        ++delStart;
                    }
                    end = start2--;
                    while (start2 >= 0 && buf.charAt(start2) != '/') {
                        --start2;
                    }
                    continue block9;
                }
                case 3: {
                    if (buf.charAt(start2 + 1) != '.' || buf.charAt(start2 + 2) != '.') {
                        if (skip <= 0 || --skip != 0) break;
                        int n = delStart = start2 >= 0 ? start2 : 0;
                        if (delStart <= 0 || delEnd != buf.length() || buf.charAt(delEnd - 1) != '.') break;
                        ++delStart;
                        break;
                    }
                    delStart = start2;
                    if (delEnd < 0) {
                        delEnd = end;
                    }
                    ++skip;
                    end = start2--;
                    while (start2 >= 0 && buf.charAt(start2) != '/') {
                        --start2;
                    }
                    continue block9;
                }
                default: {
                    if (skip <= 0 || --skip != 0) break;
                    int n = delStart = start2 >= 0 ? start2 : 0;
                    if (delEnd != buf.length() || buf.charAt(delEnd - 1) != '.') break;
                    ++delStart;
                }
            }
            if (skip <= 0 && delStart >= 0 && delEnd >= delStart) {
                buf.delete(delStart, delEnd);
                delEnd = -1;
                delStart = -1;
                if (skip > 0) {
                    delEnd = end;
                }
            }
            end = start2--;
            while (start2 >= 0 && buf.charAt(start2) != '/') {
                --start2;
            }
        }
        if (skip > 0) {
            return null;
        }
        if (delEnd >= 0) {
            buf.delete(delStart, delEnd);
        }
        return buf.toString();
    }

    public static String compactPath(String path) {
        int i;
        if (path == null || path.length() == 0) {
            return path;
        }
        int state = 0;
        int end = path.length();
        block8: for (i = 0; i < end; ++i) {
            char c = path.charAt(i);
            switch (c) {
                case '?': {
                    return path;
                }
                case '/': {
                    if (++state != 2) continue block8;
                    break block8;
                }
                default: {
                    state = 0;
                }
            }
        }
        if (state < 2) {
            return path;
        }
        StringBuffer buf = new StringBuffer(path.length());
        char[] chars = path.toCharArray();
        buf.append(chars, 0, i);
        block9: while (i < end) {
            char c = path.charAt(i);
            switch (c) {
                case '?': {
                    buf.append(chars, i, end - i);
                    break block9;
                }
                case '/': {
                    if (state++ != 0) break;
                    buf.append(c);
                    break;
                }
                default: {
                    state = 0;
                    buf.append(c);
                }
            }
            ++i;
        }
        return buf.toString();
    }

    public static boolean hasScheme(String uri) {
        for (int i = 0; i < uri.length(); ++i) {
            char c = uri.charAt(i);
            if (c == ':') {
                return true;
            }
            if (!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || i > 0 && (c >= '0' && c <= '9' || c == '.' || c == '+' || c == '-'))) break;
        }
        return false;
    }
}

