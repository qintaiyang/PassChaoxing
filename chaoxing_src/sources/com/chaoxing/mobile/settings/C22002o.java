package com.chaoxing.mobile.settings;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22002o {

    /* renamed from: a */
    public static volatile C22002o f81241a;

    /* renamed from: a */
    public static C22002o m87784a() {
        if (f81241a == null) {
            f81241a = new C22002o();
        }
        return f81241a;
    }

    /* renamed from: b */
    public int m87786b(Context context) {
        return ((UiModeManager) context.getSystemService("uimode")).getNightMode();
    }

    /* renamed from: c */
    public boolean m87787c(Context context) {
        int i11 = SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).getInt(C16961r.f60309n, -1);
        if (i11 == -1) {
            i11 = 0;
        }
        return i11 == 1;
    }

    /* renamed from: d */
    public boolean m87788d(Context context) {
        int i11 = SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).getInt(C16961r.f60310o, -1);
        if (i11 == -1) {
            i11 = 0;
        }
        return i11 == 1;
    }

    /* renamed from: h */
    public void m87791h(Context context, boolean z11) {
        SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).edit().putInt(C16961r.f60309n, z11 ? 1 : 0).apply();
    }

    /* renamed from: i */
    public void m87792i(Context context, boolean z11) {
        SharedPreferencesC32779b.m133260k(context, C16961r.f60300e).edit().putInt(C16961r.f60310o, z11 ? 1 : 0).apply();
    }

    /* renamed from: g */
    public static void m87785g() {
        C8104e.m30969l().m30978k();
        Intent intent = new Intent(C8104e.m30969l().m30979m(), (Class<?>) MainTabActivity.class);
        intent.setFlags(268468224);
        C8104e.m30969l().m30979m().startActivity(intent);
    }

    /* renamed from: e */
    public boolean m87789e(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m87790f(Context context) {
        if ((m87787c(context) && m87789e(context)) || m87788d(context)) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public int m87793j(Context context) {
        try {
            return context.getResources().getConfiguration().uiMode & 48;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }
}
