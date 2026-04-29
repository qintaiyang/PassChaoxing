package com.chaoxing.mobile.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20730r {

    /* renamed from: a */
    public static final String f76145a = "push_shared_data";

    /* renamed from: b */
    public static final String f76146b = "token";

    /* renamed from: c */
    public static final String f76147c = "token_Time";

    /* renamed from: d */
    public static final String f76148d = "add_client_state";

    /* renamed from: e */
    public static final String f76149e = "cancel_client_state";

    /* renamed from: f */
    public static final String f76150f = "first_add_client_state";

    /* renamed from: g */
    public static final String f76151g = "accept_push_msg";

    /* renamed from: a */
    public static void m82008a(Context con) {
        SharedPreferences.Editor editorEdit = con.getSharedPreferences(f76145a, 0).edit();
        editorEdit.putString(f76147c, "");
        editorEdit.commit();
    }

    /* renamed from: b */
    public static boolean m82009b(Context con, String key) {
        return con.getSharedPreferences(f76145a, 0).getBoolean(key, true);
    }

    /* renamed from: c */
    public static int m82010c(Context con, String key) {
        return con.getSharedPreferences(f76145a, 0).getInt(key, 0);
    }

    /* renamed from: d */
    public static String m82011d(Context con, String key) {
        return con.getSharedPreferences(f76145a, 0).getString(key, "");
    }

    /* renamed from: e */
    public static boolean m82012e(Context con) {
        return !TextUtils.isEmpty(m82011d(con, "token"));
    }

    /* renamed from: f */
    public static boolean m82013f(String tableTime, Integer hour) throws Exception {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-M-d HH:mm:ss");
        long time = simpleDateFormat.parse(simpleDateFormat.format(new Date(System.currentTimeMillis()))).getTime() - simpleDateFormat.parse(tableTime).getTime();
        return time >= 0 && (((double) time) * 1.0d) / 3600000.0d <= 24.0d;
    }

    /* renamed from: g */
    public static void m82014g(Context con, String key, boolean value) {
        SharedPreferences.Editor editorEdit = con.getSharedPreferences(f76145a, 0).edit();
        editorEdit.putBoolean(key, value);
        editorEdit.commit();
    }

    /* renamed from: h */
    public static void m82015h(Context con) {
        String str = new SimpleDateFormat("yyyy-M-d HH:mm:ss").format(new Date(System.currentTimeMillis()));
        SharedPreferences.Editor editorEdit = con.getSharedPreferences(f76145a, 0).edit();
        editorEdit.putString(f76147c, str);
        editorEdit.commit();
    }

    /* renamed from: i */
    public static void m82016i(Context con, String token) {
        SharedPreferences.Editor editorEdit = con.getSharedPreferences(f76145a, 0).edit();
        editorEdit.putString("token", token);
        editorEdit.commit();
    }

    /* renamed from: j */
    public static void m82017j(Context con, String key, int value) {
        SharedPreferences.Editor editorEdit = con.getSharedPreferences(f76145a, 0).edit();
        editorEdit.putInt(key, value);
        editorEdit.commit();
    }
}
