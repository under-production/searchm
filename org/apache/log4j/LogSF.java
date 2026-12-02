/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j;

import java.util.ResourceBundle;
import org.apache.log4j.Level;
import org.apache.log4j.LogXF;
import org.apache.log4j.Logger;
import org.apache.log4j.spi.LoggingEvent;

public final class LogSF
extends LogXF {
    private static final String FQCN = LogSF.class.getName();

    private LogSF() {
    }

    private static String format(String pattern, Object[] arguments2) {
        if (pattern != null) {
            String retval = "";
            int count = 0;
            int prev = 0;
            int pos = pattern.indexOf("{");
            while (pos >= 0) {
                if (pos == 0 || pattern.charAt(pos - 1) != '\\') {
                    retval = retval + pattern.substring(prev, pos);
                    if (pos + 1 < pattern.length() && pattern.charAt(pos + 1) == '}') {
                        retval = arguments2 != null && count < arguments2.length ? retval + arguments2[count++] : retval + "{}";
                        prev = pos + 2;
                    } else {
                        retval = retval + "{";
                        prev = pos + 1;
                    }
                } else {
                    retval = retval + pattern.substring(prev, pos - 1) + "{";
                    prev = pos + 1;
                }
                pos = pattern.indexOf("{", prev);
            }
            return retval + pattern.substring(prev);
        }
        return null;
    }

    private static String format(String pattern, Object arg0) {
        if (pattern != null) {
            if (pattern.indexOf("\\{") >= 0) {
                return LogSF.format(pattern, new Object[]{arg0});
            }
            int pos = pattern.indexOf("{}");
            if (pos >= 0) {
                return pattern.substring(0, pos) + arg0 + pattern.substring(pos + 2);
            }
        }
        return pattern;
    }

    private static String format(String resourceBundleName, String key, Object[] arguments2) {
        String pattern;
        if (resourceBundleName != null) {
            try {
                ResourceBundle bundle = ResourceBundle.getBundle(resourceBundleName);
                pattern = bundle.getString(key);
            }
            catch (Exception ex) {
                pattern = key;
            }
        } else {
            pattern = key;
        }
        return LogSF.format(pattern, arguments2);
    }

    private static void forcedLog(Logger logger2, Level level, String msg) {
        logger2.callAppenders(new LoggingEvent(FQCN, logger2, level, msg, null));
    }

    private static void forcedLog(Logger logger2, Level level, String msg, Throwable t) {
        logger2.callAppenders(new LoggingEvent(FQCN, logger2, level, msg, t));
    }

    public static void trace(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, arguments2));
        }
    }

    public static void debug(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, arguments2));
        }
    }

    public static void info(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, arguments2));
        }
    }

    public static void warn(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, arguments2));
        }
    }

    public static void error(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.ERROR)) {
            LogSF.forcedLog(logger2, Level.ERROR, LogSF.format(pattern, arguments2));
        }
    }

    public static void fatal(Logger logger2, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.FATAL)) {
            LogSF.forcedLog(logger2, Level.FATAL, LogSF.format(pattern, arguments2));
        }
    }

    public static void trace(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void debug(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void info(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void warn(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void error(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.ERROR)) {
            LogSF.forcedLog(logger2, Level.ERROR, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void fatal(Logger logger2, Throwable t, String pattern, Object[] arguments2) {
        if (logger2.isEnabledFor(Level.FATAL)) {
            LogSF.forcedLog(logger2, Level.FATAL, LogSF.format(pattern, arguments2), t);
        }
    }

    public static void trace(Logger logger2, String pattern, boolean argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, char argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, byte argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, short argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, int argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, long argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, float argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, double argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void trace(Logger logger2, String pattern, Object argument) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, argument));
        }
    }

    public static void trace(Logger logger2, String pattern, Object arg0, Object arg1) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.toArray(arg0, arg1)));
        }
    }

    public static void trace(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2)));
        }
    }

    public static void trace(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2, Object arg3) {
        if (logger2.isEnabledFor(TRACE)) {
            LogSF.forcedLog(logger2, TRACE, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2, arg3)));
        }
    }

    public static void debug(Logger logger2, String pattern, boolean argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, char argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, byte argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, short argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, int argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, long argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, float argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, double argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void debug(Logger logger2, String pattern, Object argument) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, argument));
        }
    }

    public static void debug(Logger logger2, String pattern, Object arg0, Object arg1) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.toArray(arg0, arg1)));
        }
    }

    public static void debug(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2)));
        }
    }

    public static void debug(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2, Object arg3) {
        if (logger2.isDebugEnabled()) {
            LogSF.forcedLog(logger2, Level.DEBUG, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2, arg3)));
        }
    }

    public static void info(Logger logger2, String pattern, boolean argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, char argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, byte argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, short argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, int argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, long argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, float argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, double argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void info(Logger logger2, String pattern, Object argument) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, argument));
        }
    }

    public static void info(Logger logger2, String pattern, Object arg0, Object arg1) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.toArray(arg0, arg1)));
        }
    }

    public static void info(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2)));
        }
    }

    public static void info(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2, Object arg3) {
        if (logger2.isInfoEnabled()) {
            LogSF.forcedLog(logger2, Level.INFO, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2, arg3)));
        }
    }

    public static void warn(Logger logger2, String pattern, boolean argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, char argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, byte argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, short argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, int argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, long argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, float argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, double argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.valueOf(argument)));
        }
    }

    public static void warn(Logger logger2, String pattern, Object argument) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, argument));
        }
    }

    public static void warn(Logger logger2, String pattern, Object arg0, Object arg1) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.toArray(arg0, arg1)));
        }
    }

    public static void warn(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2)));
        }
    }

    public static void warn(Logger logger2, String pattern, Object arg0, Object arg1, Object arg2, Object arg3) {
        if (logger2.isEnabledFor(Level.WARN)) {
            LogSF.forcedLog(logger2, Level.WARN, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2, arg3)));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, Object[] parameters2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, parameters2));
        }
    }

    public static void log(Logger logger2, Level level, Throwable t, String pattern, Object[] parameters2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, parameters2), t);
        }
    }

    public static void log(Logger logger2, Level level, String pattern, Object param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(param1)));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, boolean param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, byte param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, char param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, short param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, int param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, long param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, float param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, double param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, Object arg0, Object arg1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(arg0, arg1)));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, Object arg0, Object arg1, Object arg2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2)));
        }
    }

    public static void log(Logger logger2, Level level, String pattern, Object arg0, Object arg1, Object arg2, Object arg3) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(pattern, LogSF.toArray(arg0, arg1, arg2, arg3)));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, Object[] parameters2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, parameters2));
        }
    }

    public static void logrb(Logger logger2, Level level, Throwable t, String bundleName, String key, Object[] parameters2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, parameters2), t);
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, Object param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(param1)));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, boolean param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, char param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, byte param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, short param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, int param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, long param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, float param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, double param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(LogSF.valueOf(param1))));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, Object param0, Object param1) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(param0, param1)));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, Object param0, Object param1, Object param2) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(param0, param1, param2)));
        }
    }

    public static void logrb(Logger logger2, Level level, String bundleName, String key, Object param0, Object param1, Object param2, Object param3) {
        if (logger2.isEnabledFor(level)) {
            LogSF.forcedLog(logger2, level, LogSF.format(bundleName, key, LogSF.toArray(param0, param1, param2, param3)));
        }
    }
}

