package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.decoder.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26960d {

    /* renamed from: h */
    public static final C26960d[] f101526h = m108446a();

    /* renamed from: a */
    public final int f101527a;

    /* renamed from: b */
    public final int f101528b;

    /* renamed from: c */
    public final int f101529c;

    /* renamed from: d */
    public final int f101530d;

    /* renamed from: e */
    public final int f101531e;

    /* renamed from: f */
    public final c f101532f;

    /* renamed from: g */
    public final int f101533g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.decoder.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f101534a;

        /* renamed from: b */
        public final int f101535b;

        public b(int i11, int i12) {
            this.f101534a = i11;
            this.f101535b = i12;
        }

        /* renamed from: a */
        public int m108455a() {
            return this.f101534a;
        }

        /* renamed from: b */
        public int m108456b() {
            return this.f101535b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.decoder.d$c */
    public static final class c {

        /* renamed from: a */
        public final int f101536a;

        /* renamed from: b */
        public final b[] f101537b;

        /* renamed from: a */
        public b[] m108457a() {
            return this.f101537b;
        }

        /* renamed from: b */
        public int m108458b() {
            return this.f101536a;
        }

        public c(int i11, b bVar) {
            this.f101536a = i11;
            this.f101537b = new b[]{bVar};
        }

        public c(int i11, b bVar, b bVar2) {
            this.f101536a = i11;
            this.f101537b = new b[]{bVar, bVar2};
        }
    }

    /* renamed from: a */
    public static C26960d[] m108446a() {
        int i11 = 1;
        int i12 = 5;
        C26960d c26960d = new C26960d(1, 10, 10, 8, 8, new c(i12, new b(i11, 3)));
        C26960d c26960d2 = new C26960d(2, 12, 12, 10, 10, new c(7, new b(i11, i12)));
        C26960d c26960d3 = new C26960d(3, 14, 14, 12, 12, new c(10, new b(i11, 8)));
        int i13 = 12;
        C26960d c26960d4 = new C26960d(4, 16, 16, 14, 14, new c(i13, new b(i11, i13)));
        C26960d c26960d5 = new C26960d(5, 18, 18, 16, 16, new c(14, new b(i11, 18)));
        C26960d c26960d6 = new C26960d(6, 20, 20, 18, 18, new c(18, new b(i11, 22)));
        C26960d c26960d7 = new C26960d(7, 22, 22, 20, 20, new c(20, new b(i11, 30)));
        int i14 = 36;
        C26960d c26960d8 = new C26960d(8, 24, 24, 22, 22, new c(24, new b(i11, i14)));
        C26960d c26960d9 = new C26960d(9, 26, 26, 24, 24, new c(28, new b(i11, 44)));
        C26960d c26960d10 = new C26960d(10, 32, 32, 14, 14, new c(i14, new b(i11, 62)));
        int i15 = 42;
        C26960d c26960d11 = new C26960d(11, 36, 36, 16, 16, new c(i15, new b(i11, 86)));
        int i16 = 114;
        int i17 = 48;
        C26960d c26960d12 = new C26960d(12, 40, 40, 18, 18, new c(i17, new b(i11, i16)));
        int i18 = 144;
        int i19 = 56;
        C26960d c26960d13 = new C26960d(13, 44, 44, 20, 20, new c(i19, new b(i11, i18)));
        C26960d c26960d14 = new C26960d(14, 48, 48, 22, 22, new c(68, new b(i11, InterfaceC32369r.f125186a1)));
        int i21 = 2;
        C26960d c26960d15 = new C26960d(15, 52, 52, 24, 24, new c(i15, new b(i21, 102)));
        C26960d c26960d16 = new C26960d(16, 64, 64, 14, 14, new c(i19, new b(i21, 140)));
        int i22 = 4;
        C26960d c26960d17 = new C26960d(17, 72, 72, 16, 16, new c(i14, new b(i22, 92)));
        C26960d c26960d18 = new C26960d(18, 80, 80, 18, 18, new c(i17, new b(i22, i16)));
        C26960d c26960d19 = new C26960d(19, 88, 88, 20, 20, new c(i19, new b(i22, i18)));
        C26960d c26960d20 = new C26960d(20, 96, 96, 22, 22, new c(68, new b(i22, InterfaceC32369r.f125186a1)));
        int i23 = 6;
        C26960d c26960d21 = new C26960d(21, 104, 104, 24, 24, new c(i19, new b(i23, InterfaceC32369r.f125245u0)));
        C26960d c26960d22 = new C26960d(22, 120, 120, 18, 18, new c(68, new b(i23, InterfaceC32369r.f125189b1)));
        C26960d c26960d23 = new C26960d(23, InterfaceC32369r.f125242t0, InterfaceC32369r.f125242t0, 20, 20, new c(62, new b(8, InterfaceC32369r.f125165Q0)));
        C26960d c26960d24 = new C26960d(24, 144, 144, 22, 22, new c(62, new b(8, InterfaceC32369r.f125151J0), new b(i21, InterfaceC32369r.f125149I0)));
        int i24 = 1;
        C26960d c26960d25 = new C26960d(25, 8, 18, 6, 16, new c(7, new b(i24, 5)));
        C26960d c26960d26 = new C26960d(26, 8, 32, 6, 14, new c(11, new b(i24, 10)));
        int i25 = 1;
        C26960d c26960d27 = new C26960d(27, 12, 26, 10, 24, new c(14, new b(i25, 16)));
        C26960d c26960d28 = new C26960d(28, 12, 36, 10, 16, new c(18, new b(i25, 22)));
        int i26 = 32;
        C26960d c26960d29 = new C26960d(29, 16, 36, 14, 16, new c(24, new b(1, i26)));
        int i27 = 1;
        C26960d c26960d30 = new C26960d(30, 16, 48, 14, 22, new c(28, new b(i27, 49)));
        C26960d c26960d31 = new C26960d(31, 8, 48, 6, 22, new c(15, new b(i27, 18)));
        int i28 = 1;
        C26960d c26960d32 = new C26960d(32, 8, 64, 6, 14, new c(18, new b(i28, 24)));
        C26960d c26960d33 = new C26960d(33, 8, 80, 6, 18, new c(22, new b(i28, i26)));
        int i29 = 38;
        int i31 = 1;
        return new C26960d[]{c26960d, c26960d2, c26960d3, c26960d4, c26960d5, c26960d6, c26960d7, c26960d8, c26960d9, c26960d10, c26960d11, c26960d12, c26960d13, c26960d14, c26960d15, c26960d16, c26960d17, c26960d18, c26960d19, c26960d20, c26960d21, c26960d22, c26960d23, c26960d24, c26960d25, c26960d26, c26960d27, c26960d28, c26960d29, c26960d30, c26960d31, c26960d32, c26960d33, new C26960d(34, 8, 96, 6, 22, new c(28, new b(1, i29))), new C26960d(35, 8, 120, 6, 18, new c(i26, new b(1, 49))), new C26960d(36, 8, 144, 6, 22, new c(i14, new b(1, 63))), new C26960d(37, 12, 64, 10, 14, new c(27, new b(1, 43))), new C26960d(38, 12, 88, 10, 20, new c(i14, new b(i31, 64))), new C26960d(39, 16, 64, 14, 14, new c(i14, new b(i31, 62))), new C26960d(40, 20, 36, 18, 16, new c(28, new b(i31, 44))), new C26960d(41, 20, 44, 18, 20, new c(34, new b(i31, i19))), new C26960d(42, 20, 64, 18, 14, new c(42, new b(1, 84))), new C26960d(43, 22, 48, 20, 22, new c(i29, new b(1, 72))), new C26960d(44, 24, 48, 22, 22, new c(41, new b(1, 80))), new C26960d(45, 24, 64, 22, 14, new c(46, new b(1, 108))), new C26960d(46, 26, 40, 24, 18, new c(i29, new b(1, 70))), new C26960d(47, 26, 48, 24, 22, new c(42, new b(1, 90))), new C26960d(48, 26, 64, 24, 14, new c(50, new b(1, 118)))};
    }

    /* renamed from: h */
    public static C26960d m108447h(int i11, int i12) throws FormatException {
        if ((i11 & 1) != 0 || (i12 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        for (C26960d c26960d : f101526h) {
            if (c26960d.f101528b == i11 && c26960d.f101529c == i12) {
                return c26960d;
            }
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: b */
    public int m108448b() {
        return this.f101531e;
    }

    /* renamed from: c */
    public int m108449c() {
        return this.f101530d;
    }

    /* renamed from: d */
    public c m108450d() {
        return this.f101532f;
    }

    /* renamed from: e */
    public int m108451e() {
        return this.f101529c;
    }

    /* renamed from: f */
    public int m108452f() {
        return this.f101528b;
    }

    /* renamed from: g */
    public int m108453g() {
        return this.f101533g;
    }

    /* renamed from: i */
    public int m108454i() {
        return this.f101527a;
    }

    public String toString() {
        return String.valueOf(this.f101527a);
    }

    public C26960d(int i11, int i12, int i13, int i14, int i15, c cVar) {
        this.f101527a = i11;
        this.f101528b = i12;
        this.f101529c = i13;
        this.f101530d = i14;
        this.f101531e = i15;
        this.f101532f = cVar;
        int iM108458b = cVar.m108458b();
        int iM108455a = 0;
        for (b bVar : cVar.m108457a()) {
            iM108455a += bVar.m108455a() * (bVar.m108456b() + iM108458b);
        }
        this.f101533g = iM108455a;
    }
}
