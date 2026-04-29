package com.baidu.mshield.p148x6.p149b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4579a {

    /* renamed from: a */
    public SharedPreferences f12732a;

    /* renamed from: a */
    public String m12478a(String str) {
        return this.f12732a.getString(str, "");
    }

    public C4579a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f12732a = sharedPreferences;
            sharedPreferences.edit();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }
}
