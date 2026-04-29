package com.huawei.hms.scankit.p319p;

import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27742r implements Cloneable {

    /* renamed from: a */
    private int[] f104624a;

    /* renamed from: b */
    private int[] f104625b;

    /* renamed from: c */
    private int f104626c;

    public C27742r() {
        this.f104626c = 0;
        this.f104624a = new int[1];
    }

    /* renamed from: a */
    private void m111906a(int i11) {
        if (i11 > this.f104624a.length * 32) {
            int[] iArrM111908f = m111908f(i11);
            int[] iArr = this.f104624a;
            System.arraycopy(iArr, 0, iArrM111908f, 0, iArr.length);
            this.f104624a = iArrM111908f;
        }
    }

    /* renamed from: e */
    private int m111907e(int i11) {
        int i12 = 0;
        while (i11 > 0) {
            i11 &= i11 - 1;
            i12++;
        }
        return i12;
    }

    /* renamed from: b */
    public boolean m111918b(int i11) {
        return ((1 << (i11 & 31)) & this.f104624a[i11 / 32]) != 0;
    }

    /* renamed from: c */
    public void m111920c() {
        this.f104625b = this.f104624a;
    }

    /* renamed from: d */
    public int m111922d(int i11) {
        int i12 = this.f104626c;
        if (i11 >= i12) {
            return i12;
        }
        int i13 = i11 / 32;
        if (!C27795w7.m112305a(this.f104624a, i13)) {
            return -1;
        }
        int i14 = (-(1 << (i11 & 31))) & (~this.f104624a[i13]);
        while (i14 == 0) {
            i13++;
            int[] iArr = this.f104624a;
            if (i13 == iArr.length) {
                return this.f104626c;
            }
            if (C27795w7.m112305a(iArr, i13)) {
                i14 = ~this.f104624a[i13];
            }
        }
        int iNumberOfTrailingZeros = (i13 * 32) + Integer.numberOfTrailingZeros(i14);
        int i15 = this.f104626c;
        return iNumberOfTrailingZeros > i15 ? i15 : iNumberOfTrailingZeros;
    }

    /* renamed from: f */
    public int m111925f() {
        return (this.f104626c + 7) / 8;
    }

    /* renamed from: g */
    public void m111926g() {
        this.f104624a = this.f104625b;
    }

    /* renamed from: h */
    public void m111929h(int i11) {
        int[] iArr = this.f104624a;
        int i12 = i11 / 32;
        iArr[i12] = iArr[i12] - (1 << (i11 & 31));
    }

    /* renamed from: i */
    public void m111930i() {
        for (int i11 = 0; i11 < this.f104626c - 1; i11++) {
            if (!m111918b(i11) && m111918b(i11 + 1)) {
                m111927g(i11);
            }
        }
    }

    /* renamed from: j */
    public void m111931j() {
        for (int i11 = 0; i11 < this.f104626c - 1; i11++) {
            if (m111918b(i11) && !m111918b(i11 + 1)) {
                m111929h(i11);
            }
        }
    }

    /* renamed from: f */
    private static int[] m111908f(int i11) {
        return new int[(i11 + 31) / 32];
    }

    /* renamed from: b */
    public void m111916b(int i11, int i12) {
        this.f104624a[i11 / 32] = i12;
    }

    /* renamed from: c */
    public int m111919c(int i11) {
        int i12 = this.f104626c;
        if (i11 >= i12) {
            return i12;
        }
        int i13 = i11 / 32;
        if (!C27795w7.m112305a(this.f104624a, i13)) {
            return -1;
        }
        int i14 = (-(1 << (i11 & 31))) & this.f104624a[i13];
        while (i14 == 0) {
            i13++;
            int[] iArr = this.f104624a;
            if (i13 == iArr.length) {
                return this.f104626c;
            }
            if (C27795w7.m112305a(iArr, i13)) {
                i14 = this.f104624a[i13];
            }
        }
        int iNumberOfTrailingZeros = (i13 * 32) + Integer.numberOfTrailingZeros(i14);
        int i15 = this.f104626c;
        return iNumberOfTrailingZeros > i15 ? i15 : iNumberOfTrailingZeros;
    }

    /* renamed from: e */
    public int m111924e() {
        return this.f104626c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C27742r)) {
            return false;
        }
        C27742r c27742r = (C27742r) obj;
        return this.f104626c == c27742r.f104626c && Arrays.equals(this.f104624a, c27742r.f104624a);
    }

    /* renamed from: g */
    public void m111927g(int i11) {
        int[] iArr = this.f104624a;
        int i12 = i11 / 32;
        iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
    }

    /* renamed from: h */
    public void m111928h() {
        int[] iArr = new int[this.f104624a.length];
        int i11 = (this.f104626c - 1) / 32;
        int i12 = i11 + 1;
        for (int i13 = 0; i13 < i12; i13++) {
            long j11 = this.f104624a[i13];
            long j12 = ((j11 & 1431655765) << 1) | ((j11 >> 1) & 1431655765);
            long j13 = ((j12 & 858993459) << 2) | ((j12 >> 2) & 858993459);
            long j14 = ((j13 & 252645135) << 4) | ((j13 >> 4) & 252645135);
            long j15 = ((j14 & 16711935) << 8) | ((j14 >> 8) & 16711935);
            iArr[i11 - i13] = (int) (((j15 & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((j15 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        int i14 = this.f104626c;
        int i15 = i12 * 32;
        if (i14 != i15) {
            int i16 = i15 - i14;
            int i17 = iArr[0] >>> i16;
            for (int i18 = 1; i18 < i12; i18++) {
                int i19 = iArr[i18];
                iArr[i18 - 1] = i17 | (i19 << (32 - i16));
                i17 = i19 >>> i16;
            }
            iArr[i11] = i17;
        }
        this.f104624a = iArr;
    }

    public int hashCode() {
        return (this.f104626c * 31) + Arrays.hashCode(this.f104624a);
    }

    public String toString() {
        int i11 = this.f104626c;
        StringBuilder sb2 = new StringBuilder(i11 + (i11 / 8) + 1);
        for (int i12 = 0; i12 < this.f104626c; i12++) {
            if ((i12 & 7) == 0) {
                sb2.append(C34207e.f129636e);
            }
            sb2.append(m111918b(i12) ? 'X' : '.');
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public void m111917b(C27742r c27742r) {
        if (this.f104626c != c27742r.f104626c) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f104624a;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = iArr[i11] ^ c27742r.f104624a[i11];
            i11++;
        }
    }

    public C27742r(int i11) {
        this.f104626c = i11;
        this.f104624a = m111908f(i11);
    }

    /* renamed from: a */
    public void m111909a() {
        int length = this.f104624a.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f104624a[i11] = 0;
        }
    }

    public C27742r(int[] iArr, int i11) {
        this.f104624a = iArr;
        this.f104626c = i11;
    }

    /* renamed from: a */
    public boolean m111914a(int i11, int i12, boolean z11, boolean z12) {
        if (i12 < i11 || i11 < 0 || i12 > this.f104626c) {
            throw new IllegalArgumentException();
        }
        if (i12 == i11) {
            return true;
        }
        int i13 = i12 - 1;
        int i14 = i11 / 32;
        int i15 = i13 / 32;
        int i16 = i14;
        int iM111907e = 0;
        while (i16 <= i15) {
            int i17 = (2 << (i16 < i15 ? 31 : i13 & 31)) - (1 << (i16 > i14 ? 0 : i11 & 31));
            if (!z12 && (iM111907e = iM111907e + m111907e(this.f104624a[i16] & i17)) > (i13 - i11) / 10) {
                return false;
            }
            if (z12) {
                int i18 = this.f104624a[i16] & i17;
                if (!z11) {
                    i17 = 0;
                }
                if (i18 != i17) {
                    return false;
                }
            }
            i16++;
        }
        return true;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C27742r clone() {
        return new C27742r((int[]) this.f104624a.clone(), this.f104626c);
    }

    /* renamed from: d */
    public int[] m111923d() {
        return this.f104624a;
    }

    /* renamed from: c */
    public void m111921c(int i11, int i12) {
        if (i12 < i11 || i11 < 0 || i12 > this.f104626c) {
            throw new IllegalArgumentException();
        }
        if (i12 == i11) {
            return;
        }
        int i13 = i12 - 1;
        int i14 = i11 / 32;
        int i15 = i13 / 32;
        int i16 = i14;
        while (i16 <= i15) {
            int i17 = 31;
            int i18 = i16 > i14 ? 0 : i11 & 31;
            if (i16 >= i15) {
                i17 = 31 & i13;
            }
            int i19 = (2 << i17) - (1 << i18);
            int[] iArr = this.f104624a;
            iArr[i16] = i19 | iArr[i16];
            i16++;
        }
    }

    /* renamed from: a */
    public void m111913a(boolean z11) {
        m111906a(this.f104626c + 1);
        if (z11) {
            int[] iArr = this.f104624a;
            int i11 = this.f104626c;
            int i12 = i11 / 32;
            iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
        }
        this.f104626c++;
    }

    /* renamed from: a */
    public void m111910a(int i11, int i12) {
        if (i12 >= 0 && i12 <= 32) {
            m111906a(this.f104626c + i12);
            while (i12 > 0) {
                boolean z11 = true;
                if (((i11 >> (i12 - 1)) & 1) != 1) {
                    z11 = false;
                }
                m111913a(z11);
                i12--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    /* renamed from: a */
    public void m111912a(C27742r c27742r) {
        int i11 = c27742r.f104626c;
        m111906a(this.f104626c + i11);
        for (int i12 = 0; i12 < i11; i12++) {
            m111913a(c27742r.m111918b(i12));
        }
    }

    /* renamed from: a */
    public void m111911a(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < 8; i16++) {
                if (m111918b(i11)) {
                    i15 |= 1 << (7 - i16);
                }
                i11++;
            }
            bArr[i12 + i14] = (byte) i15;
        }
    }
}
