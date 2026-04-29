package com.baidu.p088b.p091c.p092a;

import javax.crypto.ShortBufferException;

/* renamed from: com.baidu.b.c.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4074h implements InterfaceC4075i {

    /* renamed from: a */
    private int f8379a;

    @Override // com.baidu.p088b.p091c.p092a.InterfaceC4075i
    /* renamed from: a */
    public int mo9214a(int i9) {
        int i10 = this.f8379a;
        return i10 - (i9 % i10);
    }

    @Override // com.baidu.p088b.p091c.p092a.InterfaceC4075i
    /* renamed from: b */
    public int mo9216b(byte[] bArr, int i9, int i10) {
        int i11;
        if (bArr == null || i10 == 0) {
            return 0;
        }
        int i12 = i10 + i9;
        int i13 = bArr[i12 - 1];
        int i14 = i13 & 255;
        if (i14 < 1 || i14 > this.f8379a || (i11 = i12 - i14) < i9) {
            return -1;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (bArr[i11 + i15] != i13) {
                return -1;
            }
        }
        return i11;
    }

    @Override // com.baidu.p088b.p091c.p092a.InterfaceC4075i
    /* renamed from: a */
    public void mo9215a(byte[] bArr, int i9, int i10) throws ShortBufferException {
        if (bArr == null) {
            return;
        }
        if (i9 + i10 > bArr.length) {
            throw new ShortBufferException("Buffer too small to hold padding");
        }
        byte b2 = (byte) (i10 & 255);
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11 + i9] = b2;
        }
    }

    public C4074h(int i9) {
        this.f8379a = i9;
    }
}
