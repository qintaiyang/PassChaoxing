package p637hx;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33702b implements Cloneable {

    /* renamed from: a */
    public int f129009a;

    /* renamed from: b */
    public int f129010b;

    /* renamed from: c */
    public int f129011c;

    /* renamed from: d */
    public int[] f129012d;

    public C33702b(int i11) {
        this(i11, i11);
    }

    /* renamed from: q */
    public static C33702b m136460q(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        C33702b c33702b = new C33702b(length2, length);
        for (int i11 = 0; i11 < length; i11++) {
            boolean[] zArr2 = zArr[i11];
            for (int i12 = 0; i12 < length2; i12++) {
                if (zArr2[i12]) {
                    c33702b.m136478u(i12, i11);
                }
            }
        }
        return c33702b;
    }

    /* renamed from: n */
    public int[] m136473n() {
        int[] iArr;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            iArr = this.f129012d;
            if (i12 >= iArr.length || iArr[i12] != 0) {
                break;
            }
            i12++;
        }
        if (i12 == iArr.length) {
            return null;
        }
        int i13 = this.f129011c;
        int i14 = i12 / i13;
        int i15 = (i12 % i13) * 32;
        while ((iArr[i12] << (31 - i11)) == 0) {
            i11++;
        }
        return new int[]{i15 + i11, i14};
    }

    public C33702b(int i11, int i12) {
        if (i11 < 1 || i12 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f129009a = i11;
        this.f129010b = i12;
        int i13 = (i11 + 31) / 32;
        this.f129011c = i13;
        this.f129012d = new int[i13 * i12];
    }

    /* renamed from: p */
    public static C33702b m136459p(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        boolean[] zArr = new boolean[str.length()];
        int length = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        while (length < str.length()) {
            if (str.charAt(length) == '\n' || str.charAt(length) == '\r') {
                if (i11 > i12) {
                    if (i13 == -1) {
                        i13 = i11 - i12;
                    } else if (i11 - i12 != i13) {
                        throw new IllegalArgumentException("row lengths do not match");
                    }
                    i14++;
                    i12 = i11;
                }
                length++;
            } else {
                if (str.startsWith(str2, length)) {
                    length += str2.length();
                    zArr[i11] = true;
                } else {
                    if (!str.startsWith(str3, length)) {
                        throw new IllegalArgumentException("illegal character encountered: " + str.substring(length));
                    }
                    length += str3.length();
                    zArr[i11] = false;
                }
                i11++;
            }
        }
        if (i11 > i12) {
            if (i13 == -1) {
                i13 = i11 - i12;
            } else if (i11 - i12 != i13) {
                throw new IllegalArgumentException("row lengths do not match");
            }
            i14++;
        }
        C33702b c33702b = new C33702b(i13, i14);
        for (int i15 = 0; i15 < i11; i15++) {
            if (zArr[i15]) {
                c33702b.m136478u(i15 % i13, i15 / i13);
            }
        }
        return c33702b;
    }

    /* renamed from: A */
    public void m136461A(C33702b c33702b) {
        if (this.f129009a != c33702b.f129009a || this.f129010b != c33702b.f129010b || this.f129011c != c33702b.f129011c) {
            throw new IllegalArgumentException("input matrix dimensions do not match");
        }
        C33701a c33701a = new C33701a(this.f129009a);
        for (int i11 = 0; i11 < this.f129010b; i11++) {
            int i12 = this.f129011c * i11;
            int[] iArrM136447k = c33702b.m136471l(i11, c33701a).m136447k();
            for (int i13 = 0; i13 < this.f129011c; i13++) {
                int[] iArr = this.f129012d;
                int i14 = i12 + i13;
                iArr[i14] = iArr[i14] ^ iArrM136447k[i13];
            }
        }
    }

    /* renamed from: a */
    public final String m136462a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f129010b * (this.f129009a + 1));
        for (int i11 = 0; i11 < this.f129010b; i11++) {
            for (int i12 = 0; i12 < this.f129009a; i12++) {
                sb2.append(m136467f(i12, i11) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public void m136463b() {
        int length = this.f129012d.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f129012d[i11] = 0;
        }
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C33702b clone() {
        return new C33702b(this.f129009a, this.f129010b, this.f129011c, (int[]) this.f129012d.clone());
    }

    /* renamed from: d */
    public void m136465d() {
        int length = this.f129012d.length;
        for (int i11 = 0; i11 < length; i11++) {
            int[] iArr = this.f129012d;
            iArr[i11] = ~iArr[i11];
        }
    }

    /* renamed from: e */
    public void m136466e(int i11, int i12) {
        int i13 = (i12 * this.f129011c) + (i11 / 32);
        int[] iArr = this.f129012d;
        iArr[i13] = (1 << (i11 & 31)) ^ iArr[i13];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C33702b)) {
            return false;
        }
        C33702b c33702b = (C33702b) obj;
        return this.f129009a == c33702b.f129009a && this.f129010b == c33702b.f129010b && this.f129011c == c33702b.f129011c && Arrays.equals(this.f129012d, c33702b.f129012d);
    }

    /* renamed from: f */
    public boolean m136467f(int i11, int i12) {
        return ((this.f129012d[(i12 * this.f129011c) + (i11 / 32)] >>> (i11 & 31)) & 1) != 0;
    }

    /* renamed from: g */
    public int[] m136468g() {
        int length = this.f129012d.length - 1;
        while (length >= 0 && this.f129012d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i11 = this.f129011c;
        int i12 = length / i11;
        int i13 = (length % i11) * 32;
        int i14 = 31;
        while ((this.f129012d[length] >>> i14) == 0) {
            i14--;
        }
        return new int[]{i13 + i14, i12};
    }

    public int hashCode() {
        int i11 = this.f129009a;
        return (((((((i11 * 31) + i11) * 31) + this.f129010b) * 31) + this.f129011c) * 31) + Arrays.hashCode(this.f129012d);
    }

    /* renamed from: j */
    public int[] m136469j() {
        int i11 = this.f129009a;
        int i12 = this.f129010b;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < this.f129010b; i15++) {
            int i16 = 0;
            while (true) {
                int i17 = this.f129011c;
                if (i16 < i17) {
                    int i18 = this.f129012d[(i17 * i15) + i16];
                    if (i18 != 0) {
                        if (i15 < i12) {
                            i12 = i15;
                        }
                        if (i15 > i14) {
                            i14 = i15;
                        }
                        int i19 = i16 * 32;
                        if (i19 < i11) {
                            int i21 = 0;
                            while ((i18 << (31 - i21)) == 0) {
                                i21++;
                            }
                            int i22 = i21 + i19;
                            if (i22 < i11) {
                                i11 = i22;
                            }
                        }
                        if (i19 + 31 > i13) {
                            int i23 = 31;
                            while ((i18 >>> i23) == 0) {
                                i23--;
                            }
                            int i24 = i19 + i23;
                            if (i24 > i13) {
                                i13 = i24;
                            }
                        }
                    }
                    i16++;
                }
            }
        }
        if (i13 < i11 || i14 < i12) {
            return null;
        }
        return new int[]{i11, i12, (i13 - i11) + 1, (i14 - i12) + 1};
    }

    /* renamed from: k */
    public int m136470k() {
        return this.f129010b;
    }

    /* renamed from: l */
    public C33701a m136471l(int i11, C33701a c33701a) {
        if (c33701a == null || c33701a.m136450n() < this.f129009a) {
            c33701a = new C33701a(this.f129009a);
        } else {
            c33701a.m136442d();
        }
        int i12 = i11 * this.f129011c;
        for (int i13 = 0; i13 < this.f129011c; i13++) {
            c33701a.m136455t(i13 * 32, this.f129012d[i12 + i13]);
        }
        return c33701a;
    }

    /* renamed from: m */
    public int m136472m() {
        return this.f129011c;
    }

    /* renamed from: o */
    public int m136474o() {
        return this.f129009a;
    }

    /* renamed from: r */
    public void m136475r(int i11) {
        int i12 = i11 % 360;
        if (i12 != 0) {
            if (i12 == 90) {
                m136477t();
                return;
            }
            if (i12 == 180) {
                m136476s();
            } else {
                if (i12 != 270) {
                    throw new IllegalArgumentException("degrees must be a multiple of 0, 90, 180, or 270");
                }
                m136477t();
                m136476s();
            }
        }
    }

    /* renamed from: s */
    public void m136476s() {
        C33701a c33701a = new C33701a(this.f129009a);
        C33701a c33701a2 = new C33701a(this.f129009a);
        int i11 = (this.f129010b + 1) / 2;
        for (int i12 = 0; i12 < i11; i12++) {
            c33701a = m136471l(i12, c33701a);
            int i13 = (this.f129010b - 1) - i12;
            c33701a2 = m136471l(i13, c33701a2);
            c33701a.m136453r();
            c33701a2.m136453r();
            m136480w(i12, c33701a2);
            m136480w(i13, c33701a);
        }
    }

    /* renamed from: t */
    public void m136477t() {
        int i11 = this.f129010b;
        int i12 = this.f129009a;
        int i13 = (i11 + 31) / 32;
        int[] iArr = new int[i13 * i12];
        for (int i14 = 0; i14 < this.f129010b; i14++) {
            for (int i15 = 0; i15 < this.f129009a; i15++) {
                if (((this.f129012d[(this.f129011c * i14) + (i15 / 32)] >>> (i15 & 31)) & 1) != 0) {
                    int i16 = (((i12 - 1) - i15) * i13) + (i14 / 32);
                    iArr[i16] = (1 << (i14 & 31)) | iArr[i16];
                }
            }
        }
        this.f129009a = i11;
        this.f129010b = i12;
        this.f129011c = i13;
        this.f129012d = iArr;
    }

    public String toString() {
        return m136481x("X ", "  ");
    }

    /* renamed from: u */
    public void m136478u(int i11, int i12) {
        int i13 = (i12 * this.f129011c) + (i11 / 32);
        int[] iArr = this.f129012d;
        iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
    }

    /* renamed from: v */
    public void m136479v(int i11, int i12, int i13, int i14) {
        if (i12 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i14 < 1 || i13 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i15 = i13 + i11;
        int i16 = i14 + i12;
        if (i16 > this.f129010b || i15 > this.f129009a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i12 < i16) {
            int i17 = this.f129011c * i12;
            for (int i18 = i11; i18 < i15; i18++) {
                int[] iArr = this.f129012d;
                int i19 = (i18 / 32) + i17;
                iArr[i19] = iArr[i19] | (1 << (i18 & 31));
            }
            i12++;
        }
    }

    /* renamed from: x */
    public String m136481x(String str, String str2) {
        return m136462a(str, str2, "\n");
    }

    /* renamed from: z */
    public void m136483z(int i11, int i12) {
        int i13 = (i12 * this.f129011c) + (i11 / 32);
        int[] iArr = this.f129012d;
        iArr[i13] = (~(1 << (i11 & 31))) & iArr[i13];
    }

    /* renamed from: w */
    public void m136480w(int i11, C33701a c33701a) {
        int[] iArrM136447k = c33701a.m136447k();
        int[] iArr = this.f129012d;
        int i12 = this.f129011c;
        System.arraycopy(iArrM136447k, 0, iArr, i11 * i12, i12);
    }

    @Deprecated
    /* renamed from: y */
    public String m136482y(String str, String str2, String str3) {
        return m136462a(str, str2, str3);
    }

    public C33702b(int i11, int i12, int i13, int[] iArr) {
        this.f129009a = i11;
        this.f129010b = i12;
        this.f129011c = i13;
        this.f129012d = iArr;
    }
}
