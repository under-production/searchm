/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.jetty.HttpConnection;
import org.mortbay.jetty.handler.ContextHandler;
import org.mortbay.jetty.handler.ErrorHandler;
import org.mortbay.jetty.servlet.Dispatcher;
import org.mortbay.log.Log;
import org.mortbay.util.TypeUtil;

public class ErrorPageErrorHandler
extends ErrorHandler {
    protected ServletContext _servletContext;
    protected Map _errorPages;
    protected List _errorPageList;

    public void handle(String target, HttpServletRequest request, HttpServletResponse response, int dispatch) throws IOException {
        String method = request.getMethod();
        if (!(method.equals("GET") || method.equals("POST") || method.equals("HEAD"))) {
            HttpConnection.getCurrentConnection().getRequest().setHandled(true);
            return;
        }
        if (this._errorPages != null) {
            String old_error_page;
            Integer code;
            Class<Object> exClass;
            String error_page = null;
            if (ServletException.class.equals(exClass = (Class)request.getAttribute("javax.servlet.error.exception_type")) && (error_page = (String)this._errorPages.get(exClass.getName())) == null) {
                Throwable th = (Throwable)request.getAttribute("javax.servlet.error.exception");
                while (th instanceof ServletException) {
                    th = ((ServletException)th).getRootCause();
                }
                if (th != null) {
                    exClass = th.getClass();
                }
            }
            while (error_page == null && exClass != null) {
                error_page = (String)this._errorPages.get(exClass.getName());
                exClass = exClass.getSuperclass();
            }
            if (error_page == null && (code = (Integer)request.getAttribute("javax.servlet.error.status_code")) != null && (error_page = (String)this._errorPages.get(TypeUtil.toString(code))) == null && this._errorPageList != null) {
                for (int i = 0; i < this._errorPageList.size(); ++i) {
                    ErrorCodeRange errCode = (ErrorCodeRange)this._errorPageList.get(i);
                    if (!errCode.isInRange(code)) continue;
                    error_page = errCode.getUri();
                    break;
                }
            }
            if (!(error_page == null || (old_error_page = (String)request.getAttribute("org.mortbay.jetty.error_page")) != null && old_error_page.equals(error_page))) {
                request.setAttribute("org.mortbay.jetty.error_page", error_page);
                Dispatcher dispatcher = (Dispatcher)this._servletContext.getRequestDispatcher(error_page);
                try {
                    if (dispatcher != null) {
                        dispatcher.error(request, response);
                        return;
                    }
                    Log.warn("No error page " + error_page);
                }
                catch (ServletException e) {
                    Log.warn("EXCEPTION ", e);
                    return;
                }
            }
        }
        super.handle(target, request, response, dispatch);
    }

    public Map getErrorPages() {
        return this._errorPages;
    }

    public void setErrorPages(Map errorPages) {
        this._errorPages = errorPages;
    }

    public void addErrorPage(Class exception, String uri) {
        if (this._errorPages == null) {
            this._errorPages = new HashMap();
        }
        this._errorPages.put(exception.getName(), uri);
    }

    public void addErrorPage(int code, String uri) {
        if (this._errorPages == null) {
            this._errorPages = new HashMap();
        }
        this._errorPages.put(TypeUtil.toString(code), uri);
    }

    public void addErrorPage(int from, int to, String uri) {
        if (this._errorPageList == null) {
            this._errorPageList = new ArrayList();
        }
        this._errorPageList.add(new ErrorCodeRange(from, to, uri));
    }

    protected void doStart() throws Exception {
        super.doStart();
        this._servletContext = ContextHandler.getCurrentContext();
    }

    protected void doStop() throws Exception {
        super.doStop();
    }

    private class ErrorCodeRange {
        private int _from;
        private int _to;
        private String _uri;

        ErrorCodeRange(int from, int to, String uri) throws IllegalArgumentException {
            if (from > to) {
                throw new IllegalArgumentException("from>to");
            }
            this._from = from;
            this._to = to;
            this._uri = uri;
        }

        boolean isInRange(int value) {
            return value >= this._from && value <= this._to;
        }

        String getUri() {
            return this._uri;
        }

        public String toString() {
            return "from: " + this._from + ",to: " + this._to + ",uri: " + this._uri;
        }
    }
}

