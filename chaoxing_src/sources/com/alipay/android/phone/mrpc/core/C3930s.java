package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3930s {

    /* renamed from: a */
    public static Boolean f7853a;

    /* renamed from: a */
    public static final boolean m8579a(Context context) {
        Boolean bool = f7853a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            boolean z9 = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0;
            f7853a = Boolean.valueOf(z9);
            return z9;
        } catch (Exception unused) {
            return false;
        }
    }
}
