package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.xiaomi.push.C32218x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ap */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32162ap {

    /* renamed from: a */
    private static C32162ap f124050a;

    /* renamed from: a */
    private int f124051a = 0;

    /* renamed from: a */
    private Context f124052a;

    /* renamed from: a */
    public static C32162ap m130867a(Context context) {
        if (f124050a == null) {
            f124050a = new C32162ap(context);
        }
        return f124050a;
    }

    private C32162ap(Context context) {
        this.f124052a = context.getApplicationContext();
    }

    /* renamed from: a */
    public boolean m130870a() {
        String str = C32218x.f124258a;
        return str.contains("xmsf") || str.contains("xiaomi") || str.contains("miui");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public int m130868a() {
        int i11 = this.f124051a;
        if (i11 != 0) {
            return i11;
        }
        try {
            this.f124051a = Settings.Global.getInt(this.f124052a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f124051a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Uri m130869a() {
        return Settings.Global.getUriFor("device_provisioned");
    }
}
