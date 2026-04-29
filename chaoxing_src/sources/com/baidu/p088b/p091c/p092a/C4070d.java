package com.baidu.p088b.p091c.p092a;

import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4070d extends AbstractC4072f {

    /* renamed from: a */
    protected byte[] f8362a;

    /* renamed from: e */
    private byte[] f8363e;

    /* renamed from: f */
    private byte[] f8364f;

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: a */
    public void mo9200a() {
        System.arraycopy(this.f8377d, 0, this.f8362a, 0, this.f8376c);
    }

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: b */
    public void mo9203b() {
        if (this.f8364f == null) {
            this.f8364f = new byte[this.f8376c];
        }
        System.arraycopy(this.f8362a, 0, this.f8364f, 0, this.f8376c);
    }

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: a */
    public void mo9201a(boolean z9, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        if (bArr == null || bArr2 == null || bArr2.length != this.f8376c) {
            throw new InvalidKeyException("Internal error");
        }
        this.f8377d = bArr2;
        mo9200a();
        this.f8375b.m9194a(z9, str, bArr);
    }

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: b */
    public void mo9204b(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = i10 + i9;
        byte[] bArr3 = (bArr != bArr2 || i9 < i11 || i9 - i11 >= this.f8376c) ? null : (byte[]) bArr.clone();
        while (i9 < i13) {
            this.f8375b.m9196b(bArr, i9, this.f8363e, 0);
            int i14 = 0;
            while (true) {
                i12 = this.f8376c;
                if (i14 >= i12) {
                    break;
                }
                bArr2[i14 + i11] = (byte) (this.f8363e[i14] ^ this.f8362a[i14]);
                i14++;
            }
            byte[] bArr4 = this.f8362a;
            if (bArr3 == null) {
                System.arraycopy(bArr, i9, bArr4, 0, i12);
            } else {
                System.arraycopy(bArr3, i9, bArr4, 0, i12);
            }
            int i15 = this.f8376c;
            i9 += i15;
            i11 += i15;
        }
    }

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: c */
    public void mo9205c() {
        System.arraycopy(this.f8364f, 0, this.f8362a, 0, this.f8376c);
    }

    public C4070d(C4068b c4068b) {
        super(c4068b);
        this.f8364f = null;
        int i9 = this.f8376c;
        this.f8363e = new byte[i9];
        this.f8362a = new byte[i9];
    }

    @Override // com.baidu.p088b.p091c.p092a.AbstractC4072f
    /* renamed from: a */
    public void mo9202a(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) {
        int i12 = i10 + i9;
        while (i9 < i12) {
            for (int i13 = 0; i13 < this.f8376c; i13++) {
                this.f8363e[i13] = (byte) (bArr[i13 + i9] ^ this.f8362a[i13]);
            }
            this.f8375b.m9195a(this.f8363e, 0, bArr2, i11);
            System.arraycopy(bArr2, i11, this.f8362a, 0, this.f8376c);
            int i14 = this.f8376c;
            i9 += i14;
            i11 += i14;
        }
    }
}
