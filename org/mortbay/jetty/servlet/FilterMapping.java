/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.servlet;

import java.util.Arrays;
import org.mortbay.jetty.servlet.FilterHolder;
import org.mortbay.jetty.servlet.PathMap;

public class FilterMapping {
    private int _dispatches = 1;
    private String _filterName;
    private transient FilterHolder _holder;
    private String[] _pathSpecs;
    private String[] _servletNames;

    boolean appliesTo(String path, int type2) {
        if (((this._dispatches & type2) != 0 || this._dispatches == 0 && type2 == 1) && this._pathSpecs != null) {
            for (int i = 0; i < this._pathSpecs.length; ++i) {
                if (this._pathSpecs[i] == null || !PathMap.match(this._pathSpecs[i], path, true)) continue;
                return true;
            }
        }
        return false;
    }

    boolean appliesTo(int type2) {
        return (this._dispatches & type2) != 0 || this._dispatches == 0 && type2 == 1;
    }

    public int getDispatches() {
        return this._dispatches;
    }

    public String getFilterName() {
        return this._filterName;
    }

    FilterHolder getFilterHolder() {
        return this._holder;
    }

    public String[] getPathSpecs() {
        return this._pathSpecs;
    }

    public void setDispatches(int dispatches) {
        this._dispatches = dispatches;
    }

    public void setFilterName(String filterName) {
        this._filterName = filterName;
    }

    void setFilterHolder(FilterHolder holder) {
        this._holder = holder;
    }

    public void setPathSpecs(String[] pathSpecs) {
        this._pathSpecs = pathSpecs;
    }

    public void setPathSpec(String pathSpec) {
        this._pathSpecs = new String[]{pathSpec};
    }

    public String[] getServletNames() {
        return this._servletNames;
    }

    public void setServletNames(String[] servletNames) {
        this._servletNames = servletNames;
    }

    public void setServletName(String servletName) {
        this._servletNames = new String[]{servletName};
    }

    public String toString() {
        return "(F=" + this._filterName + "," + (this._pathSpecs == null ? "[]" : Arrays.asList(this._pathSpecs).toString()) + "," + (this._servletNames == null ? "[]" : Arrays.asList(this._servletNames).toString()) + "," + this._dispatches + ")";
    }
}

