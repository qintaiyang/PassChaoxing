package com.fort.andjni;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class JniLib {
    /* renamed from: cB */
    public static native byte m107271cB(Object... objArr);

    /* renamed from: cC */
    public static native char m107272cC(Object... objArr);

    /* renamed from: cD */
    public static native double m107273cD(Object... objArr);

    /* renamed from: cF */
    public static native float m107274cF(Object... objArr);

    /* renamed from: cI */
    public static native int m107275cI(Object... objArr);

    /* renamed from: cJ */
    public static native long m107276cJ(Object... objArr);

    /* renamed from: cL */
    public static native Object m107277cL(Object... objArr);

    /* renamed from: cS */
    public static native short m107278cS(Object... objArr);

    /* renamed from: cV */
    public static native void m107279cV(Object... objArr);

    /* renamed from: cZ */
    public static native boolean m107280cZ(Object... objArr);

    static {
        try {
            System.loadLibrary("dexjni");
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
    }

    public static Object InvokeObject(Object... args) throws Exception {
        Object thisObj = args[0];
        Method method = (Method) args[1];
        Object[] newArgs = new Object[args.length - 2];
        for (int i11 = 0; i11 < args.length - 2; i11++) {
            newArgs[i11] = args[i11 + 2];
        }
        try {
            return method.invoke(thisObj, newArgs);
        } catch (InvocationTargetException e11) {
            throw e11.getCause();
        } catch (Exception e22) {
            throw e22;
        }
    }

    public static Class<?>[] getAllSuperClassesAndInterfaces(Class<?> clazz) {
        HashSet<Class<?>> result = new HashSet<>();
        getAllSuperClassesAndInterfaces(clazz, result);
        return (Class[]) result.toArray(new Class[result.size()]);
    }

    private static void getAllSuperClassesAndInterfaces(Class<?> clazz, HashSet<Class<?>> result) {
        if (clazz != null && clazz != Object.class) {
            Class<?> superclass = clazz.getSuperclass();
            if (superclass != null) {
                result.add(superclass);
                getAllSuperClassesAndInterfaces(superclass, result);
            }
            Class<?>[] interfaces = clazz.getInterfaces();
            for (Class<?> iface : interfaces) {
                if (result.add(iface)) {
                    getAllSuperClassesAndInterfaces(iface, result);
                }
            }
        }
    }
}
