package com.baidu.location.p135b;

import android.os.Bundle;

/* renamed from: com.baidu.location.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4681f {

    /* renamed from: a */
    private static Object f10828a = new Object();

    /* renamed from: b */
    private static C4681f f10829b;

    /* renamed from: c */
    private int f10830c = -1;

    /* renamed from: a */
    public static C4681f m12932a() {
        C4681f c4681f;
        synchronized (f10828a) {
            try {
                if (f10829b == null) {
                    f10829b = new C4681f();
                }
                c4681f = f10829b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4681f;
    }

    /* renamed from: b */
    public void m12934b() {
        this.f10830c = -1;
    }

    /* renamed from: a */
    public void m12933a(int i11, int i12, String str) {
        if (i12 != this.f10830c) {
            this.f10830c = i12;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i11);
            bundle.putInt("diagtype", i12);
            bundle.putByteArray("diagmessage", str.getBytes());
            C4673b.m12860a().m12867a(bundle, 303);
        }
    }
}
