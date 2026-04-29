package com.chaoxing.mobile.study.home.mainpage2;

import android.app.Application;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.AccountManager;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22462n {

    /* renamed from: a */
    public static final String f82821a = "cx_home_record";

    /* renamed from: b */
    public static final String f82822b = "recommend_last_value";

    /* renamed from: c */
    public static final String f82823c = "common_record_mode";

    /* renamed from: a */
    public static int m89616a() {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return SharedPreferencesC32779b.m133260k(applicationM30979m, f82821a).getInt("common_record_mode_" + puid, 1);
    }

    /* renamed from: b */
    public static String m89617b() {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return SharedPreferencesC32779b.m133260k(applicationM30979m, f82821a).getString("recommend_last_value_" + puid, null);
    }

    /* renamed from: c */
    public static void m89618c(int mode) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SharedPreferencesC32779b.m133260k(applicationM30979m, f82821a).edit().putInt("common_record_mode_" + puid, mode).apply();
    }

    /* renamed from: d */
    public static void m89619d(String lastValue) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SharedPreferencesC32779b.m133260k(applicationM30979m, f82821a).edit().putString("recommend_last_value_" + puid, lastValue).apply();
    }
}
