/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.component.AbstractLifeCycle;
import org.mortbay.jetty.Server;
import org.mortbay.jetty.handler.AbstractHandler;
import org.mortbay.jetty.handler.ContextHandler;
import org.mortbay.jetty.servlet.Context;
import org.mortbay.jetty.servlet.Dispatcher;
import org.mortbay.jetty.servlet.FilterHolder;
import org.mortbay.jetty.servlet.FilterMapping;
import org.mortbay.jetty.servlet.Holder;
import org.mortbay.jetty.servlet.PathMap;
import org.mortbay.jetty.servlet.ServletHolder;
import org.mortbay.jetty.servlet.ServletMapping;
import org.mortbay.log.Log;
import org.mortbay.util.LazyList;
import org.mortbay.util.MultiException;
import org.mortbay.util.MultiMap;
import org.mortbay.util.URIUtil;

public class ServletHandler
extends AbstractHandler {
    public static final String __DEFAULT_SERVLET = "default";
    public static final String __J_S_CONTEXT_TEMPDIR = "javax.servlet.context.tempdir";
    public static final String __J_S_ERROR_EXCEPTION = "javax.servlet.error.exception";
    public static final String __J_S_ERROR_EXCEPTION_TYPE = "javax.servlet.error.exception_type";
    public static final String __J_S_ERROR_MESSAGE = "javax.servlet.error.message";
    public static final String __J_S_ERROR_REQUEST_URI = "javax.servlet.error.request_uri";
    public static final String __J_S_ERROR_SERVLET_NAME = "javax.servlet.error.servlet_name";
    public static final String __J_S_ERROR_STATUS_CODE = "javax.servlet.error.status_code";
    private ContextHandler _contextHandler;
    private ContextHandler.SContext _servletContext;
    private FilterHolder[] _filters;
    private FilterMapping[] _filterMappings;
    private boolean _filterChainsCached = true;
    private int _maxFilterChainsCacheSize = 1000;
    private boolean _startWithUnavailable = true;
    private ServletHolder[] _servlets;
    private ServletMapping[] _servletMappings;
    private transient Map _filterNameMap = new HashMap();
    private transient List _filterPathMappings;
    private transient MultiMap _filterNameMappings;
    private transient Map _servletNameMap = new HashMap();
    private transient PathMap _servletPathMap;
    protected transient MruCache[] _chainCache;

    public void setServer(Server server) {
        if (this.getServer() != null && this.getServer() != server) {
            this.getServer().getContainer().update((Object)this, this._filters, null, "filter", true);
            this.getServer().getContainer().update((Object)this, this._filterMappings, null, "filterMapping", true);
            this.getServer().getContainer().update((Object)this, this._servlets, null, "servlet", true);
            this.getServer().getContainer().update((Object)this, this._servletMappings, null, "servletMapping", true);
        }
        if (server != null && this.getServer() != server) {
            server.getContainer().update((Object)this, null, this._filters, "filter", true);
            server.getContainer().update((Object)this, null, this._filterMappings, "filterMapping", true);
            server.getContainer().update((Object)this, null, this._servlets, "servlet", true);
            server.getContainer().update((Object)this, null, this._servletMappings, "servletMapping", true);
        }
        super.setServer(server);
        this.invalidateChainsCache();
    }

    protected synchronized void doStart() throws Exception {
        this._servletContext = ContextHandler.getCurrentContext();
        this._contextHandler = this._servletContext == null ? null : this._servletContext.getContextHandler();
        this.updateNameMappings();
        this.updateMappings();
        if (this._filterChainsCached) {
            this._chainCache = new MruCache[]{null, new MruCache(this._maxFilterChainsCacheSize), new MruCache(this._maxFilterChainsCacheSize), null, new MruCache(this._maxFilterChainsCacheSize), null, null, null, new MruCache(this._maxFilterChainsCacheSize)};
        }
        super.doStart();
        if (this._contextHandler == null || !(this._contextHandler instanceof Context)) {
            this.initialize();
        }
    }

    protected synchronized void doStop() throws Exception {
        int i;
        super.doStop();
        if (this._filters != null) {
            i = this._filters.length;
            while (i-- > 0) {
                try {
                    this._filters[i].stop();
                }
                catch (Exception e) {
                    Log.warn("EXCEPTION ", e);
                }
            }
        }
        if (this._servlets != null) {
            i = this._servlets.length;
            while (i-- > 0) {
                try {
                    this._servlets[i].stop();
                }
                catch (Exception e) {
                    Log.warn("EXCEPTION ", e);
                }
            }
        }
        this._filterPathMappings = null;
        this._filterNameMappings = null;
        this._servletPathMap = null;
        this._chainCache = null;
    }

    public Object getContextLog() {
        return null;
    }

    public FilterMapping[] getFilterMappings() {
        return this._filterMappings;
    }

    public FilterHolder[] getFilters() {
        return this._filters;
    }

    public PathMap.Entry getHolderEntry(String pathInContext) {
        if (this._servletPathMap == null) {
            return null;
        }
        return this._servletPathMap.getMatch(pathInContext);
    }

    public boolean matchesPath(String pathInContext) {
        return this._servletPathMap.containsMatch(pathInContext);
    }

    public RequestDispatcher getRequestDispatcher(String uriInContext) {
        if (uriInContext == null) {
            return null;
        }
        if (!uriInContext.startsWith("/")) {
            return null;
        }
        try {
            String query = null;
            int q = 0;
            q = uriInContext.indexOf(63);
            if (q > 0) {
                query = uriInContext.substring(q + 1);
                uriInContext = uriInContext.substring(0, q);
            }
            if ((q = uriInContext.indexOf(59)) > 0) {
                uriInContext = uriInContext.substring(0, q);
            }
            String pathInContext = URIUtil.canonicalPath(URIUtil.decodePath(uriInContext));
            String uri = URIUtil.addPaths(this._contextHandler.getContextPath(), uriInContext);
            return new Dispatcher(this._contextHandler, uri, pathInContext, query);
        }
        catch (Exception e) {
            Log.ignore(e);
            return null;
        }
    }

    public ServletContext getServletContext() {
        return this._servletContext;
    }

    public ServletMapping[] getServletMappings() {
        return this._servletMappings;
    }

    public ServletHolder[] getServlets() {
        return this._servlets;
    }

    public ServletHolder getServlet(String name) {
        return (ServletHolder)this._servletNameMap.get(name);
    }

    /*
     * Exception decompiling
     */
    public void handle(String target, HttpServletRequest request, HttpServletResponse response, int type) throws IOException, ServletException {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CATCHBLOCK]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private FilterChain getFilterChain(int requestType, String pathInContext, ServletHolder servletHolder) {
        String key;
        String string = key = pathInContext == null ? servletHolder.getName() : pathInContext;
        if (this._filterChainsCached && this._chainCache != null) {
            ServletHandler servletHandler = this;
            synchronized (servletHandler) {
                if (this._chainCache[requestType].containsKey(key)) {
                    return (FilterChain)this._chainCache[requestType].get(key);
                }
            }
        }
        Object filters = null;
        if (pathInContext != null && this._filterPathMappings != null) {
            for (int i = 0; i < this._filterPathMappings.size(); ++i) {
                FilterMapping mapping = (FilterMapping)this._filterPathMappings.get(i);
                if (!mapping.appliesTo(pathInContext, requestType)) continue;
                filters = LazyList.add(filters, mapping.getFilterHolder());
            }
        }
        if (servletHolder != null && this._filterNameMappings != null && this._filterNameMappings.size() > 0 && this._filterNameMappings.size() > 0) {
            FilterMapping mapping;
            int i;
            Object o = this._filterNameMappings.get(servletHolder.getName());
            for (i = 0; i < LazyList.size(o); ++i) {
                mapping = (FilterMapping)LazyList.get(o, i);
                if (!mapping.appliesTo(requestType)) continue;
                filters = LazyList.add(filters, mapping.getFilterHolder());
            }
            o = this._filterNameMappings.get("*");
            for (i = 0; i < LazyList.size(o); ++i) {
                mapping = (FilterMapping)LazyList.get(o, i);
                if (!mapping.appliesTo(requestType)) continue;
                filters = LazyList.add(filters, mapping.getFilterHolder());
            }
        }
        if (filters == null) {
            return null;
        }
        FilterChain chain = null;
        if (this._filterChainsCached) {
            if (LazyList.size(filters) > 0) {
                chain = new CachedChain(filters, servletHolder);
            }
            ServletHandler servletHandler = this;
            synchronized (servletHandler) {
                this._chainCache[requestType].put(key, chain);
            }
        } else if (LazyList.size(filters) > 0) {
            chain = new Chain(filters, servletHolder);
        }
        return chain;
    }

    private void invalidateChainsCache() {
        this._chainCache = new MruCache[]{null, new MruCache(this._maxFilterChainsCacheSize), new MruCache(this._maxFilterChainsCacheSize), null, new MruCache(this._maxFilterChainsCacheSize), null, null, null, new MruCache(this._maxFilterChainsCacheSize)};
    }

    public boolean isInitializeAtStart() {
        return false;
    }

    public void setInitializeAtStart(boolean initializeAtStart) {
    }

    public boolean isAvailable() {
        if (!this.isStarted()) {
            return false;
        }
        ServletHolder[] holders = this.getServlets();
        for (int i = 0; i < holders.length; ++i) {
            ServletHolder holder = holders[i];
            if (holder == null || holder.isAvailable()) continue;
            return false;
        }
        return true;
    }

    public void setStartWithUnavailable(boolean start2) {
        this._startWithUnavailable = start2;
    }

    public boolean isStartWithUnavailable() {
        return this._startWithUnavailable;
    }

    public void initialize() throws Exception {
        MultiException mx = new MultiException();
        if (this._filters != null) {
            for (int i = 0; i < this._filters.length; ++i) {
                this._filters[i].start();
            }
        }
        if (this._servlets != null) {
            Object[] servlets = (ServletHolder[])this._servlets.clone();
            Arrays.sort(servlets);
            for (int i = 0; i < servlets.length; ++i) {
                try {
                    if (((Holder)servlets[i]).getClassName() == null && ((ServletHolder)servlets[i]).getForcedPath() != null) {
                        ServletHolder forced_holder = (ServletHolder)this._servletPathMap.match(((ServletHolder)servlets[i]).getForcedPath());
                        if (forced_holder == null || forced_holder.getClassName() == null) {
                            mx.add(new IllegalStateException("No forced path servlet for " + ((ServletHolder)servlets[i]).getForcedPath()));
                            continue;
                        }
                        ((Holder)servlets[i]).setClassName(forced_holder.getClassName());
                    }
                    ((AbstractLifeCycle)servlets[i]).start();
                    continue;
                }
                catch (Throwable e) {
                    Log.debug("EXCEPTION ", e);
                    mx.add(e);
                }
            }
            mx.ifExceptionThrow();
        }
    }

    public boolean isFilterChainsCached() {
        return this._filterChainsCached;
    }

    public ServletHolder newServletHolder() {
        return new ServletHolder();
    }

    public ServletHolder newServletHolder(Class servlet) {
        return new ServletHolder(servlet);
    }

    public ServletHolder addServletWithMapping(String className, String pathSpec) {
        ServletHolder holder = this.newServletHolder(null);
        holder.setName(className + "-" + holder.hashCode());
        holder.setClassName(className);
        this.addServletWithMapping(holder, pathSpec);
        return holder;
    }

    public ServletHolder addServletWithMapping(Class servlet, String pathSpec) {
        ServletHolder holder = this.newServletHolder(servlet);
        this.setServlets((ServletHolder[])LazyList.addToArray(this.getServlets(), holder, ServletHolder.class));
        this.addServletWithMapping(holder, pathSpec);
        return holder;
    }

    public void addServletWithMapping(ServletHolder servlet, String pathSpec) {
        Object[] holders = this.getServlets();
        if (holders != null) {
            holders = (ServletHolder[])holders.clone();
        }
        try {
            this.setServlets((ServletHolder[])LazyList.addToArray(holders, servlet, ServletHolder.class));
            ServletMapping mapping = new ServletMapping();
            mapping.setServletName(servlet.getName());
            mapping.setPathSpec(pathSpec);
            this.setServletMappings((ServletMapping[])LazyList.addToArray(this.getServletMappings(), mapping, ServletMapping.class));
        }
        catch (Exception e) {
            this.setServlets((ServletHolder[])holders);
            if (e instanceof RuntimeException) {
                throw (RuntimeException)e;
            }
            throw new RuntimeException(e);
        }
    }

    public ServletHolder addServlet(String className, String pathSpec) {
        return this.addServletWithMapping(className, pathSpec);
    }

    public void addServlet(ServletHolder holder) {
        this.setServlets((ServletHolder[])LazyList.addToArray(this.getServlets(), holder, ServletHolder.class));
    }

    public void addServletMapping(ServletMapping mapping) {
        this.setServletMappings((ServletMapping[])LazyList.addToArray(this.getServletMappings(), mapping, ServletMapping.class));
    }

    public FilterHolder newFilterHolder(Class filter) {
        return new FilterHolder(filter);
    }

    public FilterHolder newFilterHolder() {
        return new FilterHolder();
    }

    public FilterHolder getFilter(String name) {
        return (FilterHolder)this._filterNameMap.get(name);
    }

    public FilterHolder addFilterWithMapping(Class filter, String pathSpec, int dispatches) {
        FilterHolder holder = this.newFilterHolder(filter);
        this.addFilterWithMapping(holder, pathSpec, dispatches);
        return holder;
    }

    public FilterHolder addFilterWithMapping(String className, String pathSpec, int dispatches) {
        FilterHolder holder = this.newFilterHolder(null);
        holder.setName(className + "-" + holder.hashCode());
        holder.setClassName(className);
        this.addFilterWithMapping(holder, pathSpec, dispatches);
        return holder;
    }

    public void addFilterWithMapping(FilterHolder holder, String pathSpec, int dispatches) {
        Object[] holders = this.getFilters();
        if (holders != null) {
            holders = (FilterHolder[])holders.clone();
        }
        try {
            this.setFilters((FilterHolder[])LazyList.addToArray(holders, holder, FilterHolder.class));
            FilterMapping mapping = new FilterMapping();
            mapping.setFilterName(holder.getName());
            mapping.setPathSpec(pathSpec);
            mapping.setDispatches(dispatches);
            this.setFilterMappings((FilterMapping[])LazyList.addToArray(this.getFilterMappings(), mapping, FilterMapping.class));
        }
        catch (RuntimeException e) {
            this.setFilters((FilterHolder[])holders);
            throw e;
        }
        catch (Error e) {
            this.setFilters((FilterHolder[])holders);
            throw e;
        }
    }

    public FilterHolder addFilter(String className, String pathSpec, int dispatches) {
        return this.addFilterWithMapping(className, pathSpec, dispatches);
    }

    public void addFilter(FilterHolder filter, FilterMapping filterMapping) {
        if (filter != null) {
            this.setFilters((FilterHolder[])LazyList.addToArray(this.getFilters(), filter, FilterHolder.class));
        }
        if (filterMapping != null) {
            this.setFilterMappings((FilterMapping[])LazyList.addToArray(this.getFilterMappings(), filterMapping, FilterMapping.class));
        }
    }

    public void addFilter(FilterHolder filter) {
        if (filter != null) {
            this.setFilters((FilterHolder[])LazyList.addToArray(this.getFilters(), filter, FilterHolder.class));
        }
    }

    public void addFilterMapping(FilterMapping mapping) {
        if (mapping != null) {
            this.setFilterMappings((FilterMapping[])LazyList.addToArray(this.getFilterMappings(), mapping, FilterMapping.class));
        }
    }

    protected synchronized void updateNameMappings() {
        int i;
        this._filterNameMap.clear();
        if (this._filters != null) {
            for (i = 0; i < this._filters.length; ++i) {
                this._filterNameMap.put(this._filters[i].getName(), this._filters[i]);
                this._filters[i].setServletHandler(this);
            }
        }
        this._servletNameMap.clear();
        if (this._servlets != null) {
            for (i = 0; i < this._servlets.length; ++i) {
                this._servletNameMap.put(this._servlets[i].getName(), this._servlets[i]);
                this._servlets[i].setServletHandler(this);
            }
        }
    }

    protected synchronized void updateMappings() {
        if (this._filterMappings == null) {
            this._filterPathMappings = null;
            this._filterNameMappings = null;
        } else {
            this._filterPathMappings = new ArrayList();
            this._filterNameMappings = new MultiMap();
            for (int i = 0; i < this._filterMappings.length; ++i) {
                FilterHolder filter_holder = (FilterHolder)this._filterNameMap.get(this._filterMappings[i].getFilterName());
                if (filter_holder == null) {
                    throw new IllegalStateException("No filter named " + this._filterMappings[i].getFilterName());
                }
                this._filterMappings[i].setFilterHolder(filter_holder);
                if (this._filterMappings[i].getPathSpecs() != null) {
                    this._filterPathMappings.add(this._filterMappings[i]);
                }
                if (this._filterMappings[i].getServletNames() == null) continue;
                String[] names = this._filterMappings[i].getServletNames();
                for (int j = 0; j < names.length; ++j) {
                    if (names[j] == null) continue;
                    this._filterNameMappings.add(names[j], this._filterMappings[i]);
                }
            }
        }
        if (this._servletMappings == null || this._servletNameMap == null) {
            this._servletPathMap = null;
        } else {
            PathMap pm = new PathMap();
            for (int i = 0; i < this._servletMappings.length; ++i) {
                ServletHolder servlet_holder = (ServletHolder)this._servletNameMap.get(this._servletMappings[i].getServletName());
                if (servlet_holder == null) {
                    throw new IllegalStateException("No such servlet: " + this._servletMappings[i].getServletName());
                }
                if (this._servletMappings[i].getPathSpecs() == null) continue;
                String[] pathSpecs = this._servletMappings[i].getPathSpecs();
                for (int j = 0; j < pathSpecs.length; ++j) {
                    if (pathSpecs[j] == null) continue;
                    pm.put(pathSpecs[j], servlet_holder);
                }
            }
            this._servletPathMap = pm;
        }
        if (Log.isDebugEnabled()) {
            Log.debug("filterNameMap=" + this._filterNameMap);
            Log.debug("pathFilters=" + this._filterPathMappings);
            Log.debug("servletFilterMap=" + this._filterNameMappings);
            Log.debug("servletPathMap=" + this._servletPathMap);
            Log.debug("servletNameMap=" + this._servletNameMap);
        }
        try {
            if (this.isStarted()) {
                this.initialize();
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected void notFound(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (Log.isDebugEnabled()) {
            Log.debug("Not Found " + request.getRequestURI());
        }
        response.sendError(404);
    }

    public void setFilterChainsCached(boolean filterChainsCached) {
        this._filterChainsCached = filterChainsCached;
    }

    public void setFilterMappings(FilterMapping[] filterMappings) {
        if (this.getServer() != null) {
            this.getServer().getContainer().update((Object)this, this._filterMappings, filterMappings, "filterMapping", true);
        }
        this._filterMappings = filterMappings;
        this.updateMappings();
        this.invalidateChainsCache();
    }

    public synchronized void setFilters(FilterHolder[] holders) {
        if (this.getServer() != null) {
            this.getServer().getContainer().update((Object)this, this._filters, holders, "filter", true);
        }
        this._filters = holders;
        this.updateNameMappings();
        this.invalidateChainsCache();
    }

    public void setServletMappings(ServletMapping[] servletMappings) {
        if (this.getServer() != null) {
            this.getServer().getContainer().update((Object)this, this._servletMappings, servletMappings, "servletMapping", true);
        }
        this._servletMappings = servletMappings;
        this.updateMappings();
        this.invalidateChainsCache();
    }

    public synchronized void setServlets(ServletHolder[] holders) {
        if (this.getServer() != null) {
            this.getServer().getContainer().update((Object)this, this._servlets, holders, "servlet", true);
        }
        this._servlets = holders;
        this.updateNameMappings();
        this.invalidateChainsCache();
    }

    public int getMaxFilterChainsCacheSize() {
        return this._maxFilterChainsCacheSize;
    }

    public void setMaxFilterChainsCacheSize(int maxFilterChainsCacheSize) {
        this._maxFilterChainsCacheSize = maxFilterChainsCacheSize;
        for (int i = 0; i < this._chainCache.length; ++i) {
            if (this._chainCache[i] == null || !(this._chainCache[i] instanceof MruCache)) continue;
            this._chainCache[i].setMaxEntries(maxFilterChainsCacheSize);
        }
    }

    public Servlet customizeServlet(Servlet servlet) throws Exception {
        return servlet;
    }

    public Servlet customizeServletDestroy(Servlet servlet) throws Exception {
        return servlet;
    }

    public Filter customizeFilter(Filter filter) throws Exception {
        return filter;
    }

    public Filter customizeFilterDestroy(Filter filter) throws Exception {
        return filter;
    }

    private class Chain
    implements FilterChain {
        int _filter = 0;
        Object _chain;
        ServletHolder _servletHolder;

        Chain(Object filters, ServletHolder servletHolder) {
            this._chain = filters;
            this._servletHolder = servletHolder;
        }

        public void doFilter(ServletRequest request, ServletResponse response) throws IOException, ServletException {
            if (Log.isDebugEnabled()) {
                Log.debug("doFilter " + this._filter);
            }
            if (this._filter < LazyList.size(this._chain)) {
                FilterHolder holder = (FilterHolder)LazyList.get(this._chain, this._filter++);
                if (Log.isDebugEnabled()) {
                    Log.debug("call filter " + holder);
                }
                Filter filter = holder.getFilter();
                filter.doFilter(request, response, this);
                return;
            }
            if (this._servletHolder != null) {
                if (Log.isDebugEnabled()) {
                    Log.debug("call servlet " + this._servletHolder);
                }
                this._servletHolder.handle(request, response);
            } else {
                ServletHandler.this.notFound((HttpServletRequest)request, (HttpServletResponse)response);
            }
        }

        public String toString() {
            StringBuffer b = new StringBuffer();
            for (int i = 0; i < LazyList.size(this._chain); ++i) {
                b.append(LazyList.get(this._chain, i).toString());
                b.append("->");
            }
            b.append(this._servletHolder);
            return b.toString();
        }
    }

    private class CachedChain
    implements FilterChain {
        FilterHolder _filterHolder;
        CachedChain _next;
        ServletHolder _servletHolder;

        CachedChain(Object filters, ServletHolder servletHolder) {
            if (LazyList.size(filters) > 0) {
                this._filterHolder = (FilterHolder)LazyList.get(filters, 0);
                filters = LazyList.remove(filters, 0);
                this._next = new CachedChain(filters, servletHolder);
            } else {
                this._servletHolder = servletHolder;
            }
        }

        public void doFilter(ServletRequest request, ServletResponse response) throws IOException, ServletException {
            if (this._filterHolder != null) {
                if (Log.isDebugEnabled()) {
                    Log.debug("call filter " + this._filterHolder);
                }
                Filter filter = this._filterHolder.getFilter();
                filter.doFilter(request, response, this._next);
                return;
            }
            if (this._servletHolder != null) {
                if (Log.isDebugEnabled()) {
                    Log.debug("call servlet " + this._servletHolder);
                }
                this._servletHolder.handle(request, response);
            } else {
                ServletHandler.this.notFound((HttpServletRequest)request, (HttpServletResponse)response);
            }
        }

        public String toString() {
            if (this._filterHolder != null) {
                return this._filterHolder + "->" + this._next.toString();
            }
            if (this._servletHolder != null) {
                return this._servletHolder.toString();
            }
            return "null";
        }
    }

    private class MruCache
    extends LinkedHashMap {
        private int maxEntries = 1000;

        public MruCache() {
        }

        public MruCache(int maxSize) {
            this.setMaxEntries(maxSize);
        }

        protected boolean removeEldestEntry(Map.Entry eldest) {
            return this.size() > this.maxEntries;
        }

        public void setMaxEntries(int maxEntries) {
            this.maxEntries = maxEntries;
        }
    }
}

