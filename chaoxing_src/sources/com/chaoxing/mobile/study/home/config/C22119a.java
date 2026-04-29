package com.chaoxing.mobile.study.home.config;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.study.home.config.bean.RecommendAdsData;
import com.chaoxing.study.account.AccountManager;
import p540e9.SharedPreferencesC32779b;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.config.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22119a {

    /* renamed from: a */
    public static final String f81589a = "sp_homepage_config";

    /* renamed from: b */
    public static final String f81590b = "ads";

    /* renamed from: b */
    public static String m88102b() {
        return "ads_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: a */
    public static RecommendAdsData m88101a(Context context) {
        if (AccountManager.m97946E().m98012c0()) {
            return null;
        }
        try {
            String string = SharedPreferencesC32779b.m133260k(context, f81589a).getString(m88102b(), null);
            if (!TextUtils.isEmpty(string)) {
                return (RecommendAdsData) C40262a.m163448a(string, RecommendAdsData.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: c */
    public static void m88103c(Context context, RecommendAdsData data) {
        if (!AccountManager.m97946E().m98012c0()) {
            try {
                SharedPreferencesC32779b.m133260k(context, f81589a).edit().putString(m88102b(), C40262a.m163454g(data)).apply();
            } catch (Exception unused) {
            }
        }
    }
}
