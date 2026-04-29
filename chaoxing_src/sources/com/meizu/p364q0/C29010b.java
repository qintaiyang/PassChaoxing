package com.meizu.p364q0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.android.arouter.utils.C3734b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.q0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29010b {
    /* renamed from: a */
    public static String m116107a(Context context, String str) {
        return m116126d(context, "mz_push_preference", "push_alias_" + str);
    }

    /* renamed from: b */
    public static int m116117b(Context context, String str) {
        return m116135i(context, "mz_push_preference").getInt(str + ".notification_id", 0);
    }

    /* renamed from: c */
    public static int m116122c(Context context, String str) {
        return m116135i(context, "mz_push_preference").getInt(str + ".notification_push_task_id", 0);
    }

    /* renamed from: d */
    public static int m116125d(Context context, String str) {
        int iM116118b = m116118b(context, "mz_push_preference", str + ".message_seq") + 1;
        m116124c(context, str, iM116118b);
        DebugLogger.m115483e("mz_push_preference", "current messageSeq " + iM116118b);
        return iM116118b;
    }

    /* renamed from: e */
    public static boolean m116127e(Context context, String str) {
        return m116116a(context, "mz_push_preference", "switch_notification_message_" + str);
    }

    /* renamed from: f */
    public static String m116129f(Context context, String str) {
        return m116126d(context, "mz_push_preference", str + ".encryption_public_key");
    }

    /* renamed from: g */
    public static String m116131g(Context context, String str) {
        return m116126d(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID);
    }

    /* renamed from: h */
    public static int m116133h(Context context, String str) {
        return m116118b(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID_EXPIRE_TIME);
    }

    /* renamed from: i */
    private static SharedPreferences m116135i(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: j */
    public static void m116137j(Context context, String str, String str2) {
        m116113a(context, "mz_push_preference", "push_alias_" + str, str2);
    }

    /* renamed from: a */
    public static void m116108a(Context context, int i11, String str) {
        m116111a(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID_EXPIRE_TIME, i11);
    }

    /* renamed from: b */
    public static int m116118b(Context context, String str, String str2) {
        return m116135i(context, str).getInt(str2, 0);
    }

    /* renamed from: c */
    public static int m116123c(Context context, String str, String str2) {
        return m116118b(context, "mz_push_preference", str + C3734b.f7400h + str2);
    }

    /* renamed from: d */
    public static String m116126d(Context context, String str, String str2) {
        return m116135i(context, str).getString(str2, "");
    }

    /* renamed from: e */
    public static boolean m116128e(Context context, String str, String str2) {
        return m116135i(context, str).contains(str2);
    }

    /* renamed from: f */
    public static void m116130f(Context context, String str, String str2) {
        m116113a(context, "mz_push_preference", str + ".encryption_public_key", str2);
    }

    /* renamed from: g */
    public static void m116132g(Context context, String str, String str2) {
        m116113a(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str2 + "_" + PushConstants.KEY_PUSH_ID, str);
    }

    /* renamed from: h */
    public static boolean m116134h(Context context, String str, String str2) {
        return m116135i(context, str).edit().remove(str2).commit();
    }

    /* renamed from: i */
    public static boolean m116136i(Context context, String str, String str2) {
        return m116134h(context, "mz_push_preference", str + C3734b.f7400h + str2);
    }

    /* renamed from: j */
    public static boolean m116138j(Context context, String str) {
        return m116116a(context, "mz_push_preference", "switch_through_message_" + str);
    }

    /* renamed from: k */
    public static boolean m116139k(Context context, String str) {
        return m116128e(context, "mz_push_preference", "switch_notification_message_" + str);
    }

    /* renamed from: l */
    public static boolean m116140l(Context context, String str) {
        return m116128e(context, "mz_push_preference", "switch_through_message_" + str);
    }

    /* renamed from: a */
    public static void m116109a(Context context, String str, int i11) {
        m116111a(context, "mz_push_preference", str + ".notification_id", i11);
    }

    /* renamed from: b */
    public static void m116119b(Context context, String str, int i11) {
        m116111a(context, "mz_push_preference", str + ".notification_push_task_id", i11);
    }

    /* renamed from: c */
    public static void m116124c(Context context, String str, int i11) {
        m116111a(context, "mz_push_preference", str + ".message_seq", i11);
    }

    /* renamed from: a */
    public static void m116110a(Context context, String str, long j11) {
        m116112a(context, "mz_push_preference_new", str + ".ad_last_close_time", j11);
    }

    /* renamed from: b */
    public static void m116120b(Context context, String str, String str2, int i11) {
        m116111a(context, "mz_push_preference", str + C3734b.f7400h + str2, i11);
    }

    /* renamed from: a */
    public static void m116111a(Context context, String str, String str2, int i11) {
        m116135i(context, str).edit().putInt(str2, i11).apply();
    }

    /* renamed from: b */
    public static void m116121b(Context context, String str, boolean z11) {
        m116114a(context, "mz_push_preference", "switch_through_message_" + str, z11);
    }

    /* renamed from: a */
    public static void m116112a(Context context, String str, String str2, long j11) {
        m116135i(context, str).edit().putLong(str2, j11).apply();
    }

    /* renamed from: a */
    public static void m116113a(Context context, String str, String str2, String str3) {
        m116135i(context, str).edit().putString(str2, str3).apply();
    }

    /* renamed from: a */
    public static void m116114a(Context context, String str, String str2, boolean z11) {
        m116135i(context, str).edit().putBoolean(str2, z11).apply();
    }

    /* renamed from: a */
    public static void m116115a(Context context, String str, boolean z11) {
        m116114a(context, "mz_push_preference", "switch_notification_message_" + str, z11);
    }

    /* renamed from: a */
    public static boolean m116116a(Context context, String str, String str2) {
        return m116135i(context, str).getBoolean(str2, true);
    }
}
