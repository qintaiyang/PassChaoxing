package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27787w {

    /* renamed from: a */
    private final byte[] f104819a;

    /* renamed from: b */
    private int f104820b;

    /* renamed from: c */
    private int f104821c;

    /* renamed from: a */
    public int m112191a(int i11) {
        if (i11 < 1 || i11 > 32 || i11 > m112190a()) {
            throw new IllegalArgumentException(String.valueOf(i11));
        }
        int i12 = this.f104821c;
        int i13 = 0;
        if (i12 > 0) {
            int i14 = 8 - i12;
            int i15 = i11 < i14 ? i11 : i14;
            int i16 = i14 - i15;
            int i17 = C27795w7.m112303a(this.f104819a, this.f104820b) ? (((255 >> (8 - i15)) << i16) & this.f104819a[this.f104820b]) >> i16 : 0;
            i11 -= i15;
            int i18 = this.f104821c + i15;
            this.f104821c = i18;
            if (i18 == 8) {
                this.f104821c = 0;
                this.f104820b++;
            }
            i13 = i17;
        }
        if (i11 > 0) {
            while (i11 >= 8) {
                if (C27795w7.m112303a(this.f104819a, this.f104820b)) {
                    i13 = (i13 << 8) | (this.f104819a[this.f104820b] & 255);
                }
                this.f104820b++;
                i11 -= 8;
            }
            if (i11 > 0) {
                int i19 = 8 - i11;
                int i21 = (255 >> i19) << i19;
                if (C27795w7.m112303a(this.f104819a, this.f104820b)) {
                    i13 = (i13 << i11) | ((i21 & this.f104819a[this.f104820b]) >> i19);
                }
                this.f104821c += i11;
            }
        }
        return i13;
    }

    /* renamed from: b */
    public int m112192b() {
        return this.f104821c;
    }

    /* renamed from: c */
    public int m112193c() {
        return this.f104820b;
    }

    public C27787w(byte[] bArr) {
        this.f104819a = bArr;
    }

    /* renamed from: a */
    public int m112190a() {
        return ((this.f104819a.length - this.f104820b) * 8) - this.f104821c;
    }
}
