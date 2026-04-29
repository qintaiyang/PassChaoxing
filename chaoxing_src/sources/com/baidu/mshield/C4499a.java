package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.sharedpreferences.C4535a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4499a {

    /* renamed from: a */
    public SharedPreferences f12539a;

    /* renamed from: b */
    public SharedPreferences.Editor f12540b;

    /* renamed from: a */
    public boolean m11967a() {
        return this.f12539a.getInt("cloud_sw", 0) == 1;
    }

    /* renamed from: a */
    public void m11966a(String str, int i9) {
        this.f12540b.putInt("wm_in_cco" + str, i9);
        this.f12540b.commit();
    }

    /* renamed from: b */
    public int m11968b() {
        return this.f12539a.getInt("wm_in_ma_cco", 3);
    }

    public C4499a(Context context) {
        try {
            SharedPreferences sharedPreferencesM12159c = C4535a.m12132a(context).m12159c("msgzpfc");
            this.f12539a = sharedPreferencesM12159c;
            this.f12540b = sharedPreferencesM12159c.edit();
        } catch (Throwable th) {
            C4510a.m12011c(th.getMessage());
        }
    }

    /* renamed from: a */
    public int m11965a(String str) {
        return this.f12539a.getInt("wm_in_cco" + str, 0);
    }
}
