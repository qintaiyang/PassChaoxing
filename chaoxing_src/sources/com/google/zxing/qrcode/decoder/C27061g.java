package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import p501d1.InterfaceC32369r;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27061g {

    /* renamed from: e */
    public static final int[] f101886e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: f */
    public static final C27061g[] f101887f = m108891b();

    /* renamed from: a */
    public final int f101888a;

    /* renamed from: b */
    public final int[] f101889b;

    /* renamed from: c */
    public final b[] f101890c;

    /* renamed from: d */
    public final int f101891d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.decoder.g$a */
    public static final class a {

        /* renamed from: a */
        public final int f101892a;

        /* renamed from: b */
        public final int f101893b;

        /* renamed from: a */
        public int m108901a() {
            return this.f101892a;
        }

        /* renamed from: b */
        public int m108902b() {
            return this.f101893b;
        }

        public a(int i11, int i12) {
            this.f101892a = i11;
            this.f101893b = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.decoder.g$b */
    public static final class b {

        /* renamed from: a */
        public final int f101894a;

        /* renamed from: b */
        public final a[] f101895b;

        /* renamed from: a */
        public a[] m108903a() {
            return this.f101895b;
        }

        /* renamed from: b */
        public int m108904b() {
            return this.f101894a;
        }

        /* renamed from: c */
        public int m108905c() {
            int iM108901a = 0;
            for (a aVar : this.f101895b) {
                iM108901a += aVar.m108901a();
            }
            return iM108901a;
        }

        /* renamed from: d */
        public int m108906d() {
            return this.f101894a * m108905c();
        }

        public b(int i11, a... aVarArr) {
            this.f101894a = i11;
            this.f101895b = aVarArr;
        }
    }

    /* renamed from: b */
    public static C27061g[] m108891b() {
        return new C27061g[]{new C27061g(1, new int[0], new b(7, new a(1, 19)), new b(10, new a(1, 16)), new b(13, new a(1, 13)), new b(17, new a(1, 9))), new C27061g(2, new int[]{6, 18}, new b(10, new a(1, 34)), new b(16, new a(1, 28)), new b(22, new a(1, 22)), new b(28, new a(1, 16))), new C27061g(3, new int[]{6, 22}, new b(15, new a(1, 55)), new b(26, new a(1, 44)), new b(18, new a(2, 17)), new b(22, new a(2, 13))), new C27061g(4, new int[]{6, 26}, new b(20, new a(1, 80)), new b(18, new a(2, 32)), new b(26, new a(2, 24)), new b(16, new a(4, 9))), new C27061g(5, new int[]{6, 30}, new b(26, new a(1, 108)), new b(24, new a(2, 43)), new b(18, new a(2, 15), new a(2, 16)), new b(22, new a(2, 11), new a(2, 12))), new C27061g(6, new int[]{6, 34}, new b(18, new a(2, 68)), new b(16, new a(4, 27)), new b(24, new a(4, 19)), new b(28, new a(4, 15))), new C27061g(7, new int[]{6, 22, 38}, new b(20, new a(2, 78)), new b(18, new a(4, 31)), new b(18, new a(2, 14), new a(4, 15)), new b(26, new a(4, 13), new a(1, 14))), new C27061g(8, new int[]{6, 24, 42}, new b(24, new a(2, 97)), new b(22, new a(2, 38), new a(2, 39)), new b(22, new a(4, 18), new a(2, 19)), new b(26, new a(4, 14), new a(2, 15))), new C27061g(9, new int[]{6, 26, 46}, new b(30, new a(2, 116)), new b(22, new a(3, 36), new a(2, 37)), new b(20, new a(4, 16), new a(4, 17)), new b(24, new a(4, 12), new a(4, 13))), new C27061g(10, new int[]{6, 28, 50}, new b(18, new a(2, 68), new a(2, 69)), new b(26, new a(4, 43), new a(1, 44)), new b(24, new a(6, 19), new a(2, 20)), new b(28, new a(6, 15), new a(2, 16))), new C27061g(11, new int[]{6, 30, 54}, new b(20, new a(4, 81)), new b(30, new a(1, 50), new a(4, 51)), new b(28, new a(4, 22), new a(4, 23)), new b(24, new a(3, 12), new a(8, 13))), new C27061g(12, new int[]{6, 32, 58}, new b(24, new a(2, 92), new a(2, 93)), new b(22, new a(6, 36), new a(2, 37)), new b(26, new a(4, 20), new a(6, 21)), new b(28, new a(7, 14), new a(4, 15))), new C27061g(13, new int[]{6, 34, 62}, new b(26, new a(4, 107)), new b(22, new a(8, 37), new a(1, 38)), new b(24, new a(8, 20), new a(4, 21)), new b(22, new a(12, 11), new a(4, 12))), new C27061g(14, new int[]{6, 26, 46, 66}, new b(30, new a(3, 115), new a(1, 116)), new b(24, new a(4, 40), new a(5, 41)), new b(20, new a(11, 16), new a(5, 17)), new b(24, new a(11, 12), new a(5, 13))), new C27061g(15, new int[]{6, 26, 48, 70}, new b(22, new a(5, 87), new a(1, 88)), new b(24, new a(5, 41), new a(5, 42)), new b(30, new a(5, 24), new a(7, 25)), new b(24, new a(11, 12), new a(7, 13))), new C27061g(16, new int[]{6, 26, 50, 74}, new b(24, new a(5, 98), new a(1, 99)), new b(28, new a(7, 45), new a(3, 46)), new b(24, new a(15, 19), new a(2, 20)), new b(30, new a(3, 15), new a(13, 16))), new C27061g(17, new int[]{6, 30, 54, 78}, new b(28, new a(1, 107), new a(5, 108)), new b(28, new a(10, 46), new a(1, 47)), new b(28, new a(1, 22), new a(15, 23)), new b(28, new a(2, 14), new a(17, 15))), new C27061g(18, new int[]{6, 30, 56, 82}, new b(30, new a(5, 120), new a(1, 121)), new b(26, new a(9, 43), new a(4, 44)), new b(28, new a(17, 22), new a(1, 23)), new b(28, new a(2, 14), new a(19, 15))), new C27061g(19, new int[]{6, 30, 58, 86}, new b(28, new a(3, 113), new a(4, 114)), new b(26, new a(3, 44), new a(11, 45)), new b(26, new a(17, 21), new a(4, 22)), new b(26, new a(9, 13), new a(16, 14))), new C27061g(20, new int[]{6, 34, 62, 90}, new b(28, new a(3, 107), new a(5, 108)), new b(26, new a(3, 41), new a(13, 42)), new b(30, new a(15, 24), new a(5, 25)), new b(28, new a(15, 15), new a(10, 16))), new C27061g(21, new int[]{6, 28, 50, 72, 94}, new b(28, new a(4, 116), new a(4, 117)), new b(26, new a(17, 42)), new b(28, new a(17, 22), new a(6, 23)), new b(30, new a(19, 16), new a(6, 17))), new C27061g(22, new int[]{6, 26, 50, 74, 98}, new b(28, new a(2, 111), new a(7, 112)), new b(28, new a(17, 46)), new b(30, new a(7, 24), new a(16, 25)), new b(24, new a(34, 13))), new C27061g(23, new int[]{6, 30, 54, 78, 102}, new b(30, new a(4, 121), new a(5, 122)), new b(28, new a(4, 47), new a(14, 48)), new b(30, new a(11, 24), new a(14, 25)), new b(30, new a(16, 15), new a(14, 16))), new C27061g(24, new int[]{6, 28, 54, 80, 106}, new b(30, new a(6, 117), new a(4, 118)), new b(28, new a(6, 45), new a(14, 46)), new b(30, new a(11, 24), new a(16, 25)), new b(30, new a(30, 16), new a(2, 17))), new C27061g(25, new int[]{6, 32, 58, 84, 110}, new b(26, new a(8, 106), new a(4, 107)), new b(28, new a(8, 47), new a(13, 48)), new b(30, new a(7, 24), new a(22, 25)), new b(30, new a(22, 15), new a(13, 16))), new C27061g(26, new int[]{6, 30, 58, 86, 114}, new b(28, new a(10, 114), new a(2, 115)), new b(28, new a(19, 46), new a(4, 47)), new b(28, new a(28, 22), new a(6, 23)), new b(30, new a(33, 16), new a(4, 17))), new C27061g(27, new int[]{6, 34, 62, 90, 118}, new b(30, new a(8, 122), new a(4, 123)), new b(28, new a(22, 45), new a(3, 46)), new b(30, new a(8, 23), new a(26, 24)), new b(30, new a(12, 15), new a(28, 16))), new C27061g(28, new int[]{6, 26, 50, 74, 98, 122}, new b(30, new a(3, 117), new a(10, 118)), new b(28, new a(3, 45), new a(23, 46)), new b(30, new a(4, 24), new a(31, 25)), new b(30, new a(11, 15), new a(31, 16))), new C27061g(29, new int[]{6, 30, 54, 78, 102, 126}, new b(30, new a(7, 116), new a(7, 117)), new b(28, new a(21, 45), new a(7, 46)), new b(30, new a(1, 23), new a(37, 24)), new b(30, new a(19, 15), new a(26, 16))), new C27061g(30, new int[]{6, 26, 52, 78, 104, 130}, new b(30, new a(5, 115), new a(10, 116)), new b(28, new a(19, 47), new a(10, 48)), new b(30, new a(15, 24), new a(25, 25)), new b(30, new a(23, 15), new a(25, 16))), new C27061g(31, new int[]{6, 30, 56, 82, 108, 134}, new b(30, new a(13, 115), new a(3, 116)), new b(28, new a(2, 46), new a(29, 47)), new b(30, new a(42, 24), new a(1, 25)), new b(30, new a(23, 15), new a(28, 16))), new C27061g(32, new int[]{6, 34, 60, 86, 112, 138}, new b(30, new a(17, 115)), new b(28, new a(10, 46), new a(23, 47)), new b(30, new a(10, 24), new a(35, 25)), new b(30, new a(19, 15), new a(35, 16))), new C27061g(33, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0}, new b(30, new a(17, 115), new a(1, 116)), new b(28, new a(14, 46), new a(21, 47)), new b(30, new a(29, 24), new a(19, 25)), new b(30, new a(11, 15), new a(46, 16))), new C27061g(34, new int[]{6, 34, 62, 90, 118, 146}, new b(30, new a(13, 115), new a(6, 116)), new b(28, new a(14, 46), new a(23, 47)), new b(30, new a(44, 24), new a(7, 25)), new b(30, new a(59, 16), new a(1, 17))), new C27061g(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new b(30, new a(12, 121), new a(7, 122)), new b(28, new a(12, 47), new a(26, 48)), new b(30, new a(39, 24), new a(14, 25)), new b(30, new a(22, 15), new a(41, 16))), new C27061g(36, new int[]{6, 24, 50, 76, 102, 128, InterfaceC32369r.f125147H0}, new b(30, new a(6, 121), new a(14, 122)), new b(28, new a(6, 47), new a(34, 48)), new b(30, new a(46, 24), new a(10, 25)), new b(30, new a(2, 15), new a(64, 16))), new C27061g(37, new int[]{6, 28, 54, 80, 106, InterfaceC32369r.f125242t0, InterfaceC32369r.f125155L0}, new b(30, new a(17, 122), new a(4, 123)), new b(28, new a(29, 46), new a(14, 47)), new b(30, new a(49, 24), new a(10, 25)), new b(30, new a(24, 15), new a(46, 16))), new C27061g(38, new int[]{6, 32, 58, 84, 110, InterfaceC32369r.f125245u0, 162}, new b(30, new a(4, 122), new a(18, 123)), new b(28, new a(13, 46), new a(32, 47)), new b(30, new a(48, 24), new a(14, 25)), new b(30, new a(42, 15), new a(32, 16))), new C27061g(39, new int[]{6, 26, 54, 82, 110, 138, InterfaceC32369r.f125171T0}, new b(30, new a(20, 117), new a(4, 118)), new b(28, new a(40, 47), new a(7, 48)), new b(30, new a(43, 24), new a(22, 25)), new b(30, new a(10, 15), new a(67, 16))), new C27061g(40, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, InterfaceC32369r.f125177W0}, new b(30, new a(19, 118), new a(6, 119)), new b(28, new a(18, 47), new a(31, 48)), new b(30, new a(34, 24), new a(34, 25)), new b(30, new a(20, 15), new a(61, 16)))};
    }

    /* renamed from: i */
    public static C27061g m108894i(int i11) {
        if (i11 < 1 || i11 > 40) {
            throw new IllegalArgumentException();
        }
        return f101887f[i11 - 1];
    }

    /* renamed from: g */
    public static C27061g m108893g(int i11) throws FormatException {
        if (i11 % 4 != 1) {
            throw FormatException.getFormatInstance();
        }
        try {
            return m108894i((i11 - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: d */
    public int[] m108896d() {
        return this.f101889b;
    }

    /* renamed from: e */
    public int m108897e() {
        return (this.f101888a * 4) + 17;
    }

    /* renamed from: f */
    public b m108898f(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f101890c[errorCorrectionLevel.ordinal()];
    }

    /* renamed from: h */
    public int m108899h() {
        return this.f101891d;
    }

    /* renamed from: j */
    public int m108900j() {
        return this.f101888a;
    }

    public String toString() {
        return String.valueOf(this.f101888a);
    }

    public C27061g(int i11, int[] iArr, b... bVarArr) {
        this.f101888a = i11;
        this.f101889b = iArr;
        this.f101890c = bVarArr;
        int iM108904b = bVarArr[0].m108904b();
        int iM108901a = 0;
        for (a aVar : bVarArr[0].m108903a()) {
            iM108901a += aVar.m108901a() * (aVar.m108902b() + iM108904b);
        }
        this.f101891d = iM108901a;
    }

    /* renamed from: c */
    public static C27061g m108892c(int i11) {
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = f101886e;
            if (i13 < iArr.length) {
                int i15 = iArr[i13];
                if (i15 == i11) {
                    return m108894i(i13 + 7);
                }
                int iM108886e = C27059e.m108886e(i11, i15);
                if (iM108886e < i12) {
                    i14 = i13 + 7;
                    i12 = iM108886e;
                }
                i13++;
            } else {
                if (i12 <= 3) {
                    return m108894i(i14);
                }
                return null;
            }
        }
    }

    /* renamed from: a */
    public C33702b m108895a() {
        int iM108897e = m108897e();
        C33702b c33702b = new C33702b(iM108897e);
        c33702b.m136479v(0, 0, 9, 9);
        int i11 = iM108897e - 8;
        c33702b.m136479v(i11, 0, 8, 9);
        c33702b.m136479v(0, i11, 9, 8);
        int length = this.f101889b.length;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = this.f101889b[i12] - 2;
            for (int i14 = 0; i14 < length; i14++) {
                if ((i12 != 0 || (i14 != 0 && i14 != length - 1)) && (i12 != length - 1 || i14 != 0)) {
                    c33702b.m136479v(this.f101889b[i14] - 2, i13, 5, 5);
                }
            }
        }
        int i15 = iM108897e - 17;
        c33702b.m136479v(6, 9, 1, i15);
        c33702b.m136479v(9, 6, i15, 1);
        if (this.f101888a > 6) {
            int i16 = iM108897e - 11;
            c33702b.m136479v(i16, 0, 3, 6);
            c33702b.m136479v(0, i16, 6, 3);
        }
        return c33702b;
    }
}
