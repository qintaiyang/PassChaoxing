package com.huawei.hms.scankit.p319p;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27700m6 extends AbstractC27728p4 {

    /* renamed from: c */
    private final byte[] f104465c;

    /* renamed from: d */
    private final int f104466d;

    /* renamed from: e */
    private final int f104467e;

    /* renamed from: f */
    private final int f104468f;

    /* renamed from: g */
    private final int f104469g;

    public C27700m6(int i11, int i12, ByteBuffer byteBuffer) {
        super(i11, i12);
        this.f104466d = i11;
        this.f104467e = i12;
        this.f104468f = 0;
        this.f104469g = 0;
        byte[] bArrArray = byteBuffer.array();
        int i13 = i11 * i12;
        this.f104465c = new byte[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i14 * 4;
            if ((bArrArray[i15 + 3] & 255) == 0) {
                this.f104465c[i14] = -1;
            } else {
                this.f104465c[i14] = (byte) ((((((bArrArray[i15] & 255) * 306) + ((bArrArray[i15 + 1] & 255) * 601)) + ((bArrArray[i15 + 2] & 255) * 117)) + 512) >> 10);
            }
        }
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: a */
    public byte[] mo111304a(int i11, byte[] bArr) {
        if (i11 < 0 || i11 >= m111849a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i11);
        }
        int iM111850c = m111850c();
        if (bArr == null || bArr.length < iM111850c) {
            bArr = new byte[iM111850c];
        }
        System.arraycopy(this.f104465c, ((i11 + this.f104469g) * this.f104466d) + this.f104468f, bArr, 0, iM111850c);
        return bArr;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: b */
    public byte[] mo111305b() {
        int iM111850c = m111850c();
        int iM111849a = m111849a();
        int i11 = this.f104466d;
        if (iM111850c == i11 && iM111849a == this.f104467e) {
            return this.f104465c;
        }
        int i12 = iM111850c * iM111849a;
        byte[] bArr = new byte[i12];
        int i13 = (this.f104469g * i11) + this.f104468f;
        if (iM111850c == i11) {
            System.arraycopy(this.f104465c, i13, bArr, 0, i12);
            return bArr;
        }
        for (int i14 = 0; i14 < iM111849a; i14++) {
            System.arraycopy(this.f104465c, i13, bArr, i14 * iM111850c, iM111850c);
            i13 += this.f104466d;
        }
        return bArr;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27728p4
    /* renamed from: a */
    public AbstractC27728p4 mo111303a(int i11, int i12, int i13, int i14) {
        return new C27700m6(this.f104465c, this.f104466d, this.f104467e, this.f104468f + i11, this.f104469g + i12, i13, i14);
    }

    private C27700m6(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        super(i15, i16);
        if (i15 + i13 <= i11 && i16 + i14 <= i12) {
            this.f104465c = bArr;
            this.f104466d = i11;
            this.f104467e = i12;
            this.f104468f = i13;
            this.f104469g = i14;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
