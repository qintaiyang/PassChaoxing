package com.fanzhou.util;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26102h {

    /* renamed from: a */
    public static final String f100215a = "login_current_user";

    /* renamed from: b */
    public static final String f100216b = "login_current_user_id";

    /* renamed from: c */
    public static String m106629c(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f100215a, 0).getString(f100216b, null);
    }

    /* renamed from: a */
    public static void m106627a(Context context, String uid) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences(f100215a, 0).edit().putString(f100216b, uid).commit();
    }

    /* renamed from: b */
    public static void m106628b(Context context) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences(f100215a, 0).edit().clear().commit();
    }
}
