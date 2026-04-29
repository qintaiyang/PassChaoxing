package com.ksyun.media.player.p330e;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28266a {

    /* renamed from: a */
    public static final String f106657a = "ksy_white_list";

    /* renamed from: b */
    public static final String f106658b = "ksy_support_h264";

    /* renamed from: c */
    public static final String f106659c = "ksy_support_h265";

    /* renamed from: d */
    public static final String f106660d = "ksy_264_name";

    /* renamed from: e */
    public static final String f106661e = "ksy_265_name";

    /* renamed from: f */
    public static final String f106662f = "ksy_interval";

    /* renamed from: g */
    public static final String f106663g = "ksy_update";

    /* renamed from: a */
    public static boolean m113644a(Context context, String str, boolean z11) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences(f106657a, 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean(str, z11);
    }

    /* renamed from: b */
    public static void m113647b(Context context, String str, boolean z11) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f106657a, 0).edit();
        editorEdit.putBoolean(str, z11);
        editorEdit.commit();
    }

    /* renamed from: a */
    public static long m113642a(Context context, String str, long j11) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences(f106657a, 0)) == null) {
            return -1L;
        }
        return sharedPreferences.getLong(str, j11);
    }

    /* renamed from: a */
    public static String m113643a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences(f106657a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(str, str2);
    }

    /* renamed from: b */
    public static void m113645b(Context context, String str, long j11) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f106657a, 0).edit();
        editorEdit.putLong(str, j11);
        editorEdit.commit();
    }

    /* renamed from: b */
    public static void m113646b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f106657a, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
