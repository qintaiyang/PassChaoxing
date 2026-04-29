package com.huawei.hms.scankit.p319p;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27667j3 {

    /* renamed from: a */
    private final C27751s f104336a;

    /* renamed from: b */
    private final List<C27627f3> f104337b = new ArrayList();

    /* renamed from: c */
    private final int[] f104338c = new int[5];

    /* renamed from: d */
    private final InterfaceC27785v6 f104339d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j3$c */
    public static final class c implements Comparator<C27627f3>, Serializable {

        /* renamed from: a */
        private final float f104340a;

        private c(float f11) {
            this.f104340a = f11;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27627f3 c27627f3, C27627f3 c27627f32) {
            return Float.compare(Math.abs(c27627f32.m111337e() - this.f104340a), Math.abs(c27627f3.m111337e() - this.f104340a));
        }
    }

    /* renamed from: b */
    public static boolean m111548b(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 5) {
            return false;
        }
        float f11 = i11 / 5.0f;
        float f12 = f11 / 1.6f;
        float f13 = f11 * 0.8f;
        float f14 = 0.8f * f12;
        if (Math.abs(f13 - iArr[0]) < f14) {
            float f15 = f11 * 1.2f;
            float f16 = 1.2f * f12;
            if (Math.abs(f15 - iArr[1]) < f16 && Math.abs(f11 - iArr[2]) < f12 && Math.abs(f15 - iArr[3]) < f16 && Math.abs(f13 - iArr[4]) < f14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m111551c(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 5) {
            return false;
        }
        float f11 = i11 / 5.0f;
        float f12 = f11 / 1.0f;
        float f13 = f11 * 0.8f;
        float f14 = 0.8f * f12;
        if (Math.abs(f13 - iArr[0]) < f14) {
            float f15 = f11 * 1.2f;
            float f16 = 1.2f * f12;
            if (Math.abs(f15 - iArr[1]) < f16 && Math.abs(f11 - iArr[2]) < f12 && Math.abs(f15 - iArr[3]) < f16 && Math.abs(f13 - iArr[4]) < f14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private void m111553d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* renamed from: a */
    public final C27627f3[] m111555a(Map<EnumC27685l1, ?> map) throws C27573a {
        int iM111981c = this.f104336a.m111981c();
        int iM111984e = this.f104336a.m111984e();
        int[] iArr = new int[5];
        for (int i11 = 1; i11 < iM111981c; i11 += 2) {
            m111544a(iArr);
            int i12 = 0;
            for (int i13 = 0; i13 < iM111984e; i13++) {
                if (this.f104336a.m111980b(i13, i11)) {
                    if ((i12 & 1) == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if ((i12 & 1) != 0) {
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 != 4) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else if (m111548b(iArr) && m111554a(iArr, i11, i13)) {
                    m111544a(iArr);
                    i12 = 0;
                } else {
                    m111553d(iArr);
                    i12 = 3;
                }
            }
            if (m111548b(iArr)) {
                m111554a(iArr, i11, iM111984e);
            }
        }
        return m111549b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.j3$b */
    public static final class b implements Comparator<C27627f3>, Serializable {
        private b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27627f3 c27627f3, C27627f3 c27627f32) {
            return Float.compare(c27627f32.m111337e(), c27627f3.m111337e());
        }
    }

    public C27667j3(C27751s c27751s, InterfaceC27785v6 interfaceC27785v6) {
        this.f104336a = c27751s;
        this.f104339d = interfaceC27785v6;
    }

    /* renamed from: d */
    private float m111552d(int i11, int i12, int i13) {
        C27751s c27751s = this.f104336a;
        int iM111981c = c27751s.m111981c();
        int[] iArrM111546a = m111546a();
        int i14 = i11;
        while (i14 >= 0 && c27751s.m111980b(i12, i14)) {
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i14--;
        }
        if (i14 < 0) {
            return Float.NaN;
        }
        while (i14 >= 0 && !c27751s.m111980b(i12, i14)) {
            iArrM111546a[1] = iArrM111546a[1] + 1;
            i14--;
        }
        if (i14 >= 0 && iArrM111546a[1] != 0) {
            while (i14 >= 0 && c27751s.m111980b(i12, i14)) {
                iArrM111546a[0] = iArrM111546a[0] + 1;
                i14--;
            }
            if (iArrM111546a[0] == 0) {
                return Float.NaN;
            }
            int i15 = i11 + 1;
            while (i15 < iM111981c && c27751s.m111980b(i12, i15)) {
                iArrM111546a[2] = iArrM111546a[2] + 1;
                i15++;
            }
            if (i15 != iM111981c && iArrM111546a[2] != 0) {
                while (i15 < iM111981c && !c27751s.m111980b(i12, i15)) {
                    iArrM111546a[3] = iArrM111546a[3] + 1;
                    i15++;
                }
                if (i15 != iM111981c && iArrM111546a[3] != 0) {
                    while (i15 < iM111981c && c27751s.m111980b(i12, i15)) {
                        iArrM111546a[4] = iArrM111546a[4] + 1;
                        i15++;
                    }
                    if (iArrM111546a[4] != 0 && Math.abs(((((iArrM111546a[0] + iArrM111546a[1]) + iArrM111546a[2]) + iArrM111546a[3]) + r12) - i13) < i13 * 0.4f && m111548b(iArrM111546a)) {
                        return m111543a(iArrM111546a, i15);
                    }
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: b */
    private boolean m111547b(int i11, int i12, int i13) {
        int i14;
        int i15;
        int[] iArrM111546a = m111546a();
        int iM111981c = this.f104336a.m111981c();
        int iM111984e = this.f104336a.m111984e();
        int i16 = 0;
        while (true) {
            int i17 = i11 + i16;
            if (i17 >= iM111981c || i12 < i16 || !this.f104336a.m111980b(i12 - i16, i17)) {
                break;
            }
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i16++;
        }
        if (iArrM111546a[2] == 0) {
            return false;
        }
        while (true) {
            int i18 = i11 + i16;
            if (i18 >= iM111981c || i12 < i16 || this.f104336a.m111980b(i12 - i16, i18)) {
                break;
            }
            iArrM111546a[1] = iArrM111546a[1] + 1;
            i16++;
        }
        if (iArrM111546a[1] == 0) {
            return false;
        }
        while (true) {
            int i19 = i11 + i16;
            if (i19 >= iM111981c || i12 < i16 || !this.f104336a.m111980b(i12 - i16, i19)) {
                break;
            }
            iArrM111546a[0] = iArrM111546a[0] + 1;
            i16++;
        }
        if (iArrM111546a[0] == 0) {
            return false;
        }
        int i21 = 1;
        while (i11 >= i21) {
            int i22 = i12 + i21;
            if (i22 >= iM111984e || !this.f104336a.m111980b(i22, i11 - i21)) {
                break;
            }
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i21++;
        }
        while (i11 >= i21 && (i15 = i12 + i21) < iM111984e && !this.f104336a.m111980b(i15, i11 - i21)) {
            iArrM111546a[3] = iArrM111546a[3] + 1;
            i21++;
        }
        if (iArrM111546a[3] == 0) {
            return false;
        }
        while (i11 >= i21 && (i14 = i12 + i21) < iM111984e && this.f104336a.m111980b(i14, i11 - i21)) {
            iArrM111546a[4] = iArrM111546a[4] + 1;
            i21++;
        }
        if (iArrM111546a[4] != 0 && Math.abs(((((iArrM111546a[0] + iArrM111546a[1]) + iArrM111546a[2]) + iArrM111546a[3]) + r12) - i13) < i13 * 0.5f) {
            return m111551c(iArrM111546a);
        }
        return false;
    }

    /* renamed from: c */
    private float m111550c(int i11, int i12, int i13) {
        C27751s c27751s = this.f104336a;
        int iM111984e = c27751s.m111984e();
        int[] iArrM111546a = m111546a();
        int i14 = i11;
        while (i14 >= 0 && c27751s.m111980b(i14, i12)) {
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i14--;
        }
        if (i14 < 0) {
            return Float.NaN;
        }
        while (i14 >= 0 && !c27751s.m111980b(i14, i12)) {
            iArrM111546a[1] = iArrM111546a[1] + 1;
            i14--;
        }
        if (i14 >= 0 && iArrM111546a[1] != 0) {
            while (i14 >= 0 && c27751s.m111980b(i14, i12)) {
                iArrM111546a[0] = iArrM111546a[0] + 1;
                i14--;
            }
            if (iArrM111546a[0] == 0) {
                return Float.NaN;
            }
            int i15 = i11 + 1;
            while (i15 < iM111984e && c27751s.m111980b(i15, i12)) {
                iArrM111546a[2] = iArrM111546a[2] + 1;
                i15++;
            }
            if (i15 != iM111984e && iArrM111546a[2] != 0) {
                while (i15 < iM111984e && !c27751s.m111980b(i15, i12)) {
                    iArrM111546a[3] = iArrM111546a[3] + 1;
                    i15++;
                }
                if (i15 != iM111984e && iArrM111546a[3] != 0) {
                    while (i15 < iM111984e && c27751s.m111980b(i15, i12)) {
                        iArrM111546a[4] = iArrM111546a[4] + 1;
                        i15++;
                    }
                    if (iArrM111546a[4] != 0 && Math.abs(((((iArrM111546a[0] + iArrM111546a[1]) + iArrM111546a[2]) + iArrM111546a[3]) + r12) - i13) < i13 * 0.2f && m111548b(iArrM111546a)) {
                        return m111543a(iArrM111546a, i15);
                    }
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private static float m111543a(int[] iArr, int i11) {
        return ((i11 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: a */
    private int[] m111546a() {
        m111544a(this.f104338c);
        return this.f104338c;
    }

    /* renamed from: a */
    private void m111544a(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = 0;
        }
    }

    /* renamed from: a */
    private boolean m111545a(int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int[] iArrM111546a = m111546a();
        int i17 = 0;
        while (i11 >= i17 && i12 >= i17 && this.f104336a.m111980b(i12 - i17, i11 - i17)) {
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i17++;
        }
        if (iArrM111546a[2] == 0) {
            return false;
        }
        while (i11 >= i17 && i12 >= i17 && !this.f104336a.m111980b(i12 - i17, i11 - i17)) {
            iArrM111546a[1] = iArrM111546a[1] + 1;
            i17++;
        }
        if (iArrM111546a[1] == 0) {
            return false;
        }
        while (i11 >= i17 && i12 >= i17 && this.f104336a.m111980b(i12 - i17, i11 - i17)) {
            iArrM111546a[0] = iArrM111546a[0] + 1;
            i17++;
        }
        if (iArrM111546a[0] == 0) {
            return false;
        }
        int iM111981c = this.f104336a.m111981c();
        int iM111984e = this.f104336a.m111984e();
        int i18 = 1;
        while (true) {
            int i19 = i11 + i18;
            if (i19 >= iM111981c || (i16 = i12 + i18) >= iM111984e || !this.f104336a.m111980b(i16, i19)) {
                break;
            }
            iArrM111546a[2] = iArrM111546a[2] + 1;
            i18++;
        }
        while (true) {
            int i21 = i11 + i18;
            if (i21 >= iM111981c || (i15 = i12 + i18) >= iM111984e || this.f104336a.m111980b(i15, i21)) {
                break;
            }
            iArrM111546a[3] = iArrM111546a[3] + 1;
            i18++;
        }
        if (iArrM111546a[3] == 0) {
            return false;
        }
        while (true) {
            int i22 = i11 + i18;
            if (i22 >= iM111981c || (i14 = i12 + i18) >= iM111984e || !this.f104336a.m111980b(i14, i22)) {
                break;
            }
            iArrM111546a[4] = iArrM111546a[4] + 1;
            i18++;
        }
        if (iArrM111546a[4] != 0 && Math.abs(((((iArrM111546a[0] + iArrM111546a[1]) + iArrM111546a[2]) + iArrM111546a[3]) + r13) - i13) < i13 * 0.5f) {
            return m111551c(iArrM111546a);
        }
        return false;
    }

    /* renamed from: b */
    private C27627f3[] m111549b() throws C27573a {
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.f104337b.size()) {
            C27627f3 c27627f3 = this.f104337b.get(i12);
            if (c27627f3.m111337e() <= 5.0f || c27627f3.mo111334a() <= 2) {
                this.f104337b.remove(i12);
                i12--;
            }
            i12++;
        }
        int size = this.f104337b.size();
        if (size >= 3) {
            Iterator<C27627f3> it = this.f104337b.iterator();
            float fMo111334a = 0.0f;
            float f11 = 0.0f;
            float f12 = 0.0f;
            while (it.hasNext()) {
                float fM111337e = it.next().m111337e();
                f11 += fM111337e;
                f12 += fM111337e * fM111337e;
            }
            float f13 = f11 / size;
            float fSqrt = (float) Math.sqrt((f12 / r1) - (f13 * f13));
            Collections.sort(this.f104337b, new c(f13));
            float fMax = Math.max(0.36f * f13, fSqrt);
            int i13 = 0;
            while (i13 < this.f104337b.size() && this.f104337b.size() > 3) {
                if (Math.abs(this.f104337b.get(i13).m111337e() - f13) > fMax) {
                    this.f104337b.remove(i13);
                    i13--;
                }
                i13++;
            }
            int size2 = this.f104337b.size();
            while (this.f104337b.iterator().hasNext()) {
                fMo111334a += r3.next().mo111334a();
            }
            float f14 = fMo111334a / size2;
            while (i11 < this.f104337b.size() && this.f104337b.size() > 3) {
                if (this.f104337b.get(i11).mo111334a() <= 0.5f * f14) {
                    this.f104337b.remove(i11);
                    i11--;
                }
                i11++;
            }
            Collections.sort(this.f104337b, new b());
            List<C27627f3> list = this.f104337b;
            return (C27627f3[]) list.toArray(new C27627f3[list.size()]);
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public final boolean m111554a(int[] iArr, int i11, int i12) {
        int i13 = 0;
        int i14 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM111543a = (int) m111543a(iArr, i12);
        float fM111552d = m111552d(i11, iM111543a, i14);
        if (!Float.isNaN(fM111552d)) {
            int i15 = (int) fM111552d;
            float fM111550c = m111550c(iM111543a, i15, i14);
            if (!Float.isNaN(fM111550c)) {
                int i16 = (int) fM111550c;
                if (m111545a(i15, i16, i14) && m111547b(i15, i16, i14)) {
                    float f11 = i14 / 5.0f;
                    while (true) {
                        if (i13 < this.f104337b.size()) {
                            C27627f3 c27627f3 = this.f104337b.get(i13);
                            if (c27627f3.m111335b(f11, fM111552d, fM111550c)) {
                                this.f104337b.set(i13, c27627f3.m111336c(fM111552d, fM111550c, f11));
                                break;
                            }
                            i13++;
                        } else {
                            C27627f3 c27627f32 = new C27627f3(fM111550c, fM111552d, f11);
                            this.f104337b.add(c27627f32);
                            InterfaceC27785v6 interfaceC27785v6 = this.f104339d;
                            if (interfaceC27785v6 != null) {
                                interfaceC27785v6.mo110856a(c27627f32);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
