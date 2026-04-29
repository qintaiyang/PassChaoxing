package com.umeng.commonsdk.internal;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30902b {

    /* renamed from: b */
    private static C30902b f119058b;

    /* renamed from: a */
    private Context f119059a;

    /* renamed from: c */
    private C30903c f119060c;

    /* renamed from: a */
    public static synchronized C30902b m125986a(Context context) {
        try {
            if (f119058b == null) {
                f119058b = new C30902b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f119058b;
    }

    private C30902b(Context context) {
        this.f119059a = context;
        this.f119060c = new C30903c(context);
    }

    /* renamed from: a */
    public C30903c m125987a() {
        return this.f119060c;
    }
}
