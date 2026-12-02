/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.TimeZone;
import javax.servlet.http.Cookie;
import org.mortbay.component.AbstractLifeCycle;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.RequestLog;
import org.mortbay.jetty.Response;
import org.mortbay.jetty.servlet.PathMap;
import org.mortbay.log.Log;
import org.mortbay.util.DateCache;
import org.mortbay.util.RolloverFileOutputStream;
import org.mortbay.util.StringUtil;
import org.mortbay.util.TypeUtil;
import org.mortbay.util.Utf8StringBuffer;

public class NCSARequestLog
extends AbstractLifeCycle
implements RequestLog {
    private String _filename;
    private boolean _extended = true;
    private boolean _append = true;
    private int _retainDays = 31;
    private boolean _closeOut;
    private boolean _preferProxiedForAddress;
    private String _logDateFormat = "dd/MMM/yyyy:HH:mm:ss Z";
    private String _filenameDateFormat = null;
    private Locale _logLocale = Locale.getDefault();
    private String _logTimeZone = "GMT";
    private String[] _ignorePaths;
    private boolean _logLatency = false;
    private boolean _logCookies = false;
    private boolean _logServer = false;
    private transient OutputStream _out;
    private transient OutputStream _fileOut;
    private transient DateCache _logDateCache;
    private transient PathMap _ignorePathMap;
    private transient Writer _writer;
    private transient ArrayList _buffers;
    private transient char[] _copy;

    public NCSARequestLog() {
    }

    public NCSARequestLog(String filename) {
        this.setFilename(filename);
    }

    public void setFilename(String filename) {
        if (filename != null && (filename = filename.trim()).length() == 0) {
            filename = null;
        }
        this._filename = filename;
    }

    public String getFilename() {
        return this._filename;
    }

    public String getDatedFilename() {
        if (this._fileOut instanceof RolloverFileOutputStream) {
            return ((RolloverFileOutputStream)this._fileOut).getDatedFilename();
        }
        return null;
    }

    public void setLogDateFormat(String format) {
        this._logDateFormat = format;
    }

    public String getLogDateFormat() {
        return this._logDateFormat;
    }

    public void setLogLocale(Locale logLocale) {
        this._logLocale = logLocale;
    }

    public Locale getLogLocale() {
        return this._logLocale;
    }

    public void setLogTimeZone(String tz) {
        this._logTimeZone = tz;
    }

    public String getLogTimeZone() {
        return this._logTimeZone;
    }

    public void setRetainDays(int retainDays) {
        this._retainDays = retainDays;
    }

    public int getRetainDays() {
        return this._retainDays;
    }

    public void setExtended(boolean extended) {
        this._extended = extended;
    }

    public boolean isExtended() {
        return this._extended;
    }

    public void setAppend(boolean append) {
        this._append = append;
    }

    public boolean isAppend() {
        return this._append;
    }

    public void setIgnorePaths(String[] ignorePaths) {
        this._ignorePaths = ignorePaths;
    }

    public String[] getIgnorePaths() {
        return this._ignorePaths;
    }

    public void setLogCookies(boolean logCookies) {
        this._logCookies = logCookies;
    }

    public boolean getLogCookies() {
        return this._logCookies;
    }

    public boolean getLogServer() {
        return this._logServer;
    }

    public void setLogServer(boolean logServer) {
        this._logServer = logServer;
    }

    public void setLogLatency(boolean logLatency) {
        this._logLatency = logLatency;
    }

    public boolean getLogLatency() {
        return this._logLatency;
    }

    public void setPreferProxiedForAddress(boolean preferProxiedForAddress) {
        this._preferProxiedForAddress = preferProxiedForAddress;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void log(Request request, Response response) {
        block41: {
            if (!this.isStarted()) {
                return;
            }
            try {
                StringBuffer buf;
                Utf8StringBuffer u8buf;
                if (this._ignorePathMap != null && this._ignorePathMap.getMatch(request.getRequestURI()) != null) {
                    return;
                }
                if (this._fileOut == null) {
                    return;
                }
                Appendable appendable = this._writer;
                synchronized (appendable) {
                    int size = this._buffers.size();
                    u8buf = size == 0 ? new Utf8StringBuffer(160) : (Utf8StringBuffer)this._buffers.remove(size - 1);
                    buf = u8buf.getStringBuffer();
                }
                appendable = buf;
                synchronized (appendable) {
                    if (this._logServer) {
                        buf.append(request.getServerName());
                        buf.append(' ');
                    }
                    String addr = null;
                    if (this._preferProxiedForAddress) {
                        addr = request.getHeader("X-Forwarded-For");
                    }
                    if (addr == null) {
                        addr = request.getRemoteAddr();
                    }
                    buf.append(addr);
                    buf.append(" - ");
                    String user = request.getRemoteUser();
                    buf.append(user == null ? " - " : user);
                    buf.append(" [");
                    if (this._logDateCache != null) {
                        buf.append(this._logDateCache.format(request.getTimeStamp()));
                    } else {
                        buf.append(request.getTimeStampBuffer().toString());
                    }
                    buf.append("] \"");
                    buf.append(request.getMethod());
                    buf.append(' ');
                    request.getUri().writeTo(u8buf);
                    buf.append(' ');
                    buf.append(request.getProtocol());
                    buf.append("\" ");
                    int status = response.getStatus();
                    if (status <= 0) {
                        status = 404;
                    }
                    buf.append((char)(48 + status / 100 % 10));
                    buf.append((char)(48 + status / 10 % 10));
                    buf.append((char)(48 + status % 10));
                    long responseLength = response.getContentCount();
                    if (responseLength >= 0L) {
                        buf.append(' ');
                        if (responseLength > 99999L) {
                            buf.append(Long.toString(responseLength));
                        } else {
                            if (responseLength > 9999L) {
                                buf.append((char)(48L + responseLength / 10000L % 10L));
                            }
                            if (responseLength > 999L) {
                                buf.append((char)(48L + responseLength / 1000L % 10L));
                            }
                            if (responseLength > 99L) {
                                buf.append((char)(48L + responseLength / 100L % 10L));
                            }
                            if (responseLength > 9L) {
                                buf.append((char)(48L + responseLength / 10L % 10L));
                            }
                            buf.append((char)(48L + responseLength % 10L));
                        }
                        buf.append(' ');
                    } else {
                        buf.append(" - ");
                    }
                }
                if (!(this._extended || this._logCookies || this._logLatency)) {
                    appendable = this._writer;
                    synchronized (appendable) {
                        buf.append(StringUtil.__LINE_SEPARATOR);
                        int l = buf.length();
                        if (l > this._copy.length) {
                            l = this._copy.length;
                        }
                        buf.getChars(0, l, this._copy, 0);
                        this._writer.write(this._copy, 0, l);
                        this._writer.flush();
                        u8buf.reset();
                        this._buffers.add(u8buf);
                        break block41;
                    }
                }
                appendable = this._writer;
                synchronized (appendable) {
                    int l = buf.length();
                    if (l > this._copy.length) {
                        l = this._copy.length;
                    }
                    buf.getChars(0, l, this._copy, 0);
                    this._writer.write(this._copy, 0, l);
                    u8buf.reset();
                    this._buffers.add(u8buf);
                    if (this._extended) {
                        this.logExtended(request, response, this._writer);
                    }
                    if (this._logCookies) {
                        Cookie[] cookies = request.getCookies();
                        if (cookies == null || cookies.length == 0) {
                            this._writer.write(" -");
                        } else {
                            this._writer.write(" \"");
                            for (int i = 0; i < cookies.length; ++i) {
                                if (i != 0) {
                                    this._writer.write(59);
                                }
                                this._writer.write(cookies[i].getName());
                                this._writer.write(61);
                                this._writer.write(cookies[i].getValue());
                            }
                            this._writer.write(34);
                        }
                    }
                    if (this._logLatency) {
                        this._writer.write(32);
                        this._writer.write(TypeUtil.toString(System.currentTimeMillis() - request.getTimeStamp()));
                    }
                    this._writer.write(StringUtil.__LINE_SEPARATOR);
                    this._writer.flush();
                }
            }
            catch (IOException e) {
                Log.warn(e);
            }
        }
    }

    protected void logExtended(Request request, Response response, Writer writer) throws IOException {
        String referer = request.getHeader("Referer");
        if (referer == null) {
            writer.write("\"-\" ");
        } else {
            writer.write(34);
            writer.write(referer);
            writer.write("\" ");
        }
        String agent = request.getHeader("User-Agent");
        if (agent == null) {
            writer.write("\"-\" ");
        } else {
            writer.write(34);
            writer.write(agent);
            writer.write(34);
        }
    }

    protected void doStart() throws Exception {
        if (this._logDateFormat != null) {
            this._logDateCache = new DateCache(this._logDateFormat, this._logLocale);
            this._logDateCache.setTimeZoneID(this._logTimeZone);
        }
        if (this._filename != null) {
            this._fileOut = new RolloverFileOutputStream(this._filename, this._append, this._retainDays, TimeZone.getTimeZone(this._logTimeZone), this._filenameDateFormat, null);
            this._closeOut = true;
            Log.info("Opened " + this.getDatedFilename());
        } else {
            this._fileOut = System.err;
        }
        this._out = this._fileOut;
        if (this._ignorePaths != null && this._ignorePaths.length > 0) {
            this._ignorePathMap = new PathMap();
            for (int i = 0; i < this._ignorePaths.length; ++i) {
                this._ignorePathMap.put(this._ignorePaths[i], this._ignorePaths[i]);
            }
        } else {
            this._ignorePathMap = null;
        }
        this._writer = new OutputStreamWriter(this._out);
        this._buffers = new ArrayList();
        this._copy = new char[1024];
        super.doStart();
    }

    protected void doStop() throws Exception {
        super.doStop();
        try {
            if (this._writer != null) {
                this._writer.flush();
            }
        }
        catch (IOException e) {
            Log.ignore(e);
        }
        if (this._out != null && this._closeOut) {
            try {
                this._out.close();
            }
            catch (IOException e) {
                Log.ignore(e);
            }
        }
        this._out = null;
        this._fileOut = null;
        this._closeOut = false;
        this._logDateCache = null;
        this._writer = null;
        this._buffers = null;
        this._copy = null;
    }

    public String getFilenameDateFormat() {
        return this._filenameDateFormat;
    }

    public void setFilenameDateFormat(String logFileDateFormat) {
        this._filenameDateFormat = logFileDateFormat;
    }
}

