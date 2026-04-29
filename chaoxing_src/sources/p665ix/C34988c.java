package p665ix;

import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ix.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34988c {

    /* renamed from: h */
    public static final int f132396h = 10;

    /* renamed from: i */
    public static final int f132397i = 1;

    /* renamed from: a */
    public final C33702b f132398a;

    /* renamed from: b */
    public final int f132399b;

    /* renamed from: c */
    public final int f132400c;

    /* renamed from: d */
    public final int f132401d;

    /* renamed from: e */
    public final int f132402e;

    /* renamed from: f */
    public final int f132403f;

    /* renamed from: g */
    public final int f132404g;

    public C34988c(C33702b c33702b) throws NotFoundException {
        this(c33702b, 10, c33702b.m136474o() / 2, c33702b.m136470k() / 2);
    }

    /* renamed from: b */
    public final boolean m138950b(int i11, int i12, int i13, boolean z11) {
        if (z11) {
            while (i11 <= i12) {
                if (this.f132398a.m136467f(i11, i13)) {
                    return true;
                }
                i11++;
            }
            return false;
        }
        while (i11 <= i12) {
            if (this.f132398a.m136467f(i13, i11)) {
                return true;
            }
            i11++;
        }
        return false;
    }

    public C34988c(C33702b c33702b, int i11, int i12, int i13) throws NotFoundException {
        this.f132398a = c33702b;
        int iM136470k = c33702b.m136470k();
        this.f132399b = iM136470k;
        int iM136474o = c33702b.m136474o();
        this.f132400c = iM136474o;
        int i14 = i11 / 2;
        int i15 = i12 - i14;
        this.f132401d = i15;
        int i16 = i12 + i14;
        this.f132402e = i16;
        int i17 = i13 - i14;
        this.f132404g = i17;
        int i18 = i13 + i14;
        this.f132403f = i18;
        if (i17 < 0 || i15 < 0 || i18 >= iM136470k || i16 >= iM136474o) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: c */
    public C26985l[] m138951c() throws NotFoundException {
        int i11 = this.f132401d;
        int i12 = this.f132402e;
        int i13 = this.f132404g;
        int i14 = this.f132403f;
        boolean z11 = false;
        boolean z12 = true;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        while (z12) {
            boolean zM138950b = true;
            boolean z17 = false;
            while (true) {
                if ((!zM138950b && z13) || i12 >= this.f132400c) {
                    break;
                }
                zM138950b = m138950b(i13, i14, i12, false);
                if (zM138950b) {
                    i12++;
                    z13 = true;
                    z17 = true;
                } else if (!z13) {
                    i12++;
                }
            }
            if (i12 < this.f132400c) {
                boolean zM138950b2 = true;
                while (true) {
                    if ((!zM138950b2 && z14) || i14 >= this.f132399b) {
                        break;
                    }
                    zM138950b2 = m138950b(i11, i12, i14, true);
                    if (zM138950b2) {
                        i14++;
                        z14 = true;
                        z17 = true;
                    } else if (!z14) {
                        i14++;
                    }
                }
                if (i14 < this.f132399b) {
                    boolean zM138950b3 = true;
                    while (true) {
                        if ((!zM138950b3 && z15) || i11 < 0) {
                            break;
                        }
                        zM138950b3 = m138950b(i13, i14, i11, false);
                        if (zM138950b3) {
                            i11--;
                            z15 = true;
                            z17 = true;
                        } else if (!z15) {
                            i11--;
                        }
                    }
                    if (i11 >= 0) {
                        z12 = z17;
                        boolean zM138950b4 = true;
                        while (true) {
                            if ((!zM138950b4 && z16) || i13 < 0) {
                                break;
                            }
                            zM138950b4 = m138950b(i11, i12, i13, true);
                            if (zM138950b4) {
                                i13--;
                                z12 = true;
                                z16 = true;
                            } else if (!z16) {
                                i13--;
                            }
                        }
                        if (i13 < 0) {
                        }
                    }
                }
            }
            z11 = true;
            break;
        }
        if (z11) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i15 = i12 - i11;
        C26985l c26985lM138952d = null;
        C26985l c26985lM138952d2 = null;
        for (int i16 = 1; c26985lM138952d2 == null && i16 < i15; i16++) {
            c26985lM138952d2 = m138952d(i11, i14 - i16, i11 + i16, i14);
        }
        if (c26985lM138952d2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        C26985l c26985lM138952d3 = null;
        for (int i17 = 1; c26985lM138952d3 == null && i17 < i15; i17++) {
            c26985lM138952d3 = m138952d(i11, i13 + i17, i11 + i17, i13);
        }
        if (c26985lM138952d3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        C26985l c26985lM138952d4 = null;
        for (int i18 = 1; c26985lM138952d4 == null && i18 < i15; i18++) {
            c26985lM138952d4 = m138952d(i12, i13 + i18, i12 - i18, i13);
        }
        if (c26985lM138952d4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i19 = 1; c26985lM138952d == null && i19 < i15; i19++) {
            c26985lM138952d = m138952d(i12, i14 - i19, i12 - i19, i14);
        }
        if (c26985lM138952d != null) {
            return m138949a(c26985lM138952d, c26985lM138952d2, c26985lM138952d4, c26985lM138952d3);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final C26985l[] m138949a(C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4) {
        float fM108620c = c26985l.m108620c();
        float fM108621d = c26985l.m108621d();
        float fM108620c2 = c26985l2.m108620c();
        float fM108621d2 = c26985l2.m108621d();
        float fM108620c3 = c26985l3.m108620c();
        float fM108621d3 = c26985l3.m108621d();
        float fM108620c4 = c26985l4.m108620c();
        float fM108621d4 = c26985l4.m108621d();
        if (fM108620c < this.f132400c / 2.0f) {
            return new C26985l[]{new C26985l(fM108620c4 - 1.0f, fM108621d4 + 1.0f), new C26985l(fM108620c2 + 1.0f, fM108621d2 + 1.0f), new C26985l(fM108620c3 - 1.0f, fM108621d3 - 1.0f), new C26985l(fM108620c + 1.0f, fM108621d - 1.0f)};
        }
        return new C26985l[]{new C26985l(fM108620c4 + 1.0f, fM108621d4 + 1.0f), new C26985l(fM108620c2 + 1.0f, fM108621d2 - 1.0f), new C26985l(fM108620c3 - 1.0f, fM108621d3 + 1.0f), new C26985l(fM108620c - 1.0f, fM108621d - 1.0f)};
    }

    /* renamed from: d */
    public final C26985l m138952d(float f11, float f12, float f13, float f14) {
        int iM138944c = C34986a.m138944c(C34986a.m138942a(f11, f12, f13, f14));
        float f15 = iM138944c;
        float f16 = (f13 - f11) / f15;
        float f17 = (f14 - f12) / f15;
        for (int i11 = 0; i11 < iM138944c; i11++) {
            float f18 = i11;
            int iM138944c2 = C34986a.m138944c((f18 * f16) + f11);
            int iM138944c3 = C34986a.m138944c((f18 * f17) + f12);
            if (this.f132398a.m136467f(iM138944c2, iM138944c3)) {
                return new C26985l(iM138944c2, iM138944c3);
            }
        }
        return null;
    }
}
