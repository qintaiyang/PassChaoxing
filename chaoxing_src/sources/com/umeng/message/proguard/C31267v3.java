package com.umeng.message.proguard;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31267v3 {

    /* renamed from: b */
    public static volatile C31267v3 f120297b;

    /* renamed from: a */
    public final SharedPreferences f120298a = AbstractC31313z5.m126914a().getSharedPreferences("umeng_push", 0);

    /* renamed from: a */
    public static C31267v3 m126842a() {
        if (f120297b == null) {
            synchronized (C31267v3.class) {
                try {
                    if (f120297b == null) {
                        f120297b = new C31267v3();
                    }
                } finally {
                }
            }
        }
        return f120297b;
    }

    /* renamed from: a */
    public final void m126845a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f120298a.edit().putString(str, str2).apply();
    }

    /* renamed from: a */
    public final int m126843a(String[] strArr) {
        if (strArr.length == 0) {
            return 0;
        }
        SharedPreferences.Editor editorEdit = this.f120298a.edit();
        int i11 = 0;
        for (String str : strArr) {
            if (this.f120298a.contains(str)) {
                editorEdit.remove(str);
                i11++;
            }
        }
        if (i11 > 0) {
            editorEdit.apply();
        }
        return i11;
    }

    /* renamed from: a */
    public final void m126844a(String str) {
        if (this.f120298a.contains(str)) {
            this.f120298a.edit().remove(str).apply();
        }
    }
}
