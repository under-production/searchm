/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.servlet;

import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.jetty.Handler;
import org.mortbay.jetty.handler.ContextHandler;
import org.mortbay.jetty.handler.HandlerWrapper;
import org.mortbay.jetty.servlet.PathMap;
import org.mortbay.jetty.servlet.ServletHandler;
import org.mortbay.jetty.servlet.ServletHolder;
import org.mortbay.jetty.servlet.ServletMapping;
import org.mortbay.log.Log;
import org.mortbay.util.LazyList;
import org.mortbay.util.URIUtil;

public class Invoker
extends HttpServlet {
    private ContextHandler _contextHandler;
    private ServletHandler _servletHandler;
    private Map.Entry _invokerEntry;
    private Map _parameters;
    private boolean _nonContextServlets;
    private boolean _verbose;

    public void init() {
        ServletContext config = this.getServletContext();
        this._contextHandler = ((ContextHandler.SContext)config).getContextHandler();
        Handler handler = this._contextHandler.getHandler();
        while (handler != null && !(handler instanceof ServletHandler) && handler instanceof HandlerWrapper) {
            handler = ((HandlerWrapper)handler).getHandler();
        }
        this._servletHandler = (ServletHandler)handler;
        Enumeration e = this.getInitParameterNames();
        while (e.hasMoreElements()) {
            String param = (String)e.nextElement();
            String value = this.getInitParameter(param);
            String lvalue = value.toLowerCase();
            if ("nonContextServlets".equals(param)) {
                boolean bl = this._nonContextServlets = value.length() > 0 && lvalue.startsWith("t");
            }
            if ("verbose".equals(param)) {
                this._verbose = value.length() > 0 && lvalue.startsWith("t");
                continue;
            }
            if (this._parameters == null) {
                this._parameters = new HashMap();
            }
            this._parameters.put(param, value);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String servlet;
        boolean included = false;
        String servlet_path = (String)request.getAttribute("javax.servlet.include.servlet_path");
        if (servlet_path == null) {
            servlet_path = request.getServletPath();
        } else {
            included = true;
        }
        String path_info = (String)request.getAttribute("javax.servlet.include.path_info");
        if (path_info == null) {
            path_info = request.getPathInfo();
        }
        if ((servlet = path_info) == null || servlet.length() <= 1) {
            response.sendError(404);
            return;
        }
        int i0 = servlet.charAt(0) == '/' ? 1 : 0;
        int i1 = servlet.indexOf(47, i0);
        servlet = i1 < 0 ? servlet.substring(i0) : servlet.substring(i0, i1);
        ServletHolder[] holders = this._servletHandler.getServlets();
        ServletHolder holder = this.getHolder(holders, servlet);
        if (holder != null) {
            Log.debug("Adding servlet mapping for named servlet:" + servlet + ":" + URIUtil.addPaths(servlet_path, servlet) + "/*");
            ServletMapping mapping = new ServletMapping();
            mapping.setServletName(servlet);
            mapping.setPathSpec(URIUtil.addPaths(servlet_path, servlet) + "/*");
            this._servletHandler.setServletMappings((ServletMapping[])LazyList.addToArray(this._servletHandler.getServletMappings(), mapping, ServletMapping.class));
        } else {
            if (servlet.endsWith(".class")) {
                servlet = servlet.substring(0, servlet.length() - 6);
            }
            if (servlet == null || servlet.length() == 0) {
                response.sendError(404);
                return;
            }
            ServletHandler servletHandler = this._servletHandler;
            synchronized (servletHandler) {
                this._invokerEntry = this._servletHandler.getHolderEntry(servlet_path);
                String path = URIUtil.addPaths(servlet_path, servlet);
                PathMap.Entry entry = this._servletHandler.getHolderEntry(path);
                if (entry != null && !entry.equals(this._invokerEntry)) {
                    holder = (ServletHolder)entry.getValue();
                } else {
                    Log.debug("Making new servlet=" + servlet + " with path=" + path + "/*");
                    holder = this._servletHandler.addServletWithMapping(servlet, path + "/*");
                    if (this._parameters != null) {
                        holder.setInitParameters(this._parameters);
                    }
                    try {
                        holder.start();
                    }
                    catch (Exception e) {
                        Log.debug(e);
                        throw new UnavailableException(e.toString());
                    }
                    if (!this._nonContextServlets) {
                        Servlet s = holder.getServlet();
                        if (this._contextHandler.getClassLoader() != s.getClass().getClassLoader()) {
                            try {
                                holder.stop();
                            }
                            catch (Exception e) {
                                Log.ignore(e);
                            }
                            Log.warn("Dynamic servlet " + s + " not loaded from context " + request.getContextPath());
                            throw new UnavailableException("Not in context");
                        }
                    }
                    if (this._verbose) {
                        Log.debug("Dynamic load '" + servlet + "' at " + path);
                    }
                }
            }
        }
        if (holder != null) {
            holder.handle(new Request(request, included, servlet, servlet_path, path_info), response);
        } else {
            Log.info("Can't find holder for servlet: " + servlet);
            response.sendError(404);
        }
    }

    private ServletHolder getHolder(ServletHolder[] holders, String servlet) {
        if (holders == null) {
            return null;
        }
        ServletHolder holder = null;
        for (int i = 0; holder == null && i < holders.length; ++i) {
            if (!holders[i].getName().equals(servlet)) continue;
            holder = holders[i];
        }
        return holder;
    }

    class Request
    extends HttpServletRequestWrapper {
        String _servletPath;
        String _pathInfo;
        boolean _included;

        Request(HttpServletRequest request, boolean included, String name, String servletPath, String pathInfo) {
            super(request);
            this._included = included;
            this._servletPath = URIUtil.addPaths(servletPath, name);
            this._pathInfo = pathInfo.substring(name.length() + 1);
            if (this._pathInfo.length() == 0) {
                this._pathInfo = null;
            }
        }

        public String getServletPath() {
            if (this._included) {
                return super.getServletPath();
            }
            return this._servletPath;
        }

        public String getPathInfo() {
            if (this._included) {
                return super.getPathInfo();
            }
            return this._pathInfo;
        }

        public Object getAttribute(String name) {
            if (this._included) {
                if (name.equals("javax.servlet.include.request_uri")) {
                    return URIUtil.addPaths(URIUtil.addPaths(this.getContextPath(), this._servletPath), this._pathInfo);
                }
                if (name.equals("javax.servlet.include.path_info")) {
                    return this._pathInfo;
                }
                if (name.equals("javax.servlet.include.servlet_path")) {
                    return this._servletPath;
                }
            }
            return super.getAttribute(name);
        }
    }
}

