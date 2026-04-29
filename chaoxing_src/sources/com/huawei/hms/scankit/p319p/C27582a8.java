package com.huawei.hms.scankit.p319p;

import java.util.Arrays;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27582a8 {

    /* renamed from: e */
    private static final int[] f103887e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: f */
    private static final C27582a8[] f103888f = m111050b();

    /* renamed from: a */
    private final int f103889a;

    /* renamed from: b */
    private final int[] f103890b;

    /* renamed from: c */
    private final b[] f103891c;

    /* renamed from: d */
    private final int f103892d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.a8$a */
    public static final class a {

        /* renamed from: a */
        private final int f103893a;

        /* renamed from: b */
        private final int f103894b;

        /* renamed from: a */
        public int m111064a() {
            return this.f103893a;
        }

        /* renamed from: b */
        public int m111065b() {
            return this.f103894b;
        }

        public a(int i11, int i12) {
            this.f103893a = i11;
            this.f103894b = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.a8$b */
    public static final class b {

        /* renamed from: a */
        private final int f103895a;

        /* renamed from: b */
        private final a[] f103896b;

        /* renamed from: a */
        public a[] m111066a() {
            return this.f103896b;
        }

        /* renamed from: b */
        public int m111067b() {
            return this.f103895a;
        }

        public b(int i11, a... aVarArr) {
            this.f103895a = i11;
            this.f103896b = aVarArr;
        }
    }

    /* renamed from: b */
    public static C27582a8 m111049b(int i11) {
        if (i11 < 1 || i11 > 40) {
            throw new IllegalArgumentException();
        }
        return f103888f[i11 - 1];
    }

    /* renamed from: a */
    public b m111059a(EnumC27597c3 enumC27597c3) {
        return this.f103891c[enumC27597c3.ordinal()];
    }

    /* renamed from: a */
    public static C27582a8 m111047a(int i11) {
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = f103887e;
            if (i13 >= iArr.length) {
                if (i12 <= 3) {
                    return m111049b(i14);
                }
                return null;
            }
            int i15 = iArr[i13];
            if (i15 == i11) {
                return m111049b(i13 + 7);
            }
            int iM111676c = C27697m3.m111676c(i11, i15);
            if (iM111676c < i12) {
                i14 = i13 + 7;
                i12 = iM111676c;
            }
            i13++;
        }
    }

    /* renamed from: c */
    private static C27582a8[] m111051c() {
        return new C27582a8[]{new C27582a8(1, new int[0], new b(7, new a(1, 19)), new b(10, new a(1, 16)), new b(13, new a(1, 13)), new b(17, new a(1, 9))), new C27582a8(2, new int[]{6, 18}, new b(10, new a(1, 34)), new b(16, new a(1, 28)), new b(22, new a(1, 22)), new b(28, new a(1, 16))), new C27582a8(3, new int[]{6, 22}, new b(15, new a(1, 55)), new b(26, new a(1, 44)), new b(18, new a(2, 17)), new b(22, new a(2, 13))), new C27582a8(4, new int[]{6, 26}, new b(20, new a(1, 80)), new b(18, new a(2, 32)), new b(26, new a(2, 24)), new b(16, new a(4, 9))), new C27582a8(5, new int[]{6, 30}, new b(26, new a(1, 108)), new b(24, new a(2, 43)), new b(18, new a(2, 15), new a(2, 16)), new b(22, new a(2, 11), new a(2, 12))), new C27582a8(6, new int[]{6, 34}, new b(18, new a(2, 68)), new b(16, new a(4, 27)), new b(24, new a(4, 19)), new b(28, new a(4, 15))), new C27582a8(7, new int[]{6, 22, 38}, new b(20, new a(2, 78)), new b(18, new a(4, 31)), new b(18, new a(2, 14), new a(4, 15)), new b(26, new a(4, 13), new a(1, 14)))};
    }

    /* renamed from: d */
    private static C27582a8[] m111052d() {
        return new C27582a8[]{new C27582a8(8, new int[]{6, 24, 42}, new b(24, new a(2, 97)), new b(22, new a(2, 38), new a(2, 39)), new b(22, new a(4, 18), new a(2, 19)), new b(26, new a(4, 14), new a(2, 15))), new C27582a8(9, new int[]{6, 26, 46}, new b(30, new a(2, 116)), new b(22, new a(3, 36), new a(2, 37)), new b(20, new a(4, 16), new a(4, 17)), new b(24, new a(4, 12), new a(4, 13))), new C27582a8(10, new int[]{6, 28, 50}, new b(18, new a(2, 68), new a(2, 69)), new b(26, new a(4, 43), new a(1, 44)), new b(24, new a(6, 19), new a(2, 20)), new b(28, new a(6, 15), new a(2, 16))), new C27582a8(11, new int[]{6, 30, 54}, new b(20, new a(4, 81)), new b(30, new a(1, 50), new a(4, 51)), new b(28, new a(4, 22), new a(4, 23)), new b(24, new a(3, 12), new a(8, 13))), new C27582a8(12, new int[]{6, 32, 58}, new b(24, new a(2, 92), new a(2, 93)), new b(22, new a(6, 36), new a(2, 37)), new b(26, new a(4, 20), new a(6, 21)), new b(28, new a(7, 14), new a(4, 15)))};
    }

    /* renamed from: e */
    private static C27582a8[] m111053e() {
        return new C27582a8[]{new C27582a8(13, new int[]{6, 34, 62}, new b(26, new a(4, 107)), new b(22, new a(8, 37), new a(1, 38)), new b(24, new a(8, 20), new a(4, 21)), new b(22, new a(12, 11), new a(4, 12))), new C27582a8(14, new int[]{6, 26, 46, 66}, new b(30, new a(3, 115), new a(1, 116)), new b(24, new a(4, 40), new a(5, 41)), new b(20, new a(11, 16), new a(5, 17)), new b(24, new a(11, 12), new a(5, 13))), new C27582a8(15, new int[]{6, 26, 48, 70}, new b(22, new a(5, 87), new a(1, 88)), new b(24, new a(5, 41), new a(5, 42)), new b(30, new a(5, 24), new a(7, 25)), new b(24, new a(11, 12), new a(7, 13))), new C27582a8(16, new int[]{6, 26, 50, 74}, new b(24, new a(5, 98), new a(1, 99)), new b(28, new a(7, 45), new a(3, 46)), new b(24, new a(15, 19), new a(2, 20)), new b(30, new a(3, 15), new a(13, 16))), new C27582a8(17, new int[]{6, 30, 54, 78}, new b(28, new a(1, 107), new a(5, 108)), new b(28, new a(10, 46), new a(1, 47)), new b(28, new a(1, 22), new a(15, 23)), new b(28, new a(2, 14), new a(17, 15)))};
    }

    /* renamed from: f */
    private static C27582a8[] m111054f() {
        return new C27582a8[]{new C27582a8(18, new int[]{6, 30, 56, 82}, new b(30, new a(5, 120), new a(1, 121)), new b(26, new a(9, 43), new a(4, 44)), new b(28, new a(17, 22), new a(1, 23)), new b(28, new a(2, 14), new a(19, 15))), new C27582a8(19, new int[]{6, 30, 58, 86}, new b(28, new a(3, 113), new a(4, 114)), new b(26, new a(3, 44), new a(11, 45)), new b(26, new a(17, 21), new a(4, 22)), new b(26, new a(9, 13), new a(16, 14))), new C27582a8(20, new int[]{6, 34, 62, 90}, new b(28, new a(3, 107), new a(5, 108)), new b(26, new a(3, 41), new a(13, 42)), new b(30, new a(15, 24), new a(5, 25)), new b(28, new a(15, 15), new a(10, 16))), new C27582a8(21, new int[]{6, 28, 50, 72, 94}, new b(28, new a(4, 116), new a(4, 117)), new b(26, new a(17, 42)), new b(28, new a(17, 22), new a(6, 23)), new b(30, new a(19, 16), new a(6, 17))), new C27582a8(22, new int[]{6, 26, 50, 74, 98}, new b(28, new a(2, 111), new a(7, 112)), new b(28, new a(17, 46)), new b(30, new a(7, 24), new a(16, 25)), new b(24, new a(34, 13)))};
    }

    /* renamed from: g */
    private static C27582a8[] m111055g() {
        return new C27582a8[]{new C27582a8(23, new int[]{6, 30, 54, 78, 102}, new b(30, new a(4, 121), new a(5, 122)), new b(28, new a(4, 47), new a(14, 48)), new b(30, new a(11, 24), new a(14, 25)), new b(30, new a(16, 15), new a(14, 16))), new C27582a8(24, new int[]{6, 28, 54, 80, 106}, new b(30, new a(6, 117), new a(4, 118)), new b(28, new a(6, 45), new a(14, 46)), new b(30, new a(11, 24), new a(16, 25)), new b(30, new a(30, 16), new a(2, 17))), new C27582a8(25, new int[]{6, 32, 58, 84, 110}, new b(26, new a(8, 106), new a(4, 107)), new b(28, new a(8, 47), new a(13, 48)), new b(30, new a(7, 24), new a(22, 25)), new b(30, new a(22, 15), new a(13, 16))), new C27582a8(26, new int[]{6, 30, 58, 86, 114}, new b(28, new a(10, 114), new a(2, 115)), new b(28, new a(19, 46), new a(4, 47)), new b(28, new a(28, 22), new a(6, 23)), new b(30, new a(33, 16), new a(4, 17))), new C27582a8(27, new int[]{6, 34, 62, 90, 118}, new b(30, new a(8, 122), new a(4, 123)), new b(28, new a(22, 45), new a(3, 46)), new b(30, new a(8, 23), new a(26, 24)), new b(30, new a(12, 15), new a(28, 16)))};
    }

    /* renamed from: h */
    private static C27582a8[] m111056h() {
        return new C27582a8[]{new C27582a8(28, new int[]{6, 26, 50, 74, 98, 122}, new b(30, new a(3, 117), new a(10, 118)), new b(28, new a(3, 45), new a(23, 46)), new b(30, new a(4, 24), new a(31, 25)), new b(30, new a(11, 15), new a(31, 16))), new C27582a8(29, new int[]{6, 30, 54, 78, 102, 126}, new b(30, new a(7, 116), new a(7, 117)), new b(28, new a(21, 45), new a(7, 46)), new b(30, new a(1, 23), new a(37, 24)), new b(30, new a(19, 15), new a(26, 16))), new C27582a8(30, new int[]{6, 26, 52, 78, 104, 130}, new b(30, new a(5, 115), new a(10, 116)), new b(28, new a(19, 47), new a(10, 48)), new b(30, new a(15, 24), new a(25, 25)), new b(30, new a(23, 15), new a(25, 16))), new C27582a8(31, new int[]{6, 30, 56, 82, 108, 134}, new b(30, new a(13, 115), new a(3, 116)), new b(28, new a(2, 46), new a(29, 47)), new b(30, new a(42, 24), new a(1, 25)), new b(30, new a(23, 15), new a(28, 16))), new C27582a8(32, new int[]{6, 34, 60, 86, 112, 138}, new b(30, new a(17, 115)), new b(28, new a(10, 46), new a(23, 47)), new b(30, new a(10, 24), new a(35, 25)), new b(30, new a(19, 15), new a(35, 16)))};
    }

    /* renamed from: i */
    private static C27582a8[] m111057i() {
        return new C27582a8[]{new C27582a8(33, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0}, new b(30, new a(17, 115), new a(1, 116)), new b(28, new a(14, 46), new a(21, 47)), new b(30, new a(29, 24), new a(19, 25)), new b(30, new a(11, 15), new a(46, 16))), new C27582a8(34, new int[]{6, 34, 62, 90, 118, 146}, new b(30, new a(13, 115), new a(6, 116)), new b(28, new a(14, 46), new a(23, 47)), new b(30, new a(44, 24), new a(7, 25)), new b(30, new a(59, 16), new a(1, 17))), new C27582a8(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new b(30, new a(12, 121), new a(7, 122)), new b(28, new a(12, 47), new a(26, 48)), new b(30, new a(39, 24), new a(14, 25)), new b(30, new a(22, 15), new a(41, 16))), new C27582a8(36, new int[]{6, 24, 50, 76, 102, 128, InterfaceC32369r.f125147H0}, new b(30, new a(6, 121), new a(14, 122)), new b(28, new a(6, 47), new a(34, 48)), new b(30, new a(46, 24), new a(10, 25)), new b(30, new a(2, 15), new a(64, 16))), new C27582a8(37, new int[]{6, 28, 54, 80, 106, InterfaceC32369r.f125242t0, InterfaceC32369r.f125155L0}, new b(30, new a(17, 122), new a(4, 123)), new b(28, new a(29, 46), new a(14, 47)), new b(30, new a(49, 24), new a(10, 25)), new b(30, new a(24, 15), new a(46, 16)))};
    }

    /* renamed from: j */
    private static C27582a8[] m111058j() {
        return new C27582a8[]{new C27582a8(38, new int[]{6, 32, 58, 84, 110, InterfaceC32369r.f125245u0, 162}, new b(30, new a(4, 122), new a(18, 123)), new b(28, new a(13, 46), new a(32, 47)), new b(30, new a(48, 24), new a(14, 25)), new b(30, new a(42, 15), new a(32, 16))), new C27582a8(39, new int[]{6, 26, 54, 82, 110, 138, InterfaceC32369r.f125171T0}, new b(30, new a(20, 117), new a(4, 118)), new b(28, new a(40, 47), new a(7, 48)), new b(30, new a(43, 24), new a(22, 25)), new b(30, new a(10, 15), new a(67, 16))), new C27582a8(40, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, InterfaceC32369r.f125177W0}, new b(30, new a(19, 118), new a(6, 119)), new b(28, new a(18, 47), new a(31, 48)), new b(30, new a(34, 24), new a(34, 25)), new b(30, new a(20, 15), new a(61, 16)))};
    }

    /* renamed from: k */
    public int m111061k() {
        return (this.f103889a * 4) + 17;
    }

    /* renamed from: l */
    public int m111062l() {
        return this.f103892d;
    }

    /* renamed from: m */
    public int m111063m() {
        return this.f103889a;
    }

    public String toString() {
        return String.valueOf(this.f103889a);
    }

    private C27582a8(int i11, int[] iArr, b... bVarArr) {
        this.f103889a = i11;
        this.f103890b = iArr;
        this.f103891c = bVarArr;
        int iM111067b = bVarArr[0].m111067b();
        int iM111064a = 0;
        for (a aVar : bVarArr[0].m111066a()) {
            iM111064a += aVar.m111064a() * (aVar.m111065b() + iM111067b);
        }
        this.f103892d = iM111064a;
    }

    /* renamed from: b */
    private static C27582a8[] m111050b() {
        return (C27582a8[]) m111048a(m111051c(), m111052d(), m111053e(), m111054f(), m111055g(), m111056h(), m111057i(), m111058j());
    }

    /* renamed from: a */
    public C27751s m111060a() {
        int iM111061k = m111061k();
        C27751s c27751s = new C27751s(iM111061k);
        c27751s.m111977a(0, 0, 9, 9);
        int i11 = iM111061k - 8;
        c27751s.m111977a(i11, 0, 8, 9);
        c27751s.m111977a(0, i11, 9, 8);
        int length = this.f103890b.length;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = this.f103890b[i12] - 2;
            for (int i14 = 0; i14 < length; i14++) {
                if ((i12 != 0 || (i14 != 0 && i14 != length - 1)) && (i12 != length - 1 || i14 != 0)) {
                    c27751s.m111977a(this.f103890b[i14] - 2, i13, 5, 5);
                }
            }
        }
        int i15 = iM111061k - 17;
        c27751s.m111977a(6, 9, 1, i15);
        c27751s.m111977a(9, 6, i15, 1);
        if (this.f103889a > 6) {
            int i16 = iM111061k - 11;
            c27751s.m111977a(i16, 0, 3, 6);
            c27751s.m111977a(0, i16, 6, 3);
        }
        return c27751s;
    }

    /* renamed from: a */
    private static <T> T[] m111048a(T[] tArr, T[]... tArr2) {
        int length = tArr.length;
        for (T[] tArr3 : tArr2) {
            length += tArr3.length;
        }
        T[] tArr4 = (T[]) Arrays.copyOf(tArr, length);
        int length2 = tArr.length;
        for (T[] tArr5 : tArr2) {
            System.arraycopy(tArr5, 0, tArr4, length2, tArr5.length);
            length2 += tArr5.length;
        }
        return tArr4;
    }
}
