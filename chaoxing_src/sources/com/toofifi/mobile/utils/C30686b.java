package com.toofifi.mobile.utils;

import a30.ApplicationC0064a;
import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30686b {

    /* renamed from: a */
    public static SharedPreferences f117350a = null;

    /* renamed from: b */
    public static final String f117351b = "TouPingTransmit";

    /* renamed from: b */
    public static int m124453b(String str) {
        return ((Integer) m124455d(str, 0)).intValue();
    }

    /* renamed from: a */
    public static boolean m124452a(String str) {
        return ((Boolean) m124455d(str, Boolean.FALSE)).booleanValue();
    }

    /* renamed from: f */
    public static SharedPreferences m124457f(Context context) {
        if (f117350a == null) {
            f117350a = context.getApplicationContext().getSharedPreferences("TouPingTransmit", 0);
        }
        return f117350a;
    }

    /* renamed from: c */
    public static <T> T m124454c(Context context, String str, T t11) {
        Class<?> cls;
        T t12;
        String string = m124457f(context).getString(str, t11 + "");
        if (t11 != null) {
            cls = t11.getClass();
        } else {
            cls = String.class;
        }
        Object objValueOf = string;
        if (t11 instanceof String) {
            t12 = (T) cls.cast(objValueOf);
        } else {
            if (t11 instanceof Boolean) {
                objValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
            } else if (t11 instanceof Integer) {
                objValueOf = Integer.valueOf(Integer.parseInt(string));
            } else if (t11 instanceof Double) {
                objValueOf = Double.valueOf(Double.parseDouble(string));
            } else if (t11 instanceof Float) {
                objValueOf = Float.valueOf(Float.parseFloat(string));
            } else if (t11 instanceof Long) {
                objValueOf = Long.valueOf(Long.parseLong(string));
            } else {
                t12 = null;
            }
            t12 = (T) cls.cast(objValueOf);
        }
        return t12 != null ? t12 : t11;
    }

    /* renamed from: d */
    public static <T> T m124455d(String str, T t11) {
        return (T) m124454c(ApplicationC0064a.m247b().getApplicationContext(), str, t11);
    }

    /* renamed from: e */
    public static String m124456e(String str) {
        return m124457f(ApplicationC0064a.m247b().getApplicationContext()).getString(str, "");
    }

    /* renamed from: g */
    public static void m124458g(Context context, String str, Object obj) {
        SharedPreferences.Editor editorEdit = m124457f(context).edit();
        editorEdit.putString(str, "" + obj);
        editorEdit.commit();
    }

    /* renamed from: h */
    public static void m124459h(String str, Object obj) {
        m124458g(ApplicationC0064a.m247b().getApplicationContext(), str, obj);
    }
}
