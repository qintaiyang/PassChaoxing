package com.baidu.p088b.p091c.p095d;

import java.math.BigInteger;

/* renamed from: com.baidu.b.c.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4085e implements InterfaceC4084d {

    /* renamed from: a */
    private BigInteger f8402a;

    /* renamed from: b */
    private BigInteger f8403b;

    @Override // com.baidu.p088b.p091c.p095d.InterfaceC4084d
    /* renamed from: a */
    public BigInteger mo9251a() {
        return this.f8402a;
    }

    @Override // com.baidu.p088b.p091c.p095d.InterfaceC4084d
    /* renamed from: b */
    public BigInteger mo9252b() {
        return this.f8403b;
    }

    public C4085e(byte[] bArr, byte[] bArr2) {
        this.f8402a = new BigInteger(bArr);
        this.f8403b = new BigInteger(bArr2);
    }
}
