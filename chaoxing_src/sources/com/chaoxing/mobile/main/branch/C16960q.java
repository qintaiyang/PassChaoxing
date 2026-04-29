package com.chaoxing.mobile.main.branch;

import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16960q {

    /* renamed from: a */
    public static C16960q f60295a;

    /* renamed from: a */
    public static C16960q m65651a() {
        if (f60295a == null) {
            f60295a = new C16960q();
        }
        return f60295a;
    }

    /* renamed from: b */
    public boolean m65652b(Context context) {
        return C16961r.m65659b(context, C16961r.f60306k) == 1;
    }

    /* renamed from: e */
    public void m65655e(Context context, boolean z11) {
        C16961r.m65663f(context, C16961r.f60306k, z11 ? 1 : 0);
    }

    /* renamed from: c */
    public boolean m65653c(Context context) {
        int i11 = SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).getInt(AccountManager.m97946E().m97969F().getPuid() + "_" + C16961r.f60307l, -1);
        if (i11 == -1) {
            i11 = 0;
        }
        if (i11 != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public boolean m65654d(Context context) {
        int i11 = SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).getInt(AccountManager.m97946E().m97969F().getPuid() + "_" + C16961r.f60308m, -1);
        if (i11 == -1) {
            i11 = 0;
        }
        if (i11 != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public void m65656f(Context context, boolean z11) {
        SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).edit().putInt(AccountManager.m97946E().m97969F().getPuid() + "_" + C16961r.f60307l, z11 ? 1 : 0).apply();
    }

    /* renamed from: g */
    public void m65657g(Context context, boolean z11) {
        SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).edit().putInt(AccountManager.m97946E().m97969F().getPuid() + "_" + C16961r.f60308m, z11 ? 1 : 0).apply();
    }
}
