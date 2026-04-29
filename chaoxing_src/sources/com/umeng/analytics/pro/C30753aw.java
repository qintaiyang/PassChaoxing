package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.aw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30753aw {
    /* renamed from: a */
    public static Method m125199a(String str, String str2, Class<?>... clsArr) {
        Class<?> clsM125192a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM125192a = m125192a(str)) == null) {
            return null;
        }
        try {
            return clsM125192a.getDeclaredMethod(str2, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m125197a(Method method, Object obj, Object[] objArr) {
        if (method == null) {
            return null;
        }
        try {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method.invoke(obj, objArr);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Object m125194a(String str, String str2, Class<?>[] clsArr, Object obj, Object[] objArr) {
        Method methodM125199a = m125199a(str, str2, clsArr);
        if (methodM125199a != null) {
            return m125197a(methodM125199a, obj, objArr);
        }
        return null;
    }

    /* renamed from: a */
    public static Field m125198a(String str, String str2) {
        Class<?> clsM125192a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM125192a = m125192a(str)) == null) {
            return null;
        }
        try {
            return clsM125192a.getField(str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m125193a(String str, String str2, Object obj) {
        return m125196a(m125198a(str, str2), obj);
    }

    /* renamed from: a */
    public static Object m125196a(Field field, Object obj) {
        if (field == null) {
            return null;
        }
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Object m125195a(String str, Class<?>[] clsArr, Object[] objArr) {
        Class<?> clsM125192a = m125192a(str);
        if (clsM125192a == null) {
            return null;
        }
        try {
            return clsM125192a.getConstructor(clsArr).newInstance(objArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m125192a(String str) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = C30753aw.class.getClassLoader();
        }
        try {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Throwable unused) {
                return Class.forName(str, true, C30753aw.class.getClassLoader());
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
