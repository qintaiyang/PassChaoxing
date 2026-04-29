package com.baidu.p121b.p124c.p128d;

import java.math.BigInteger;

/* renamed from: com.baidu.b.c.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4611e implements InterfaceC4610d {

    /* renamed from: a */
    private BigInteger f10129a;

    /* renamed from: b */
    private BigInteger f10130b;

    @Override // com.baidu.p121b.p124c.p128d.InterfaceC4610d
    /* renamed from: a */
    public BigInteger mo12532a() {
        return this.f10129a;
    }

    @Override // com.baidu.p121b.p124c.p128d.InterfaceC4610d
    /* renamed from: b */
    public BigInteger mo12533b() {
        return this.f10130b;
    }

    public C4611e(byte[] bArr, byte[] bArr2) {
        this.f10129a = new BigInteger(bArr);
        this.f10130b = new BigInteger(bArr2);
    }
}
