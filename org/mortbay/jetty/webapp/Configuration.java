/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.webapp;

import java.io.Serializable;
import org.mortbay.jetty.webapp.WebAppContext;

public interface Configuration
extends Serializable {
    public void setWebAppContext(WebAppContext var1);

    public WebAppContext getWebAppContext();

    public void configureClassLoader() throws Exception;

    public void configureDefaults() throws Exception;

    public void configureWebApp() throws Exception;

    public void deconfigureWebApp() throws Exception;
}

