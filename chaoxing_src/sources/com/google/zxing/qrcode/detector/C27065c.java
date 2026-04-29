package com.google.zxing.qrcode.detector;

import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.decoder.C27061g;
import java.util.Map;
import p637hx.AbstractC33711k;
import p637hx.C33702b;
import p637hx.C33706f;
import p637hx.C33714n;
import p665ix.C34986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.detector.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27065c {

    /* renamed from: a */
    public final C33702b f101915a;

    /* renamed from: b */
    public InterfaceC26986m f101916b;

    /* renamed from: e */
    public C33706f m108939e() throws NotFoundException, FormatException {
        return m108940f(null);
    }

    /* renamed from: d */
    public static C33714n m108935d(C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4, int i11) {
        float fM108620c;
        float fM108621d;
        float f11;
        float f12 = i11 - 3.5f;
        if (c26985l4 != null) {
            fM108620c = c26985l4.m108620c();
            fM108621d = c26985l4.m108621d();
            f11 = f12 - 3.0f;
        } else {
            fM108620c = (c26985l2.m108620c() - c26985l.m108620c()) + c26985l3.m108620c();
            fM108621d = (c26985l2.m108621d() - c26985l.m108621d()) + c26985l3.m108621d();
            f11 = f12;
        }
        return C33714n.m136547b(3.5f, 3.5f, f12, 3.5f, f11, f11, 3.5f, f12, c26985l.m108620c(), c26985l.m108621d(), c26985l2.m108620c(), c26985l2.m108621d(), fM108620c, fM108621d, c26985l3.m108620c(), c26985l3.m108621d());
    }

    /* renamed from: f */
    public final C33706f m108940f(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f101916b = map == null ? null : (InterfaceC26986m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return m108944j(new FinderPatternFinder(this.f101915a, this.f101916b).m108917h(map));
    }

    /* renamed from: g */
    public final C27063a m108941g(float f11, int i11, int i12, float f12) throws NotFoundException {
        int i13 = (int) (f12 * f11);
        int iMax = Math.max(0, i11 - i13);
        int iMin = Math.min(this.f101915a.m136474o() - 1, i11 + i13) - iMax;
        float f13 = 3.0f * f11;
        if (iMin < f13) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i12 - i13);
        int iMin2 = Math.min(this.f101915a.m136470k() - 1, i12 + i13) - iMax2;
        if (iMin2 >= f13) {
            return new C27064b(this.f101915a, iMax, iMax2, iMin, iMin2, f11, this.f101916b).m108931c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: h */
    public final C33702b m108942h() {
        return this.f101915a;
    }

    /* renamed from: i */
    public final InterfaceC26986m m108943i() {
        return this.f101916b;
    }

    /* renamed from: l */
    public final float m108945l(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 1;
        boolean z11 = Math.abs(i14 - i12) > Math.abs(i13 - i11);
        if (z11) {
            i16 = i11;
            i15 = i12;
            i18 = i13;
            i17 = i14;
        } else {
            i15 = i11;
            i16 = i12;
            i17 = i13;
            i18 = i14;
        }
        int iAbs = Math.abs(i17 - i15);
        int iAbs2 = Math.abs(i18 - i16);
        int i21 = (-iAbs) / 2;
        int i22 = i15 < i17 ? 1 : -1;
        int i23 = i16 < i18 ? 1 : -1;
        int i24 = i17 + i22;
        int i25 = i15;
        int i26 = i16;
        int i27 = 0;
        while (i25 != i24) {
            boolean z12 = z11;
            int i28 = iAbs;
            if ((i27 == i19) == this.f101915a.m136467f(z11 ? i26 : i25, z11 ? i25 : i26)) {
                if (i27 == 2) {
                    return C34986a.m138943b(i25, i26, i15, i16);
                }
                i27++;
            }
            i21 += iAbs2;
            if (i21 > 0) {
                if (i26 == i18) {
                    break;
                }
                i26 += i23;
                i21 -= i28;
            }
            i25 += i22;
            iAbs = i28;
            z11 = z12;
            i19 = 1;
        }
        if (i27 == 2) {
            return C34986a.m138943b(i24, i18, i15, i16);
        }
        return Float.NaN;
    }

    public C27065c(C33702b c33702b) {
        this.f101915a = c33702b;
    }

    /* renamed from: c */
    public static int m108934c(C26985l c26985l, C26985l c26985l2, C26985l c26985l3, float f11) throws NotFoundException {
        int iM138944c = (C34986a.m138944c(C26985l.m108618b(c26985l, c26985l2) / f11) + C34986a.m138944c(C26985l.m108618b(c26985l, c26985l3) / f11)) / 2;
        int i11 = iM138944c + 7;
        int i12 = i11 & 3;
        if (i12 != 0) {
            if (i12 != 2) {
                if (i12 != 3) {
                    return i11;
                }
                throw NotFoundException.getNotFoundInstance();
            }
            return iM138944c + 6;
        }
        return iM138944c + 8;
    }

    /* renamed from: k */
    public static C33702b m108936k(C33702b c33702b, C33714n c33714n, int i11) throws NotFoundException {
        return AbstractC33711k.m136531b().mo136505d(c33702b, i11, i11, c33714n);
    }

    /* renamed from: a */
    public final float m108937a(C26985l c26985l, C26985l c26985l2, C26985l c26985l3) {
        return (m108938b(c26985l, c26985l2) + m108938b(c26985l, c26985l3)) / 2.0f;
    }

    /* renamed from: b */
    public final float m108938b(C26985l c26985l, C26985l c26985l2) {
        float fM108946m = m108946m((int) c26985l.m108620c(), (int) c26985l.m108621d(), (int) c26985l2.m108620c(), (int) c26985l2.m108621d());
        float fM108946m2 = m108946m((int) c26985l2.m108620c(), (int) c26985l2.m108621d(), (int) c26985l.m108620c(), (int) c26985l.m108621d());
        if (Float.isNaN(fM108946m)) {
            return fM108946m2 / 7.0f;
        }
        if (Float.isNaN(fM108946m2)) {
            return fM108946m / 7.0f;
        }
        return (fM108946m + fM108946m2) / 14.0f;
    }

    /* renamed from: j */
    public final C33706f m108944j(C27067e c27067e) throws NotFoundException, FormatException {
        C27063a c27063aM108941g;
        C26985l[] c26985lArr;
        C27066d c27066dM108952b = c27067e.m108952b();
        C27066d c27066dM108953c = c27067e.m108953c();
        C27066d c27066dM108951a = c27067e.m108951a();
        float fM108937a = m108937a(c27066dM108952b, c27066dM108953c, c27066dM108951a);
        if (fM108937a >= 1.0f) {
            int iM108934c = m108934c(c27066dM108952b, c27066dM108953c, c27066dM108951a, fM108937a);
            C27061g c27061gM108893g = C27061g.m108893g(iM108934c);
            int iM108897e = c27061gM108893g.m108897e() - 7;
            if (c27061gM108893g.m108896d().length > 0) {
                float fM108620c = (c27066dM108953c.m108620c() - c27066dM108952b.m108620c()) + c27066dM108951a.m108620c();
                float fM108621d = (c27066dM108953c.m108621d() - c27066dM108952b.m108621d()) + c27066dM108951a.m108621d();
                float f11 = 1.0f - (3.0f / iM108897e);
                int iM108620c = (int) (c27066dM108952b.m108620c() + ((fM108620c - c27066dM108952b.m108620c()) * f11));
                int iM108621d = (int) (c27066dM108952b.m108621d() + (f11 * (fM108621d - c27066dM108952b.m108621d())));
                for (int i11 = 4; i11 <= 16; i11 <<= 1) {
                    try {
                        c27063aM108941g = m108941g(fM108937a, iM108620c, iM108621d, i11);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
                c27063aM108941g = null;
            } else {
                c27063aM108941g = null;
            }
            C33702b c33702bM108936k = m108936k(this.f101915a, m108935d(c27066dM108952b, c27066dM108953c, c27066dM108951a, c27063aM108941g, iM108934c), iM108934c);
            if (c27063aM108941g == null) {
                c26985lArr = new C26985l[]{c27066dM108951a, c27066dM108952b, c27066dM108953c};
            } else {
                c26985lArr = new C26985l[]{c27066dM108951a, c27066dM108952b, c27066dM108953c, c27063aM108941g};
            }
            return new C33706f(c33702bM108936k, c26985lArr);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: m */
    public final float m108946m(int i11, int i12, int i13, int i14) {
        float fM136474o;
        float fM136470k;
        float fM108945l = m108945l(i11, i12, i13, i14);
        int iM136474o = i11 - (i13 - i11);
        int iM136470k = 0;
        if (iM136474o < 0) {
            fM136474o = i11 / (i11 - iM136474o);
            iM136474o = 0;
        } else if (iM136474o >= this.f101915a.m136474o()) {
            fM136474o = ((this.f101915a.m136474o() - 1) - i11) / (iM136474o - i11);
            iM136474o = this.f101915a.m136474o() - 1;
        } else {
            fM136474o = 1.0f;
        }
        float f11 = i12;
        int i15 = (int) (f11 - ((i14 - i12) * fM136474o));
        if (i15 < 0) {
            fM136470k = f11 / (i12 - i15);
        } else if (i15 >= this.f101915a.m136470k()) {
            fM136470k = ((this.f101915a.m136470k() - 1) - i12) / (i15 - i12);
            iM136470k = this.f101915a.m136470k() - 1;
        } else {
            iM136470k = i15;
            fM136470k = 1.0f;
        }
        return (fM108945l + m108945l(i11, i12, (int) (i11 + ((iM136474o - i11) * fM136470k)), iM136470k)) - 1.0f;
    }
}
