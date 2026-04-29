package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27723p {

    /* renamed from: a */
    private final AbstractC27713o f104566a;

    /* renamed from: b */
    private C27751s f104567b;

    /* renamed from: a */
    public C27742r m111808a(int i11, int i12) throws C27573a {
        int i13;
        int iM111814e = m111814e();
        if (iM111814e < 45) {
            throw C27573a.m110993a();
        }
        C27742r c27742r = new C27742r(iM111814e);
        byte[] bArr = new byte[iM111814e];
        m111806a().m111757c().mo111304a(i11, bArr);
        int[] iArr = new int[iM111814e];
        int[] iArr2 = new int[iM111814e];
        int i14 = bArr[0] & 255;
        iArr[0] = i14;
        iArr2[0] = i14 * i14;
        for (int i15 = 1; i15 < iM111814e; i15++) {
            iArr[i15] = iArr[i15 - 1] + (bArr[i15] & 255);
        }
        if (i12 != 0) {
            return m111805a(45, iM111814e, iArr, iArr2, bArr, 22);
        }
        int i16 = 23;
        while (true) {
            i13 = iM111814e - 22;
            if (i16 >= i13) {
                break;
            }
            if ((bArr[i16] & 255) + 5 < (iArr[i16 + 22] - iArr[i16 - 23]) / 45) {
                c27742r.m111927g(i16);
            }
            i16++;
        }
        if (c27742r.m111918b(23)) {
            c27742r.m111921c(0, 23);
        }
        if (c27742r.m111918b(iM111814e - 23)) {
            c27742r.m111921c(i13, iM111814e);
        }
        return c27742r;
    }

    /* renamed from: b */
    public C27751s m111811b() throws C27573a {
        if (this.f104567b == null) {
            this.f104567b = this.f104566a.mo111301a();
        }
        return this.f104567b;
    }

    /* renamed from: c */
    public int m111812c() {
        return this.f104566a.m111756b();
    }

    /* renamed from: d */
    public byte[] m111813d() {
        return this.f104566a.m111757c().mo111305b();
    }

    /* renamed from: e */
    public int m111814e() {
        return this.f104566a.m111758d();
    }

    public C27723p(AbstractC27713o abstractC27713o) {
        if (abstractC27713o != null) {
            this.f104566a = abstractC27713o;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    private C27742r m111805a(int i11, int i12, int[] iArr, int[] iArr2, byte[] bArr, int i13) {
        int i14;
        C27742r c27742r = new C27742r(i12);
        for (int i15 = 1; i15 < i12; i15++) {
            int i16 = iArr2[i15 - 1];
            byte b11 = bArr[i15];
            iArr2[i15] = i16 + ((b11 & 255) * (b11 & 255));
        }
        int i17 = i13 + 1;
        int i18 = i17;
        while (true) {
            i14 = i12 - i13;
            if (i18 >= i14) {
                break;
            }
            double d11 = iArr[i18 + i13] - iArr[(i18 - i13) - 1];
            double d12 = i11;
            if ((bArr[i18] & 255) <= (d11 / d12) * ((0.5f * (Math.sqrt(((iArr2[r6] - iArr2[r8]) - ((d11 * d11) / d12)) / (i11 - 1)) / 127)) + 1.0d)) {
                c27742r.m111927g(i18);
            }
            i18++;
        }
        if (c27742r.m111918b(i17)) {
            c27742r.m111921c(0, i17);
        }
        if (c27742r.m111918b(i14 - 1)) {
            c27742r.m111921c(i14, i12);
        }
        return c27742r;
    }

    /* renamed from: a */
    public C27742r m111809a(int i11, C27742r c27742r) throws C27573a {
        return this.f104566a.mo111755a(i11, c27742r);
    }

    /* renamed from: a */
    public void m111810a(C27751s c27751s) {
        this.f104567b = c27751s;
    }

    /* renamed from: a */
    public C27723p m111807a(int i11, int i12, int i13, int i14) {
        return new C27723p(this.f104566a.mo111300a(this.f104566a.m111757c().mo111303a(i11, i12, i13, i14)));
    }

    /* renamed from: a */
    public AbstractC27713o m111806a() {
        return this.f104566a;
    }
}
