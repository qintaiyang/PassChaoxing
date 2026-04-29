package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27636g2 {

    /* renamed from: a */
    private final C27751s f104202a;

    /* renamed from: b */
    private InterfaceC27785v6 f104203b;

    /* renamed from: a */
    private static C27610d6 m111354a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64, C27776u6 c27776u65, int i11) {
        float fM112153b;
        float fM112154c;
        float fM112153b2;
        float fM112154c2;
        float f11 = i11 - 3.5f;
        if (c27776u64 != null) {
            fM112153b = c27776u64.m112153b();
            fM112154c = c27776u64.m112154c();
            fM112153b2 = c27776u65.m112153b();
            fM112154c2 = c27776u65.m112154c();
        } else {
            fM112153b = (c27776u62.m112153b() - c27776u6.m112153b()) + c27776u63.m112153b();
            fM112154c = (c27776u62.m112154c() - c27776u6.m112154c()) + c27776u63.m112154c();
            fM112153b2 = f11;
            fM112154c2 = fM112153b2;
        }
        return C27610d6.m111235a(3.5f, 3.5f, f11, 3.5f, fM112153b2, fM112154c2, 3.5f, f11, c27776u6.m112153b(), c27776u6.m112154c(), c27776u62.m112153b(), c27776u62.m112154c(), fM112153b, fM112154c, c27776u63.m112153b(), c27776u63.m112154c());
    }

    public C27636g2(C27751s c27751s) {
        this.f104202a = c27751s;
    }

    /* renamed from: b */
    private float m111360b(int i11, int i12, int i13, int i14) {
        float fM111984e;
        float fM111981c;
        float fM111349a = m111349a(i11, i12, i13, i14);
        int iM111984e = i11 - (i13 - i11);
        if (i11 == iM111984e) {
            return Float.NaN;
        }
        int iM111981c = 0;
        if (iM111984e < 0) {
            fM111984e = i11 / (i11 - iM111984e);
            iM111984e = 0;
        } else if (iM111984e >= this.f104202a.m111984e()) {
            fM111984e = ((this.f104202a.m111984e() - 1) - i11) / (iM111984e - i11);
            iM111984e = this.f104202a.m111984e() - 1;
        } else {
            fM111984e = 1.0f;
        }
        float f11 = i12;
        int i15 = (int) (f11 - ((i14 - i12) * fM111984e));
        if (i12 == i15) {
            return Float.NaN;
        }
        if (i15 < 0) {
            fM111981c = f11 / (i12 - i15);
        } else if (i15 >= this.f104202a.m111981c()) {
            fM111981c = ((this.f104202a.m111981c() - 1) - i12) / (i15 - i12);
            iM111981c = this.f104202a.m111981c() - 1;
        } else {
            iM111981c = i15;
            fM111981c = 1.0f;
        }
        float fM111349a2 = m111349a(i11, i12, (int) (i11 + ((iM111984e - i11) * fM111981c)), iM111981c);
        if (Math.max(fM111349a, fM111349a2) > Math.min(fM111349a, fM111349a2) * 1.5d) {
            return Float.NaN;
        }
        return (fM111349a + fM111349a2) - 1.0f;
    }

    /* renamed from: a */
    private static C27751s m111357a(C27751s c27751s, C27610d6 c27610d6, int i11) throws C27573a {
        return AbstractC27755s3.m112004a().mo112006a(c27751s, i11, i11, c27610d6, true);
    }

    /* renamed from: a */
    private static int m111353a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, float f11) throws C27573a {
        int iM112009a;
        int i11;
        try {
            iM112009a = ((C27756s4.m112009a(C27776u6.m112149a(c27776u6, c27776u62) / f11) + C27756s4.m112009a(C27776u6.m112149a(c27776u6, c27776u63) / f11)) / 2) + 7;
            i11 = iM112009a & 3;
        } catch (C27573a unused) {
            int iM112149a = (((int) (C27776u6.m112149a(c27776u6, c27776u62) / f11)) + ((int) (C27776u6.m112149a(c27776u6, c27776u63) / f11))) / 2;
            iM112009a = iM112149a + 7;
            int i12 = iM112009a & 3;
            if (i12 != 0) {
                if (i12 != 2) {
                    return i12 != 3 ? iM112009a : iM112149a + 9;
                }
            }
        }
        if (i11 != 0) {
            if (i11 != 2) {
                if (i11 != 3) {
                    return iM112009a;
                }
                throw C27573a.m110993a();
            }
            return iM112009a - 1;
        }
        return iM112009a + 1;
    }

    /* renamed from: a */
    public final C27666j2 m111364a(Map<EnumC27685l1, ?> map) throws C27573a {
        this.f104203b = map == null ? null : (InterfaceC27785v6) map.get(EnumC27685l1.f104406j);
        return m111363a(new C27657i3(this.f104202a, this.f104203b).m111483b());
    }

    /* renamed from: a */
    public final C27666j2 m111363a(C27677k3 c27677k3) throws C27573a {
        C27617e3 c27617e3M111600b = c27677k3.m111600b();
        C27617e3 c27617e3M111601c = c27677k3.m111601c();
        C27617e3 c27617e3M111599a = c27677k3.m111599a();
        try {
            float fM111361a = m111361a(c27617e3M111600b, c27617e3M111601c, c27617e3M111599a);
            if (fM111361a >= 1.0f) {
                return m111355a(c27617e3M111600b, c27617e3M111601c, c27617e3M111599a, fM111361a);
            }
            throw C27573a.m110993a();
        } catch (C27573a unused) {
            float fM111293e = ((c27617e3M111600b.m111293e() + c27617e3M111601c.m111293e()) + c27617e3M111599a.m111293e()) / 3.0f;
            if (fM111293e >= 1.0f) {
                return m111355a(c27617e3M111600b, c27617e3M111601c, c27617e3M111599a, fM111293e);
            }
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private C27666j2 m111355a(C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float f11) throws C27573a {
        int i11;
        int iM111352a;
        C27636g2 c27636g2;
        C27610d6 c27610d6;
        C27776u6[] c27776u6Arr;
        int iM111353a = m111353a((C27776u6) c27617e3, (C27776u6) c27617e32, (C27776u6) c27617e33, f11);
        C27746r3.f104653w.push(Integer.valueOf(iM111353a));
        C27592b8 c27592b8M111118b = C27592b8.m111118b(iM111353a);
        if (C27746r3.f104649s && C27746r3.f104633c) {
            return m111356a(c27617e3, c27617e32, c27617e33, f11, iM111353a);
        }
        int iM111124d = c27592b8M111118b.m111124d() - 7;
        int length = c27592b8M111118b.m111123c().length;
        int i12 = length * length;
        C27603d[] c27603dArr = new C27603d[i12];
        C27603d[] c27603dArr2 = new C27603d[i12];
        C27603d[] c27603dArr3 = new C27603d[2];
        if (c27592b8M111118b.m111123c().length > 0) {
            i11 = length;
            iM111352a = m111352a(c27617e3, c27617e32, c27617e33, f11, iM111353a, c27592b8M111118b, c27603dArr, c27603dArr2, i11, iM111124d, c27603dArr3);
        } else {
            i11 = length;
            iM111352a = 0;
        }
        C27603d c27603d = c27603dArr3[0];
        C27610d6 c27610d6M111354a = m111354a(c27617e3, c27617e32, c27617e33, c27603d, c27603dArr3[1], iM111353a);
        if (C27746r3.f104646p && C27746r3.f104643m) {
            c27636g2 = this;
            c27610d6 = c27610d6M111354a;
            c27636g2.m111359a(c27610d6, i11, iM111353a, c27617e3, c27617e32, c27617e33, c27603dArr, iM111352a, c27603dArr2);
            iM111353a = iM111353a;
        } else {
            c27636g2 = this;
            c27610d6 = c27610d6M111354a;
        }
        C27751s c27751sM111357a = m111357a(c27636g2.f104202a, c27610d6, iM111353a);
        if (c27603d == null) {
            c27776u6Arr = new C27776u6[]{c27617e33, c27617e3, c27617e32};
        } else {
            c27776u6Arr = new C27776u6[]{c27617e33, c27617e3, c27617e32, c27603d};
        }
        float f12 = iM111353a;
        float[] fArr = {0.0f, 0.0f, f12, 0.0f, f12, f12, 0.0f, f12};
        c27610d6.m111240a(fArr);
        return new C27666j2(c27751sM111357a, c27776u6Arr, new C27776u6[]{c27636g2.m111358a(new C27776u6(fArr[6], fArr[7])), c27636g2.m111358a(new C27776u6(fArr[0], fArr[1], c27617e3.mo111292d())), c27636g2.m111358a(new C27776u6(fArr[2], fArr[3], c27617e32.mo111292d())), c27636g2.m111358a(new C27776u6(fArr[4], fArr[5], c27617e33.mo111292d()))}, f11);
    }

    /* renamed from: a */
    private int m111352a(C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float f11, int i11, C27592b8 c27592b8, C27603d[] c27603dArr, C27603d[] c27603dArr2, int i12, int i13, C27603d[] c27603dArr3) {
        int i14;
        int i15;
        float f12;
        float fM112153b = (c27617e32.m112153b() - c27617e3.m112153b()) + c27617e33.m112153b();
        float fM112154c = (c27617e32.m112154c() - c27617e3.m112154c()) + c27617e33.m112154c();
        float f13 = i13;
        float f14 = 3.0f / f13;
        float f15 = 1.0f - f14;
        int iM112153b = (int) (c27617e3.m112153b() + ((fM112153b - c27617e3.m112153b()) * f15));
        int iM112154c = (int) (c27617e3.m112154c() + (f15 * (fM112154c - c27617e3.m112154c())));
        if (C27746r3.f104652v[0] && i13 == 22) {
            i14 = 2;
            i15 = 8;
        } else {
            i14 = 4;
            i15 = 16;
        }
        for (int i16 = i14; i16 <= i15; i16 <<= 1) {
            try {
                c27603dArr3[0] = m111362a(f11, iM112153b, iM112154c, i16);
                break;
            } catch (C27573a unused) {
            }
        }
        float f16 = i11 - 6.5f;
        c27603dArr3[1] = new C27603d(f16, f16, c27617e33.m111293e());
        C27603d c27603d = c27603dArr3[0];
        if (c27603d != null) {
            f12 = 3.0f;
            if (C27756s4.m112007a(iM112153b, iM112154c, c27603d.m112153b(), c27603dArr3[0].m112154c()) > f11 * 4.0f) {
                c27603dArr3[0] = null;
            }
        } else {
            f12 = 3.0f;
        }
        if (c27603dArr3[0] == null && i12 > 2) {
            int i17 = i12 - 2;
            c27603dArr3[1] = new C27603d(c27592b8.m111123c()[i17] + 0.5f, f16, c27617e33.m111293e());
            int iM112154c2 = (int) (c27617e33.m112154c() - (f14 * (c27617e33.m112154c() - c27617e3.m112154c())));
            int iM112153b2 = (int) ((((c27592b8.m111123c()[i17] - f12) / f13) * (c27617e32.m112153b() - c27617e3.m112153b())) + c27617e33.m112153b());
            while (i14 <= i15) {
                try {
                    c27603dArr3[0] = m111362a(f11, iM112153b2, iM112154c2, i14);
                    break;
                } catch (C27573a unused2) {
                    i14 <<= 1;
                }
            }
            C27603d c27603d2 = c27603dArr3[0];
            if (c27603d2 != null && C27756s4.m112007a(iM112153b2, iM112154c2, c27603d2.m112153b(), c27603dArr3[0].m112154c()) > f11 * 4.0f) {
                c27603dArr3[0] = null;
            }
        }
        if (C27746r3.f104646p && C27746r3.f104643m) {
            return m111351a(c27592b8, i13, c27617e32, c27617e3, c27617e33, f11, i12, 0, c27603dArr, c27603dArr2);
        }
        return 0;
    }

    /* renamed from: a */
    private int m111351a(C27592b8 c27592b8, int i11, C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float f11, int i12, int i13, C27603d[] c27603dArr, C27603d[] c27603dArr2) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i12;
        int i19 = i13;
        int i21 = 0;
        while (i21 < i18) {
            if (i21 == 0) {
                i14 = i18 - 1;
                i15 = 1;
            } else {
                i14 = i18;
                i15 = 0;
            }
            int i22 = i21 != i18 + (-1) ? i15 : 1;
            float f12 = 3.0f;
            float f13 = i11;
            float fM112153b = (((c27592b8.m111123c()[i21] - 3.0f) * (c27617e3.m112153b() - c27617e32.m112153b())) / f13) + c27617e32.m112153b();
            float fM112154c = (((c27592b8.m111123c()[i21] - 3.0f) * (c27617e3.m112154c() - c27617e32.m112154c())) / f13) + c27617e32.m112154c();
            while (i22 < i14) {
                int iM112154c = (int) (fM112154c - (((c27592b8.m111123c()[i22] - f12) * (c27617e32.m112154c() - c27617e33.m112154c())) / f13));
                int iM112153b = (int) (fM112153b - (((c27592b8.m111123c()[i22] - f12) * (c27617e32.m112153b() - c27617e33.m112153b())) / f13));
                int i23 = 4;
                int i24 = 4;
                while (true) {
                    if (i24 > i23) {
                        i16 = i21;
                        break;
                    }
                    int i25 = (i21 * i18) + i22;
                    try {
                        c27603dArr[i25] = m111362a(f11, iM112153b, iM112154c, i24);
                        i17 = i19;
                    } catch (C27573a unused) {
                        i17 = i19;
                    }
                    try {
                        i16 = i21;
                        try {
                            c27603dArr2[i25] = new C27603d(c27592b8.m111123c()[i21] + 0.5f, c27592b8.m111123c()[i22] + 0.5f, c27617e33.m111293e());
                            i19 = i17 + 1;
                            break;
                        } catch (C27573a unused2) {
                            continue;
                        }
                    } catch (C27573a unused3) {
                        i16 = i21;
                        i24 <<= 1;
                        i18 = i12;
                        i21 = i16;
                        i19 = i17;
                        i23 = 4;
                    }
                    i24 <<= 1;
                    i18 = i12;
                    i21 = i16;
                    i19 = i17;
                    i23 = 4;
                }
                i22++;
                i18 = i12;
                i21 = i16;
                f12 = 3.0f;
            }
            i21++;
            i18 = i12;
        }
        return i19;
    }

    /* renamed from: a */
    private void m111359a(C27610d6 c27610d6, int i11, int i12, C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, C27603d[] c27603dArr, int i13, C27603d[] c27603dArr2) {
        int i14 = i13 + 3;
        int i15 = i14 * 2;
        float[] fArr = new float[i15];
        float[] fArr2 = new float[i15];
        fArr[0] = c27617e3.m112153b();
        fArr[1] = c27617e3.m112154c();
        fArr[2] = c27617e32.m112153b();
        fArr[3] = c27617e32.m112154c();
        fArr[4] = c27617e33.m112153b();
        fArr[5] = c27617e33.m112154c();
        fArr2[0] = 3.5f;
        fArr2[1] = 3.5f;
        float f11 = i12 - 3.5f;
        fArr2[2] = f11;
        fArr2[3] = 3.5f;
        fArr2[4] = 3.5f;
        fArr2[5] = f11;
        int i16 = 6;
        int i17 = 6;
        for (int i18 = 0; i18 < i11 * i11; i18++) {
            C27603d c27603d = c27603dArr[i18];
            if (c27603d != null) {
                int i19 = i17 + 1;
                fArr[i17] = c27603d.m112153b();
                i17 += 2;
                fArr[i19] = c27603dArr[i18].m112154c();
                int i21 = i16 + 1;
                fArr2[i16] = c27603dArr2[i18].m112153b();
                i16 += 2;
                fArr2[i21] = c27603dArr2[i18].m112154c();
            }
        }
        float[] fArrQuadFitting = LoadOpencvJNIUtil.QuadFitting(fArr2, i14, fArr);
        if (fArrQuadFitting.length != 0) {
            c27610d6.m111239a(fArrQuadFitting[0], fArrQuadFitting[1], fArrQuadFitting[2], fArrQuadFitting[3], fArrQuadFitting[4], fArrQuadFitting[5], fArrQuadFitting[6], fArrQuadFitting[7], fArrQuadFitting[8], fArrQuadFitting[9], fArrQuadFitting[10], fArrQuadFitting[11], fArrQuadFitting[12], fArrQuadFitting[13]);
        }
    }

    /* renamed from: a */
    private C27666j2 m111356a(C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float f11, int i11) {
        C27751s c27751s = new C27751s(i11, i11);
        float f12 = i11;
        float fM111981c = this.f104202a.m111981c() / f12;
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                double d11 = fM111981c * 0.5d;
                int i14 = (int) ((i13 * fM111981c) + d11);
                int i15 = (int) ((i12 * fM111981c) + d11);
                if (i14 >= -1 && i14 <= this.f104202a.m111984e() && i15 >= -1 && i15 <= this.f104202a.m111981c()) {
                    if (this.f104202a.m111980b(i14, i15)) {
                        c27751s.m111982c(i13, i12);
                    }
                } else {
                    c27751s.m111982c(i13, i12);
                }
            }
        }
        C27776u6[] c27776u6Arr = {c27617e33, c27617e3, c27617e32};
        float[] fArr = {0.0f, 0.0f, f12, 0.0f, f12, f12, 0.0f, f12};
        m111354a(c27617e3, c27617e32, c27617e33, null, null, i11).m111240a(fArr);
        return new C27666j2(c27751s, c27776u6Arr, new C27776u6[]{m111358a(new C27776u6(fArr[6], fArr[7])), m111358a(new C27776u6(fArr[0], fArr[1])), m111358a(new C27776u6(fArr[2], fArr[3])), m111358a(new C27776u6(fArr[4], fArr[5]))}, f11);
    }

    /* renamed from: a */
    public final float m111361a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63) {
        return (m111350a(c27776u6, c27776u62) + m111350a(c27776u6, c27776u63)) / 2.0f;
    }

    /* renamed from: a */
    private float m111350a(C27776u6 c27776u6, C27776u6 c27776u62) {
        float fM111360b = m111360b((int) c27776u6.m112153b(), (int) c27776u6.m112154c(), (int) c27776u62.m112153b(), (int) c27776u62.m112154c());
        float fM111360b2 = m111360b((int) c27776u62.m112153b(), (int) c27776u62.m112154c(), (int) c27776u6.m112153b(), (int) c27776u6.m112154c());
        return Float.isNaN(fM111360b) ? fM111360b2 / 7.0f : Float.isNaN(fM111360b2) ? fM111360b / 7.0f : (fM111360b + fM111360b2) / 14.0f;
    }

    /* renamed from: a */
    private float m111349a(int i11, int i12, int i13, int i14) {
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
            if ((i27 == i19) == this.f104202a.m111980b(z11 ? i26 : i25, z11 ? i25 : i26)) {
                if (i27 == 2) {
                    return C27756s4.m112008a(i25, i26, i15, i16);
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
            return C27756s4.m112008a(i24, i18, i15, i16);
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final C27603d m111362a(float f11, int i11, int i12, float f12) throws C27573a {
        int i13 = (int) (f12 * f11);
        int iMax = Math.max(0, i11 - i13);
        int iMin = Math.min(this.f104202a.m111984e() - 1, i11 + i13) - iMax;
        float f13 = 3.0f * f11;
        if (iMin >= f13) {
            int iMax2 = Math.max(0, i12 - i13);
            int iMin2 = Math.min(this.f104202a.m111981c() - 1, i12 + i13) - iMax2;
            if (iMin2 >= f13) {
                return new C27613e(this.f104202a, iMax, iMax2, iMin, iMin2, f11, this.f104203b).m111261a();
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private C27776u6 m111358a(C27776u6 c27776u6) {
        float fM112153b = c27776u6.m112153b();
        float fM112154c = c27776u6.m112154c();
        int iM111984e = this.f104202a.m111984e() - 1;
        int iM111981c = this.f104202a.m111981c() - 1;
        if (fM112153b < 0.0f) {
            fM112153b = 0.0f;
        }
        float f11 = iM111984e;
        if (fM112153b > f11) {
            fM112153b = f11;
        }
        if (fM112154c < 0.0f) {
            fM112154c = 0.0f;
        }
        float f12 = iM111981c;
        if (fM112154c > f12) {
            fM112154c = f12;
        }
        return new C27776u6(fM112153b, fM112154c, c27776u6.mo111292d());
    }
}
