package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C26954c;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26975k {

    /* renamed from: i */
    public static final C26975k[] f101592i;

    /* renamed from: j */
    public static C26975k[] f101593j;

    /* renamed from: a */
    public final boolean f101594a;

    /* renamed from: b */
    public final int f101595b;

    /* renamed from: c */
    public final int f101596c;

    /* renamed from: d */
    public final int f101597d;

    /* renamed from: e */
    public final int f101598e;

    /* renamed from: f */
    public final int f101599f;

    /* renamed from: g */
    public final int f101600g;

    /* renamed from: h */
    public final int f101601h;

    public C26975k(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        this(z11, i11, i12, i13, i14, i15, i11, i12);
    }

    /* renamed from: n */
    public static C26975k m108579n(int i11, SymbolShapeHint symbolShapeHint) {
        return m108581p(i11, symbolShapeHint, true);
    }

    /* renamed from: p */
    public static C26975k m108581p(int i11, SymbolShapeHint symbolShapeHint, boolean z11) {
        return m108580o(i11, symbolShapeHint, null, null, z11);
    }

    static {
        C26975k[] c26975kArr = {new C26975k(false, 3, 5, 8, 8, 1), new C26975k(false, 5, 7, 10, 10, 1), new C26975k(true, 5, 7, 16, 6, 1), new C26975k(false, 8, 10, 12, 12, 1), new C26975k(true, 10, 11, 14, 6, 2), new C26975k(false, 12, 12, 14, 14, 1), new C26975k(true, 16, 14, 24, 10, 1), new C26975k(false, 18, 14, 16, 16, 1), new C26975k(false, 22, 18, 18, 18, 1), new C26975k(true, 22, 18, 16, 10, 2), new C26975k(false, 30, 20, 20, 20, 1), new C26975k(true, 32, 24, 16, 14, 2), new C26975k(false, 36, 24, 22, 22, 1), new C26975k(false, 44, 28, 24, 24, 1), new C26975k(true, 49, 28, 22, 14, 2), new C26975k(false, 62, 36, 14, 14, 4), new C26975k(false, 86, 42, 16, 16, 4), new C26975k(false, 114, 48, 18, 18, 4), new C26975k(false, 144, 56, 20, 20, 4), new C26975k(false, InterfaceC32369r.f125186a1, 68, 22, 22, 4), new C26975k(false, 204, 84, 24, 24, 4, 102, 42), new C26975k(false, 280, 112, 14, 14, 16, 140, 56), new C26975k(false, 368, 144, 16, 16, 16, 92, 36), new C26975k(false, 456, 192, 18, 18, 16, 114, 48), new C26975k(false, 576, 224, 20, 20, 16, 144, 56), new C26975k(false, 696, 272, 22, 22, 16, InterfaceC32369r.f125186a1, 68), new C26975k(false, 816, 336, 24, 24, 16, InterfaceC32369r.f125245u0, 56), new C26975k(false, 1050, 408, 18, 18, 36, InterfaceC32369r.f125189b1, 68), new C26975k(false, 1304, 496, 20, 20, 36, InterfaceC32369r.f125165Q0, 62), new C26968d()};
        f101592i = c26975kArr;
        f101593j = c26975kArr;
    }

    public C26975k(boolean z11, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f101594a = z11;
        this.f101595b = i11;
        this.f101596c = i12;
        this.f101597d = i13;
        this.f101598e = i14;
        this.f101599f = i15;
        this.f101600g = i16;
        this.f101601h = i17;
    }

    /* renamed from: m */
    public static C26975k m108578m(int i11) {
        return m108581p(i11, SymbolShapeHint.FORCE_NONE, true);
    }

    /* renamed from: o */
    public static C26975k m108580o(int i11, SymbolShapeHint symbolShapeHint, C26954c c26954c, C26954c c26954c2, boolean z11) {
        for (C26975k c26975k : f101593j) {
            if (!(symbolShapeHint == SymbolShapeHint.FORCE_SQUARE && c26975k.f101594a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || c26975k.f101594a) && ((c26954c == null || (c26975k.m108592k() >= c26954c.m108411b() && c26975k.m108591j() >= c26954c.m108410a())) && ((c26954c2 == null || (c26975k.m108592k() <= c26954c2.m108411b() && c26975k.m108591j() <= c26954c2.m108410a())) && i11 <= c26975k.f101595b)))) {
                return c26975k;
            }
        }
        if (!z11) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i11);
    }

    /* renamed from: q */
    public static C26975k m108582q(int i11, boolean z11, boolean z12) {
        return m108581p(i11, z11 ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z12);
    }

    /* renamed from: r */
    public static void m108583r(C26975k[] c26975kArr) {
        f101593j = c26975kArr;
    }

    /* renamed from: a */
    public int m108584a() {
        return this.f101595b + this.f101596c;
    }

    /* renamed from: b */
    public final int m108585b() {
        return this.f101595b;
    }

    /* renamed from: c */
    public int mo108518c(int i11) {
        return this.f101600g;
    }

    /* renamed from: d */
    public final int m108586d() {
        return this.f101596c;
    }

    /* renamed from: e */
    public final int m108587e(int i11) {
        return this.f101601h;
    }

    /* renamed from: f */
    public final int m108588f() {
        int i11 = this.f101599f;
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2 && i11 != 4) {
                if (i11 == 16) {
                    return 4;
                }
                if (i11 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i12;
    }

    /* renamed from: g */
    public int mo108519g() {
        return this.f101595b / this.f101600g;
    }

    /* renamed from: l */
    public final int m108593l() {
        int i11 = this.f101599f;
        if (i11 == 1 || i11 == 2) {
            return 1;
        }
        if (i11 == 4) {
            return 2;
        }
        if (i11 == 16) {
            return 4;
        }
        if (i11 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f101594a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f101597d);
        sb2.append('x');
        sb2.append(this.f101598e);
        sb2.append(", symbol size ");
        sb2.append(m108592k());
        sb2.append('x');
        sb2.append(m108591j());
        sb2.append(", symbol data size ");
        sb2.append(m108590i());
        sb2.append('x');
        sb2.append(m108589h());
        sb2.append(", codewords ");
        sb2.append(this.f101595b);
        sb2.append('+');
        sb2.append(this.f101596c);
        return sb2.toString();
    }

    /* renamed from: h */
    public final int m108589h() {
        return m108593l() * this.f101598e;
    }

    /* renamed from: i */
    public final int m108590i() {
        return m108588f() * this.f101597d;
    }

    /* renamed from: j */
    public final int m108591j() {
        return m108589h() + (m108593l() * 2);
    }

    /* renamed from: k */
    public final int m108592k() {
        return m108590i() + (m108588f() * 2);
    }
}
