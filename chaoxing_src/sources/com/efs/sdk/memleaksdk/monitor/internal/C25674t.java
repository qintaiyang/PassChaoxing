package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25674t extends C25669o {

    /* renamed from: f */
    final transient byte[][] f98186f;

    /* renamed from: g */
    final transient int[] f98187g;

    public C25674t(C25666l c25666l, int i11) {
        super(null);
        C25678x.m105040a(c25666l.f98165b, 0L, i11);
        C25672r c25672r = c25666l.f98164a;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            int i15 = c25672r.f98179c;
            int i16 = c25672r.f98178b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            c25672r = c25672r.f98182f;
        }
        this.f98186f = new byte[i14][];
        this.f98187g = new int[i14 * 2];
        C25672r c25672r2 = c25666l.f98164a;
        int i17 = 0;
        while (i12 < i11) {
            byte[][] bArr = this.f98186f;
            bArr[i17] = c25672r2.f98177a;
            int i18 = c25672r2.f98179c;
            int i19 = c25672r2.f98178b;
            i12 += i18 - i19;
            if (i12 > i11) {
                i12 = i11;
            }
            int[] iArr = this.f98187g;
            iArr[i17] = i12;
            iArr[bArr.length + i17] = i19;
            c25672r2.f98180d = true;
            i17++;
            c25672r2 = c25672r2.f98182f;
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: a */
    public String mo105016a() {
        return m105038e().mo105016a();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: b */
    public String mo105019b() {
        return m105038e().mo105019b();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C25669o) {
            C25669o c25669o = (C25669o) obj;
            if (c25669o.mo105020c() == mo105020c() && mo105017a(0, c25669o, 0, mo105020c())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private int m105037b(int i11) {
        int iBinarySearch = Arrays.binarySearch(this.f98187g, 0, this.f98186f.length, i11 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    /* renamed from: e */
    private C25669o m105038e() {
        return new C25669o(mo105021d());
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: a */
    public C25669o mo105015a(int i11, int i12) {
        return m105038e().mo105015a(i11, i12);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: c */
    public int mo105020c() {
        return this.f98187g[this.f98186f.length - 1];
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: d */
    public byte[] mo105021d() {
        int[] iArr = this.f98187g;
        byte[][] bArr = this.f98186f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int[] iArr2 = this.f98187g;
            int i13 = iArr2[length + i11];
            int i14 = iArr2[i11];
            System.arraycopy(this.f98186f[i11], i13, bArr2, i12, i14 - i12);
            i11++;
            i12 = i14;
        }
        return bArr2;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    public int hashCode() {
        int i11 = this.f98169d;
        if (i11 != 0) {
            return i11;
        }
        int length = this.f98186f.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i12 < length) {
            byte[] bArr = this.f98186f[i12];
            int[] iArr = this.f98187g;
            int i15 = iArr[length + i12];
            int i16 = iArr[i12];
            int i17 = (i16 - i13) + i15;
            while (i15 < i17) {
                i14 = (i14 * 31) + bArr[i15];
                i15++;
            }
            i12++;
            i13 = i16;
        }
        this.f98169d = i14;
        return i14;
    }

    private Object writeReplace() {
        return m105038e();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: a */
    public byte mo105013a(int i11) {
        C25678x.m105040a(this.f98187g[this.f98186f.length - 1], i11, 1L);
        int iM105037b = m105037b(i11);
        int i12 = iM105037b == 0 ? 0 : this.f98187g[iM105037b - 1];
        int[] iArr = this.f98187g;
        byte[][] bArr = this.f98186f;
        return bArr[iM105037b][(i11 - i12) + iArr[bArr.length + iM105037b]];
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    public String toString() {
        return m105038e().toString();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: a */
    public boolean mo105017a(int i11, C25669o c25669o, int i12, int i13) {
        if (i11 < 0 || i11 > mo105020c() - i13) {
            return false;
        }
        int iM105037b = m105037b(i11);
        while (i13 > 0) {
            int i14 = iM105037b == 0 ? 0 : this.f98187g[iM105037b - 1];
            int iMin = Math.min(i13, ((this.f98187g[iM105037b] - i14) + i14) - i11);
            int[] iArr = this.f98187g;
            byte[][] bArr = this.f98186f;
            if (!c25669o.mo105018a(i12, bArr[iM105037b], (i11 - i14) + iArr[bArr.length + iM105037b], iMin)) {
                return false;
            }
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            iM105037b++;
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C25669o
    /* renamed from: a */
    public boolean mo105018a(int i11, byte[] bArr, int i12, int i13) {
        if (i11 < 0 || i11 > mo105020c() - i13 || i12 < 0 || i12 > bArr.length - i13) {
            return false;
        }
        int iM105037b = m105037b(i11);
        while (i13 > 0) {
            int i14 = iM105037b == 0 ? 0 : this.f98187g[iM105037b - 1];
            int iMin = Math.min(i13, ((this.f98187g[iM105037b] - i14) + i14) - i11);
            int[] iArr = this.f98187g;
            byte[][] bArr2 = this.f98186f;
            if (!C25678x.m105041a(bArr2[iM105037b], (i11 - i14) + iArr[bArr2.length + iM105037b], bArr, i12, iMin)) {
                return false;
            }
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            iM105037b++;
        }
        return true;
    }
}
