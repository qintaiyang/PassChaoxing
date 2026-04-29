package com.baidu.p121b.p124c.p125a;

import javax.crypto.ShortBufferException;

/* renamed from: com.baidu.b.c.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4600h implements InterfaceC4601i {

    /* renamed from: a */
    private int f10106a;

    @Override // com.baidu.p121b.p124c.p125a.InterfaceC4601i
    /* renamed from: a */
    public int mo12495a(int i11) {
        int i12 = this.f10106a;
        return i12 - (i11 % i12);
    }

    @Override // com.baidu.p121b.p124c.p125a.InterfaceC4601i
    /* renamed from: b */
    public int mo12497b(byte[] bArr, int i11, int i12) {
        int i13;
        if (bArr == null || i12 == 0) {
            return 0;
        }
        int i14 = i12 + i11;
        int i15 = bArr[i14 - 1];
        int i16 = i15 & 255;
        if (i16 < 1 || i16 > this.f10106a || (i13 = i14 - i16) < i11) {
            return -1;
        }
        for (int i17 = 0; i17 < i16; i17++) {
            if (bArr[i13 + i17] != i15) {
                return -1;
            }
        }
        return i13;
    }

    @Override // com.baidu.p121b.p124c.p125a.InterfaceC4601i
    /* renamed from: a */
    public void mo12496a(byte[] bArr, int i11, int i12) throws ShortBufferException {
        if (bArr == null) {
            return;
        }
        if (i11 + i12 > bArr.length) {
            throw new ShortBufferException("Buffer too small to hold padding");
        }
        byte b11 = (byte) (i12 & 255);
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13 + i11] = b11;
        }
    }

    public C4600h(int i11) {
        this.f10106a = i11;
    }
}
