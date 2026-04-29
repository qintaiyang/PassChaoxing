package com.huawei.hms.scankit.p319p;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.g5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27639g5 implements InterfaceC27720o6 {
    /* renamed from: a */
    public abstract C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a;

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        return m111374b(c27723p, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111369a(C27723p c27723p, C27742r c27742r, Map<EnumC27685l1, ?> map, int i11, int i12) throws C27573a {
        Map<EnumC27685l1, ?> map2;
        int i13;
        int i14;
        C27742r c27742rM111973a;
        int i15 = 0;
        while (true) {
            int i16 = 3;
            if (i15 >= 3) {
                return null;
            }
            if (i15 == 0) {
                try {
                    c27742r = c27723p.m111809a(i11, c27742r);
                    c27742rM111973a = c27742r;
                    if (m111373a(c27742rM111973a.m111923d())) {
                        map2 = map;
                        i13 = i11;
                        i14 = i12;
                        C27758s6 c27758s6M111370a = m111370a(c27742rM111973a, !C27746r3.f104633c ? 1 : i16, map2, i13, i14);
                        if (c27758s6M111370a != null && c27758s6M111370a.m112045k() != null) {
                            return c27758s6M111370a;
                        }
                    } else {
                        map2 = map;
                        i13 = i11;
                        i14 = i12;
                    }
                    c27742r = c27742rM111973a;
                } catch (C27573a unused) {
                }
            } else if (i15 == 1) {
                c27742rM111973a = c27723p.m111811b().m111973a(i11, c27742r);
                i16 = 1;
                if (m111373a(c27742rM111973a.m111923d())) {
                }
                c27742r = c27742rM111973a;
            } else {
                if (i15 == 2) {
                    if (C27746r3.f104650t) {
                        c27742r = c27723p.m111808a(i11, 1);
                    }
                    map2 = map;
                    i13 = i11;
                    i14 = i12;
                }
                c27742rM111973a = c27742r;
                if (m111373a(c27742rM111973a.m111923d())) {
                }
                c27742r = c27742rM111973a;
            }
            i15++;
            map = map2;
            i11 = i13;
            i12 = i14;
        }
    }

    /* renamed from: b */
    private C27758s6 m111374b(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        C27742r c27742r = new C27742r(iM111814e);
        int iMax = Math.max(1, iM111812c >> 5);
        int iIntValue = iM111812c / 2;
        if (map != null) {
            EnumC27685l1 enumC27685l1 = EnumC27685l1.f104401e;
            if (map.containsKey(enumC27685l1)) {
                iIntValue += (((Integer) map.get(enumC27685l1)).intValue() * iMax) / 3;
            }
        }
        int i11 = iIntValue;
        int i12 = 0;
        while (i12 < 15) {
            int i13 = i12 + 1;
            int i14 = i13 / 2;
            if ((i12 & 1) != 0) {
                i14 = -i14;
            }
            int i15 = i11 + (i14 * iMax);
            if (i15 < 0 || i15 >= iM111812c) {
                break;
            }
            C27723p c27723p2 = c27723p;
            Map<EnumC27685l1, ?> map2 = map;
            C27758s6 c27758s6M111369a = m111369a(c27723p2, c27742r, map2, i15, iM111814e);
            if (c27758s6M111369a != null && c27758s6M111369a.m112045k() != null) {
                return c27758s6M111369a;
            }
            c27723p = c27723p2;
            map = map2;
            i12 = i13;
        }
        throw C27573a.m110993a();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111370a(C27742r c27742r, int i11, Map<EnumC27685l1, ?> map, int i12, int i13) {
        AbstractC27639g5 abstractC27639g5;
        C27742r c27742r2;
        int i14;
        C27758s6 c27758s6Mo111091a;
        C27776u6[] c27776u6ArrM112044j;
        char c11 = 0;
        Map<EnumC27685l1, ?> map2 = map;
        int i15 = 0;
        while (i15 < i11) {
            if (i15 == 0) {
                c27742r.m111920c();
            }
            if (i15 == 1) {
                c27742r.m111930i();
            }
            if (i15 == 2) {
                c27742r.m111926g();
                c27742r.m111931j();
            }
            int i16 = 0;
            while (i16 < 2) {
                if (i16 == 1) {
                    c27742r.m111928h();
                    if (map2 != null) {
                        EnumC27685l1 enumC27685l1 = EnumC27685l1.f104406j;
                        if (map2.containsKey(enumC27685l1)) {
                            EnumMap enumMap = new EnumMap(EnumC27685l1.class);
                            enumMap.putAll(map2);
                            enumMap.remove(enumC27685l1);
                            map2 = enumMap;
                            abstractC27639g5 = this;
                            i14 = i12;
                            c27742r2 = c27742r;
                        } else {
                            abstractC27639g5 = this;
                            c27742r2 = c27742r;
                            i14 = i12;
                        }
                    }
                }
                try {
                    c27758s6Mo111091a = abstractC27639g5.mo111091a(i14, c27742r2, map2);
                    if (i16 == 1 && (c27776u6ArrM112044j = c27758s6Mo111091a.m112044j()) != null) {
                        float f11 = i13;
                        try {
                            c27776u6ArrM112044j[0] = new C27776u6((f11 - c27776u6ArrM112044j[c11].m112153b()) - 1.0f, c27776u6ArrM112044j[c11].m112154c());
                            c27776u6ArrM112044j[1] = new C27776u6((f11 - c27776u6ArrM112044j[1].m112153b()) - 1.0f, c27776u6ArrM112044j[1].m112154c());
                        } catch (C27573a unused) {
                            if (i16 == 1) {
                                c27742r2.m111928h();
                            }
                            i16++;
                            c11 = 0;
                        }
                    }
                } catch (C27573a unused2) {
                }
                if (m111372a(c27758s6Mo111091a, i13)) {
                    return c27758s6Mo111091a;
                }
                i16++;
                c11 = 0;
            }
            i15++;
            c11 = 0;
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m111373a(int[] iArr) {
        int iBitCount = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length && iBitCount < 20; i12++) {
            int i13 = iArr[i12];
            iBitCount += Integer.bitCount((i11 | (i13 << 1)) ^ i13);
            i11 = (iArr[i12] >> 31) & 1;
        }
        return iBitCount >= 20;
    }

    /* renamed from: a */
    private static boolean m111372a(C27758s6 c27758s6, int i11) {
        C27776u6[] c27776u6ArrM112044j = c27758s6.m112044j();
        return Math.abs(((double) c27776u6ArrM112044j[1].m112153b()) - ((double) c27776u6ArrM112044j[0].m112153b())) / ((double) i11) > 0.4d;
    }

    /* renamed from: a */
    public static void m111371a(C27742r c27742r, int i11, int[] iArr) throws C27573a {
        int length = iArr.length;
        int i12 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iM111924e = c27742r.m111924e();
        if (i11 < iM111924e) {
            boolean z11 = !c27742r.m111918b(i11);
            while (i11 < iM111924e) {
                if (c27742r.m111918b(i11) == z11) {
                    i12++;
                    if (i12 == length) {
                        break;
                    }
                    if (i12 >= 0 && i12 < iArr.length) {
                        iArr[i12] = 1;
                        z11 = !z11;
                    } else {
                        throw C27573a.m110993a();
                    }
                } else if (i12 >= 0 && i12 < iArr.length) {
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    throw C27573a.m110993a();
                }
                i11++;
            }
            if (i12 != length) {
                if (i12 != length - 1 || i11 != iM111924e) {
                    throw C27573a.m110993a();
                }
                return;
            }
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public static float m111368a(int[] iArr, int[] iArr2, float f11) {
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            i11 += iArr[i13];
            i12 += iArr2[i13];
        }
        if (i11 < i12) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i11;
        float f13 = f12 / i12;
        float f14 = f11 * f13;
        float f15 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            float f16 = iArr2[i14] * f13;
            float f17 = iArr[i14];
            float f18 = f17 > f16 ? f17 - f16 : f16 - f17;
            if (f18 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f18;
        }
        return f15 / f12;
    }
}
