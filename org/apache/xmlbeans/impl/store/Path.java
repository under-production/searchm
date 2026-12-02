/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.store;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.common.XPath;
import org.apache.xmlbeans.impl.store.Cur;
import org.apache.xmlbeans.impl.store.DomImpl;
import org.apache.xmlbeans.impl.store.Locale;
import org.apache.xmlbeans.impl.store.SaxonXBeansDelegate;
import org.w3c.dom.Node;

public abstract class Path {
    public static String _useXqrlForXpath = "use xqrl for xpath";
    public static String _useXbeanForXpath = "use xbean for xpath";
    public static String _forceXqrl2002ForXpathXQuery = "use xqrl-2002 for xpath";
    private static final int USE_XBEAN = 1;
    private static final int USE_XQRL = 2;
    private static final int USE_SAXON = 4;
    private static final int USE_XQRL2002 = 8;
    protected final String _pathKey;
    private static Map _xbeanPathCache = new HashMap();
    private static Map _xqrlPathCache = new HashMap();
    private static Map _xqrl2002PathCache = new HashMap();
    private static Method _xqrlCompilePath;
    private static Method _xqrl2002CompilePath;
    private static boolean _xqrlAvailable;
    private static boolean _xqrl2002Available;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Path;

    Path(String key) {
        this._pathKey = key;
    }

    abstract PathEngine execute(Cur var1, XmlOptions var2);

    static String getCurrentNodeVar(XmlOptions options) {
        String currentNodeVar = "this";
        if ((options = XmlOptions.maskNull(options)).hasOption("XQUERY_CURRENT_NODE_VAR") && (currentNodeVar = (String)options.get("XQUERY_CURRENT_NODE_VAR")).startsWith("$")) {
            throw new IllegalArgumentException("Omit the '$' prefix for the current node variable");
        }
        return currentNodeVar;
    }

    public static Path getCompiledPath(String pathExpr, XmlOptions options) {
        int force = (options = XmlOptions.maskNull(options)).hasOption(_useXqrlForXpath) ? 2 : (options.hasOption(_useXbeanForXpath) ? 1 : (options.hasOption(_forceXqrl2002ForXpathXQuery) ? 8 : 7));
        return Path.getCompiledPath(pathExpr, force, Path.getCurrentNodeVar(options));
    }

    static synchronized Path getCompiledPath(String pathExpr, int force, String currentVar) {
        HashMap namespaces;
        Path path = null;
        HashMap hashMap = namespaces = (force & 4) != 0 ? new HashMap() : null;
        if ((force & 1) != 0) {
            path = (Path)_xbeanPathCache.get(pathExpr);
        }
        if (path == null && (force & 2) != 0) {
            path = (Path)_xqrlPathCache.get(pathExpr);
        }
        if (path == null && (force & 8) != 0) {
            path = (Path)_xqrl2002PathCache.get(pathExpr);
        }
        if (path != null) {
            return path;
        }
        if ((force & 1) != 0) {
            path = Path.getCompiledPathXbean(pathExpr, currentVar, namespaces);
        }
        if (path == null && (force & 2) != 0) {
            path = Path.getCompiledPathXqrl(pathExpr, currentVar);
        }
        if (path == null && (force & 4) != 0) {
            path = Path.getCompiledPathSaxon(pathExpr, currentVar, namespaces);
        }
        if (path == null && (force & 8) != 0) {
            path = Path.getCompiledPathXqrl2002(pathExpr, currentVar);
        }
        if (path == null) {
            StringBuffer errMessage = new StringBuffer();
            if ((force & 1) != 0) {
                errMessage.append(" Trying XBeans path engine...");
            }
            if ((force & 2) != 0) {
                errMessage.append(" Trying XQRL...");
            }
            if ((force & 4) != 0) {
                errMessage.append(" Trying Saxon...");
            }
            if ((force & 8) != 0) {
                errMessage.append(" Trying XQRL2002...");
            }
            throw new RuntimeException(errMessage.toString() + " FAILED on " + pathExpr);
        }
        return path;
    }

    private static synchronized Path getCompiledPathXqrl(String pathExpr, String currentVar) {
        Path path = Path.createXqrlCompiledPath(pathExpr, currentVar);
        if (path != null) {
            _xqrlPathCache.put(path._pathKey, path);
        }
        return path;
    }

    private static synchronized Path getCompiledPathXqrl2002(String pathExpr, String currentVar) {
        Path path = Path.createXqrl2002CompiledPath(pathExpr, currentVar);
        if (path != null) {
            _xqrl2002PathCache.put(path._pathKey, path);
        }
        return path;
    }

    private static synchronized Path getCompiledPathXbean(String pathExpr, String currentVar, Map namespaces) {
        Path path = XbeanPath.create(pathExpr, currentVar, namespaces);
        if (path != null) {
            _xbeanPathCache.put(path._pathKey, path);
        }
        return path;
    }

    private static synchronized Path getCompiledPathSaxon(String pathExpr, String currentVar, Map namespaces) {
        Path path = null;
        if (namespaces == null) {
            namespaces = new HashMap();
        }
        try {
            XPath.compileXPath(pathExpr, currentVar, namespaces);
        }
        catch (XPath.XPathCompileException e) {
            // empty catch block
        }
        int offset = namespaces.get("$xmlbeans!ns_boundary") == null ? 0 : (Integer)namespaces.get("$xmlbeans!ns_boundary");
        namespaces.remove("$xmlbeans!ns_boundary");
        path = SaxonPathImpl.create(pathExpr.substring(offset), currentVar, namespaces);
        return path;
    }

    public static synchronized String compilePath(String pathExpr, XmlOptions options) {
        return Path.getCompiledPath((String)pathExpr, (XmlOptions)options)._pathKey;
    }

    private static Path createXqrlCompiledPath(String pathExpr, String currentVar) {
        if (!_xqrlAvailable) {
            return null;
        }
        if (_xqrlCompilePath == null) {
            try {
                Class<?> xqrlImpl = Class.forName("org.apache.xmlbeans.impl.store.XqrlImpl");
                _xqrlCompilePath = xqrlImpl.getDeclaredMethod("compilePath", String.class, String.class, Boolean.class);
            }
            catch (ClassNotFoundException e) {
                _xqrlAvailable = false;
                return null;
            }
            catch (Exception e) {
                _xqrlAvailable = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        Object[] args = new Object[]{pathExpr, currentVar, new Boolean(true)};
        try {
            return (Path)_xqrlCompilePath.invoke(null, args);
        }
        catch (InvocationTargetException e) {
            Throwable t = e.getCause();
            throw new RuntimeException(t.getMessage(), t);
        }
        catch (IllegalAccessException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    private static Path createXqrl2002CompiledPath(String pathExpr, String currentVar) {
        if (!_xqrl2002Available) {
            return null;
        }
        if (_xqrl2002CompilePath == null) {
            try {
                Class<?> xqrlImpl = Class.forName("org.apache.xmlbeans.impl.store.Xqrl2002Impl");
                _xqrl2002CompilePath = xqrlImpl.getDeclaredMethod("compilePath", String.class, String.class, Boolean.class);
            }
            catch (ClassNotFoundException e) {
                _xqrl2002Available = false;
                return null;
            }
            catch (Exception e) {
                _xqrl2002Available = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        Object[] args = new Object[]{pathExpr, currentVar, new Boolean(true)};
        try {
            return (Path)_xqrl2002CompilePath.invoke(null, args);
        }
        catch (InvocationTargetException e) {
            Throwable t = e.getCause();
            throw new RuntimeException(t.getMessage(), t);
        }
        catch (IllegalAccessException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    static {
        _xqrlAvailable = true;
        _xqrl2002Available = true;
    }

    private static final class SaxonPathImpl
    extends Path {
        private SaxonXBeansDelegate.SelectPathInterface _xpathImpl;
        static final /* synthetic */ boolean $assertionsDisabled;

        static Path create(String pathExpr, String currentNodeVar, Map namespaceMap) {
            if (!$assertionsDisabled && currentNodeVar.startsWith("$")) {
                throw new AssertionError();
            }
            SaxonXBeansDelegate.SelectPathInterface impl = SaxonXBeansDelegate.createInstance(pathExpr, currentNodeVar, namespaceMap);
            if (impl == null) {
                return null;
            }
            return new SaxonPathImpl(impl, pathExpr);
        }

        private SaxonPathImpl(SaxonXBeansDelegate.SelectPathInterface xpathImpl, String pathExpr) {
            super(pathExpr);
            this._xpathImpl = xpathImpl;
        }

        protected PathEngine execute(Cur c, XmlOptions options) {
            return new SaxonPathEngine(this._xpathImpl, c);
        }

        static {
            $assertionsDisabled = !(class$org$apache$xmlbeans$impl$store$Path == null ? (class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path")) : class$org$apache$xmlbeans$impl$store$Path).desiredAssertionStatus();
        }

        private static class SaxonPathEngine
        extends XPath.ExecutionContext
        implements PathEngine {
            private Cur _cur;
            private SaxonXBeansDelegate.SelectPathInterface _saxonXpathImpl;
            private boolean _firstCall = true;
            private long _version;
            static final /* synthetic */ boolean $assertionsDisabled;

            SaxonPathEngine(SaxonXBeansDelegate.SelectPathInterface xpathImpl, Cur c) {
                this._saxonXpathImpl = xpathImpl;
                this._version = c._locale.version();
                this._cur = c.weakCur(this);
            }

            public boolean next(Cur c) {
                if (!this._firstCall) {
                    return false;
                }
                this._firstCall = false;
                if (this._cur != null && this._version != this._cur._locale.version()) {
                    throw new ConcurrentModificationException("Document changed during select");
                }
                DomImpl.Dom context_node = this._cur.getDom();
                List resultsList = this._saxonXpathImpl.selectPath(context_node);
                for (int i = 0; i < resultsList.size(); ++i) {
                    Object node = resultsList.get(i);
                    Cur pos = null;
                    if (!(node instanceof Node)) {
                        String value = resultsList.get(i).toString();
                        Locale l = c._locale;
                        try {
                            pos = l.load("<xml-fragment/>").tempCur();
                            pos.setValue(value);
                            SchemaType type2 = this.getType(node);
                            Locale.autoTypeDocument(pos, type2, null);
                            pos.next();
                        }
                        catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        if (!$assertionsDisabled && !(node instanceof DomImpl.Dom)) {
                            throw new AssertionError((Object)"New object created in XPATH!");
                        }
                        pos = ((DomImpl.Dom)node).tempCur();
                    }
                    c.addToSelection(pos);
                    pos.release();
                }
                this.release();
                this._saxonXpathImpl = null;
                return true;
            }

            private SchemaType getType(Object node) {
                SchemaType type2 = node instanceof Integer ? XmlInteger.type : (node instanceof Double ? XmlDouble.type : (node instanceof Long ? XmlLong.type : (node instanceof Float ? XmlFloat.type : (node instanceof BigDecimal ? XmlDecimal.type : (node instanceof Boolean ? XmlBoolean.type : (node instanceof String ? XmlString.type : (node instanceof Date ? XmlDate.type : XmlAnySimpleType.type)))))));
                return type2;
            }

            public void release() {
                if (this._cur != null) {
                    this._cur.release();
                    this._cur = null;
                }
            }

            static {
                $assertionsDisabled = !(class$org$apache$xmlbeans$impl$store$Path == null ? (class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path")) : class$org$apache$xmlbeans$impl$store$Path).desiredAssertionStatus();
            }
        }
    }

    private static final class XbeanPathEngine
    extends XPath.ExecutionContext
    implements PathEngine {
        private final long _version;
        private Cur _cur;
        static final /* synthetic */ boolean $assertionsDisabled;

        XbeanPathEngine(XPath xpath, Cur c) {
            if (!$assertionsDisabled && !c.isContainer()) {
                throw new AssertionError();
            }
            this._version = c._locale.version();
            this._cur = c.weakCur(this);
            this._cur.push();
            this.init(xpath);
            int ret = this.start();
            if ((ret & 1) != 0) {
                c.addToSelection();
            }
            this.doAttrs(ret, c);
            if ((ret & 2) == 0 || !Locale.toFirstChildElement(this._cur)) {
                this.release();
            }
        }

        private void advance(Cur c) {
            if (!$assertionsDisabled && this._cur == null) {
                throw new AssertionError();
            }
            if (this._cur.isFinish()) {
                if (this._cur.isAtEndOfLastPush()) {
                    this.release();
                } else {
                    this.end();
                    this._cur.next();
                }
            } else if (this._cur.isElem()) {
                int ret = this.element(this._cur.getName());
                if ((ret & 1) != 0) {
                    c.addToSelection(this._cur);
                }
                this.doAttrs(ret, c);
                if ((ret & 2) == 0 || !Locale.toFirstChildElement(this._cur)) {
                    this.end();
                    this._cur.skip();
                }
            } else {
                do {
                    this._cur.next();
                } while (!this._cur.isContainerOrFinish());
            }
        }

        private void doAttrs(int ret, Cur c) {
            if (!$assertionsDisabled && !this._cur.isContainer()) {
                throw new AssertionError();
            }
            if ((ret & 4) != 0 && this._cur.toFirstAttr()) {
                do {
                    if (!this.attr(this._cur.getName())) continue;
                    c.addToSelection(this._cur);
                } while (this._cur.toNextAttr());
                this._cur.toParent();
            }
        }

        public boolean next(Cur c) {
            if (this._cur != null && this._version != this._cur._locale.version()) {
                throw new ConcurrentModificationException("Document changed during select");
            }
            int startCount = c.selectionCount();
            while (this._cur != null) {
                this.advance(c);
                if (startCount == c.selectionCount()) continue;
                return true;
            }
            return false;
        }

        public void release() {
            if (this._cur != null) {
                this._cur.release();
                this._cur = null;
            }
        }

        static {
            $assertionsDisabled = !(class$org$apache$xmlbeans$impl$store$Path == null ? (class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path")) : class$org$apache$xmlbeans$impl$store$Path).desiredAssertionStatus();
        }
    }

    private static final class XbeanPath
    extends Path {
        private final String _currentVar;
        private final XPath _compiledPath;
        public Map namespaces;

        static Path create(String pathExpr, String currentVar, Map namespaces) {
            try {
                return new XbeanPath(pathExpr, currentVar, XPath.compileXPath(pathExpr, currentVar, namespaces));
            }
            catch (XPath.XPathCompileException e) {
                return null;
            }
        }

        private XbeanPath(String pathExpr, String currentVar, XPath xpath) {
            super(pathExpr);
            this._currentVar = currentVar;
            this._compiledPath = xpath;
        }

        PathEngine execute(Cur c, XmlOptions options) {
            if (!c.isContainer() || this._compiledPath.sawDeepDot()) {
                int force = 6;
                return XbeanPath.getCompiledPath(this._pathKey, force, this._currentVar).execute(c, options);
            }
            return new XbeanPathEngine(this._compiledPath, c);
        }
    }

    static interface PathEngine {
        public void release();

        public boolean next(Cur var1);
    }
}

