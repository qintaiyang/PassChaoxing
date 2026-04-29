package com.huawei.hms.scankit.p319p;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27647h3 {

    /* renamed from: a */
    private final C27751s f104229a;

    /* renamed from: b */
    private final List<C27637g3> f104230b = new ArrayList();

    /* renamed from: c */
    private final int[] f104231c = new int[5];

    /* renamed from: d */
    private final InterfaceC27785v6 f104232d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.h3$d */
    public static final class d implements Comparator<C27637g3>, Serializable {

        /* renamed from: a */
        private final float f104233a;

        private d(float f11) {
            this.f104233a = f11;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27637g3 c27637g3, C27637g3 c27637g32) {
            return Float.compare(Math.abs(c27637g3.m111367e() - this.f104233a), Math.abs(c27637g32.m111367e() - this.f104233a));
        }
    }

    /* renamed from: b */
    public static boolean m111394b(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 6) {
            return false;
        }
        float f11 = i11 / 6.0f;
        float f12 = f11 / 1.5f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 2.0f) - ((float) iArr[2])) < 2.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: c */
    public static boolean m111396c(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0) {
                return false;
            }
            i11 += i13;
        }
        if (i11 < 6) {
            return false;
        }
        float f11 = i11 / 6.0f;
        float f12 = f11 / 1.0f;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 2.0f) - ((float) iArr[2])) < 2.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: d */
    private void m111397d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* renamed from: a */
    public final C27637g3[] m111399a(Map<EnumC27685l1, ?> map) throws C27573a {
        int iM111981c = this.f104229a.m111981c();
        int iM111984e = this.f104229a.m111984e();
        int[] iArr = new int[5];
        for (int i11 = 0; i11 < iM111981c; i11++) {
            m111390a(iArr);
            int i12 = 0;
            for (int i13 = 0; i13 < iM111984e; i13++) {
                if (this.f104229a.m111980b(i13, i11)) {
                    if ((i12 & 1) == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if ((i12 & 1) != 0) {
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 != 4) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else if (m111394b(iArr) && m111398a(iArr, i11, i13)) {
                    m111390a(iArr);
                    i12 = 0;
                } else {
                    m111397d(iArr);
                    i12 = 3;
                }
            }
            if (m111394b(iArr)) {
                m111398a(iArr, i11, iM111984e);
            }
        }
        return m111395b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.h3$b */
    public static final class b implements Comparator<C27637g3>, Serializable {
        private b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27637g3 c27637g3, C27637g3 c27637g32) {
            return Float.compare(c27637g32.m111367e(), c27637g3.m111367e());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.h3$c */
    public static final class c implements Comparator<C27637g3>, Serializable {
        private c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27637g3 c27637g3, C27637g3 c27637g32) {
            return Integer.compare(c27637g32.mo111334a(), c27637g3.mo111334a());
        }
    }

    public C27647h3(C27751s c27751s, InterfaceC27785v6 interfaceC27785v6) {
        this.f104229a = c27751s;
        this.f104232d = interfaceC27785v6;
    }

    /* renamed from: b */
    private float m111393b(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C27751s c27751s = this.f104229a;
        int iM111981c = c27751s.m111981c();
        int[] iArrM111392a = m111392a();
        int i18 = i11;
        while (i18 >= 0 && c27751s.m111980b(i12, i18)) {
            iArrM111392a[2] = iArrM111392a[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c27751s.m111980b(i12, i18)) {
            int i19 = iArrM111392a[1];
            if (i19 > i13) {
                break;
            }
            iArrM111392a[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM111392a[1] <= i13) {
            while (i18 >= 0 && c27751s.m111980b(i12, i18) && (i17 = iArrM111392a[0]) <= i13) {
                iArrM111392a[0] = i17 + 1;
                i18--;
            }
            if (iArrM111392a[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM111981c && c27751s.m111980b(i12, i21)) {
                iArrM111392a[2] = iArrM111392a[2] + 1;
                i21++;
            }
            if (i21 == iM111981c) {
                return Float.NaN;
            }
            while (i21 < iM111981c && !c27751s.m111980b(i12, i21) && (i16 = iArrM111392a[3]) < i13) {
                iArrM111392a[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM111981c && iArrM111392a[3] < i13) {
                while (i21 < iM111981c && c27751s.m111980b(i12, i21) && (i15 = iArrM111392a[4]) < i13) {
                    iArrM111392a[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM111392a[4];
                if (i22 < i13 && Math.abs(((((iArrM111392a[0] + iArrM111392a[1]) + iArrM111392a[2]) + iArrM111392a[3]) + i22) - i14) * 5 < i14 * 2 && m111394b(iArrM111392a)) {
                    return m111389a(iArrM111392a, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private static float m111389a(int[] iArr, int i11) {
        return ((i11 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: a */
    private int[] m111392a() {
        m111390a(this.f104231c);
        return this.f104231c;
    }

    /* renamed from: a */
    private void m111390a(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = 0;
        }
    }

    /* renamed from: a */
    private boolean m111391a(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int[] iArrM111392a = m111392a();
        int i16 = 0;
        while (i11 >= i16 && i12 >= i16 && this.f104229a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111392a[2] = iArrM111392a[2] + 1;
            i16++;
        }
        if (iArrM111392a[2] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && !this.f104229a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111392a[1] = iArrM111392a[1] + 1;
            i16++;
        }
        if (iArrM111392a[1] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && this.f104229a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111392a[0] = iArrM111392a[0] + 1;
            i16++;
        }
        if (iArrM111392a[0] == 0) {
            return false;
        }
        int iM111981c = this.f104229a.m111981c();
        int iM111984e = this.f104229a.m111984e();
        int i17 = 1;
        while (true) {
            int i18 = i11 + i17;
            if (i18 >= iM111981c || (i15 = i12 + i17) >= iM111984e || !this.f104229a.m111980b(i15, i18)) {
                break;
            }
            iArrM111392a[2] = iArrM111392a[2] + 1;
            i17++;
        }
        while (true) {
            int i19 = i11 + i17;
            if (i19 >= iM111981c || (i14 = i12 + i17) >= iM111984e || this.f104229a.m111980b(i14, i19)) {
                break;
            }
            iArrM111392a[3] = iArrM111392a[3] + 1;
            i17++;
        }
        if (iArrM111392a[3] == 0) {
            return false;
        }
        while (true) {
            int i21 = i11 + i17;
            if (i21 >= iM111981c || (i13 = i12 + i17) >= iM111984e || !this.f104229a.m111980b(i13, i21)) {
                break;
            }
            iArrM111392a[4] = iArrM111392a[4] + 1;
            i17++;
        }
        if (iArrM111392a[4] == 0) {
            return false;
        }
        return m111396c(iArrM111392a);
    }

    /* renamed from: b */
    private C27637g3[] m111395b() throws C27573a {
        int i11 = 0;
        while (i11 < this.f104230b.size()) {
            C27637g3 c27637g3 = this.f104230b.get(i11);
            if (c27637g3.m111367e() <= 5.0f && c27637g3.mo111334a() <= 2) {
                this.f104230b.remove(i11);
                i11--;
            }
            i11++;
        }
        int size = this.f104230b.size();
        int i12 = 3;
        if (size >= 3) {
            if (size >= 4) {
                float f11 = 0.0f;
                float fMo111334a = 0.0f;
                while (this.f104230b.iterator().hasNext()) {
                    fMo111334a += r8.next().mo111334a();
                }
                float f12 = fMo111334a / size;
                int i13 = 0;
                while (i13 < this.f104230b.size() && this.f104230b.size() > 4) {
                    if (this.f104230b.get(i13).mo111334a() <= 0.5f * f12) {
                        this.f104230b.remove(i13);
                        i13--;
                    }
                    i13++;
                }
                int size2 = this.f104230b.size();
                Iterator<C27637g3> it = this.f104230b.iterator();
                float f13 = 0.0f;
                while (it.hasNext()) {
                    float fM111367e = it.next().m111367e();
                    f11 += fM111367e;
                    f13 += fM111367e * fM111367e;
                }
                float f14 = f11 / size2;
                float fSqrt = (float) Math.sqrt((f13 / r2) - (f14 * f14));
                Collections.sort(this.f104230b, new d(f14));
                float fMax = Math.max(0.36f * f14, fSqrt);
                int i14 = 0;
                while (i14 < this.f104230b.size() && this.f104230b.size() > 4) {
                    if (Math.abs(this.f104230b.get(i14).m111367e() - f14) > fMax) {
                        this.f104230b.remove(i14);
                        i14--;
                    }
                    i14++;
                }
                int size3 = this.f104230b.size();
                if (size3 >= 4) {
                    Collections.sort(this.f104230b, new c());
                    if (size3 > 4 && this.f104230b.get(3).mo111334a() - this.f104230b.get(4).mo111334a() > 2) {
                        while (4 < this.f104230b.size()) {
                            this.f104230b.remove(4);
                        }
                    }
                    double[] dArr = new double[3];
                    while (i12 < this.f104230b.size()) {
                        dArr[0] = m111387a(this.f104230b.get(0), this.f104230b.get(1));
                        dArr[1] = m111387a(this.f104230b.get(1), this.f104230b.get(i12));
                        dArr[2] = m111387a(this.f104230b.get(0), this.f104230b.get(i12));
                        Arrays.sort(dArr);
                        double d11 = dArr[1];
                        double d12 = dArr[0];
                        double dSqrt = ((d11 + d12) - dArr[2]) / ((Math.sqrt(d12) * 2.0d) * Math.sqrt(dArr[1]));
                        dArr[0] = m111387a(this.f104230b.get(0), this.f104230b.get(2));
                        dArr[1] = m111387a(this.f104230b.get(2), this.f104230b.get(i12));
                        dArr[2] = m111387a(this.f104230b.get(0), this.f104230b.get(i12));
                        Arrays.sort(dArr);
                        double d13 = dArr[1];
                        double d14 = dArr[0];
                        double dSqrt2 = ((d13 + d14) - dArr[2]) / ((Math.sqrt(d14) * 2.0d) * Math.sqrt(dArr[1]));
                        if (Math.abs(dSqrt) > 0.25d || Math.abs(dSqrt2) > 0.25d) {
                            this.f104230b.remove(i12);
                            i12--;
                        }
                        i12++;
                    }
                }
            }
            Collections.sort(this.f104230b, new b());
            List<C27637g3> list = this.f104230b;
            return (C27637g3[]) list.toArray(new C27637g3[list.size()]);
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private float m111388a(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        C27751s c27751s = this.f104229a;
        int iM111984e = c27751s.m111984e();
        int[] iArrM111392a = m111392a();
        int i18 = i11;
        while (i18 >= 0 && c27751s.m111980b(i18, i12)) {
            iArrM111392a[2] = iArrM111392a[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !c27751s.m111980b(i18, i12)) {
            int i19 = iArrM111392a[1];
            if (i19 > i13) {
                break;
            }
            iArrM111392a[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && iArrM111392a[1] <= i13) {
            while (i18 >= 0 && c27751s.m111980b(i18, i12) && (i17 = iArrM111392a[0]) <= i13) {
                iArrM111392a[0] = i17 + 1;
                i18--;
            }
            if (iArrM111392a[0] > i13) {
                return Float.NaN;
            }
            int i21 = i11 + 1;
            while (i21 < iM111984e && c27751s.m111980b(i21, i12)) {
                iArrM111392a[2] = iArrM111392a[2] + 1;
                i21++;
            }
            if (i21 == iM111984e) {
                return Float.NaN;
            }
            while (i21 < iM111984e && !c27751s.m111980b(i21, i12) && (i16 = iArrM111392a[3]) < i13) {
                iArrM111392a[3] = i16 + 1;
                i21++;
            }
            if (i21 != iM111984e && iArrM111392a[3] < i13) {
                while (i21 < iM111984e && c27751s.m111980b(i21, i12) && (i15 = iArrM111392a[4]) < i13) {
                    iArrM111392a[4] = i15 + 1;
                    i21++;
                }
                int i22 = iArrM111392a[4];
                if (i22 < i13 && Math.abs(((((iArrM111392a[0] + iArrM111392a[1]) + iArrM111392a[2]) + iArrM111392a[3]) + i22) - i14) * 5 < i14 && m111394b(iArrM111392a)) {
                    return m111389a(iArrM111392a, i21);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final boolean m111398a(int[] iArr, int i11, int i12) {
        int i13 = 0;
        int i14 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM111389a = (int) m111389a(iArr, i12);
        float fM111393b = m111393b(i11, iM111389a, iArr[2], i14);
        if (!Float.isNaN(fM111393b)) {
            int i15 = (int) fM111393b;
            float fM111388a = m111388a(iM111389a, i15, iArr[2], i14);
            if (!Float.isNaN(fM111388a) && m111391a(i15, (int) fM111388a)) {
                float f11 = i14 / 6.0f;
                while (true) {
                    if (i13 < this.f104230b.size()) {
                        C27637g3 c27637g3 = this.f104230b.get(i13);
                        if (c27637g3.m111365b(f11, fM111393b, fM111388a)) {
                            this.f104230b.set(i13, c27637g3.m111366c(fM111393b, fM111388a, f11));
                            break;
                        }
                        i13++;
                    } else {
                        C27637g3 c27637g32 = new C27637g3(fM111388a, fM111393b, f11);
                        this.f104230b.add(c27637g32);
                        InterfaceC27785v6 interfaceC27785v6 = this.f104232d;
                        if (interfaceC27785v6 != null) {
                            interfaceC27785v6.mo110856a(c27637g32);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static double m111387a(C27637g3 c27637g3, C27637g3 c27637g32) {
        double dM112153b = c27637g3.m112153b() - c27637g32.m112153b();
        double dM112154c = c27637g3.m112154c() - c27637g32.m112154c();
        return (dM112153b * dM112153b) + (dM112154c * dM112154c);
    }
}
