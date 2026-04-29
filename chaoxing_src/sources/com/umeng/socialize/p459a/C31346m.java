package com.umeng.socialize.p459a;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31346m {
    /* renamed from: a */
    public static Method m127026a(String str, String str2, Class<?>... clsArr) {
        Class<?> clsM127019a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM127019a = m127019a(str)) == null) {
            return null;
        }
        try {
            return clsM127019a.getDeclaredMethod(str2, clsArr);
        } catch (Throwable th2) {
            C31348o.m127039d("", "getMethod failed, cls:", str, " method:", str2, " msg:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m127024a(Method method, Object obj, Object[] objArr) {
        if (method == null) {
            return null;
        }
        try {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method.invoke(obj, objArr);
        } catch (Throwable th2) {
            C31348o.m127039d("", "invoke failed:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m127021a(String str, String str2, Class<?>[] clsArr, Object obj, Object[] objArr) {
        Method methodM127026a = m127026a(str, str2, clsArr);
        if (methodM127026a != null) {
            return m127024a(methodM127026a, obj, objArr);
        }
        return null;
    }

    /* renamed from: a */
    public static Field m127025a(String str, String str2) {
        Class<?> clsM127019a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM127019a = m127019a(str)) == null) {
            return null;
        }
        try {
            return clsM127019a.getField(str2);
        } catch (Throwable th2) {
            C31348o.m127039d("", "getFiled failed, cls:", str, " filed:", str2, " msg:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m127020a(String str, String str2, Object obj) {
        return m127023a(m127025a(str, str2), obj);
    }

    /* renamed from: a */
    public static Object m127023a(Field field, Object obj) {
        if (field == null) {
            return null;
        }
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (Throwable th2) {
            C31348o.m127039d("", "getFiledValue failed:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m127022a(String str, Class<?>[] clsArr, Object[] objArr) {
        Class<?> clsM127019a = m127019a(str);
        if (clsM127019a == null) {
            return null;
        }
        try {
            return clsM127019a.getConstructor(clsArr).newInstance(objArr);
        } catch (Throwable th2) {
            C31348o.m127039d("", "newInstance failed, cls:", str, " msg:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m127019a(String str) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = C31346m.class.getClassLoader();
        }
        try {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Throwable unused) {
                return Class.forName(str, true, C31346m.class.getClassLoader());
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
