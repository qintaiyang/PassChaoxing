package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.sharedpreferences.C5061a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5025a {

    /* renamed from: a */
    public SharedPreferences f14266a;

    /* renamed from: b */
    public SharedPreferences.Editor f14267b;

    /* renamed from: a */
    public boolean m15248a() {
        return this.f14266a.getInt("cloud_sw", 0) == 1;
    }

    /* renamed from: a */
    public void m15247a(String str, int i11) {
        this.f14267b.putInt("wm_in_cco" + str, i11);
        this.f14267b.commit();
    }

    /* renamed from: b */
    public int m15249b() {
        return this.f14266a.getInt("wm_in_ma_cco", 3);
    }

    public C5025a(Context context) {
        try {
            SharedPreferences sharedPreferencesM15440c = C5061a.m15413a(context).m15440c("msgzpfc");
            this.f14266a = sharedPreferencesM15440c;
            this.f14267b = sharedPreferencesM15440c.edit();
        } catch (Throwable th2) {
            C5036a.m15292c(th2.getMessage());
        }
    }

    /* renamed from: a */
    public int m15246a(String str) {
        return this.f14266a.getInt("wm_in_cco" + str, 0);
    }
}
