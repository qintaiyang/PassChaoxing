package com.chaoxing.beacon;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.beacon.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6526a {

    /* renamed from: b */
    public static C6526a f20077b;

    /* renamed from: a */
    public final BluetoothScanner f20078a;

    /* renamed from: a */
    public static C6526a m23665a(Context context) {
        if (f20077b == null) {
            synchronized (C6526a.class) {
                try {
                    if (f20077b == null) {
                        f20077b = new C6526a(context);
                    }
                } finally {
                }
            }
        }
        return f20077b;
    }

    /* renamed from: b */
    public void m23666b() {
        this.f20078a.m23660y();
        this.f20078a.m23652q();
        f20077b = null;
    }

    /* renamed from: c */
    public void m23667c(String str, InterfaceC6534i interfaceC6534i) {
        this.f20078a.m23659x(str, interfaceC6534i);
    }

    public C6526a(Context context) {
        this.f20078a = new BluetoothScanner(context);
    }
}
