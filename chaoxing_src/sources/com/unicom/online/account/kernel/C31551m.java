package com.unicom.online.account.kernel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

@SuppressLint({"ApplySharedPref"})
/* renamed from: com.unicom.online.account.kernel.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31551m {
    /* renamed from: a */
    public static String m127471a(Context context, String str) {
        try {
            return context.getSharedPreferences("cuAuthCacheName", 0).getString(str, "");
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static void m127472a(Context context, String str, Long l11) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("cuAuthCacheName", 0).edit();
            editorEdit.putLong(str, l11.longValue());
            editorEdit.commit();
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
        }
    }

    /* renamed from: b */
    public static Long m127474b(Context context, String str) {
        long j11 = 0;
        try {
            j11 = context.getSharedPreferences("cuAuthCacheName", 0).getLong(str, 0L);
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
        }
        return Long.valueOf(j11);
    }

    /* renamed from: c */
    public static void m127475c(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("cuAuthCacheName", 0).edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    /* renamed from: d */
    public static void m127476d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cuAuthCacheName", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str2 : sharedPreferences.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    /* renamed from: a */
    public static boolean m127473a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("cuAuthCacheName", 0).edit();
            editorEdit.putString(str, str2);
            return editorEdit.commit();
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
            return false;
        }
    }
}
