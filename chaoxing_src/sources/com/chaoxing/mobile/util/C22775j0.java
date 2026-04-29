package com.chaoxing.mobile.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22775j0 {

    /* renamed from: a */
    public static final String f84151a = "share_common_data";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.j0$a */
    public static class a {

        /* renamed from: a */
        public static final Method f84152a = m91375b();

        /* renamed from: b */
        public static Method m91375b() {
            try {
                return SharedPreferences.Editor.class.getMethod("apply", null);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }

        /* renamed from: a */
        public static void m91374a(SharedPreferences.Editor editor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                Method method = f84152a;
                if (method != null) {
                    method.invoke(editor, null);
                    return;
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
            editor.commit();
        }
    }

    /* renamed from: e */
    public static Object m91366e(Context context, String key, Object defaultObject) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return null;
        }
        try {
            sharedPreferences = context.getSharedPreferences(f84151a, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (defaultObject instanceof String) {
            return sharedPreferences.getString(key, (String) defaultObject);
        }
        if (defaultObject instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(key, ((Integer) defaultObject).intValue()));
        }
        if (defaultObject instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(key, ((Boolean) defaultObject).booleanValue()));
        }
        if (defaultObject instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(key, ((Float) defaultObject).floatValue()));
        }
        if (defaultObject instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(key, ((Long) defaultObject).longValue()));
        }
        return null;
    }

    /* renamed from: a */
    public static void m91362a(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f84151a, 0).edit();
        editorEdit.clear();
        a.m91374a(editorEdit);
    }

    /* renamed from: b */
    public static boolean m91363b(Context context, String key) {
        return context.getSharedPreferences(f84151a, 0).contains(key);
    }

    /* renamed from: c */
    public static int m91364c(Context context, String key, int defaultValue) {
        return context != null ? context.getSharedPreferences(f84151a, 0).getInt(key, defaultValue) : defaultValue;
    }

    /* renamed from: d */
    public static long m91365d(Context context, String key, long defaultValue) {
        return context != null ? context.getSharedPreferences(f84151a, 0).getLong(key, defaultValue) : defaultValue;
    }

    /* renamed from: f */
    public static String m91367f(Context context, String key, String defaultValue) {
        return context != null ? context.getSharedPreferences(f84151a, 0).getString(key, defaultValue) : defaultValue;
    }

    /* renamed from: g */
    public static Map<String, ?> m91368g(Context context) {
        return context.getSharedPreferences(f84151a, 0).getAll();
    }

    /* renamed from: h */
    public static void m91369h(Context context, String key, int value) {
        if (context != null) {
            context.getSharedPreferences(f84151a, 0).edit().putInt(key, value).commit();
        }
    }

    /* renamed from: i */
    public static void m91370i(Context context, String key, Object object) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f84151a, 0).edit();
        if (object == null) {
            editorEdit.remove(key);
        } else if (object instanceof String) {
            editorEdit.putString(key, (String) object);
        } else if (object instanceof Integer) {
            editorEdit.putInt(key, ((Integer) object).intValue());
        } else if (object instanceof Boolean) {
            editorEdit.putBoolean(key, ((Boolean) object).booleanValue());
        } else if (object instanceof Float) {
            editorEdit.putFloat(key, ((Float) object).floatValue());
        } else if (object instanceof Long) {
            editorEdit.putLong(key, ((Long) object).longValue());
        } else {
            editorEdit.putString(key, object.toString());
        }
        a.m91374a(editorEdit);
    }

    /* renamed from: j */
    public static void m91371j(Context context, String key, String value) {
        if (context != null) {
            context.getSharedPreferences(f84151a, 0).edit().putString(key, value).commit();
        }
    }

    /* renamed from: k */
    public static void m91372k(Context context, String key) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f84151a, 0).edit();
        editorEdit.remove(key);
        a.m91374a(editorEdit);
    }

    /* renamed from: l */
    public static void m91373l(Context context, String key) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f84151a, 0).edit();
        editorEdit.remove(key);
        editorEdit.commit();
    }
}
