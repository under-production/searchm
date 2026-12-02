/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.servlet.jetty;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.io.UncheckedPrintWriter;
import org.mortbay.jetty.HttpConnection;
import org.mortbay.servlet.GzipFilter;

public class IncludableGzipFilter
extends GzipFilter {
    boolean _uncheckedPrintWriter = false;

    public void init(FilterConfig filterConfig) throws ServletException {
        super.init(filterConfig);
        String tmp = filterConfig.getInitParameter("uncheckedPrintWriter");
        if (tmp != null) {
            this._uncheckedPrintWriter = Boolean.valueOf(tmp);
        }
    }

    protected GzipFilter.GZIPResponseWrapper newGZIPResponseWrapper(HttpServletRequest request, HttpServletResponse response) {
        return new IncludableResponseWrapper(request, response);
    }

    protected PrintWriter newWriter(OutputStream out, String encoding) throws UnsupportedEncodingException {
        if (this._uncheckedPrintWriter) {
            return encoding == null ? new UncheckedPrintWriter(out) : new UncheckedPrintWriter(new OutputStreamWriter(out, encoding));
        }
        return super.newWriter(out, encoding);
    }

    public class IncludableGzipStream
    extends GzipFilter.GzipStream {
        public IncludableGzipStream(HttpServletRequest request, HttpServletResponse response, long contentLength, int bufferSize, int minGzipSize) throws IOException {
            super(request, response, contentLength, bufferSize, minGzipSize);
        }

        protected boolean setContentEncodingGzip() {
            HttpConnection connection = HttpConnection.getCurrentConnection();
            connection.getResponseFields().put("Content-Encoding", "gzip");
            return true;
        }
    }

    public class IncludableResponseWrapper
    extends GzipFilter.GZIPResponseWrapper {
        public IncludableResponseWrapper(HttpServletRequest request, HttpServletResponse response) {
            super(IncludableGzipFilter.this, request, response);
        }

        protected GzipFilter.GzipStream newGzipStream(HttpServletRequest request, HttpServletResponse response, long contentLength, int bufferSize, int minGzipSize) throws IOException {
            return new IncludableGzipStream(request, response, contentLength, bufferSize, minGzipSize);
        }
    }
}

