package p637hx;

import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33701a implements Cloneable {

    /* renamed from: c */
    public static final int[] f129005c = new int[0];

    /* renamed from: d */
    public static final float f129006d = 0.75f;

    /* renamed from: a */
    public int[] f129007a;

    /* renamed from: b */
    public int f129008b;

    public C33701a() {
        this.f129008b = 0;
        this.f129007a = f129005c;
    }

    /* renamed from: v */
    public void m136457v(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < 8; i16++) {
                if (m136446j(i11)) {
                    i15 |= 1 << (7 - i16);
                }
                i11++;
            }
            bArr[i12 + i14] = (byte) i15;
        }
    }

    /* renamed from: q */
    public static int[] m136438q(int i11) {
        return new int[(i11 + 31) / 32];
    }

    /* renamed from: a */
    public void m136439a(boolean z11) {
        m136444f(this.f129008b + 1);
        if (z11) {
            int[] iArr = this.f129007a;
            int i11 = this.f129008b;
            int i12 = i11 / 32;
            iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
        }
        this.f129008b++;
    }

    /* renamed from: b */
    public void m136440b(C33701a c33701a) {
        int i11 = c33701a.f129008b;
        m136444f(this.f129008b + i11);
        for (int i12 = 0; i12 < i11; i12++) {
            m136439a(c33701a.m136446j(i12));
        }
    }

    /* renamed from: c */
    public void m136441c(int i11, int i12) {
        if (i12 < 0 || i12 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i13 = this.f129008b;
        m136444f(i13 + i12);
        for (int i14 = i12 - 1; i14 >= 0; i14--) {
            if (((1 << i14) & i11) != 0) {
                int[] iArr = this.f129007a;
                int i15 = i13 / 32;
                iArr[i15] = iArr[i15] | (1 << (i13 & 31));
            }
            i13++;
        }
        this.f129008b = i13;
    }

    /* renamed from: d */
    public void m136442d() {
        int length = this.f129007a.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f129007a[i11] = 0;
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C33701a clone() {
        return new C33701a((int[]) this.f129007a.clone(), this.f129008b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C33701a)) {
            return false;
        }
        C33701a c33701a = (C33701a) obj;
        return this.f129008b == c33701a.f129008b && Arrays.equals(this.f129007a, c33701a.f129007a);
    }

    /* renamed from: f */
    public final void m136444f(int i11) {
        if (i11 > this.f129007a.length * 32) {
            int[] iArrM136438q = m136438q((int) Math.ceil(i11 / 0.75f));
            int[] iArr = this.f129007a;
            System.arraycopy(iArr, 0, iArrM136438q, 0, iArr.length);
            this.f129007a = iArrM136438q;
        }
    }

    /* renamed from: g */
    public void m136445g(int i11) {
        int[] iArr = this.f129007a;
        int i12 = i11 / 32;
        iArr[i12] = (1 << (i11 & 31)) ^ iArr[i12];
    }

    public int hashCode() {
        return (this.f129008b * 31) + Arrays.hashCode(this.f129007a);
    }

    /* renamed from: j */
    public boolean m136446j(int i11) {
        return ((1 << (i11 & 31)) & this.f129007a[i11 / 32]) != 0;
    }

    /* renamed from: k */
    public int[] m136447k() {
        return this.f129007a;
    }

    /* renamed from: l */
    public int m136448l(int i11) {
        int i12 = this.f129008b;
        if (i11 >= i12) {
            return i12;
        }
        int i13 = i11 / 32;
        int i14 = (-(1 << (i11 & 31))) & this.f129007a[i13];
        while (i14 == 0) {
            i13++;
            int[] iArr = this.f129007a;
            if (i13 == iArr.length) {
                return this.f129008b;
            }
            i14 = iArr[i13];
        }
        return Math.min((i13 * 32) + Integer.numberOfTrailingZeros(i14), this.f129008b);
    }

    /* renamed from: m */
    public int m136449m(int i11) {
        int i12 = this.f129008b;
        if (i11 >= i12) {
            return i12;
        }
        int i13 = i11 / 32;
        int i14 = (-(1 << (i11 & 31))) & (~this.f129007a[i13]);
        while (i14 == 0) {
            i13++;
            int[] iArr = this.f129007a;
            if (i13 == iArr.length) {
                return this.f129008b;
            }
            i14 = ~iArr[i13];
        }
        return Math.min((i13 * 32) + Integer.numberOfTrailingZeros(i14), this.f129008b);
    }

    /* renamed from: n */
    public int m136450n() {
        return this.f129008b;
    }

    /* renamed from: o */
    public int m136451o() {
        return (this.f129008b + 7) / 8;
    }

    /* renamed from: p */
    public boolean m136452p(int i11, int i12, boolean z11) {
        if (i12 < i11 || i11 < 0 || i12 > this.f129008b) {
            throw new IllegalArgumentException();
        }
        if (i12 == i11) {
            return true;
        }
        int i13 = i12 - 1;
        int i14 = i11 / 32;
        int i15 = i13 / 32;
        int i16 = i14;
        while (i16 <= i15) {
            int i17 = (2 << (i16 >= i15 ? 31 & i13 : 31)) - (1 << (i16 > i14 ? 0 : i11 & 31));
            int i18 = this.f129007a[i16] & i17;
            if (!z11) {
                i17 = 0;
            }
            if (i18 != i17) {
                return false;
            }
            i16++;
        }
        return true;
    }

    /* renamed from: r */
    public void m136453r() {
        int[] iArr = new int[this.f129007a.length];
        int i11 = (this.f129008b - 1) / 32;
        int i12 = i11 + 1;
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 - i13] = Integer.reverse(this.f129007a[i13]);
        }
        int i14 = this.f129008b;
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
        this.f129007a = iArr;
    }

    /* renamed from: s */
    public void m136454s(int i11) {
        int[] iArr = this.f129007a;
        int i12 = i11 / 32;
        iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
    }

    /* renamed from: t */
    public void m136455t(int i11, int i12) {
        this.f129007a[i11 / 32] = i12;
    }

    public String toString() {
        int i11 = this.f129008b;
        StringBuilder sb2 = new StringBuilder(i11 + (i11 / 8) + 1);
        for (int i12 = 0; i12 < this.f129008b; i12++) {
            if ((i12 & 7) == 0) {
                sb2.append(C34207e.f129636e);
            }
            sb2.append(m136446j(i12) ? 'X' : '.');
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public void m136456u(int i11, int i12) {
        if (i12 < i11 || i11 < 0 || i12 > this.f129008b) {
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
            int[] iArr = this.f129007a;
            iArr[i16] = i19 | iArr[i16];
            i16++;
        }
    }

    /* renamed from: w */
    public void m136458w(C33701a c33701a) {
        if (this.f129008b != c33701a.f129008b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f129007a;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = iArr[i11] ^ c33701a.f129007a[i11];
            i11++;
        }
    }

    public C33701a(int i11) {
        this.f129008b = i11;
        this.f129007a = m136438q(i11);
    }

    public C33701a(int[] iArr, int i11) {
        this.f129007a = iArr;
        this.f129008b = i11;
    }
}
