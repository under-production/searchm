/*
 * Decompiled with CFR 0.152.
 */
package javax.xml.transform;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Properties;

class FactoryFinder {
    private static final boolean debug = false;
    static /* synthetic */ Class class$java$lang$Thread;
    static /* synthetic */ Class class$javax$xml$transform$FactoryFinder;

    FactoryFinder() {
    }

    private static void debugPrintln(String string) {
    }

    private static ClassLoader findClassLoader() throws ConfigurationError {
        Method method = null;
        try {
            method = (class$java$lang$Thread == null ? (class$java$lang$Thread = FactoryFinder.class$("java.lang.Thread")) : class$java$lang$Thread).getMethod("getContextClassLoader", null);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            FactoryFinder.debugPrintln("assuming JDK 1.1");
            return (class$javax$xml$transform$FactoryFinder == null ? (class$javax$xml$transform$FactoryFinder = FactoryFinder.class$("javax.xml.transform.FactoryFinder")) : class$javax$xml$transform$FactoryFinder).getClassLoader();
        }
        try {
            return (ClassLoader)method.invoke(Thread.currentThread(), null);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new ConfigurationError("Unexpected IllegalAccessException", illegalAccessException);
        }
        catch (InvocationTargetException invocationTargetException) {
            throw new ConfigurationError("Unexpected InvocationTargetException", invocationTargetException);
        }
    }

    private static Object newInstance(String string, ClassLoader classLoader) throws ConfigurationError {
        try {
            Class<?> clazz = classLoader == null ? Class.forName(string) : classLoader.loadClass(string);
            return clazz.newInstance();
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new ConfigurationError("Provider " + string + " not found", classNotFoundException);
        }
        catch (Exception exception) {
            throw new ConfigurationError("Provider " + string + " could not be instantiated: " + exception, exception);
        }
    }

    static Object find(String string, String string2) throws ConfigurationError {
        ClassLoader classLoader;
        block12: {
            Object object;
            Object object2;
            String string3;
            FactoryFinder.debugPrintln("debug is on");
            classLoader = FactoryFinder.findClassLoader();
            try {
                string3 = System.getProperty(string);
                if (string3 != null) {
                    FactoryFinder.debugPrintln("found system property " + string3);
                    return FactoryFinder.newInstance(string3, classLoader);
                }
            }
            catch (SecurityException securityException) {
                // empty catch block
            }
            try {
                string3 = System.getProperty("java.home");
                object2 = string3 + File.separator + "lib" + File.separator + "jaxp.properties";
                object = new File((String)object2);
                if (((File)object).exists()) {
                    Properties properties2 = new Properties();
                    properties2.load(new FileInputStream((File)object));
                    String string4 = properties2.getProperty(string);
                    FactoryFinder.debugPrintln("found java.home property " + string4);
                    return FactoryFinder.newInstance(string4, classLoader);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            string3 = "META-INF/services/" + string;
            try {
                object2 = null;
                object2 = classLoader == null ? ClassLoader.getSystemResourceAsStream(string3) : classLoader.getResourceAsStream(string3);
                if (object2 == null) break block12;
                FactoryFinder.debugPrintln("found " + string3);
                try {
                    object = new BufferedReader(new InputStreamReader((InputStream)object2, "UTF-8"));
                }
                catch (UnsupportedEncodingException unsupportedEncodingException) {
                    object = new BufferedReader(new InputStreamReader((InputStream)object2));
                }
                String string5 = ((BufferedReader)object).readLine();
                ((BufferedReader)object).close();
                if (string5 != null && !"".equals(string5)) {
                    FactoryFinder.debugPrintln("loaded from services: " + string5);
                    return FactoryFinder.newInstance(string5, classLoader);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (string2 == null) {
            throw new ConfigurationError("Provider for " + string + " cannot be found", null);
        }
        FactoryFinder.debugPrintln("loaded from fallback value: " + string2);
        return FactoryFinder.newInstance(string2, classLoader);
    }

    static /* synthetic */ Class class$(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }

    static class ConfigurationError
    extends Error {
        private Exception exception;

        ConfigurationError(String string, Exception exception) {
            super(string);
            this.exception = exception;
        }

        Exception getException() {
            return this.exception;
        }
    }
}

