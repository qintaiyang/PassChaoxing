package com.baidu.p088b.p091c.p092a;

import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
abstract class AbstractC4072f {

    /* renamed from: b */
    final C4068b f8375b;

    /* renamed from: c */
    final int f8376c;

    /* renamed from: d */
    byte[] f8377d;

    /* renamed from: a */
    public abstract void mo9200a();

    /* renamed from: a */
    public abstract void mo9201a(boolean z9, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException;

    /* renamed from: a */
    public abstract void mo9202a(byte[] bArr, int i9, int i10, byte[] bArr2, int i11);

    /* renamed from: b */
    public abstract void mo9203b();

    /* renamed from: b */
    public abstract void mo9204b(byte[] bArr, int i9, int i10, byte[] bArr2, int i11);

    /* renamed from: c */
    public abstract void mo9205c();

    /* renamed from: c */
    public void m9211c(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) {
        mo9202a(bArr, i9, i10, bArr2, i11);
    }

    public AbstractC4072f(C4068b c4068b) {
        this.f8375b = c4068b;
        this.f8376c = c4068b.m9193a();
    }

    /* renamed from: d */
    public void m9212d(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) {
        mo9204b(bArr, i9, i10, bArr2, i11);
    }
}
