package com.baidu.p121b.p124c.p125a;

import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4596d extends AbstractC4598f {

    /* renamed from: a */
    protected byte[] f10089a;

    /* renamed from: e */
    private byte[] f10090e;

    /* renamed from: f */
    private byte[] f10091f;

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: a */
    public void mo12481a() {
        System.arraycopy(this.f10104d, 0, this.f10089a, 0, this.f10103c);
    }

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: b */
    public void mo12484b() {
        if (this.f10091f == null) {
            this.f10091f = new byte[this.f10103c];
        }
        System.arraycopy(this.f10089a, 0, this.f10091f, 0, this.f10103c);
    }

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: a */
    public void mo12482a(boolean z11, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        if (bArr == null || bArr2 == null || bArr2.length != this.f10103c) {
            throw new InvalidKeyException("Internal error");
        }
        this.f10104d = bArr2;
        mo12481a();
        this.f10102b.m12475a(z11, str, bArr);
    }

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: b */
    public void mo12485b(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14;
        int i15 = i12 + i11;
        byte[] bArr3 = (bArr != bArr2 || i11 < i13 || i11 - i13 >= this.f10103c) ? null : (byte[]) bArr.clone();
        while (i11 < i15) {
            this.f10102b.m12477b(bArr, i11, this.f10090e, 0);
            int i16 = 0;
            while (true) {
                i14 = this.f10103c;
                if (i16 >= i14) {
                    break;
                }
                bArr2[i16 + i13] = (byte) (this.f10090e[i16] ^ this.f10089a[i16]);
                i16++;
            }
            byte[] bArr4 = this.f10089a;
            if (bArr3 == null) {
                System.arraycopy(bArr, i11, bArr4, 0, i14);
            } else {
                System.arraycopy(bArr3, i11, bArr4, 0, i14);
            }
            int i17 = this.f10103c;
            i11 += i17;
            i13 += i17;
        }
    }

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: c */
    public void mo12486c() {
        System.arraycopy(this.f10091f, 0, this.f10089a, 0, this.f10103c);
    }

    public C4596d(C4594b c4594b) {
        super(c4594b);
        this.f10091f = null;
        int i11 = this.f10103c;
        this.f10090e = new byte[i11];
        this.f10089a = new byte[i11];
    }

    @Override // com.baidu.p121b.p124c.p125a.AbstractC4598f
    /* renamed from: a */
    public void mo12483a(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14 = i12 + i11;
        while (i11 < i14) {
            for (int i15 = 0; i15 < this.f10103c; i15++) {
                this.f10090e[i15] = (byte) (bArr[i15 + i11] ^ this.f10089a[i15]);
            }
            this.f10102b.m12476a(this.f10090e, 0, bArr2, i13);
            System.arraycopy(bArr2, i13, this.f10089a, 0, this.f10103c);
            int i16 = this.f10103c;
            i11 += i16;
            i13 += i16;
        }
    }
}
