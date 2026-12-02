/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.webapp;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.CodeSource;
import java.security.PermissionCollection;
import java.util.HashSet;
import java.util.StringTokenizer;
import org.mortbay.jetty.handler.ContextHandler;
import org.mortbay.jetty.webapp.WebAppContext;
import org.mortbay.log.Log;
import org.mortbay.resource.Resource;
import org.mortbay.util.IO;
import org.mortbay.util.LazyList;
import org.mortbay.util.StringUtil;

public class WebAppClassLoader
extends URLClassLoader {
    private String _name;
    private WebAppContext _context;
    private ClassLoader _parent = this.getParent();
    private HashSet _extensions;

    public WebAppClassLoader(WebAppContext context) throws IOException {
        this(null, context);
    }

    public WebAppClassLoader(ClassLoader parent, WebAppContext context) throws IOException {
        super(new URL[]{}, parent != null ? parent : (Thread.currentThread().getContextClassLoader() != null ? Thread.currentThread().getContextClassLoader() : (WebAppClassLoader.class.getClassLoader() != null ? WebAppClassLoader.class.getClassLoader() : ClassLoader.getSystemClassLoader())));
        this._context = context;
        if (this._parent == null) {
            throw new IllegalArgumentException("no parent classloader!");
        }
        this._extensions = new HashSet();
        this._extensions.add(".jar");
        this._extensions.add(".zip");
        String extensions = System.getProperty(WebAppClassLoader.class.getName() + ".extensions");
        if (extensions != null) {
            StringTokenizer tokenizer = new StringTokenizer(extensions, ",;");
            while (tokenizer.hasMoreTokens()) {
                this._extensions.add(tokenizer.nextToken().trim());
            }
        }
        if (context.getExtraClasspath() != null) {
            this.addClassPath(context.getExtraClasspath());
        }
    }

    public String getName() {
        return this._name;
    }

    public void setName(String name) {
        this._name = name;
    }

    public ContextHandler getContext() {
        return this._context;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void addClassPath(String classPath) throws IOException {
        if (classPath == null) {
            return;
        }
        StringTokenizer tokenizer = new StringTokenizer(classPath, ",;");
        while (tokenizer.hasMoreTokens()) {
            URL url;
            Resource resource;
            block9: {
                File lib;
                File file;
                resource = Resource.newResource(tokenizer.nextToken());
                if (Log.isDebugEnabled()) {
                    Log.debug("Path resource=" + resource);
                }
                if ((file = resource.getFile()) != null) {
                    url = resource.getURL();
                    this.addURL(url);
                    continue;
                }
                if (resource.isDirectory() || file != null) break block9;
                InputStream in = resource.getInputStream();
                File tmp_dir = this._context.getTempDirectory();
                if (tmp_dir == null) {
                    tmp_dir = File.createTempFile("jetty.cl.lib", null);
                    tmp_dir.mkdir();
                    tmp_dir.deleteOnExit();
                }
                if (!(lib = new File(tmp_dir, "lib")).exists()) {
                    lib.mkdir();
                    lib.deleteOnExit();
                }
                File jar = File.createTempFile("Jetty-", ".jar", lib);
                jar.deleteOnExit();
                if (Log.isDebugEnabled()) {
                    Log.debug("Extract " + resource + " to " + jar);
                }
                FileOutputStream out = null;
                try {
                    out = new FileOutputStream(jar);
                    IO.copy(in, out);
                }
                catch (Throwable throwable) {
                    IO.close(out);
                    throw throwable;
                }
                IO.close(out);
                URL url2 = jar.toURL();
                this.addURL(url2);
                continue;
            }
            url = resource.getURL();
            this.addURL(url);
        }
    }

    private boolean isFileSupported(String file) {
        int dot = file.lastIndexOf(46);
        return dot != -1 && this._extensions.contains(file.substring(dot));
    }

    public void addJars(Resource lib) {
        if (lib.exists() && lib.isDirectory()) {
            String[] files = lib.list();
            for (int f = 0; files != null && f < files.length; ++f) {
                try {
                    Resource fn = lib.addPath(files[f]);
                    String fnlc = fn.getName().toLowerCase();
                    if (!this.isFileSupported(fnlc)) continue;
                    String jar = fn.toString();
                    jar = StringUtil.replace(jar, ",", "%2C");
                    jar = StringUtil.replace(jar, ";", "%3B");
                    this.addClassPath(jar);
                    continue;
                }
                catch (Exception ex) {
                    Log.warn("EXCEPTION ", ex);
                }
            }
        }
    }

    public void destroy() {
        this._parent = null;
    }

    public PermissionCollection getPermissions(CodeSource cs) {
        PermissionCollection permissions = this._context.getPermissions();
        PermissionCollection pc = permissions == null ? super.getPermissions(cs) : permissions;
        return pc;
    }

    public URL getResource(String name) {
        URL url = null;
        boolean tried_parent = false;
        if (this._context.isParentLoaderPriority() || this.isSystemPath(name)) {
            tried_parent = true;
            if (this._parent != null) {
                url = this._parent.getResource(name);
            }
        }
        if (url == null && (url = this.findResource(name)) == null && name.startsWith("/")) {
            if (Log.isDebugEnabled()) {
                Log.debug("HACK leading / off " + name);
            }
            url = this.findResource(name.substring(1));
        }
        if (url == null && !tried_parent && this._parent != null) {
            url = this._parent.getResource(name);
        }
        if (url != null && Log.isDebugEnabled()) {
            Log.debug("getResource(" + name + ")=" + url);
        }
        return url;
    }

    public boolean isServerPath(String name) {
        name = name.replace('/', '.');
        while (name.startsWith(".")) {
            name = name.substring(1);
        }
        String[] server_classes = this._context.getServerClasses();
        if (server_classes != null) {
            for (int i = 0; i < server_classes.length; ++i) {
                boolean result = true;
                String c = server_classes[i];
                if (c.startsWith("-")) {
                    c = c.substring(1);
                    result = false;
                }
                if (!(c.endsWith(".") ? name.startsWith(c) : name.equals(c))) continue;
                return result;
            }
        }
        return false;
    }

    public boolean isSystemPath(String name) {
        name = name.replace('/', '.');
        while (name.startsWith(".")) {
            name = name.substring(1);
        }
        String[] system_classes = this._context.getSystemClasses();
        if (system_classes != null) {
            for (int i = 0; i < system_classes.length; ++i) {
                boolean result = true;
                String c = system_classes[i];
                if (c.startsWith("-")) {
                    c = c.substring(1);
                    result = false;
                }
                if (!(c.endsWith(".") ? name.startsWith(c) : name.equals(c))) continue;
                return result;
            }
        }
        return false;
    }

    public Class loadClass(String name) throws ClassNotFoundException {
        return this.loadClass(name, false);
    }

    protected synchronized Class loadClass(String name, boolean resolve2) throws ClassNotFoundException {
        Class<?> c = this.findLoadedClass(name);
        ClassNotFoundException ex = null;
        boolean tried_parent = false;
        if (c == null && this._parent != null && (this._context.isParentLoaderPriority() || this.isSystemPath(name))) {
            tried_parent = true;
            try {
                c = this._parent.loadClass(name);
                if (Log.isDebugEnabled()) {
                    Log.debug("loaded " + c);
                }
            }
            catch (ClassNotFoundException e) {
                ex = e;
            }
        }
        if (c == null) {
            try {
                c = this.findClass(name);
            }
            catch (ClassNotFoundException e) {
                ex = e;
            }
        }
        if (c == null && this._parent != null && !tried_parent && !this.isServerPath(name)) {
            c = this._parent.loadClass(name);
        }
        if (c == null) {
            throw ex;
        }
        if (resolve2) {
            this.resolveClass(c);
        }
        if (Log.isDebugEnabled()) {
            Log.debug("loaded " + c + " from " + c.getClassLoader());
        }
        return c;
    }

    public String toString() {
        if (Log.isDebugEnabled()) {
            return "ContextLoader@" + this._name + "(" + LazyList.array2List(this.getURLs()) + ") / " + this._parent;
        }
        return "ContextLoader@" + this._name;
    }
}

