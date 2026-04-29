package com.xiaomi.push;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.aw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31891aw {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f122005a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.aw$a */
    public static class a<T> {

        /* renamed from: a */
        public final Class<? extends T> f122006a;

        /* renamed from: a */
        public final T f122007a;
    }

    /* renamed from: a */
    public static <T> T m128702a(Object obj, String str) {
        try {
            return (T) m128699a((Class<? extends Object>) obj.getClass(), obj, str);
        } catch (Exception e11) {
            Log.w("JavaCalls", "Meet exception when call getField '" + str + "' in " + obj + ", " + e11);
            return null;
        }
    }

    /* renamed from: b */
    public static void m128713b(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    static {
        HashMap map = new HashMap();
        f122005a = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        Class cls2 = Byte.TYPE;
        map.put(Byte.class, cls2);
        Class cls3 = Character.TYPE;
        map.put(Character.class, cls3);
        Class cls4 = Short.TYPE;
        map.put(Short.class, cls4);
        Class cls5 = Integer.TYPE;
        map.put(Integer.class, cls5);
        Class cls6 = Float.TYPE;
        map.put(Float.class, cls6);
        Class cls7 = Long.TYPE;
        map.put(Long.class, cls7);
        Class cls8 = Double.TYPE;
        map.put(Double.class, cls8);
        map.put(cls, cls);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        map.put(cls5, cls5);
        map.put(cls6, cls6);
        map.put(cls7, cls7);
        map.put(cls8, cls8);
    }

    /* renamed from: a */
    public static <T> T m128700a(Class<? extends Object> cls, String str) {
        try {
            return (T) m128699a(cls, (Object) null, str);
        } catch (Exception e11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Meet exception when call getStaticField '");
            sb2.append(str);
            sb2.append("' in ");
            sb2.append(cls != null ? cls.getSimpleName() : "");
            sb2.append(", ");
            sb2.append(e11);
            Log.w("JavaCalls", sb2.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m128704a(String str, String str2) {
        try {
            return (T) m128699a((Class<? extends Object>) C32106r.m130597a(null, str), (Object) null, str2);
        } catch (Exception e11) {
            Log.w("JavaCalls", "Meet exception when call getStaticField '" + str2 + "' in " + str + ", " + e11);
            return null;
        }
    }

    /* renamed from: b */
    public static <T> T m128712b(Object obj, String str, Object... objArr) {
        return (T) m128706a(obj.getClass(), str, m128710a(objArr)).invoke(obj, m128711a(objArr));
    }

    /* renamed from: a */
    public static <T> T m128699a(Class<? extends Object> cls, Object obj, String str) throws NoSuchFieldException, SecurityException {
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
            if (cls == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return (T) declaredField.get(obj);
    }

    /* renamed from: a */
    public static void m128708a(Object obj, String str, Object obj2) {
        try {
            m128713b(obj, str, obj2);
        } catch (Exception e11) {
            Log.w("JavaCalls", "Meet exception when call setField '" + str + "' in " + obj + ", " + e11);
        }
    }

    /* renamed from: a */
    public static <T> T m128703a(Object obj, String str, Object... objArr) {
        try {
            return (T) m128712b(obj, str, objArr);
        } catch (Exception e11) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str + "' in " + obj + ", " + e11);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m128705a(String str, String str2, Object... objArr) {
        try {
            return (T) m128701a(C32106r.m130597a(null, str), str2, objArr);
        } catch (Exception e11) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str + ", " + e11);
            return null;
        }
    }

    /* renamed from: a */
    private static Method m128706a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method methodM128707a = m128707a(cls.getDeclaredMethods(), str, clsArr);
        if (methodM128707a == null) {
            if (cls.getSuperclass() != null) {
                return m128706a((Class<?>) cls.getSuperclass(), str, clsArr);
            }
            throw new NoSuchMethodException();
        }
        methodM128707a.setAccessible(true);
        return methodM128707a;
    }

    /* renamed from: a */
    private static Method m128707a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str != null) {
            for (Method method : methodArr) {
                if (method.getName().equals(str) && m128709a(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        }
        throw new NullPointerException("Method name must not be null.");
    }

    /* renamed from: a */
    private static boolean m128709a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < clsArr.length; i11++) {
            Class<?> cls = clsArr2[i11];
            if (cls != null && !clsArr[i11].isAssignableFrom(cls)) {
                Map<Class<?>, Class<?>> map = f122005a;
                if (!map.containsKey(clsArr[i11]) || !map.get(clsArr[i11]).equals(map.get(clsArr2[i11]))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public static <T> T m128701a(Class<?> cls, String str, Object... objArr) {
        return (T) m128706a(cls, str, m128710a(objArr)).invoke(null, m128711a(objArr));
    }

    /* renamed from: a */
    private static Class<?>[] m128710a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj != null && (obj instanceof a)) {
                clsArr[i11] = ((a) obj).f122006a;
            } else {
                clsArr[i11] = obj == null ? null : obj.getClass();
            }
        }
        return clsArr;
    }

    /* renamed from: a */
    private static Object[] m128711a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj != null && (obj instanceof a)) {
                objArr2[i11] = ((a) obj).f122007a;
            } else {
                objArr2[i11] = obj;
            }
        }
        return objArr2;
    }
}
