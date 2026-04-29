package com.chaoxing.mobile.util;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22773i0 {
    /* renamed from: a */
    public static Field m91355a(Class<?> clazz, String fieldName) {
        while (clazz != Object.class) {
            try {
                return clazz.getDeclaredField(fieldName);
            } catch (Exception unused) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static Method m91356b(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        while (clazz != Object.class) {
            try {
                return clazz.getDeclaredMethod(methodName, parameterTypes);
            } catch (Exception unused) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }

    /* renamed from: c */
    public static Object m91357c(Object object, String fieldName) throws SecurityException {
        Field fieldM91355a = m91355a(object.getClass(), fieldName);
        if (fieldM91355a != null) {
            try {
                fieldM91355a.setAccessible(true);
                return fieldM91355a.get(object);
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static Object m91358d(Object object, String methodName, Class<?>[] parameterTypes, Object[] parameters) throws SecurityException {
        Method methodM91356b = m91356b(object.getClass(), methodName, parameterTypes);
        if (methodM91356b != null) {
            try {
                methodM91356b.setAccessible(true);
                return methodM91356b.invoke(object, parameters);
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return null;
            } catch (IllegalArgumentException e12) {
                e12.printStackTrace();
                return null;
            } catch (InvocationTargetException e13) {
                e13.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static void m91359e(Object object, String fieldName, Object value) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field fieldM91355a = m91355a(object.getClass(), fieldName);
        if (fieldM91355a != null) {
            try {
                fieldM91355a.setAccessible(true);
                fieldM91355a.set(object, value);
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (IllegalArgumentException e12) {
                e12.printStackTrace();
            }
        }
    }
}
