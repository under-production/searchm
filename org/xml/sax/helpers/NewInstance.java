/*
 * Decompiled with CFR 0.152.
 */
package org.xml.sax.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class NewInstance {
    static /* synthetic */ Class class$java$lang$Thread;
    static /* synthetic */ Class class$org$xml$sax$helpers$NewInstance;

    NewInstance() {
    }

    static Object newInstance(ClassLoader classLoader, String string) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        Class<?> clazz = classLoader == null ? Class.forName(string) : classLoader.loadClass(string);
        return clazz.newInstance();
    }

    static ClassLoader getClassLoader() {
        Method method = null;
        try {
            method = (class$java$lang$Thread == null ? (class$java$lang$Thread = NewInstance.class$("java.lang.Thread")) : class$java$lang$Thread).getMethod("getContextClassLoader", null);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            return (class$org$xml$sax$helpers$NewInstance == null ? (class$org$xml$sax$helpers$NewInstance = NewInstance.class$("org.xml.sax.helpers.NewInstance")) : class$org$xml$sax$helpers$NewInstance).getClassLoader();
        }
        try {
            return (ClassLoader)method.invoke(Thread.currentThread(), null);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new UnknownError(illegalAccessException.getMessage());
        }
        catch (InvocationTargetException invocationTargetException) {
            throw new UnknownError(invocationTargetException.getMessage());
        }
    }

    static /* synthetic */ Class class$(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }
}

