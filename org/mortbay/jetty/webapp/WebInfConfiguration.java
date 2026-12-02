/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.webapp;

import org.mortbay.jetty.webapp.Configuration;
import org.mortbay.jetty.webapp.WebAppClassLoader;
import org.mortbay.jetty.webapp.WebAppContext;
import org.mortbay.log.Log;
import org.mortbay.resource.Resource;

public class WebInfConfiguration
implements Configuration {
    protected WebAppContext _context;

    public void setWebAppContext(WebAppContext context) {
        this._context = context;
    }

    public WebAppContext getWebAppContext() {
        return this._context;
    }

    public void configureClassLoader() throws Exception {
        if (this._context.isStarted()) {
            if (Log.isDebugEnabled()) {
                Log.debug("Cannot configure webapp after it is started");
            }
            return;
        }
        Resource web_inf = this._context.getWebInf();
        if (web_inf != null && web_inf.isDirectory() && this._context.getClassLoader() instanceof WebAppClassLoader) {
            Resource lib;
            Resource classes2 = web_inf.addPath("classes/");
            if (classes2.exists()) {
                ((WebAppClassLoader)this._context.getClassLoader()).addClassPath(classes2.toString());
            }
            if ((lib = web_inf.addPath("lib/")).exists() || lib.isDirectory()) {
                ((WebAppClassLoader)this._context.getClassLoader()).addJars(lib);
            }
        }
    }

    public void configureDefaults() throws Exception {
    }

    public void configureWebApp() throws Exception {
    }

    public void deconfigureWebApp() throws Exception {
    }
}

