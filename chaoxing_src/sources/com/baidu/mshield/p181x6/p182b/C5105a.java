package com.baidu.mshield.p181x6.p182b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5105a {

    /* renamed from: a */
    public SharedPreferences f14459a;

    /* renamed from: a */
    public String m15759a(String str) {
        return this.f14459a.getString(str, "");
    }

    public C5105a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f14459a = sharedPreferences;
            sharedPreferences.edit();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }
}
