package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.mobile.intelligentclassroomfeitu.DemoApplication;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16268e {

    /* renamed from: a */
    public static SharedPreferences f58209a = null;

    /* renamed from: b */
    public static final String f58210b = "TouPingTransmit";

    /* renamed from: b */
    public static int m62943b(String key) {
        return ((Integer) m62945d(key, 0)).intValue();
    }

    /* renamed from: a */
    public static boolean m62942a(String key) {
        return ((Boolean) m62945d(key, Boolean.FALSE)).booleanValue();
    }

    /* renamed from: f */
    public static SharedPreferences m62947f(Context ctx) {
        if (f58209a == null) {
            f58209a = ctx.getApplicationContext().getSharedPreferences("TouPingTransmit", 0);
        }
        return f58209a;
    }

    /* renamed from: c */
    public static <T> T m62944c(Context context, String str, T t11) {
        Class<?> cls;
        T t12;
        String string = m62947f(context).getString(str, t11 + "");
        if (t11 != null) {
            cls = t11.getClass();
        } else {
            cls = String.class;
        }
        if (t11 instanceof String) {
            t12 = (T) cls.cast(string);
        } else if (t11 instanceof Boolean) {
            t12 = (T) cls.cast(Boolean.valueOf(Boolean.parseBoolean(string)));
        } else if (t11 instanceof Integer) {
            t12 = (T) cls.cast(Integer.valueOf(Integer.parseInt(string)));
        } else if (t11 instanceof Double) {
            t12 = (T) cls.cast(Double.valueOf(Double.parseDouble(string)));
        } else if (t11 instanceof Float) {
            t12 = (T) cls.cast(Float.valueOf(Float.parseFloat(string)));
        } else if (t11 instanceof Long) {
            t12 = (T) cls.cast(Long.valueOf(Long.parseLong(string)));
        } else {
            t12 = null;
        }
        return t12 != null ? t12 : t11;
    }

    /* renamed from: d */
    public static <T> T m62945d(String str, T t11) {
        return (T) m62944c(DemoApplication.m62543a().getApplicationContext(), str, t11);
    }

    /* renamed from: e */
    public static String m62946e(String key) {
        return m62947f(DemoApplication.m62543a().getApplicationContext()).getString(key, "");
    }

    /* renamed from: g */
    public static void m62948g(Context ctx, String key, Object object) {
        SharedPreferences.Editor editorEdit = m62947f(ctx).edit();
        editorEdit.putString(key, "" + object);
        editorEdit.commit();
    }

    /* renamed from: h */
    public static void m62949h(String key, Object object) {
        m62948g(DemoApplication.m62543a().getApplicationContext(), key, object);
    }
}
