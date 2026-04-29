package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.os.SystemClock;
import com.chaoxing.study.account.AccountManager;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C21748r1 {

    /* renamed from: a */
    public static final String f80240a = "rk_live_replay_jump_time_";

    /* renamed from: b */
    public static final String f80241b = "rk_live_replay_insert_time_";

    /* renamed from: b */
    public static String m86066b() {
        return "rk_sp_live_replay_jump_time_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: a */
    public static long m86065a(Context context, String liveId) {
        return C33967m.m137206m(context, m86066b(), f80240a + liveId, 0L);
    }

    /* renamed from: c */
    public static boolean m86067c(Context context, String liveId) {
        if (SystemClock.elapsedRealtime() - C33967m.m137206m(context, m86066b(), f80241b + liveId, 0L) > 360000) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static void m86068d(Context context, String liveId, long time) {
        C33967m.m137218y(context, m86066b(), f80240a + liveId, time);
        C33967m.m137218y(context, m86066b(), f80241b + liveId, SystemClock.elapsedRealtime());
    }
}
