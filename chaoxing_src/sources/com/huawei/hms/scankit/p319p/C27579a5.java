package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27579a5 implements InterfaceC27720o6 {
    /* renamed from: a */
    public static boolean m111036a(C27758s6 c27758s6, float f11, float f12) {
        double dAbs = Math.abs(c27758s6.m112044j()[0].m112153b() - c27758s6.m112044j()[1].m112153b()) / f11;
        return (dAbs < 0.55d && ((double) f12) > 1.5d) || dAbs < 0.3d;
    }

    /* renamed from: b */
    public C27758s6 m111043b(C27723p c27723p, C27723p c27723p2, C27723p c27723p3, Map<EnumC27685l1, ?> map, C27698m4 c27698m4, C27656i2 c27656i2) throws C27573a {
        return c27723p3 != null ? m111042b(c27723p3, c27698m4, map, c27656i2) : m111037a(c27723p, c27723p2, c27698m4, map);
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        return m111035a(c27723p, m111041a(map), map);
    }

    /* renamed from: b */
    public C27758s6 m111042b(C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, ?> map, C27656i2 c27656i2) throws C27573a {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        int i11 = iM111814e < iM111812c ? iM111814e : iM111812c;
        float f11 = i11 * 1.0f;
        float f12 = f11 / 128.0f;
        if (f12 < 1.0f && C27746r3.f104633c) {
            c27723p = c27698m4.m111690e(c27723p, f12);
        }
        C27723p c27723p2 = c27723p;
        float f13 = f11 / 500.0f;
        float f14 = f13 >= 1.0f ? f13 : 1.0f;
        try {
            C27758s6 c27758s6M111035a = m111035a(c27698m4.m111694g(c27723p2, f14), m111041a(map), map);
            if (c27758s6M111035a != null && c27758s6M111035a.m112045k() != null) {
                C27676k2.m111596a(c27758s6M111035a.m112044j(), f14, c27656i2);
                return c27758s6M111035a;
            }
            if (!C27746r3.f104633c && c27758s6M111035a != null && c27758s6M111035a.m112045k() == null && c27758s6M111035a.m112044j().length >= 3) {
            }
            throw C27573a.m110993a();
        } catch (C27573a unused) {
            C27758s6 c27758s6M111031a = m111031a(i11, c27723p2, c27698m4, map, c27656i2);
            if (c27758s6M111031a == null) {
                throw C27573a.m110993a();
            }
            if (0 != 0) {
                c27758s6M111031a.m112023a();
                c27758s6M111031a.m112035b((C27776u6[]) null);
                C27676k2.m111596a(c27758s6M111031a.m112044j(), f14, c27656i2);
            }
            return c27758s6M111031a;
        }
    }

    /* renamed from: c */
    public C27758s6 m111044c(C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, ?> map, C27656i2 c27656i2) throws C27573a {
        C27758s6 c27758s6M111035a;
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        if (iM111814e >= iM111812c) {
            iM111814e = iM111812c;
        }
        float f11 = (iM111814e * 1.0f) / 500.0f;
        C27723p c27723pM111694g = c27698m4.m111694g(c27723p, f11);
        try {
            c27758s6M111035a = m111035a(c27723pM111694g, m111041a(map), map);
            if (c27758s6M111035a != null) {
                try {
                    if (c27758s6M111035a.m112045k() != null) {
                        C27676k2.m111596a(c27758s6M111035a.m112044j(), f11, c27656i2);
                        return c27758s6M111035a;
                    }
                } catch (C27573a unused) {
                    try {
                        c27723pM111694g.m111810a(C27705n1.m111720a(c27723pM111694g.m111813d(), c27723pM111694g.m111814e(), c27723pM111694g.m111812c(), true));
                        C27758s6 c27758s6M111035a2 = m111035a(c27723pM111694g, m111041a(map), map);
                        if (c27758s6M111035a2 != null && c27758s6M111035a2.m112045k() != null) {
                            C27676k2.m111596a(c27758s6M111035a2.m112044j(), f11, c27656i2);
                            return c27758s6M111035a2;
                        }
                        throw C27573a.m110993a();
                    } catch (C27573a unused2) {
                        if (c27758s6M111035a != null) {
                            return c27758s6M111035a;
                        }
                        throw C27573a.m110993a();
                    }
                }
            }
            throw C27573a.m110993a();
        } catch (C27573a unused3) {
            c27758s6M111035a = null;
        }
    }

    /* renamed from: a */
    public InterfaceC27720o6[] m111041a(Map<EnumC27685l1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC27685l1.f104399c);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new C27819z4(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new C27670j6());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new C27645h1());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new C27643h());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new C27748r5());
            }
            if (collection.contains(BarcodeFormat.HARMONY_CODE)) {
                arrayList.add(new C27818z3());
            }
            if (collection.contains(BarcodeFormat.WXCODE)) {
                arrayList.add(new C27702m8());
            }
        }
        return (InterfaceC27720o6[]) arrayList.toArray(new InterfaceC27720o6[arrayList.size()]);
    }

    /* renamed from: a */
    private C27758s6 m111035a(C27723p c27723p, InterfaceC27720o6[] interfaceC27720o6Arr, Map<EnumC27685l1, ?> map) throws C27573a {
        if (interfaceC27720o6Arr != null) {
            for (InterfaceC27720o6 interfaceC27720o6 : interfaceC27720o6Arr) {
                try {
                    C27758s6 c27758s6Mo111040a = interfaceC27720o6.mo111040a(c27723p, map);
                    if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112044j() != null) {
                        int i11 = 0;
                        for (C27776u6 c27776u6 : c27758s6Mo111040a.m112044j()) {
                            if (c27776u6 != null) {
                                i11++;
                            }
                        }
                        if (i11 == 0 && c27758s6Mo111040a.m112036c() == BarcodeFormat.PDF_417) {
                            throw C27573a.m110993a();
                        }
                    }
                    return c27758s6Mo111040a;
                } catch (C27573a unused) {
                }
            }
        }
        throw C27573a.m110993a();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27758s6 m111039a(C27723p c27723p, C27723p c27723p2, Map<EnumC27685l1, Object> map, C27698m4 c27698m4, C27656i2 c27656i2) throws C27573a {
        C27758s6 c27758s6M111033a;
        C27776u6[] c27776u6ArrM112044j;
        boolean zContainsKey = map.containsKey(EnumC27685l1.f104400d);
        float[] fArr = {1.0f, 0.0f};
        if (c27723p2 != null) {
            c27758s6M111033a = m111034a(c27723p2, c27698m4, map, fArr, c27656i2);
        } else {
            if (zContainsKey || !C27746r3.f104631a) {
                c27758s6M111033a = m111033a(c27723p, c27698m4, map, fArr);
                boolean z11 = fArr[1] > 1.0f;
                if (c27758s6M111033a != null) {
                    throw C27573a.m110993a();
                }
                if (z11 && (c27776u6ArrM112044j = c27758s6M111033a.m112044j()) != null) {
                    for (int i11 = 0; i11 < c27776u6ArrM112044j.length; i11++) {
                        if (c27776u6ArrM112044j[i11] != null) {
                            c27776u6ArrM112044j[i11] = new C27776u6(c27776u6ArrM112044j[i11].m112154c(), (c27723p.m111812c() - 1) - c27776u6ArrM112044j[i11].m112153b());
                        }
                    }
                }
                return c27758s6M111033a;
            }
            c27758s6M111033a = null;
        }
        if (c27758s6M111033a != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111034a(C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, Object> map, float[] fArr, C27656i2 c27656i2) throws C27573a {
        C27758s6 c27758s6M111035a;
        float fM111451n = c27656i2.m111451n();
        float fM111814e = c27723p.m111814e() < c27723p.m111812c() ? c27723p.m111814e() : c27723p.m111812c();
        float f11 = fM111814e / 500.0f;
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        C27723p c27723pM111694g = c27698m4.m111694g(c27723p, f11);
        InterfaceC27720o6[] interfaceC27720o6ArrM111041a = m111041a(map);
        float fM111438b = c27656i2.m111434a() > 0.0f ? c27656i2.m111438b() / c27656i2.m111434a() : 1.0f;
        C27758s6 c27758s6 = null;
        try {
            c27758s6M111035a = m111035a(c27723pM111694g, interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
        } catch (C27573a unused) {
        }
        try {
            if (m111036a(c27758s6M111035a, fM111451n / f11, fM111438b)) {
                throw C27573a.m110993a();
            }
        } catch (C27573a unused2) {
            c27758s6 = c27758s6M111035a;
            if (C27746r3.f104646p) {
                float f12 = fM111814e / 250.0f;
                float f13 = f12 >= 1.0f ? f12 : 1.0f;
                c27723pM111694g = c27698m4.m111692f(c27723p, f13);
                try {
                    map.put(EnumC27685l1.f104401e, 2);
                    c27758s6M111035a = m111035a(c27698m4.m111689e(c27723pM111694g), interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
                    if (m111036a(c27758s6M111035a, fM111451n / f13, fM111438b)) {
                        throw C27573a.m110993a();
                    }
                } catch (C27573a unused3) {
                    map.put(EnumC27685l1.f104401e, 1);
                    c27758s6M111035a = m111035a(c27698m4.m111691f(c27723pM111694g), interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
                    if (m111036a(c27758s6M111035a, fM111451n / f13, fM111438b)) {
                        throw C27573a.m110993a();
                    }
                }
                f11 = f13;
            } else {
                c27758s6M111035a = c27758s6;
            }
            fArr[0] = f11;
            if (c27758s6M111035a != null) {
            }
            return c27758s6M111035a;
        }
        fArr[0] = f11;
        if (c27758s6M111035a != null) {
            C27676k2.m111595a(c27723pM111694g.m111811b(), c27758s6M111035a, f11, c27656i2);
        }
        return c27758s6M111035a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.huawei.hms.scankit.p.m4] */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.huawei.hms.scankit.p.s6] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.huawei.hms.scankit.p.s6] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111033a(C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, Object> map, float[] fArr) throws C27573a {
        C27723p c27723pM111681a;
        C27758s6 c27758s6M111035a;
        float fMin = (Math.min(c27723p.m111812c(), c27723p.m111814e()) * 1.0f) / 1080.0f;
        if (C27746r3.f104631a) {
            c27723pM111681a = c27698m4.m111681a(c27723p, fMin);
        } else {
            float f11 = fMin > 1.5f ? fMin : 1.0f;
            c27723pM111681a = c27698m4.m111681a(c27723p, f11);
            fMin = f11;
        }
        InterfaceC27720o6[] interfaceC27720o6ArrM111041a = m111041a(map);
        if (C27746r3.f104632b || !C27746r3.f104631a) {
            C27758s6 c27758s6M111035a2 = null;
            int i11 = 0;
            c27758s6M111035a = c27698m4;
            while (true) {
                if (i11 >= 2) {
                    break;
                }
                if (i11 == 1) {
                    c27758s6M111035a2 = m111035a(c27758s6M111035a.m111685c(C27688l4.m111626a(c27723pM111681a)), interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
                    fArr[1] = 2.0f;
                    break;
                }
                try {
                    try {
                        c27758s6M111035a = m111035a(c27758s6M111035a.m111683b(c27723pM111681a), interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
                        break;
                    } catch (C27573a unused) {
                        if (C27746r3.f104646p) {
                            map.put(EnumC27685l1.f104401e, 1);
                            c27758s6M111035a = m111035a(c27758s6M111035a.m111687d(c27723pM111681a), interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
                            break;
                        }
                    }
                } catch (C27573a unused2) {
                }
                i11++;
                c27758s6M111035a = c27758s6M111035a;
            }
        } else {
            map.put(EnumC27685l1.f104401e, 0);
            c27758s6M111035a = m111035a(c27723pM111681a, interfaceC27720o6ArrM111041a, (Map<EnumC27685l1, ?>) map);
        }
        if (c27758s6M111035a != 0) {
            C27676k2.m111595a(c27723pM111681a.m111811b(), c27758s6M111035a, fMin, (C27656i2) null);
        }
        fArr[0] = fMin;
        return c27758s6M111035a;
    }

    /* renamed from: a */
    public C27758s6 m111038a(C27723p c27723p, C27723p c27723p2, C27723p c27723p3, Map<EnumC27685l1, ?> map, C27698m4 c27698m4, C27656i2 c27656i2) throws C27573a {
        C27758s6 c27758s6M111032a = c27723p3 != null ? m111032a(c27723p3, c27698m4, map, c27656i2) : null;
        if (c27758s6M111032a != null) {
            return c27758s6M111032a;
        }
        throw C27573a.m110993a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.huawei.hms.scankit.p.u6[]] */
    /* renamed from: a */
    private C27758s6 m111032a(C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, ?> map, C27656i2 c27656i2) throws C27573a {
        C27776u6[] c27776u6Arr;
        boolean z11;
        C27758s6 c27758s6M111035a;
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        if (iM111814e >= iM111812c) {
            iM111814e = iM111812c;
        }
        float f11 = (iM111814e * 1.0f) / 900.0f;
        C27723p c27723pM111696i = c27698m4.m111696i(c27723p, f11);
        C27758s6 c27758s6 = null;
        try {
            C27758s6 c27758s6M111035a2 = m111035a(c27723pM111696i, m111041a(map), map);
            if (c27758s6M111035a2 != null) {
                try {
                    if (c27758s6M111035a2.m112045k() != null) {
                        C27676k2.m111596a(c27758s6M111035a2.m112044j(), f11, c27656i2);
                        return c27758s6M111035a2;
                    }
                } catch (C27573a unused) {
                    c27776u6Arr = null;
                    c27758s6 = c27758s6M111035a2;
                    z11 = false;
                    try {
                        c27723pM111696i.m111810a(C27705n1.m111720a(c27723pM111696i.m111813d(), c27723pM111696i.m111814e(), c27723pM111696i.m111812c(), false));
                        c27758s6M111035a = m111035a(c27723pM111696i, m111041a(map), map);
                        if (c27758s6M111035a == null) {
                        }
                        throw C27573a.m110993a();
                    } catch (C27573a unused2) {
                        if (c27758s6 == null) {
                            throw C27573a.m110993a();
                        }
                        if (z11) {
                            c27758s6.m112023a();
                            c27758s6.m112035b(c27776u6Arr);
                            C27676k2.m111596a(c27758s6.m112044j(), f11, c27656i2);
                        }
                        return c27758s6;
                    }
                }
            }
            if (C27746r3.f104633c || c27758s6M111035a2 == null || c27758s6M111035a2.m112045k() != null || c27758s6M111035a2.m112044j().length < 3) {
                z11 = false;
            } else {
                z11 = true;
                try {
                    c27758s6 = (C27776u6[]) c27758s6M111035a2.m112044j().clone();
                } catch (C27573a unused3) {
                    c27776u6Arr = c27758s6;
                    c27758s6 = c27758s6M111035a2;
                    c27723pM111696i.m111810a(C27705n1.m111720a(c27723pM111696i.m111813d(), c27723pM111696i.m111814e(), c27723pM111696i.m111812c(), false));
                    c27758s6M111035a = m111035a(c27723pM111696i, m111041a(map), map);
                    if (c27758s6M111035a == null && c27758s6M111035a.m112045k() != null) {
                        C27676k2.m111596a(c27758s6M111035a.m112044j(), f11, c27656i2);
                        return c27758s6M111035a;
                    }
                    throw C27573a.m110993a();
                }
            }
            throw C27573a.m110993a();
        } catch (C27573a unused4) {
            c27776u6Arr = null;
        }
    }

    /* renamed from: a */
    private C27758s6 m111031a(int i11, C27723p c27723p, C27698m4 c27698m4, Map<EnumC27685l1, ?> map, C27656i2 c27656i2) throws C27573a {
        float f11 = (i11 * 1.0f) / 250.0f;
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        C27723p c27723pM111692f = c27698m4.m111692f(c27723p, f11);
        InterfaceC27720o6[] interfaceC27720o6ArrM111041a = m111041a(map);
        try {
            try {
                C27758s6 c27758s6M111035a = m111035a(c27698m4.m111689e(c27723pM111692f), interfaceC27720o6ArrM111041a, map);
                if (c27758s6M111035a != null && c27758s6M111035a.m112045k() != null) {
                    C27676k2.m111596a(c27758s6M111035a.m112044j(), f11, c27656i2);
                    return c27758s6M111035a;
                }
                throw C27573a.m110993a();
            } catch (C27573a unused) {
                C27758s6 c27758s6M111035a2 = m111035a(c27698m4.m111691f(c27723pM111692f), interfaceC27720o6ArrM111041a, map);
                if (c27758s6M111035a2 != null && c27758s6M111035a2.m112045k() != null) {
                    C27676k2.m111596a(c27758s6M111035a2.m112044j(), f11, c27656i2);
                    return c27758s6M111035a2;
                }
                throw C27573a.m110993a();
            }
        } catch (C27573a unused2) {
            C27758s6 c27758s6M111035a3 = m111035a(new C27723p(new C27618e4(c27723p.m111806a().m111757c())), interfaceC27720o6ArrM111041a, map);
            if (c27758s6M111035a3 != null && c27758s6M111035a3.m112045k() != null) {
                C27676k2.m111596a(c27758s6M111035a3.m112044j(), 1.0f, c27656i2);
            }
            return c27758s6M111035a3;
        }
    }

    /* renamed from: a */
    public C27758s6 m111037a(C27723p c27723p, C27723p c27723p2, C27698m4 c27698m4, Map<EnumC27685l1, ?> map) throws C27573a {
        C27723p c27723pM111681a;
        C27579a5 c27579a5;
        C27723p c27723p3;
        C27723p c27723p4;
        Map<EnumC27685l1, ?> map2;
        C27776u6[] c27776u6Arr;
        boolean z11;
        C27758s6 c27758s6M111035a;
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        int i11 = iM111814e < iM111812c ? iM111814e : iM111812c;
        float f11 = (i11 * 1.0f) / 1080.0f;
        if (f11 <= 1.0f) {
            f11 = 1.0f;
        }
        if (C27746r3.f104631a) {
            c27723pM111681a = c27698m4.m111681a(c27723p, f11);
        } else {
            float f12 = f11 > 1.5f ? f11 : 1.0f;
            float f13 = f12;
            c27723pM111681a = c27698m4.m111681a(c27723p, f12);
            f11 = f13;
        }
        C27776u6[] c27776u6Arr2 = null;
        boolean z12 = false;
        try {
            c27758s6M111035a = m111035a(c27723pM111681a, m111041a(map), map);
        } catch (C27573a unused) {
            c27579a5 = this;
            c27723p3 = c27723p;
            c27723p4 = c27723p2;
            map2 = map;
            c27776u6Arr = null;
            z11 = false;
        }
        if (c27758s6M111035a != null && c27758s6M111035a.m112045k() != null) {
            C27676k2.m111596a(c27758s6M111035a.m112044j(), f11, (C27656i2) null);
            return c27758s6M111035a;
        }
        if (!C27746r3.f104633c && c27758s6M111035a != null && c27758s6M111035a.m112045k() == null && c27758s6M111035a.m112044j().length >= 3) {
            z12 = true;
            try {
                c27776u6Arr2 = (C27776u6[]) c27758s6M111035a.m112044j().clone();
                throw C27573a.m110993a();
            } catch (C27573a unused2) {
                c27579a5 = this;
                c27723p3 = c27723p;
                c27723p4 = c27723p2;
                map2 = map;
                c27776u6Arr = null;
                z11 = true;
            }
        } else {
            try {
                throw C27573a.m110993a();
            } catch (C27573a unused3) {
                c27579a5 = this;
                c27723p4 = c27723p2;
                map2 = map;
                z11 = z12;
                c27723p3 = c27723p;
                c27776u6Arr = c27776u6Arr2;
            }
        }
        C27758s6 c27758s6M111030a = c27579a5.m111030a(i11, c27698m4, c27723p3, c27723p4, map2);
        if (c27758s6M111030a == null) {
            throw C27573a.m110993a();
        }
        if (z11) {
            c27758s6M111030a.m112023a();
            c27758s6M111030a.m112035b(c27776u6Arr);
        }
        return c27758s6M111030a;
    }

    /* renamed from: a */
    private C27758s6 m111030a(int i11, C27698m4 c27698m4, C27723p c27723p, C27723p c27723p2, Map<EnumC27685l1, ?> map) throws C27573a {
        InterfaceC27720o6[] interfaceC27720o6ArrM111041a = m111041a(map);
        try {
            if (C27746r3.f104631a) {
                float f11 = (i11 * 1.0f) / 500.0f;
                if (f11 <= 1.0f) {
                    f11 = 1.0f;
                }
                C27758s6 c27758s6M111035a = m111035a(c27698m4.m111693g(c27698m4.m111694g(c27723p, f11)), interfaceC27720o6ArrM111041a, map);
                if (c27758s6M111035a != null && c27758s6M111035a.m112045k() != null) {
                    C27676k2.m111596a(c27758s6M111035a.m112044j(), f11, (C27656i2) null);
                    return c27758s6M111035a;
                }
            }
            throw C27573a.m110993a();
        } catch (C27573a unused) {
            float f12 = (i11 * 1.0f) / 1080.0f;
            float f13 = f12 > 1.0f ? f12 : 1.0f;
            C27758s6 c27758s6M111035a2 = m111035a(c27698m4.m111684b(c27723p2, f13), interfaceC27720o6ArrM111041a, map);
            if (c27758s6M111035a2 != null && c27758s6M111035a2.m112045k() != null) {
                C27676k2.m111596a(c27758s6M111035a2.m112044j(), f13, (C27656i2) null);
            }
            return c27758s6M111035a2;
        }
    }
}
