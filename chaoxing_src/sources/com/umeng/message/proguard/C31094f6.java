package com.umeng.message.proguard;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31094f6 {

    /* renamed from: b */
    public static volatile C31094f6 f119901b;

    /* renamed from: a */
    public final SharedPreferences f119902a = AbstractC31236s5.m126817a().getSharedPreferences("um_push_union", 0);

    /* renamed from: a */
    public final void m126726a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f119902a.edit().putString(str, str2).apply();
    }

    /* renamed from: b */
    public static C31094f6 m126724b() {
        if (f119901b == null) {
            synchronized (C31094f6.class) {
                try {
                    if (f119901b == null) {
                        f119901b = new C31094f6();
                    }
                } finally {
                }
            }
        }
        return f119901b;
    }

    /* renamed from: a */
    public final void m126725a() {
        this.f119902a.edit().clear().apply();
    }
}
