package com.chaoxing.mobile.live;

import android.content.Context;
import android.os.SystemClock;
import com.chaoxing.study.account.AccountManager;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.a4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C16604a4 {

    /* renamed from: a */
    public static final String f59298a = "live_replay_jump_time_";

    /* renamed from: b */
    public static final String f59299b = "live_replay_insert_time_";

    /* renamed from: b */
    public static String m64561b() {
        return "sp_live_replay_jump_time_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: a */
    public static long m64560a(Context context, String liveId) {
        return C33967m.m137206m(context, m64561b(), f59298a + liveId, 0L);
    }

    /* renamed from: c */
    public static boolean m64562c(Context context, String liveId) {
        if (SystemClock.elapsedRealtime() - C33967m.m137206m(context, m64561b(), f59299b + liveId, 0L) > 360000) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static void m64563d(Context context, String liveId, long time) {
        C33967m.m137218y(context, m64561b(), f59298a + liveId, time);
        C33967m.m137218y(context, m64561b(), f59299b + liveId, SystemClock.elapsedRealtime());
    }
}
