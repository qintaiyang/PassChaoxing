package com.baidu.location.p102b;

import android.os.Bundle;

/* renamed from: com.baidu.location.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4155f {

    /* renamed from: a */
    private static Object f9101a = new Object();

    /* renamed from: b */
    private static C4155f f9102b;

    /* renamed from: c */
    private int f9103c = -1;

    /* renamed from: a */
    public static C4155f m9651a() {
        C4155f c4155f;
        synchronized (f9101a) {
            try {
                if (f9102b == null) {
                    f9102b = new C4155f();
                }
                c4155f = f9102b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4155f;
    }

    /* renamed from: b */
    public void m9653b() {
        this.f9103c = -1;
    }

    /* renamed from: a */
    public void m9652a(int i9, int i10, String str) {
        if (i10 != this.f9103c) {
            this.f9103c = i10;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i9);
            bundle.putInt("diagtype", i10);
            bundle.putByteArray("diagmessage", str.getBytes());
            C4147b.m9579a().m9586a(bundle, 303);
        }
    }
}
