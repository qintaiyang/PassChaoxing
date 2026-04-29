package com.huawei.hms.scankit.p319p;

import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27611d7 {

    /* renamed from: i */
    static final C27611d7[] f104042i;

    /* renamed from: j */
    private static C27611d7[] f104043j;

    /* renamed from: a */
    private final boolean f104044a;

    /* renamed from: b */
    private final int f104045b;

    /* renamed from: c */
    private final int f104046c;

    /* renamed from: d */
    public final int f104047d;

    /* renamed from: e */
    public final int f104048e;

    /* renamed from: f */
    private final int f104049f;

    /* renamed from: g */
    private final int f104050g;

    /* renamed from: h */
    private final int f104051h;

    public C27611d7(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        this(z11, i11, i12, i13, i14, i15, i11, i12);
    }

    /* renamed from: a */
    public static C27611d7 m111242a(int i11, EnumC27621e7 enumC27621e7, C27686l2 c27686l2, C27686l2 c27686l22, boolean z11) {
        for (C27611d7 c27611d7 : f104043j) {
            if (!(enumC27621e7 == EnumC27621e7.FORCE_SQUARE && c27611d7.f104044a) && ((enumC27621e7 != EnumC27621e7.FORCE_RECTANGLE || c27611d7.f104044a) && ((c27686l2 == null || (c27611d7.m111253h() >= c27686l2.m111619b() && c27611d7.m111252g() >= c27686l2.m111618a())) && ((c27686l22 == null || (c27611d7.m111253h() <= c27686l22.m111619b() && c27611d7.m111252g() <= c27686l22.m111618a())) && i11 <= c27611d7.f104045b)))) {
                return c27611d7;
            }
        }
        if (!z11) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i11);
    }

    /* renamed from: b */
    public final int m111247b() {
        return this.f104046c;
    }

    static {
        C27611d7[] c27611d7Arr = {new C27611d7(false, 3, 5, 8, 8, 1), new C27611d7(false, 5, 7, 10, 10, 1), new C27611d7(true, 5, 7, 16, 6, 1), new C27611d7(false, 8, 10, 12, 12, 1), new C27611d7(true, 10, 11, 14, 6, 2), new C27611d7(false, 12, 12, 14, 14, 1), new C27611d7(true, 16, 14, 24, 10, 1), new C27611d7(false, 18, 14, 16, 16, 1), new C27611d7(false, 22, 18, 18, 18, 1), new C27611d7(true, 22, 18, 16, 10, 2), new C27611d7(false, 30, 20, 20, 20, 1), new C27611d7(true, 32, 24, 16, 14, 2), new C27611d7(false, 36, 24, 22, 22, 1), new C27611d7(false, 44, 28, 24, 24, 1), new C27611d7(true, 49, 28, 22, 14, 2), new C27611d7(false, 62, 36, 14, 14, 4), new C27611d7(false, 86, 42, 16, 16, 4), new C27611d7(false, 114, 48, 18, 18, 4), new C27611d7(false, 144, 56, 20, 20, 4), new C27611d7(false, InterfaceC32369r.f125186a1, 68, 22, 22, 4), new C27611d7(false, 204, 84, 24, 24, 4, 102, 42), new C27611d7(false, 280, 112, 14, 14, 16, 140, 56), new C27611d7(false, 368, 144, 16, 16, 16, 92, 36), new C27611d7(false, 456, 192, 18, 18, 16, 114, 48), new C27611d7(false, 576, 224, 20, 20, 16, 144, 56), new C27611d7(false, 696, 272, 22, 22, 16, InterfaceC32369r.f125186a1, 68), new C27611d7(false, 816, 336, 24, 24, 16, InterfaceC32369r.f125245u0, 56), new C27611d7(false, 1050, 408, 18, 18, 36, InterfaceC32369r.f125189b1, 68), new C27611d7(false, 1304, 496, 20, 20, 36, InterfaceC32369r.f125165Q0, 62), new C27655i1()};
        f104042i = c27611d7Arr;
        f104043j = c27611d7Arr;
    }

    public C27611d7(boolean z11, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f104044a = z11;
        this.f104045b = i11;
        this.f104046c = i12;
        this.f104047d = i13;
        this.f104048e = i14;
        this.f104049f = i15;
        this.f104050g = i16;
        this.f104051h = i17;
    }

    /* renamed from: c */
    private int m111243c() {
        int i11 = this.f104049f;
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

    /* renamed from: i */
    private int m111244i() {
        int i11 = this.f104049f;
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

    /* renamed from: b */
    public final int m111248b(int i11) {
        return this.f104051h;
    }

    /* renamed from: d */
    public int mo111249d() {
        return this.f104045b / this.f104050g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f104044a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f104047d);
        sb2.append('x');
        sb2.append(this.f104048e);
        sb2.append(", symbol size ");
        sb2.append(m111253h());
        sb2.append('x');
        sb2.append(m111252g());
        sb2.append(", symbol data size ");
        sb2.append(m111251f());
        sb2.append('x');
        sb2.append(m111250e());
        sb2.append(", codewords ");
        sb2.append(this.f104045b);
        sb2.append('+');
        sb2.append(this.f104046c);
        return sb2.toString();
    }

    /* renamed from: e */
    public final int m111250e() {
        return m111244i() * this.f104048e;
    }

    /* renamed from: f */
    public final int m111251f() {
        return m111243c() * this.f104047d;
    }

    /* renamed from: g */
    public final int m111252g() {
        return m111250e() + (m111244i() * 2);
    }

    /* renamed from: h */
    public final int m111253h() {
        return m111251f() + (m111243c() * 2);
    }

    /* renamed from: a */
    public final int m111245a() {
        return this.f104045b;
    }

    /* renamed from: a */
    public int mo111246a(int i11) {
        return this.f104050g;
    }
}
