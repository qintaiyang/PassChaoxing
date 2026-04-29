package com.networkbench.agent.impl.util;

import android.annotation.SuppressLint;
import android.util.LruCache;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29714y {

    /* renamed from: a */
    @SuppressLint({"NewApi"})
    private static final LruCache<String, Class<?>> f112367a = new LruCache<>(64);

    /* renamed from: b */
    private static final Set<String> f112368b = new HashSet();

    /* renamed from: a */
    public static <T> T m120080a(Class<?> cls, Object obj, String... strArr) throws NoSuchFieldException, SecurityException {
        Field fieldM120086a = m120086a(cls, strArr);
        if (fieldM120086a == null) {
            return null;
        }
        try {
            return (T) fieldM120086a.get(obj);
        } catch (IllegalAccessException | Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m120084a(String[] strArr, Object obj, String... strArr2) {
        Class<?> clsM120079a = m120079a(strArr);
        if (clsM120079a != null) {
            return (T) m120080a(clsM120079a, obj, strArr2);
        }
        return null;
    }

    /* renamed from: b */
    public static Method m120089b(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m120079a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        Class<?> cls = null;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            try {
                LruCache<String, Class<?>> lruCache = f112367a;
                Class<?> cls2 = lruCache.get(strArr[i11]);
                if (cls2 == null && !f112368b.contains(strArr[i11])) {
                    cls2 = Class.forName(strArr[i11]);
                    lruCache.put(strArr[i11], cls2);
                }
                cls = cls2;
            } catch (Throwable unused) {
                f112368b.add(strArr[i11]);
                cls = null;
            }
            if (cls != null) {
                break;
            }
        }
        return cls;
    }

    /* renamed from: a */
    public static Class<?> m120078a(String str) {
        try {
            LruCache<String, Class<?>> lruCache = f112367a;
            Class<?> cls = lruCache.get(str);
            if (cls != null || f112368b.contains(str)) {
                return cls;
            }
            Class<?> cls2 = Class.forName(str);
            lruCache.put(str, cls2);
            return cls2;
        } catch (ClassNotFoundException unused) {
            f112368b.add(str);
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m120088a(Object obj, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        boolean zIsInstance = false;
        for (String str : strArr) {
            try {
                LruCache<String, Class<?>> lruCache = f112367a;
                Class<?> cls = lruCache.get(str);
                if (cls == null && !f112368b.contains(str)) {
                    cls = Class.forName(str);
                    lruCache.put(str, cls);
                }
                if (cls != null) {
                    zIsInstance = cls.isInstance(obj);
                }
            } catch (Throwable unused) {
                f112368b.add(str);
            }
            if (zIsInstance) {
                break;
            }
        }
        return zIsInstance;
    }

    /* renamed from: a */
    public static <T> T m120083a(Object obj, String str, Object... objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            clsArr[i11] = objArr[i11].getClass();
        }
        Method methodM120089b = m120089b(obj.getClass(), str, clsArr);
        if (methodM120089b == null) {
            return null;
        }
        try {
            return (T) methodM120089b.invoke(obj, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m120081a(Class<?> cls, String str, Object... objArr) {
        if (cls == null) {
            return null;
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            clsArr[i11] = objArr[i11].getClass();
        }
        Method methodM120089b = m120089b(cls, str, clsArr);
        if (methodM120089b != null) {
            try {
                return (T) methodM120089b.invoke(null, objArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Method m120087a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        while (cls != Object.class) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
            if (declaredMethod != null) {
                return declaredMethod;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Field m120086a(Class<?> cls, String... strArr) throws NoSuchFieldException, SecurityException {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    Field declaredField = null;
                    for (String str : strArr) {
                        try {
                            declaredField = cls.getDeclaredField(str);
                        } catch (NoSuchFieldException unused) {
                            declaredField = null;
                        }
                        if (declaredField != null) {
                            break;
                        }
                    }
                    if (declaredField == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    return declaredField;
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Field m120085a(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        while (cls != Object.class) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static <T> T m120082a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        Field fieldM120085a = m120085a(obj.getClass(), str);
        if (fieldM120085a == null) {
            return null;
        }
        try {
            return (T) fieldM120085a.get(obj);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }
}
