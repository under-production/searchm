/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.spi.LoggingEvent;

public abstract class LogXF {
    protected static final Level TRACE = new Level(5000, "TRACE", 7);
    private static final String FQCN = LogXF.class.getName();

    protected LogXF() {
    }

    protected static Boolean valueOf(boolean b) {
        if (b) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    protected static Character valueOf(char c) {
        return new Character(c);
    }

    protected static Byte valueOf(byte b) {
        return new Byte(b);
    }

    protected static Short valueOf(short b) {
        return new Short(b);
    }

    protected static Integer valueOf(int b) {
        return new Integer(b);
    }

    protected static Long valueOf(long b) {
        return new Long(b);
    }

    protected static Float valueOf(float b) {
        return new Float(b);
    }

    protected static Double valueOf(double b) {
        return new Double(b);
    }

    protected static Object[] toArray(Object param1) {
        return new Object[]{param1};
    }

    protected static Object[] toArray(Object param1, Object param2) {
        return new Object[]{param1, param2};
    }

    protected static Object[] toArray(Object param1, Object param2, Object param3) {
        return new Object[]{param1, param2, param3};
    }

    protected static Object[] toArray(Object param1, Object param2, Object param3, Object param4) {
        return new Object[]{param1, param2, param3, param4};
    }

    public static void entering(Logger logger2, String sourceClass, String sourceMethod) {
        if (logger2.isDebugEnabled()) {
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, sourceClass + "." + sourceMethod + " ENTRY", null));
        }
    }

    public static void entering(Logger logger2, String sourceClass, String sourceMethod, String param) {
        if (logger2.isDebugEnabled()) {
            String msg = sourceClass + "." + sourceMethod + " ENTRY " + param;
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, msg, null));
        }
    }

    public static void entering(Logger logger2, String sourceClass, String sourceMethod, Object param) {
        if (logger2.isDebugEnabled()) {
            String msg = sourceClass + "." + sourceMethod + " ENTRY ";
            if (param == null) {
                msg = msg + "null";
            } else {
                try {
                    msg = msg + param;
                }
                catch (Throwable ex) {
                    msg = msg + "?";
                }
            }
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, msg, null));
        }
    }

    public static void entering(Logger logger2, String sourceClass, String sourceMethod, Object[] params) {
        if (logger2.isDebugEnabled()) {
            String msg = sourceClass + "." + sourceMethod + " ENTRY ";
            if (params != null && params.length > 0) {
                String delim = "{";
                for (int i = 0; i < params.length; ++i) {
                    try {
                        msg = msg + delim + params[i];
                    }
                    catch (Throwable ex) {
                        msg = msg + delim + "?";
                    }
                    delim = ",";
                }
                msg = msg + "}";
            } else {
                msg = msg + "{}";
            }
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, msg, null));
        }
    }

    public static void exiting(Logger logger2, String sourceClass, String sourceMethod) {
        if (logger2.isDebugEnabled()) {
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, sourceClass + "." + sourceMethod + " RETURN", null));
        }
    }

    public static void exiting(Logger logger2, String sourceClass, String sourceMethod, String result) {
        if (logger2.isDebugEnabled()) {
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, sourceClass + "." + sourceMethod + " RETURN " + result, null));
        }
    }

    public static void exiting(Logger logger2, String sourceClass, String sourceMethod, Object result) {
        if (logger2.isDebugEnabled()) {
            String msg = sourceClass + "." + sourceMethod + " RETURN ";
            if (result == null) {
                msg = msg + "null";
            } else {
                try {
                    msg = msg + result;
                }
                catch (Throwable ex) {
                    msg = msg + "?";
                }
            }
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, msg, null));
        }
    }

    public static void throwing(Logger logger2, String sourceClass, String sourceMethod, Throwable thrown) {
        if (logger2.isDebugEnabled()) {
            logger2.callAppenders(new LoggingEvent(FQCN, logger2, Level.DEBUG, sourceClass + "." + sourceMethod + " THROW", thrown));
        }
    }
}

