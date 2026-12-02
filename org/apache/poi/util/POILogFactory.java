/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.util.HashMap;
import java.util.Map;
import org.apache.poi.util.NullLogger;
import org.apache.poi.util.POILogger;

public class POILogFactory {
    private static Map<String, POILogger> _loggers = new HashMap<String, POILogger>();
    private static POILogger _nullLogger = new NullLogger();
    private static String _loggerClassName = null;

    private POILogFactory() {
    }

    public static POILogger getLogger(Class theclass) {
        return POILogFactory.getLogger(theclass.getName());
    }

    public static POILogger getLogger(String cat) {
        POILogger logger2 = null;
        if (_loggerClassName == null) {
            try {
                _loggerClassName = System.getProperty("org.apache.poi.util.POILogger");
            }
            catch (Exception e) {
                // empty catch block
            }
            if (_loggerClassName == null) {
                _loggerClassName = _nullLogger.getClass().getName();
            }
        }
        if (_loggerClassName.equals(_nullLogger.getClass().getName())) {
            return _nullLogger;
        }
        if (_loggers.containsKey(cat)) {
            logger2 = _loggers.get(cat);
        } else {
            try {
                Class<?> loggerClass = Class.forName(_loggerClassName);
                logger2 = (POILogger)loggerClass.newInstance();
                logger2.initialize(cat);
            }
            catch (Exception e) {
                logger2 = _nullLogger;
            }
            _loggers.put(cat, logger2);
        }
        return logger2;
    }
}

