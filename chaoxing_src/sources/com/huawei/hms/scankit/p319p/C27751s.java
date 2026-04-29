package com.huawei.hms.scankit.p319p;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27751s implements Cloneable {

    /* renamed from: a */
    private final int f104659a;

    /* renamed from: b */
    private final int f104660b;

    /* renamed from: c */
    private final int f104661c;

    /* renamed from: d */
    private final int[] f104662d;

    public C27751s(int i11) {
        this(i11, i11);
    }

    /* renamed from: a */
    public void m111976a(int i11, int i12) {
        int i13 = (i12 * this.f104661c) + (i11 / 32);
        if (C27795w7.m112305a(this.f104662d, i13)) {
            int[] iArr = this.f104662d;
            iArr[i13] = (1 << (i11 & 31)) ^ iArr[i13];
        }
    }

    /* renamed from: b */
    public boolean m111980b(int i11, int i12) {
        int i13 = (i12 * this.f104661c) + (i11 / 32);
        return C27795w7.m112305a(this.f104662d, i13) && ((this.f104662d[i13] >>> (i11 & 31)) & 1) != 0;
    }

    /* renamed from: c */
    public void m111982c(int i11, int i12) {
        int i13 = (i12 * this.f104661c) + (i11 / 32);
        if (C27795w7.m112305a(this.f104662d, i13)) {
            int[] iArr = this.f104662d;
            iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
        }
    }

    public C27751s(int i11, int i12) {
        if (i11 < 1 || i12 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f104659a = i11;
        this.f104660b = i12;
        int i13 = (i11 + 31) / 32;
        this.f104661c = i13;
        this.f104662d = new int[i13 * i12];
    }

    /* renamed from: d */
    public C27751s m111983d() {
        int[] iArr = new int[this.f104662d.length];
        int i11 = 0;
        while (true) {
            int[] iArr2 = this.f104662d;
            if (i11 >= iArr2.length) {
                return new C27751s(this.f104659a, this.f104660b, this.f104661c, iArr);
            }
            iArr[i11] = ~iArr2[i11];
            i11++;
        }
    }

    /* renamed from: e */
    public int m111984e() {
        return this.f104659a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C27751s)) {
            return false;
        }
        C27751s c27751s = (C27751s) obj;
        return this.f104659a == c27751s.f104659a && this.f104660b == c27751s.f104660b && this.f104661c == c27751s.f104661c && Arrays.equals(this.f104662d, c27751s.f104662d);
    }

    public int hashCode() {
        int i11 = this.f104659a;
        return (((((((i11 * 31) + i11) * 31) + this.f104660b) * 31) + this.f104661c) * 31) + Arrays.hashCode(this.f104662d);
    }

    public String toString() {
        return m111974a("X ", "  ");
    }

    /* renamed from: f */
    public void m111985f() {
        int iM111984e = m111984e();
        int iM111981c = m111981c();
        C27742r c27742r = new C27742r(iM111984e);
        C27742r c27742r2 = new C27742r(iM111984e);
        for (int i11 = 0; i11 < (iM111981c + 1) / 2; i11++) {
            c27742r = m111973a(i11, c27742r);
            int i12 = (iM111981c - 1) - i11;
            c27742r2 = m111973a(i12, c27742r2);
            c27742r.m111928h();
            c27742r2.m111928h();
            m111979b(i11, c27742r2);
            m111979b(i12, c27742r);
        }
    }

    /* renamed from: a */
    public void m111975a() {
        int length = this.f104662d.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f104662d[i11] = 0;
        }
    }

    /* renamed from: b */
    public void m111979b(int i11, C27742r c27742r) {
        int[] iArrM111923d = c27742r.m111923d();
        int[] iArr = this.f104662d;
        int i12 = this.f104661c;
        System.arraycopy(iArrM111923d, 0, iArr, i11 * i12, i12);
    }

    /* renamed from: c */
    public int m111981c() {
        return this.f104660b;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C27751s clone() {
        return new C27751s(this.f104659a, this.f104660b, this.f104661c, (int[]) this.f104662d.clone());
    }

    /* renamed from: a */
    public void m111977a(int i11, int i12, int i13, int i14) {
        if (i12 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i14 >= 1 && i13 >= 1) {
            int i15 = i13 + i11;
            int i16 = i14 + i12;
            if (i16 > this.f104660b || i15 > this.f104659a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i12 < i16) {
                int i17 = this.f104661c * i12;
                for (int i18 = i11; i18 < i15; i18++) {
                    int[] iArr = this.f104662d;
                    int i19 = (i18 / 32) + i17;
                    iArr[i19] = iArr[i19] | (1 << (i18 & 31));
                }
                i12++;
            }
            return;
        }
        throw new IllegalArgumentException("Height and width must be at least 1");
    }

    public C27751s(int i11, int i12, int i13, int[] iArr) {
        this.f104659a = i11;
        this.f104660b = i12;
        this.f104661c = i13;
        this.f104662d = iArr;
    }

    /* renamed from: a */
    public C27742r m111973a(int i11, C27742r c27742r) {
        if (c27742r != null && c27742r.m111924e() >= this.f104659a) {
            c27742r.m111909a();
        } else {
            c27742r = new C27742r(this.f104659a);
        }
        int i12 = i11 * this.f104661c;
        for (int i13 = 0; i13 < this.f104661c; i13++) {
            c27742r.m111916b(i13 * 32, this.f104662d[i12 + i13]);
        }
        return c27742r;
    }

    /* renamed from: a */
    public String m111974a(String str, String str2) {
        return m111972a(str, str2, "\n");
    }

    /* renamed from: a */
    private String m111972a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f104660b * (this.f104659a + 1));
        for (int i11 = 0; i11 < this.f104660b; i11++) {
            for (int i12 = 0; i12 < this.f104659a; i12++) {
                sb2.append(m111980b(i12, i11) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }
}
