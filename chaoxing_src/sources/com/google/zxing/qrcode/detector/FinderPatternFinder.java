package com.google.zxing.qrcode.detector;

import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FinderPatternFinder {

    /* renamed from: f */
    public static final int f101896f = 2;

    /* renamed from: g */
    public static final EstimatedModuleComparator f101897g = new EstimatedModuleComparator();

    /* renamed from: h */
    public static final int f101898h = 3;

    /* renamed from: i */
    public static final int f101899i = 97;

    /* renamed from: a */
    public final C33702b f101900a;

    /* renamed from: b */
    public final List<C27066d> f101901b;

    /* renamed from: c */
    public boolean f101902c;

    /* renamed from: d */
    public final int[] f101903d;

    /* renamed from: e */
    public final InterfaceC26986m f101904e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EstimatedModuleComparator implements Comparator<C27066d>, Serializable {
        private EstimatedModuleComparator() {
        }

        @Override // java.util.Comparator
        public int compare(C27066d c27066d, C27066d c27066d2) {
            return Float.compare(c27066d.m108950i(), c27066d2.m108950i());
        }
    }

    public FinderPatternFinder(C33702b c33702b) {
        this(c33702b, null);
    }

    /* renamed from: a */
    public static float m108907a(int[] iArr, int i11) {
        return ((i11 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: f */
    public static void m108908f(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    /* renamed from: g */
    public static void m108909g(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* renamed from: j */
    public static boolean m108910j(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 7) {
            return false;
        }
        float f11 = i11 / 7.0f;
        float f12 = f11 / 2.0f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 3.0f) - ((float) iArr[2])) < 3.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: k */
    public static boolean m108911k(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 7) {
            return false;
        }
        float f11 = i11 / 7.0f;
        float f12 = f11 / 1.333f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 3.0f) - ((float) iArr[2])) < 3.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: h */
    public final C27067e m108917h(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z11 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int iM136470k = this.f101900a.m136470k();
        int iM136474o = this.f101900a.m136474o();
        int i11 = (iM136470k * 3) / 388;
        if (i11 < 3 || z11) {
            i11 = 3;
        }
        int[] iArr = new int[5];
        int i12 = i11 - 1;
        boolean zM108924q = false;
        while (i12 < iM136470k && !zM108924q) {
            m108908f(iArr);
            int i13 = 0;
            int i14 = 0;
            while (i13 < iM136474o) {
                if (this.f101900a.m136467f(i13, i12)) {
                    if ((i14 & 1) == 1) {
                        i14++;
                    }
                    iArr[i14] = iArr[i14] + 1;
                } else if ((i14 & 1) != 0) {
                    iArr[i14] = iArr[i14] + 1;
                } else if (i14 != 4) {
                    i14++;
                    iArr[i14] = iArr[i14] + 1;
                } else if (m108910j(iArr) && m108922o(iArr, i12, i13)) {
                    if (this.f101902c) {
                        zM108924q = m108924q();
                    } else {
                        int iM108918i = m108918i();
                        int i15 = iArr[2];
                        if (iM108918i > i15) {
                            i12 += (iM108918i - i15) - 2;
                            i13 = iM136474o - 1;
                        }
                    }
                    m108908f(iArr);
                    i11 = 2;
                    i14 = 0;
                } else {
                    m108909g(iArr);
                    i14 = 3;
                }
                i13++;
            }
            if (m108910j(iArr) && m108922o(iArr, i12, iM136474o)) {
                i11 = iArr[0];
                if (this.f101902c) {
                    zM108924q = m108924q();
                }
            }
            i12 += i11;
        }
        C27066d[] c27066dArrM108925r = m108925r();
        C26985l.m108619e(c27066dArrM108925r);
        return new C27067e(c27066dArrM108925r);
    }

    /* renamed from: o */
    public final boolean m108922o(int[] iArr, int i11, int i12) {
        int i13 = 0;
        int i14 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM108907a = (int) m108907a(iArr, i12);
        float fM108916e = m108916e(i11, iM108907a, iArr[2], i14);
        if (!Float.isNaN(fM108916e)) {
            int i15 = (int) fM108916e;
            float fM108915d = m108915d(iM108907a, i15, iArr[2], i14);
            if (!Float.isNaN(fM108915d) && m108914c(i15, (int) fM108915d)) {
                float f11 = i14 / 7.0f;
                while (true) {
                    if (i13 < this.f101901b.size()) {
                        C27066d c27066d = this.f101901b.get(i13);
                        if (c27066d.m108947f(f11, fM108916e, fM108915d)) {
                            this.f101901b.set(i13, c27066d.m108948g(fM108916e, fM108915d, f11));
                            break;
                        }
                        i13++;
                    } else {
                        C27066d c27066d2 = new C27066d(fM108915d, fM108916e, f11);
                        this.f101901b.add(c27066d2);
                        InterfaceC26986m interfaceC26986m = this.f101904e;
                        if (interfaceC26986m != null) {
                            interfaceC26986m.m108622a(c27066d2);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public FinderPatternFinder(C33702b c33702b, InterfaceC26986m interfaceC26986m) {
        this.f101900a = c33702b;
        this.f101901b = new ArrayList();
        this.f101903d = new int[5];
        this.f101904e = interfaceC26986m;
    }

    /* renamed from: d */
    public final float m108915d(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C33702b c33702b = this.f101900a;
        int iM136474o = c33702b.m136474o();
        int[] iArrM108919l = m108919l();
        int i18 = i11;
        while (i18 >= 0 && c33702b.m136467f(i18, i12)) {
            iArrM108919l[2] = iArrM108919l[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c33702b.m136467f(i18, i12)) {
            int i19 = iArrM108919l[1];
            if (i19 > i13) {
                break;
            }
            iArrM108919l[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM108919l[1] <= i13) {
            while (i18 >= 0 && c33702b.m136467f(i18, i12) && (i17 = iArrM108919l[0]) <= i13) {
                iArrM108919l[0] = i17 + 1;
                i18--;
            }
            if (iArrM108919l[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM136474o && c33702b.m136467f(i21, i12)) {
                iArrM108919l[2] = iArrM108919l[2] + 1;
                i21++;
            }
            if (i21 == iM136474o) {
                return Float.NaN;
            }
            while (i21 < iM136474o && !c33702b.m136467f(i21, i12) && (i16 = iArrM108919l[3]) < i13) {
                iArrM108919l[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM136474o && iArrM108919l[3] < i13) {
                while (i21 < iM136474o && c33702b.m136467f(i21, i12) && (i15 = iArrM108919l[4]) < i13) {
                    iArrM108919l[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM108919l[4];
                if (i22 < i13 && Math.abs(((((iArrM108919l[0] + iArrM108919l[1]) + iArrM108919l[2]) + iArrM108919l[3]) + i22) - i14) * 5 < i14 && m108910j(iArrM108919l)) {
                    return m108907a(iArrM108919l, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: e */
    public final float m108916e(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C33702b c33702b = this.f101900a;
        int iM136470k = c33702b.m136470k();
        int[] iArrM108919l = m108919l();
        int i18 = i11;
        while (i18 >= 0 && c33702b.m136467f(i12, i18)) {
            iArrM108919l[2] = iArrM108919l[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c33702b.m136467f(i12, i18)) {
            int i19 = iArrM108919l[1];
            if (i19 > i13) {
                break;
            }
            iArrM108919l[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM108919l[1] <= i13) {
            while (i18 >= 0 && c33702b.m136467f(i12, i18) && (i17 = iArrM108919l[0]) <= i13) {
                iArrM108919l[0] = i17 + 1;
                i18--;
            }
            if (iArrM108919l[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM136470k && c33702b.m136467f(i12, i21)) {
                iArrM108919l[2] = iArrM108919l[2] + 1;
                i21++;
            }
            if (i21 == iM136470k) {
                return Float.NaN;
            }
            while (i21 < iM136470k && !c33702b.m136467f(i12, i21) && (i16 = iArrM108919l[3]) < i13) {
                iArrM108919l[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM136470k && iArrM108919l[3] < i13) {
                while (i21 < iM136470k && c33702b.m136467f(i12, i21) && (i15 = iArrM108919l[4]) < i13) {
                    iArrM108919l[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM108919l[4];
                if (i22 < i13 && Math.abs(((((iArrM108919l[0] + iArrM108919l[1]) + iArrM108919l[2]) + iArrM108919l[3]) + i22) - i14) * 5 < i14 * 2 && m108910j(iArrM108919l)) {
                    return m108907a(iArrM108919l, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: i */
    public final int m108918i() {
        if (this.f101901b.size() <= 1) {
            return 0;
        }
        C27066d c27066d = null;
        for (C27066d c27066d2 : this.f101901b) {
            if (c27066d2.m108949h() >= 2) {
                if (c27066d != null) {
                    this.f101902c = true;
                    return ((int) (Math.abs(c27066d.m108620c() - c27066d2.m108620c()) - Math.abs(c27066d.m108621d() - c27066d2.m108621d()))) / 2;
                }
                c27066d = c27066d2;
            }
        }
        return 0;
    }

    /* renamed from: l */
    public final int[] m108919l() {
        m108908f(this.f101903d);
        return this.f101903d;
    }

    /* renamed from: m */
    public final C33702b m108920m() {
        return this.f101900a;
    }

    /* renamed from: n */
    public final List<C27066d> m108921n() {
        return this.f101901b;
    }

    /* renamed from: q */
    public final boolean m108924q() {
        int size = this.f101901b.size();
        float fAbs = 0.0f;
        int i11 = 0;
        float fM108950i = 0.0f;
        for (C27066d c27066d : this.f101901b) {
            if (c27066d.m108949h() >= 2) {
                i11++;
                fM108950i += c27066d.m108950i();
            }
        }
        if (i11 < 3) {
            return false;
        }
        float f11 = fM108950i / size;
        Iterator<C27066d> it = this.f101901b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().m108950i() - f11);
        }
        return fAbs <= fM108950i * 0.05f;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5 A[SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C27066d[] m108925r() throws NotFoundException {
        int i11;
        double d11;
        double dAbs;
        if (this.f101901b.size() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        Iterator<C27066d> it = this.f101901b.iterator();
        while (true) {
            i11 = 2;
            if (!it.hasNext()) {
                break;
            }
            if (it.next().m108949h() < 2) {
                it.remove();
            }
        }
        this.f101901b.sort(f101897g);
        C27066d[] c27066dArr = new C27066d[3];
        double d12 = Double.MAX_VALUE;
        int i12 = 0;
        while (i12 < this.f101901b.size() - i11) {
            C27066d c27066d = this.f101901b.get(i12);
            float fM108950i = c27066d.m108950i();
            i12++;
            int i13 = i12;
            while (i13 < this.f101901b.size() - 1) {
                C27066d c27066d2 = this.f101901b.get(i13);
                double dM108912t = m108912t(c27066d, c27066d2);
                i13++;
                for (int i14 = i13; i14 < this.f101901b.size(); i14++) {
                    C27066d c27066d3 = this.f101901b.get(i14);
                    if (c27066d3.m108950i() <= 1.4f * fM108950i) {
                        double dM108912t2 = m108912t(c27066d2, c27066d3);
                        double dM108912t3 = m108912t(c27066d, c27066d3);
                        if (dM108912t < dM108912t2) {
                            if (dM108912t2 <= dM108912t3) {
                                dM108912t3 = dM108912t2;
                                dM108912t2 = dM108912t3;
                            } else if (dM108912t >= dM108912t3) {
                                d11 = dM108912t3;
                                dM108912t3 = dM108912t;
                                dAbs = Math.abs(dM108912t2 - (dM108912t3 * 2.0d)) + Math.abs(dM108912t2 - (d11 * 2.0d));
                                if (dAbs >= d12) {
                                    c27066dArr[0] = c27066d;
                                    c27066dArr[1] = c27066d2;
                                    c27066dArr[2] = c27066d3;
                                    d12 = dAbs;
                                }
                            }
                            d11 = dM108912t;
                            dAbs = Math.abs(dM108912t2 - (dM108912t3 * 2.0d)) + Math.abs(dM108912t2 - (d11 * 2.0d));
                            if (dAbs >= d12) {
                            }
                        } else {
                            if (dM108912t2 >= dM108912t3) {
                                d11 = dM108912t3;
                                dM108912t3 = dM108912t2;
                            } else if (dM108912t < dM108912t3) {
                                d11 = dM108912t2;
                                dM108912t2 = dM108912t3;
                                dM108912t3 = dM108912t;
                                dAbs = Math.abs(dM108912t2 - (dM108912t3 * 2.0d)) + Math.abs(dM108912t2 - (d11 * 2.0d));
                                if (dAbs >= d12) {
                                }
                            } else {
                                d11 = dM108912t2;
                            }
                            dM108912t2 = dM108912t;
                            dAbs = Math.abs(dM108912t2 - (dM108912t3 * 2.0d)) + Math.abs(dM108912t2 - (d11 * 2.0d));
                            if (dAbs >= d12) {
                            }
                        }
                    }
                }
                i11 = 2;
            }
        }
        if (d12 != Double.MAX_VALUE) {
            return c27066dArr;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: t */
    public static double m108912t(C27066d c27066d, C27066d c27066d2) {
        double dM108620c = c27066d.m108620c() - c27066d2.m108620c();
        double dM108621d = c27066d.m108621d() - c27066d2.m108621d();
        return (dM108620c * dM108620c) + (dM108621d * dM108621d);
    }

    @Deprecated
    /* renamed from: b */
    public final void m108913b(int[] iArr) {
        m108908f(iArr);
    }

    /* renamed from: c */
    public final boolean m108914c(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int[] iArrM108919l = m108919l();
        int i16 = 0;
        while (i11 >= i16 && i12 >= i16 && this.f101900a.m136467f(i12 - i16, i11 - i16)) {
            iArrM108919l[2] = iArrM108919l[2] + 1;
            i16++;
        }
        if (iArrM108919l[2] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && !this.f101900a.m136467f(i12 - i16, i11 - i16)) {
            iArrM108919l[1] = iArrM108919l[1] + 1;
            i16++;
        }
        if (iArrM108919l[1] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && this.f101900a.m136467f(i12 - i16, i11 - i16)) {
            iArrM108919l[0] = iArrM108919l[0] + 1;
            i16++;
        }
        if (iArrM108919l[0] == 0) {
            return false;
        }
        int iM136470k = this.f101900a.m136470k();
        int iM136474o = this.f101900a.m136474o();
        int i17 = 1;
        while (true) {
            int i18 = i11 + i17;
            if (i18 >= iM136470k || (i15 = i12 + i17) >= iM136474o || !this.f101900a.m136467f(i15, i18)) {
                break;
            }
            iArrM108919l[2] = iArrM108919l[2] + 1;
            i17++;
        }
        while (true) {
            int i19 = i11 + i17;
            if (i19 >= iM136470k || (i14 = i12 + i17) >= iM136474o || this.f101900a.m136467f(i14, i19)) {
                break;
            }
            iArrM108919l[3] = iArrM108919l[3] + 1;
            i17++;
        }
        if (iArrM108919l[3] == 0) {
            return false;
        }
        while (true) {
            int i21 = i11 + i17;
            if (i21 >= iM136470k || (i13 = i12 + i17) >= iM136474o || !this.f101900a.m136467f(i13, i21)) {
                break;
            }
            iArrM108919l[4] = iArrM108919l[4] + 1;
            i17++;
        }
        if (iArrM108919l[4] == 0) {
            return false;
        }
        return m108911k(iArrM108919l);
    }

    @Deprecated
    /* renamed from: p */
    public final boolean m108923p(int[] iArr, int i11, int i12, boolean z11) {
        return m108922o(iArr, i11, i12);
    }

    @Deprecated
    /* renamed from: s */
    public final void m108926s(int[] iArr) {
        m108909g(iArr);
    }
}
