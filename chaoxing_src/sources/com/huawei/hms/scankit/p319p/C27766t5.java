package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27766t5 {

    /* renamed from: a */
    private static final C27577a3 f104736a = new C27577a3();

    /* renamed from: a */
    private static boolean m112108a(int i11, int i12, int i13) {
        return i12 + (-2) <= i11 && i11 <= i13 + 2;
    }

    /* renamed from: b */
    private static C27816z1 m112114b(C27586b2 c27586b2, C27586b2 c27586b22) throws C27573a {
        C27673k c27673kM112099a;
        if ((c27586b2 == null && c27586b22 == null) || (c27673kM112099a = m112099a(c27586b2, c27586b22)) == null) {
            return null;
        }
        return new C27816z1(c27673kM112099a, C27574a0.m110995a(m112097a(c27586b2), m112097a(c27586b22)));
    }

    /* renamed from: c */
    private static int m112116c(int i11) {
        return 2 << i11;
    }

    /* renamed from: a */
    public static C27789w1 m112101a(C27751s c27751s, C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64, int i11, int i12, Map<EnumC27685l1, ?> map) throws C27573a {
        C27586b2 c27586b2M112098a;
        C27574a0 c27574a0;
        int i13;
        int i14;
        C27586b2 c27586b2;
        C27751s c27751s2;
        C27816z1 c27816z1M112114b;
        C27574a0 c27574a02 = new C27574a0(c27751s, c27776u6, c27776u62, c27776u63, c27776u64);
        C27776u6 c27776u65 = c27776u6;
        C27586b2 c27586b22 = null;
        C27574a0 c27574a0M112452i = c27574a02;
        boolean z11 = true;
        C27586b2 c27586b2M112098a2 = null;
        while (true) {
            if (c27776u65 != null) {
                c27574a0 = c27574a0M112452i;
                i13 = i11;
                i14 = i12;
                c27586b2M112098a = m112098a(c27751s, c27574a0, c27776u65, true, i13, i14);
            } else {
                C27574a0 c27574a03 = c27574a0M112452i;
                c27586b2M112098a = c27586b22;
                c27574a0 = c27574a03;
                i13 = i11;
                i14 = i12;
            }
            C27776u6 c27776u66 = c27776u65;
            c27586b2 = c27586b2M112098a;
            if (c27776u63 != null) {
                c27586b2M112098a2 = m112098a(c27751s, c27574a0, c27776u63, false, i13, i14);
            }
            c27776u65 = c27776u66;
            i12 = i14;
            i11 = i13;
            c27751s2 = c27751s;
            c27816z1M112114b = m112114b(c27586b2, c27586b2M112098a2);
            if (c27816z1M112114b == null) {
                throw C27573a.m110993a();
            }
            c27574a0M112452i = c27816z1M112114b.m112452i();
            if (!z11 || c27574a0M112452i == null || (c27574a0M112452i.m111002f() >= c27574a0.m111002f() && c27574a0M112452i.m111000d() <= c27574a0.m111000d())) {
                break;
            }
            c27751s = c27751s2;
            c27586b22 = c27586b2;
            z11 = false;
        }
        c27816z1M112114b.m112448a(c27574a0);
        int iM112449f = c27816z1M112114b.m112449f() + 1;
        c27816z1M112114b.m112447a(0, c27586b2);
        c27816z1M112114b.m112447a(iM112449f, c27586b2M112098a2);
        m112105a(c27816z1M112114b, c27586b2, c27574a0, iM112449f, c27751s2, i11, i12);
        return m112102a(c27816z1M112114b, map);
    }

    /* renamed from: b */
    private static int m112113b(int[] iArr) {
        int iMax = -1;
        for (int i11 : iArr) {
            iMax = Math.max(iMax, i11);
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int[] m112115b(C27751s c27751s, int i11, int i12, boolean z11, int i13, int i14) {
        int[] iArr = new int[8];
        int i15 = z11 ? 1 : -1;
        int i16 = 0;
        boolean z12 = z11;
        while (true) {
            if (!z11) {
                if (i13 < i11) {
                    break;
                }
            } else {
                if (i13 >= i12) {
                    break;
                }
                if (i16 >= 8) {
                    break;
                }
                if (c27751s.m111980b(i13, i14) == z12) {
                    iArr[i16] = iArr[i16] + 1;
                    i13 += i15;
                } else {
                    i16++;
                    z12 = !z12;
                }
            }
        }
        if (i16 != 8) {
            if (z11) {
                i11 = i12;
            }
            if (i13 != i11 || i16 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    private static int m112112b(int i11) {
        return m112095a(m112110a(i11));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[PHI: r16
  0x008f: PHI (r16v1 int) = (r16v0 int), (r16v3 int) binds: [B:32:0x005a, B:35:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m112105a(C27816z1 c27816z1, C27586b2 c27586b2, C27574a0 c27574a0, int i11, C27751s c27751s, int i12, int i13) {
        C27576a2 c27586b22;
        int i14;
        C27797x0 c27797x0M112104a;
        boolean z11 = c27586b2 != null;
        int i15 = i12;
        int i16 = i13;
        for (int i17 = 1; i17 <= i11; i17++) {
            int i18 = z11 ? i17 : i11 - i17;
            if (c27816z1.m112446a(i18) == null) {
                if (i18 != 0 && i18 != i11) {
                    c27586b22 = new C27576a2(c27574a0);
                } else {
                    c27586b22 = new C27586b2(c27574a0, i18 == 0);
                }
                C27576a2 c27576a2 = c27586b22;
                c27816z1.m112447a(i18, c27576a2);
                int i19 = -1;
                int iMin = i15;
                int iMax = i16;
                int iM111002f = c27574a0.m111002f();
                int i21 = -1;
                while (iM111002f <= c27574a0.m111000d()) {
                    int iM112094a = m112094a(c27816z1, i18, iM111002f, z11);
                    if (iM112094a >= 0 && iM112094a <= c27574a0.m110999c()) {
                        int i22 = iM112094a;
                        i14 = i21;
                        c27797x0M112104a = m112104a(c27751s, c27574a0.m111001e(), c27574a0.m110999c(), z11, i22, iM111002f, iMin, iMax);
                        if (c27797x0M112104a == null) {
                        }
                    } else if (i21 == i19) {
                        i14 = i21;
                        i21 = i14;
                    } else {
                        iM112094a = i21;
                        int i222 = iM112094a;
                        i14 = i21;
                        c27797x0M112104a = m112104a(c27751s, c27574a0.m111001e(), c27574a0.m110999c(), z11, i222, iM111002f, iMin, iMax);
                        if (c27797x0M112104a == null) {
                            c27576a2.m111010a(iM111002f, c27797x0M112104a);
                            iMin = Math.min(iMin, c27797x0M112104a.m112342f());
                            iMax = Math.max(iMax, c27797x0M112104a.m112342f());
                            i21 = i222;
                        } else {
                            i21 = i14;
                        }
                    }
                    iM111002f++;
                    i19 = -1;
                }
                i15 = iMin;
                i16 = iMax;
            }
        }
    }

    /* renamed from: a */
    private static C27574a0 m112097a(C27586b2 c27586b2) throws C27573a {
        int[] iArrM111080d;
        if (c27586b2 == null || (iArrM111080d = c27586b2.m111080d()) == null) {
            return null;
        }
        int iM112113b = m112113b(iArrM111080d);
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArrM111080d) {
            i12 += iM112113b - i13;
            if (i13 > 0) {
                break;
            }
        }
        C27797x0[] c27797x0ArrM111012b = c27586b2.m111012b();
        for (int i14 = 0; i12 > 0 && c27797x0ArrM111012b[i14] == null; i14++) {
            i12--;
        }
        for (int length = iArrM111080d.length - 1; length >= 0; length--) {
            int i15 = iArrM111080d[length];
            i11 += iM112113b - i15;
            if (i15 > 0) {
                break;
            }
        }
        for (int length2 = c27797x0ArrM111012b.length - 1; i11 > 0 && c27797x0ArrM111012b[length2] == null; length2--) {
            i11--;
        }
        return c27586b2.m111008a().m110996a(i12, i11, c27586b2.m111081e());
    }

    /* renamed from: a */
    private static C27673k m112099a(C27586b2 c27586b2, C27586b2 c27586b22) throws C27573a {
        C27673k c27673kM111079c;
        C27673k c27673kM111079c2;
        if (c27586b2 == null || (c27673kM111079c = c27586b2.m111079c()) == null) {
            if (c27586b22 == null) {
                return null;
            }
            return c27586b22.m111079c();
        }
        if (c27586b22 == null || (c27673kM111079c2 = c27586b22.m111079c()) == null || c27673kM111079c.m111585a() == c27673kM111079c2.m111585a() || c27673kM111079c.m111586b() == c27673kM111079c2.m111586b() || c27673kM111079c.m111587c() == c27673kM111079c2.m111587c()) {
            return c27673kM111079c;
        }
        return null;
    }

    /* renamed from: a */
    private static C27586b2 m112098a(C27751s c27751s, C27574a0 c27574a0, C27776u6 c27776u6, boolean z11, int i11, int i12) {
        int iM112337b;
        C27586b2 c27586b2 = new C27586b2(c27574a0, z11);
        int i13 = 0;
        while (i13 < 2) {
            int i14 = i13 == 0 ? 1 : -1;
            int iM112153b = (int) c27776u6.m112153b();
            for (int iM112154c = (int) c27776u6.m112154c(); iM112154c <= c27574a0.m111000d() && iM112154c >= c27574a0.m111002f(); iM112154c += i14) {
                C27797x0 c27797x0M112104a = m112104a(c27751s, 0, c27751s.m111984e(), z11, iM112153b, iM112154c, i11, i12);
                if (c27797x0M112104a != null) {
                    c27586b2.m111010a(iM112154c, c27797x0M112104a);
                    if (z11) {
                        iM112337b = c27797x0M112104a.m112340d();
                    } else {
                        iM112337b = c27797x0M112104a.m112337b();
                    }
                    iM112153b = iM112337b;
                }
            }
            i13++;
        }
        return c27586b2;
    }

    /* renamed from: a */
    private static void m112106a(C27816z1 c27816z1, C27693m[][] c27693mArr) throws C27573a {
        C27693m c27693m = c27693mArr[0][1];
        int[] iArrM111647a = c27693m.m111647a();
        int iM112449f = (c27816z1.m112449f() * c27816z1.m112451h()) - m112116c(c27816z1.m112450g());
        if (iArrM111647a.length != 0) {
            if (iArrM111647a[0] != iM112449f) {
                c27693m.m111646a(iM112449f);
            }
        } else {
            if (iM112449f >= 1 && iM112449f <= 928) {
                c27693m.m111646a(iM112449f);
                return;
            }
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static C27789w1 m112102a(C27816z1 c27816z1, Map<EnumC27685l1, ?> map) throws C27573a {
        C27693m[][] c27693mArrM112111a = m112111a(c27816z1);
        m112106a(c27816z1, c27693mArrM112111a);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c27816z1.m112451h() * c27816z1.m112449f()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i11 = 0; i11 < c27816z1.m112451h(); i11++) {
            int i12 = 0;
            while (i12 < c27816z1.m112449f()) {
                int i13 = i12 + 1;
                int[] iArrM111647a = c27693mArrM112111a[i11][i13].m111647a();
                int iM112449f = (c27816z1.m112449f() * i11) + i12;
                if (iArrM111647a.length == 0) {
                    arrayList.add(Integer.valueOf(iM112449f));
                } else if (iArrM111647a.length == 1) {
                    iArr[iM112449f] = iArrM111647a[0];
                } else {
                    arrayList3.add(Integer.valueOf(iM112449f));
                    arrayList2.add(iArrM111647a);
                }
                i12 = i13;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i14 = 0; i14 < size; i14++) {
            iArr2[i14] = (int[]) arrayList2.get(i14);
        }
        return m112100a(c27816z1.m112450g(), iArr, C27709n5.m111750a(arrayList), C27709n5.m111750a(arrayList3), iArr2, map);
    }

    /* renamed from: a */
    private static C27789w1 m112100a(int i11, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4, Map<EnumC27685l1, ?> map) throws C27573a {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i12 = 100;
        while (true) {
            int i13 = i12 - 1;
            if (i12 > 0) {
                for (int i14 = 0; i14 < length; i14++) {
                    iArr[iArr3[i14]] = iArr4[i14][iArr5[i14]];
                }
                try {
                    return m112103a(iArr, i11, iArr2, map);
                } catch (C27573a unused) {
                    if (length == 0) {
                        throw C27573a.m110993a();
                    }
                    int i15 = 0;
                    while (true) {
                        if (i15 >= length) {
                            break;
                        }
                        int i16 = iArr5[i15];
                        if (i16 < iArr4[i15].length - 1) {
                            iArr5[i15] = i16 + 1;
                            break;
                        }
                        iArr5[i15] = 0;
                        if (i15 == length - 1) {
                            throw C27573a.m110993a();
                        }
                        i15++;
                    }
                    i12 = i13;
                }
            } else {
                throw C27573a.m110993a();
            }
        }
    }

    /* renamed from: a */
    private static C27693m[][] m112111a(C27816z1 c27816z1) throws C27573a {
        int iM112339c;
        C27693m[][] c27693mArr = (C27693m[][]) Array.newInstance((Class<?>) C27693m.class, c27816z1.m112451h(), c27816z1.m112449f() + 2);
        for (C27693m[] c27693mArr2 : c27693mArr) {
            int i11 = 0;
            while (true) {
                if (i11 < c27693mArr2.length) {
                    c27693mArr2[i11] = new C27693m();
                    i11++;
                }
            }
        }
        int i12 = 0;
        for (C27576a2 c27576a2 : c27816z1.m112453j()) {
            if (c27576a2 != null) {
                for (C27797x0 c27797x0 : c27576a2.m111012b()) {
                    if (c27797x0 != null && (iM112339c = c27797x0.m112339c()) >= 0 && iM112339c < c27693mArr.length) {
                        c27693mArr[iM112339c][i12].m111646a(c27797x0.m112341e());
                    }
                }
            }
            i12++;
        }
        return c27693mArr;
    }

    /* renamed from: a */
    private static boolean m112109a(C27816z1 c27816z1, int i11) {
        return i11 >= 0 && i11 <= c27816z1.m112449f() + 1;
    }

    /* renamed from: a */
    private static int m112094a(C27816z1 c27816z1, int i11, int i12, boolean z11) {
        int i13 = z11 ? 1 : -1;
        int i14 = i11 - i13;
        C27797x0 c27797x0M111009a = m112109a(c27816z1, i14) ? c27816z1.m112446a(i14).m111009a(i12) : null;
        if (c27797x0M111009a != null) {
            return z11 ? c27797x0M111009a.m112337b() : c27797x0M111009a.m112340d();
        }
        C27797x0 c27797x0M111011b = c27816z1.m112446a(i11).m111011b(i12);
        if (c27797x0M111011b != null) {
            return z11 ? c27797x0M111011b.m112340d() : c27797x0M111011b.m112337b();
        }
        if (m112109a(c27816z1, i14)) {
            c27797x0M111011b = c27816z1.m112446a(i14).m111011b(i12);
        }
        if (c27797x0M111011b != null) {
            return z11 ? c27797x0M111011b.m112337b() : c27797x0M111011b.m112340d();
        }
        int i15 = 0;
        while (true) {
            i11 -= i13;
            if (!m112109a(c27816z1, i11)) {
                return z11 ? c27816z1.m112452i().m111001e() : c27816z1.m112452i().m110999c();
            }
            for (C27797x0 c27797x0 : c27816z1.m112446a(i11).m111012b()) {
                if (c27797x0 != null) {
                    return (z11 ? c27797x0.m112337b() : c27797x0.m112340d()) + (i13 * i15 * (c27797x0.m112337b() - c27797x0.m112340d()));
                }
            }
            i15++;
        }
    }

    /* renamed from: a */
    private static C27797x0 m112104a(C27751s c27751s, int i11, int i12, boolean z11, int i13, int i14, int i15, int i16) {
        int i17;
        int iM111700d;
        int iM111749a;
        int iM112093a = m112093a(c27751s, i11, i12, z11, i13, i14);
        int[] iArrM112115b = m112115b(c27751s, i11, i12, z11, iM112093a, i14);
        if (iArrM112115b == null) {
            return null;
        }
        int iM112010a = C27756s4.m112010a(iArrM112115b);
        if (z11) {
            i17 = iM112093a + iM112010a;
        } else {
            for (int i18 = 0; i18 < iArrM112115b.length / 2; i18++) {
                int i19 = iArrM112115b[i18];
                iArrM112115b[i18] = iArrM112115b[(iArrM112115b.length - 1) - i18];
                iArrM112115b[(iArrM112115b.length - 1) - i18] = i19;
            }
            iM112093a -= iM112010a;
            i17 = iM112093a;
        }
        if (m112108a(iM112010a, i15, i16) && (iM111749a = C27709n5.m111749a((iM111700d = C27699m5.m111700d(iArrM112115b)))) != -1) {
            return new C27797x0(iM112093a, i17, m112112b(iM111700d), iM111749a);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m112093a(C27751s c27751s, int i11, int i12, boolean z11, int i13, int i14) {
        int i15 = z11 ? -1 : 1;
        int i16 = 0;
        int i17 = i13;
        while (i16 < 2) {
            while (true) {
                if (z11) {
                    if (i17 >= i11) {
                        if (z11 == c27751s.m111980b(i17, i14)) {
                            if (Math.abs(i13 - i17) > 2) {
                                return i13;
                            }
                            i17 += i15;
                        }
                    }
                } else if (i17 < i12) {
                }
            }
        }
        return i17;
    }

    /* renamed from: a */
    private static C27789w1 m112103a(int[] iArr, int i11, int[] iArr2, Map<EnumC27685l1, ?> map) throws C27573a {
        if (iArr.length != 0) {
            int i12 = 1 << (i11 + 1);
            int iM112096a = m112096a(iArr, iArr2, i12);
            m112107a(iArr, i12);
            C27789w1 c27789w1M111864a = C27735q1.m111864a(iArr, String.valueOf(i11), map);
            c27789w1M111864a.m112202b(Integer.valueOf(iM112096a));
            c27789w1M111864a.m112199a(Integer.valueOf(iArr2.length));
            return c27789w1M111864a;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static int m112096a(int[] iArr, int[] iArr2, int i11) throws C27573a {
        if ((iArr2 == null || iArr2.length <= (i11 / 2) + 3) && i11 >= 0 && i11 <= 512) {
            return f104736a.m111017a(iArr, i11, iArr2);
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static void m112107a(int[] iArr, int i11) throws C27573a {
        if (iArr.length >= 4) {
            int i12 = iArr[0];
            if (i12 > iArr.length) {
                throw C27573a.m110993a();
            }
            if (i12 == 0) {
                if (i11 < iArr.length) {
                    iArr[0] = iArr.length - i11;
                    return;
                }
                throw C27573a.m110993a();
            }
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static int[] m112110a(int i11) {
        int[] iArr = new int[8];
        int i12 = 0;
        int i13 = 7;
        while (true) {
            int i14 = i11 & 1;
            if (i14 != i12) {
                i13--;
                if (i13 < 0) {
                    return iArr;
                }
                i12 = i14;
            }
            iArr[i13] = iArr[i13] + 1;
            i11 >>= 1;
        }
    }

    /* renamed from: a */
    private static int m112095a(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}
