package com.xiaomi.push;

import com.xiaomi.push.C32080hw;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ht */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32077ht {

    /* renamed from: a */
    private final AbstractC32085ia f123733a;

    /* renamed from: a */
    private final C32094ij f123734a;

    public C32077ht() {
        this(new C32080hw.a());
    }

    public C32077ht(InterfaceC32087ic interfaceC32087ic) {
        C32094ij c32094ij = new C32094ij();
        this.f123734a = c32094ij;
        this.f123733a = interfaceC32087ic.mo130508a(c32094ij);
    }

    /* renamed from: a */
    public void m130468a(InterfaceC32074hq interfaceC32074hq, byte[] bArr) {
        try {
            this.f123734a.m130547a(bArr);
            interfaceC32074hq.mo129487a(this.f123733a);
        } finally {
            this.f123733a.m130540k();
        }
    }
}
