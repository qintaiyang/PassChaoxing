package com.chaoxing.mobile.activity;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import p011aa.C0117a;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.activity.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8251b {

    /* renamed from: a */
    public static final String f26961a = "splash_promotion_data";

    /* renamed from: a */
    public static PromotionData m31637a(@NonNull Context context) {
        boolean zM98012c0 = AccountManager.m97946E().m98012c0();
        String str = f26961a;
        if (!zM98012c0) {
            str = AccountManager.m97946E().m97969F().getFid() + "_" + f26961a;
        }
        String string = SharedPreferencesC32779b.m133260k(context, context.getPackageName()).getString(str, null);
        if (!C0117a.m582d(string)) {
            Result result = new Result();
            result.setRawData(string);
            DataParser.parseObject(context, result, PromotionData.class);
            if (result.getStatus() == 1) {
                return (PromotionData) result.getData();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m31638b(@NonNull Context context, String config) {
        boolean zM98012c0 = AccountManager.m97946E().m98012c0();
        String str = f26961a;
        if (!zM98012c0) {
            str = AccountManager.m97946E().m97969F().getFid() + "_" + f26961a;
        }
        SharedPreferencesC32779b.m133260k(context, context.getPackageName()).edit().putString(str, config).apply();
    }
}
