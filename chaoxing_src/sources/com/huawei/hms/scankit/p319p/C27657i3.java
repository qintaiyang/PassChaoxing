package com.huawei.hms.scankit.p319p;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27657i3 {

    /* renamed from: h */
    private static boolean f104292h;

    /* renamed from: i */
    private static boolean f104293i;

    /* renamed from: a */
    private final C27751s f104295a;

    /* renamed from: e */
    private final InterfaceC27785v6 f104299e;

    /* renamed from: f */
    private static final int[] f104290f = {1, 3, 1, 1};

    /* renamed from: g */
    private static final int[] f104291g = {1, 1, 3, 1};

    /* renamed from: j */
    private static final d f104294j = new d();

    /* renamed from: b */
    private final List<C27617e3> f104296b = new ArrayList();

    /* renamed from: d */
    private final int[] f104298d = new int[5];

    /* renamed from: c */
    private final List<C27617e3> f104297c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$b */
    public static final class b implements Comparator<C27617e3>, Serializable {

        /* renamed from: a */
        private final float f104300a;

        private b(float f11) {
            this.f104300a = f11;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            int iCompare = Integer.compare(c27617e32.mo111334a(), c27617e3.mo111334a());
            if (iCompare == 0) {
                return Float.compare(Math.abs(c27617e3.m111293e() - this.f104300a), Math.abs(c27617e32.m111293e() - this.f104300a));
            }
            return iCompare;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$e */
    public static final class e implements Comparator<C27617e3>, Serializable {

        /* renamed from: a */
        private final float f104301a;

        private e(float f11) {
            this.f104301a = f11;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            return Float.compare(Math.abs(c27617e32.m111293e() - this.f104301a), Math.abs(c27617e3.m111293e() - this.f104301a));
        }
    }

    /* renamed from: a */
    public static float m111457a(int[] iArr, int[] iArr2, float f11) {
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

    /* renamed from: c */
    private C27617e3[] m111474c() throws C27573a {
        if (this.f104296b.size() > 2) {
            try {
                return m111478f();
            } catch (C27573a unused) {
                if (this.f104297c.size() <= 0) {
                    throw C27573a.m110993a();
                }
                Collections.sort(this.f104297c, new c());
                int iMin = Math.min(3, this.f104297c.size());
                for (int i11 = 0; i11 < iMin; i11++) {
                    C27617e3 c27617e3 = this.f104297c.get(i11);
                    float fM111293e = c27617e3.m111293e();
                    float fM112154c = c27617e3.m112154c();
                    float fM112153b = c27617e3.m112153b();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= this.f104296b.size()) {
                            this.f104296b.add(c27617e3);
                            break;
                        }
                        C27617e3 c27617e32 = this.f104296b.get(i12);
                        if (c27617e32.m111291b(fM111293e, fM112154c, fM112153b)) {
                            this.f104296b.set(i12, c27617e32.m111290a(fM112154c, fM112153b, fM111293e, false));
                            break;
                        }
                        i12++;
                    }
                }
                return m111478f();
            }
        }
        if (this.f104296b.size() == 2) {
            int i13 = this.f104296b.get(0).m111293e() > this.f104296b.get(1).m111293e() ? 0 : 1;
            if (Math.max(this.f104296b.get(0).m111293e(), this.f104296b.get(1).m111293e()) / Math.min(this.f104296b.get(0).m111293e(), this.f104296b.get(1).m111293e()) > 1.5d) {
                C27617e3 c27617e33 = this.f104296b.get(i13);
                this.f104296b.clear();
                this.f104296b.add(c27617e33);
            }
        }
        if (this.f104296b.size() <= 1 && this.f104297c.size() >= 1) {
            for (int i14 = 0; i14 < this.f104296b.size(); i14++) {
                C27617e3 c27617e34 = this.f104296b.get(i14);
                float fM111293e2 = c27617e34.m111293e();
                float fM112154c2 = c27617e34.m112154c();
                float fM112153b2 = c27617e34.m112153b();
                int i15 = 0;
                while (true) {
                    if (i15 >= this.f104297c.size()) {
                        this.f104297c.add(c27617e34);
                        break;
                    }
                    C27617e3 c27617e35 = this.f104297c.get(i15);
                    if (c27617e35.m111291b(fM111293e2, fM112154c2, fM112153b2)) {
                        this.f104297c.set(i15, c27617e34.m111290a(c27617e35.m112154c(), c27617e35.m112153b(), c27617e35.m111293e(), false));
                        break;
                    }
                    i15++;
                }
            }
            this.f104296b.clear();
            this.f104296b.addAll(this.f104297c);
            this.f104297c.clear();
        }
        if (this.f104296b.size() == 2) {
            try {
                return m111479g();
            } catch (C27573a unused2) {
                return m111465a();
            }
        }
        if (this.f104296b.size() > 1) {
            return m111478f();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: d */
    private int[] m111476d() {
        m111480a(this.f104298d);
        return this.f104298d;
    }

    /* renamed from: e */
    private static void m111477e() {
        f104292h = false;
        f104293i = false;
    }

    /* renamed from: f */
    private C27617e3[] m111478f() throws C27573a {
        int size = this.f104296b.size();
        if (size < 3) {
            throw C27573a.m110993a();
        }
        C27617e3[] c27617e3Arr = new C27617e3[3];
        if (size == 3) {
            c27617e3Arr[0] = this.f104296b.get(0);
            c27617e3Arr[1] = this.f104296b.get(1);
            C27617e3 c27617e3 = this.f104296b.get(2);
            c27617e3Arr[2] = c27617e3;
            if (!m111469b(c27617e3Arr[0], c27617e3Arr[1], c27617e3, new float[3])) {
                throw C27573a.m110993a();
            }
        } else {
            Collections.sort(this.f104296b, new c());
            if (this.f104296b.get(2).mo111334a() - this.f104296b.get(3).mo111334a() > 1 && this.f104296b.get(2).mo111334a() > 1) {
                c27617e3Arr[0] = this.f104296b.get(0);
                c27617e3Arr[1] = this.f104296b.get(1);
                c27617e3Arr[2] = this.f104296b.get(2);
                return c27617e3Arr;
            }
            float fM111293e = 0.0f;
            if (this.f104296b.get(3).mo111334a() > 1) {
                float fM111293e2 = 0.0f;
                for (int i11 = 0; i11 < 4; i11++) {
                    fM111293e2 += this.f104296b.get(i11).m111293e();
                }
                float f11 = fM111293e2 / 4.0f;
                int i12 = 0;
                for (int i13 = 0; i13 < 4; i13++) {
                    float fAbs = Math.abs(this.f104296b.get(i13).m111293e() - f11);
                    if (fAbs > fM111293e) {
                        i12 = i13;
                        fM111293e = fAbs;
                    }
                }
                if (i12 == 0) {
                    c27617e3Arr[0] = this.f104296b.get(1);
                    c27617e3Arr[1] = this.f104296b.get(2);
                    c27617e3Arr[2] = this.f104296b.get(3);
                } else if (i12 == 1) {
                    c27617e3Arr[0] = this.f104296b.get(0);
                    c27617e3Arr[1] = this.f104296b.get(2);
                    c27617e3Arr[2] = this.f104296b.get(3);
                } else if (i12 != 2) {
                    c27617e3Arr[0] = this.f104296b.get(0);
                    c27617e3Arr[1] = this.f104296b.get(1);
                    c27617e3Arr[2] = this.f104296b.get(2);
                } else {
                    c27617e3Arr[0] = this.f104296b.get(0);
                    c27617e3Arr[1] = this.f104296b.get(1);
                    c27617e3Arr[2] = this.f104296b.get(3);
                }
                if (!m111469b(c27617e3Arr[0], c27617e3Arr[1], c27617e3Arr[2], new float[3])) {
                    throw C27573a.m110993a();
                }
            } else {
                if (this.f104296b.get(1).mo111334a() > 1 && this.f104296b.get(2).mo111334a() == 1) {
                    ArrayList arrayList = new ArrayList();
                    float fM111293e3 = (this.f104296b.get(0).m111293e() + this.f104296b.get(1).m111293e()) / 2.0f;
                    for (int i14 = 2; i14 < size; i14++) {
                        if (Math.abs(this.f104296b.get(i14).m111293e() - fM111293e3) < fM111293e3 * 0.5d) {
                            arrayList.add(this.f104296b.get(i14));
                        }
                    }
                    int i15 = 0;
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        float[] fArr = new float[3];
                        if (m111469b(this.f104296b.get(0), this.f104296b.get(1), (C27617e3) arrayList.get(i16), fArr)) {
                            float f12 = fArr[0];
                            if (f12 >= fM111293e) {
                                i15 = i16;
                                fM111293e = f12;
                            }
                        }
                    }
                    c27617e3Arr[0] = this.f104296b.get(0);
                    c27617e3Arr[1] = this.f104296b.get(1);
                    if (i15 >= arrayList.size()) {
                        throw C27573a.m110993a();
                    }
                    c27617e3Arr[2] = (C27617e3) arrayList.get(i15);
                    return c27617e3Arr;
                }
                if (size > 3) {
                    float f13 = 0.0f;
                    float f14 = 0.0f;
                    for (int i17 = 0; i17 < size; i17++) {
                        float fM111293e4 = this.f104296b.get(i17).m111293e();
                        f13 += fM111293e4;
                        f14 += fM111293e4 * fM111293e4;
                    }
                    float f15 = f13 / size;
                    float fSqrt = (float) Math.sqrt((f14 / r1) - (f15 * f15));
                    Collections.sort(this.f104296b, new e(f15));
                    float fMax = Math.max(0.5f * f15, fSqrt);
                    int i18 = 0;
                    while (i18 < this.f104296b.size() && this.f104296b.size() > 3) {
                        if (Math.abs(this.f104296b.get(i18).m111293e() - f15) > fMax) {
                            this.f104296b.remove(i18);
                            i18--;
                        }
                        i18++;
                    }
                }
                if (this.f104296b.size() > 15) {
                    Collections.sort(this.f104296b, new c());
                    List<C27617e3> list = this.f104296b;
                    list.subList(15, list.size()).clear();
                } else if (this.f104296b.size() > 12) {
                    Collections.sort(this.f104296b, new c());
                    List<C27617e3> list2 = this.f104296b;
                    list2.subList(12, list2.size()).clear();
                }
                if (this.f104296b.size() >= 6) {
                    Collections.sort(this.f104296b, new f());
                    List<C27617e3> list3 = this.f104296b;
                    list3.subList(4, list3.size() - 2).clear();
                    Collections.sort(this.f104296b, new g());
                    this.f104296b.subList(1, 3).clear();
                    Collections.sort(this.f104296b, new g());
                    List<C27617e3> list4 = this.f104296b;
                    list4.subList(list4.size() - 1, this.f104296b.size()).clear();
                } else if (this.f104296b.size() > 3) {
                    for (int i19 = 0; i19 < this.f104296b.size(); i19++) {
                        fM111293e += this.f104296b.get(i19).m111293e();
                    }
                    Collections.sort(this.f104296b, new b(fM111293e / this.f104296b.size()));
                    List<C27617e3> list5 = this.f104296b;
                    list5.subList(3, list5.size()).clear();
                }
                c27617e3Arr[0] = this.f104296b.get(0);
                c27617e3Arr[1] = this.f104296b.get(1);
                C27617e3 c27617e32 = this.f104296b.get(2);
                c27617e3Arr[2] = c27617e32;
                if (!m111469b(c27617e3Arr[0], c27617e3Arr[1], c27617e32, new float[3])) {
                    throw C27573a.m110993a();
                }
            }
        }
        return c27617e3Arr;
    }

    /* renamed from: b */
    public final C27677k3 m111483b() throws C27573a {
        int iM111981c = this.f104295a.m111981c();
        int iM111984e = this.f104295a.m111984e();
        int i11 = (iM111981c * 3) / 388;
        if (i11 < 3) {
            i11 = 3;
        }
        if (C27746r3.f104644n) {
            i11 = 2;
        }
        m111458a(i11, iM111981c, iM111984e);
        C27617e3[] c27617e3ArrM111474c = m111474c();
        if (c27617e3ArrM111474c == null) {
            throw C27573a.m110993a();
        }
        C27776u6.m112151a(c27617e3ArrM111474c);
        if ((this.f104295a.m111981c() * this.f104295a.m111984e()) / (Math.sqrt(m111452a(c27617e3ArrM111474c[0], c27617e3ArrM111474c[1])) * Math.sqrt(m111452a(c27617e3ArrM111474c[1], c27617e3ArrM111474c[2]))) <= 900.0d) {
            return new C27677k3(c27617e3ArrM111474c);
        }
        throw C27573a.m110993a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$c */
    public static final class c implements Comparator<C27617e3>, Serializable {
        private c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            return Integer.compare(c27617e32.mo111334a(), c27617e3.mo111334a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$d */
    public static final class d implements Comparator<C27617e3>, Serializable {
        private d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            return Float.compare(c27617e3.m111293e(), c27617e32.m111293e());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$f */
    public static final class f implements Comparator<C27617e3>, Serializable {
        private f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            return Float.compare(c27617e3.m112153b(), c27617e32.m112153b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.i3$g */
    public static final class g implements Comparator<C27617e3>, Serializable {
        private g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27617e3 c27617e3, C27617e3 c27617e32) {
            return Float.compare(c27617e3.m112154c(), c27617e32.m112154c());
        }
    }

    /* renamed from: g */
    private C27617e3[] m111479g() throws C27573a {
        C27617e3 c27617e3;
        double d11;
        char c11 = 0;
        C27617e3 c27617e32 = this.f104296b.get(0);
        char c12 = 1;
        C27617e3 c27617e33 = this.f104296b.get(1);
        C27617e3 c27617e34 = this.f104296b.get(1);
        double dM111452a = m111452a(c27617e32, c27617e33);
        float fMin = Math.min(c27617e32.m111293e(), c27617e33.m111293e());
        Collections.sort(this.f104296b, new e(fMin));
        int i11 = 0;
        double d12 = Double.MAX_VALUE;
        while (i11 < this.f104297c.size()) {
            C27617e3 c27617e35 = this.f104297c.get(i11);
            float fM111293e = c27617e35.m111293e();
            if (fM111293e > 1.25f * fMin || fM111293e < 0.75f * fMin) {
                c27617e3 = c27617e32;
            } else {
                double dM111452a2 = m111452a(c27617e33, c27617e35);
                double dM111452a3 = m111452a(c27617e32, c27617e35);
                double[] dArr = new double[3];
                dArr[c11] = dM111452a;
                dArr[c12] = dM111452a2;
                dArr[2] = dM111452a3;
                Arrays.sort(dArr);
                double dAbs = Math.abs(dArr[2] - (dArr[c12] * 2.0d)) + Math.abs(dArr[2] - (dArr[c11] * 2.0d));
                double d13 = dArr[2];
                double d14 = dAbs / d13;
                double d15 = dArr[c12];
                double d16 = dArr[c11];
                double dSqrt = ((d15 + d16) - d13) / ((Math.sqrt(d16) * 2.0d) * Math.sqrt(dArr[c12]));
                if (!C27746r3.f104638h || Math.abs(dSqrt) >= 0.25d) {
                    c27617e3 = c27617e32;
                    d11 = 0.25d;
                } else {
                    d11 = 0.25d;
                    boolean z11 = c27617e32.m112153b() < ((float) this.f104295a.m111984e()) * 0.3f && c27617e33.m112153b() > ((float) this.f104295a.m111984e()) * 0.7f;
                    boolean z12 = c27617e33.m112153b() < ((float) this.f104295a.m111984e()) * 0.3f && c27617e32.m112153b() > ((float) this.f104295a.m111984e()) * 0.7f;
                    boolean z13 = c27617e32.m112154c() < ((float) this.f104295a.m111981c()) * 0.3f && c27617e33.m112154c() > ((float) this.f104295a.m111981c()) * 0.7f;
                    boolean z14 = c27617e33.m112154c() < ((float) this.f104295a.m111981c()) * 0.3f && c27617e32.m112154c() > ((float) this.f104295a.m111981c()) * 0.7f;
                    c27617e3 = c27617e32;
                    boolean z15 = c27617e35.m112153b() < ((float) this.f104295a.m111984e()) * 0.3f || c27617e35.m112153b() > ((float) this.f104295a.m111984e()) * 0.7f;
                    boolean z16 = c27617e35.m112154c() < ((float) this.f104295a.m111981c()) * 0.3f || c27617e35.m112154c() > ((float) this.f104295a.m111981c()) * 0.7f;
                    if (((z11 || z12) && !z15) || ((z13 || z14) && !z16)) {
                    }
                }
                if (d14 < d12 && Math.abs(dSqrt) < d11) {
                    c27617e34 = c27617e35;
                    d12 = d14;
                }
            }
            i11++;
            c27617e32 = c27617e3;
            c11 = 0;
            c12 = 1;
        }
        if (d12 == Double.MAX_VALUE) {
            throw C27573a.m110993a();
        }
        this.f104296b.add(c27617e34);
        return new C27617e3[]{this.f104296b.get(0), this.f104296b.get(1), this.f104296b.get(2)};
    }

    public C27657i3(C27751s c27751s, InterfaceC27785v6 interfaceC27785v6) {
        this.f104295a = c27751s;
        this.f104299e = interfaceC27785v6;
    }

    /* renamed from: d */
    public final void m111485d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* renamed from: a */
    private void m111458a(int r11, int r12, int r13) {
        /*
            r10 = this;
            r0 = 5
            int[] r1 = new int[r0]
            int r2 = r11 + (-1)
        L5:
            if (r2 >= r12) goto L5e
            r10.m111480a(r1)
            int[] r3 = new int[r0]
            r4 = 0
            r3[r4] = r4
            r5 = 1
            r3[r5] = r2
            r6 = 2
            r3[r6] = r4
            r7 = 3
            r3[r7] = r13
            r7 = 4
            r3[r7] = r11
            r8 = 0
        L1c:
            if (r8 >= r13) goto L39
            r3[r6] = r8
            com.huawei.hms.scankit.p.s r9 = r10.f104295a
            boolean r9 = r9.m111980b(r8, r2)
            if (r9 == 0) goto L2c
            r10.m111460a(r1, r3)
            goto L33
        L2c:
            boolean r9 = r10.m111471b(r1, r3)
            if (r9 == 0) goto L33
            goto L37
        L33:
            r8 = r3[r6]
            r11 = r3[r7]
        L37:
            int r8 = r8 + r5
            goto L1c
        L39:
            boolean r5 = m111470b(r1)
            if (r5 == 0) goto L4e
            r3 = r3[r4]
            r5 = r13
        L42:
            if (r3 <= r6) goto L4a
            r7 = r1[r3]
            int r5 = r5 - r7
            int r3 = r3 + (-1)
            goto L42
        L4a:
            r10.m111484b(r1, r2, r5)
            goto L4f
        L4e:
            r5 = r13
        L4f:
            boolean r3 = m111464a(r1, r4)
            if (r3 == 0) goto L5c
            boolean r3 = r10.m111482a(r1, r2, r5, r4)
            if (r3 == 0) goto L5c
            r11 = 2
        L5c:
            int r2 = r2 + r11
            goto L5
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p319p.C27657i3.m111458a(int, int, int):void");
    }

    /* renamed from: d */
    private boolean m111475d(int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15;
        int i16;
        C27751s c27751s = this.f104295a;
        while (i11 >= 0 && !c27751s.m111980b(i12, i11) && (i16 = iArr[3]) <= i13) {
            iArr[3] = i16 + 1;
            i11--;
        }
        if (i11 >= 0 && iArr[3] <= i13) {
            while (i11 >= 0 && c27751s.m111980b(i12, i11) && (i15 = iArr[2]) <= i13) {
                iArr[2] = i15 + 1;
                i11--;
            }
            if (i11 >= 0 && iArr[2] <= i13) {
                while (i11 >= 0 && !c27751s.m111980b(i12, i11)) {
                    int i17 = iArr[1];
                    if (i17 > i13) {
                        break;
                    }
                    iArr[1] = i17 + 1;
                    i11--;
                }
                if (i11 >= 0 && iArr[1] <= i13) {
                    while (i11 >= 0 && c27751s.m111980b(i12, i11) && (i14 = iArr[0]) <= i13) {
                        iArr[0] = i14 + 1;
                        i11--;
                    }
                    return iArr[0] > i13;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    private boolean m111471b(int[] iArr, int[] iArr2) {
        int i11 = iArr2[0];
        if ((i11 & 1) != 0) {
            iArr[i11] = iArr[i11] + 1;
        } else if (i11 == 4) {
            if (m111464a(iArr, false)) {
                boolean zM111482a = m111482a(iArr, iArr2[1], iArr2[2], false);
                if (zM111482a) {
                    iArr2[4] = 2;
                }
                if (!zM111482a) {
                    zM111482a = m111481a(iArr, iArr2[1], iArr2[2]);
                }
                if (zM111482a) {
                    iArr2[0] = 0;
                    m111480a(iArr);
                    return true;
                }
            }
            if (m111470b(iArr)) {
                int i12 = iArr2[2];
                for (int i13 = iArr2[0]; i13 > 2; i13--) {
                    i12 -= iArr[i13];
                }
                if (m111484b(iArr, iArr2[1], i12)) {
                    m111485d(iArr);
                    iArr2[0] = 3;
                    return true;
                }
            }
            if (C27746r3.f104638h && m111464a(iArr, true) && m111482a(iArr, iArr2[1], iArr2[2], true)) {
                iArr2[0] = 0;
                m111480a(iArr);
                return true;
            }
            m111485d(iArr);
            iArr2[0] = 3;
        } else {
            int i14 = i11 + 1;
            iArr2[0] = i14;
            iArr[i14] = iArr[i14] + 1;
        }
        return false;
    }

    /* renamed from: a */
    private void m111460a(int[] iArr, int[] iArr2) {
        int i11 = iArr2[0];
        if ((i11 & 1) == 1) {
            iArr2[0] = i11 + 1;
        }
        int i12 = iArr2[0];
        if (i12 >= 0 && i12 < iArr.length) {
            iArr[i12] = iArr[i12] + 1;
        }
        if (iArr2[2] == iArr2[3] - 1 && iArr2[0] == 4) {
            if (m111464a(iArr, false)) {
                boolean zM111482a = m111482a(iArr, iArr2[1], iArr2[2], false);
                if (zM111482a) {
                    iArr2[4] = 2;
                }
                if (!zM111482a) {
                    zM111482a = m111481a(iArr, iArr2[1], iArr2[2]);
                }
                if (zM111482a) {
                    iArr2[0] = 0;
                    m111480a(iArr);
                    while (iArr2[2] < this.f104295a.m111984e() && !this.f104295a.m111980b(iArr2[2], iArr2[1])) {
                        iArr2[2] = iArr2[2] + 1;
                    }
                }
            }
            if (C27746r3.f104638h && m111464a(iArr, true) && m111482a(iArr, iArr2[1], iArr2[2], true)) {
                iArr2[0] = 0;
                m111480a(iArr);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008a, code lost:
    
        if ((r11 * 3) > r13) goto L48;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m111467b(int i11, int i12, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        C27751s c27751s = this.f104295a;
        int iM111981c = c27751s.m111981c();
        int[] iArrM111476d = m111476d();
        if (m111468b(i11, i12, i13, iArrM111476d)) {
            return Float.NaN;
        }
        int i17 = i11 + 1;
        while (i17 < iM111981c && c27751s.m111980b(i12, i17)) {
            iArrM111476d[2] = iArrM111476d[2] + 1;
            i17++;
        }
        if (i17 == iM111981c) {
            return Float.NaN;
        }
        while (i17 < iM111981c && !c27751s.m111980b(i12, i17) && (i16 = iArrM111476d[3]) < i13) {
            iArrM111476d[3] = i16 + 1;
            i17++;
        }
        if (i17 != iM111981c && iArrM111476d[3] < i13) {
            while (i17 < iM111981c && c27751s.m111980b(i12, i17) && (i15 = iArrM111476d[4]) < i13) {
                iArrM111476d[4] = i15 + 1;
                i17++;
            }
            if (!m111464a(iArrM111476d, z11)) {
                return Float.NaN;
            }
            int i18 = iArrM111476d[0] + iArrM111476d[1] + iArrM111476d[2] + iArrM111476d[3] + iArrM111476d[4];
            if (z11) {
                if (Math.abs(i18 - i14) * 5 >= i14 * 3 && !f104293i && !f104292h) {
                    return Float.NaN;
                }
            } else if (i18 < i14 * 3) {
            }
            return m111456a(iArrM111476d, i17);
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private static float m111456a(int[] iArr, int i11) {
        return ((i11 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: a */
    public static boolean m111464a(int[] iArr, boolean z11) {
        float f11;
        float f12;
        m111477e();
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
        if (z11 && C27746r3.f104638h) {
            f11 = 0.75f;
            f12 = 1.0f;
        } else {
            f11 = 0.5f;
            f12 = 3.0f;
        }
        float f13 = i11 / 7.0f;
        float f14 = f11 * f13;
        if (Math.abs(f13 - iArr[0]) < f14 && Math.abs(f13 - iArr[1]) < f14 && Math.abs((3.0f * f13) - iArr[2]) < f12 * f14 && Math.abs(f13 - iArr[3]) < f14 && Math.abs(f13 - iArr[4]) < f14) {
            return true;
        }
        if (!z11) {
            return false;
        }
        int[] iArr2 = new int[iArr.length - 1];
        int i14 = 0;
        while (i14 < iArr.length - 1) {
            int i15 = i14 + 1;
            iArr2[i14] = iArr[i15];
            i14 = i15;
        }
        int[] iArr3 = new int[iArr.length - 1];
        for (int i16 = 0; i16 < iArr.length - 1; i16++) {
            iArr3[i16] = iArr[i16];
        }
        float fM111457a = m111457a(iArr2, f104290f, 0.5f);
        float fM111457a2 = m111457a(iArr3, f104291g, 0.5f);
        boolean z12 = fM111457a < 0.3f;
        f104292h = z12;
        boolean z13 = fM111457a2 < 0.3f;
        f104293i = z13;
        return z12 || z13;
    }

    /* renamed from: c */
    public static boolean m111473c(int[] iArr) {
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
        float f12 = 0.75f * f11;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs(f11 - ((float) iArr[1])) < f12 && Math.abs((f11 * 3.0f) - ((float) iArr[2])) < 3.0f * f12 && Math.abs(f11 - ((float) iArr[3])) < f12 && Math.abs(f11 - ((float) iArr[4])) < f12;
    }

    /* renamed from: c */
    private boolean m111472c(int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15;
        C27751s c27751s = this.f104295a;
        while (i11 >= 0 && !c27751s.m111980b(i12, i11) && (i15 = iArr[1]) <= i13) {
            iArr[1] = i15 + 1;
            i11--;
        }
        if (i11 < 0 || iArr[1] > i13) {
            return true;
        }
        while (i11 >= 0 && c27751s.m111980b(i12, i11) && (i14 = iArr[0]) <= i13) {
            iArr[0] = i14 + 1;
            i11--;
        }
        return iArr[0] > i13;
    }

    /* renamed from: b */
    private boolean m111468b(int i11, int i12, int i13, int[] iArr) {
        boolean z11;
        int i14;
        C27751s c27751s = this.f104295a;
        while (true) {
            z11 = true;
            if (i11 < 0 || !c27751s.m111980b(i12, i11)) {
                break;
            }
            iArr[2] = iArr[2] + 1;
            i11--;
        }
        if (i11 < 0) {
            return true;
        }
        while (i11 >= 0 && !c27751s.m111980b(i12, i11)) {
            int i15 = iArr[1];
            if (i15 > i13) {
                break;
            }
            iArr[1] = i15 + 1;
            i11--;
        }
        if (i11 >= 0 && iArr[1] <= i13) {
            while (true) {
                z11 = false;
                if (i11 < 0 || !c27751s.m111980b(i12, i11) || (i14 = iArr[0]) > i13) {
                    break;
                }
                iArr[0] = i14 + 1;
                i11--;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public final void m111480a(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = 0;
        }
    }

    /* renamed from: a */
    private boolean m111461a(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int[] iArrM111476d = m111476d();
        int i16 = 0;
        while (i11 >= i16 && i12 >= i16 && this.f104295a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111476d[2] = iArrM111476d[2] + 1;
            i16++;
        }
        if (iArrM111476d[2] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && !this.f104295a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111476d[1] = iArrM111476d[1] + 1;
            i16++;
        }
        if (iArrM111476d[1] == 0) {
            return false;
        }
        while (i11 >= i16 && i12 >= i16 && this.f104295a.m111980b(i12 - i16, i11 - i16)) {
            iArrM111476d[0] = iArrM111476d[0] + 1;
            i16++;
        }
        if (iArrM111476d[0] == 0) {
            return false;
        }
        int iM111981c = this.f104295a.m111981c();
        int iM111984e = this.f104295a.m111984e();
        int i17 = 1;
        while (true) {
            int i18 = i11 + i17;
            if (i18 >= iM111981c || (i15 = i12 + i17) >= iM111984e || !this.f104295a.m111980b(i15, i18)) {
                break;
            }
            iArrM111476d[2] = iArrM111476d[2] + 1;
            i17++;
        }
        while (true) {
            int i19 = i11 + i17;
            if (i19 >= iM111981c || (i14 = i12 + i17) >= iM111984e || this.f104295a.m111980b(i14, i19)) {
                break;
            }
            iArrM111476d[3] = iArrM111476d[3] + 1;
            i17++;
        }
        if (iArrM111476d[3] == 0) {
            return false;
        }
        while (true) {
            int i21 = i11 + i17;
            if (i21 >= iM111981c || (i13 = i12 + i17) >= iM111984e || !this.f104295a.m111980b(i13, i21)) {
                break;
            }
            iArrM111476d[4] = iArrM111476d[4] + 1;
            i17++;
        }
        if (iArrM111476d[4] == 0) {
            return false;
        }
        return m111473c(iArrM111476d);
    }

    /* renamed from: b */
    private static boolean m111469b(C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float[] fArr) {
        m111459a(c27617e3, c27617e32, c27617e33, fArr);
        float fSqrt = (float) Math.sqrt(fArr[1]);
        float fSqrt2 = (float) Math.sqrt(fArr[2]);
        float fSqrt3 = (float) Math.sqrt(fArr[0]);
        if (Math.min(Math.min(fSqrt, fSqrt2), fSqrt3) <= Math.max(Math.max(c27617e3.m111293e(), c27617e32.m111293e()), c27617e33.m111293e()) * 7.0f) {
            return false;
        }
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[0];
        float f14 = ((f11 + f12) - f13) / ((fSqrt * 2.0f) * fSqrt2);
        float f15 = fSqrt3 * 2.0f;
        float f16 = ((f13 + f11) - f12) / (fSqrt * f15);
        float f17 = ((f13 + f12) - f11) / (f15 * fSqrt2);
        return Math.abs(f14) <= 0.45f && f16 >= 0.2588f && f16 <= 0.94f && f17 >= 0.2588f && f17 <= 0.94f;
    }

    /* renamed from: b */
    public static boolean m111470b(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 3; i12++) {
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
        float f12 = 0.5f * f11;
        return Math.abs(f11 - ((float) iArr[0])) < f12 && Math.abs((5.0f * f11) - ((float) iArr[1])) < f12 && Math.abs(f11 - ((float) iArr[2])) < f12;
    }

    /* renamed from: b */
    private float m111466b(int i11, int i12, int i13, int i14) {
        int i15;
        C27751s c27751s = this.f104295a;
        int iM111981c = c27751s.m111981c();
        int[] iArrM111476d = m111476d();
        if (m111475d(i11, i12, i13, iArrM111476d)) {
            return Float.NaN;
        }
        int i16 = i11 + 1;
        while (i16 < iM111981c && !c27751s.m111980b(i12, i16) && (i15 = iArrM111476d[3]) <= i13) {
            iArrM111476d[3] = i15 + 1;
            i16++;
        }
        if (i16 >= 0 && iArrM111476d[3] <= i13) {
            while (i16 < iM111981c && c27751s.m111980b(i12, i16)) {
                iArrM111476d[4] = iArrM111476d[4] + 1;
                i16++;
            }
            int i17 = iArrM111476d[4];
            if (i17 <= i13 && Math.abs(((((iArrM111476d[0] + iArrM111476d[1]) + iArrM111476d[2]) + iArrM111476d[3]) + i17) - i14) * 5 < i14 * 2 && m111464a(iArrM111476d, true)) {
                return m111456a(iArrM111476d, i16);
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private float m111455a(int i11, int i12, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        C27751s c27751s = this.f104295a;
        int iM111984e = c27751s.m111984e();
        int[] iArrM111476d = m111476d();
        if (m111462a(i11, i12, i13, iArrM111476d)) {
            return Float.NaN;
        }
        int i17 = i11 + 1;
        while (i17 < iM111984e && c27751s.m111980b(i17, i12)) {
            iArrM111476d[2] = iArrM111476d[2] + 1;
            i17++;
        }
        if (i17 == iM111984e) {
            return Float.NaN;
        }
        while (i17 < iM111984e && !c27751s.m111980b(i17, i12) && (i16 = iArrM111476d[3]) < i13) {
            iArrM111476d[3] = i16 + 1;
            i17++;
        }
        if (i17 == iM111984e || iArrM111476d[3] >= i13) {
            return Float.NaN;
        }
        while (i17 < iM111984e && c27751s.m111980b(i17, i12) && (i15 = iArrM111476d[4]) < i13) {
            iArrM111476d[4] = i15 + 1;
            i17++;
        }
        if (!m111464a(iArrM111476d, z11)) {
            return Float.NaN;
        }
        if (Math.abs(((((iArrM111476d[0] + iArrM111476d[1]) + iArrM111476d[2]) + iArrM111476d[3]) + iArrM111476d[4]) - i14) * 5 < i14 || f104293i || f104292h) {
            return m111456a(iArrM111476d, i17);
        }
        return Float.NaN;
    }

    /* renamed from: b */
    public final boolean m111484b(int[] iArr, int i11, int i12) {
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = i13 + i14 + iArr[2];
        float f11 = i12 - (i15 / 2);
        int i16 = (int) f11;
        float fM111453a = m111453a(i11, i16, i14, i15);
        if (Float.isNaN(fM111453a)) {
            fM111453a = m111454a(i11, (int) (f11 - ((r9 * 2) / 5)), (int) (((r9 * 2) / 5) + f11), iArr[1], i15);
            if (Float.isNaN(fM111453a) && C27746r3.f104638h) {
                fM111453a = m111466b(i11, i16, iArr[1], i15);
            }
        }
        if (Float.isNaN(fM111453a)) {
            return false;
        }
        return m111463a(false, fM111453a, f11, i15 / 7.0f);
    }

    /* renamed from: a */
    private boolean m111462a(int i11, int i12, int i13, int[] iArr) {
        boolean z11;
        int i14;
        C27751s c27751s = this.f104295a;
        while (true) {
            z11 = true;
            if (i11 < 0 || !c27751s.m111980b(i11, i12)) {
                break;
            }
            iArr[2] = iArr[2] + 1;
            i11--;
        }
        if (i11 < 0) {
            return true;
        }
        while (i11 >= 0 && !c27751s.m111980b(i11, i12)) {
            int i15 = iArr[1];
            if (i15 > i13) {
                break;
            }
            iArr[1] = i15 + 1;
            i11--;
        }
        if (i11 >= 0 && iArr[1] <= i13) {
            while (true) {
                z11 = false;
                if (i11 < 0 || !c27751s.m111980b(i11, i12) || (i14 = iArr[0]) > i13) {
                    break;
                }
                iArr[0] = i14 + 1;
                i11--;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public final boolean m111482a(int[] iArr, int i11, int i12, boolean z11) {
        int i13 = 0;
        int i14 = iArr[0];
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = iArr[3];
        int i18 = iArr[4];
        int i19 = i14 + i15 + i16 + i17 + i18;
        boolean z12 = f104292h;
        boolean z13 = f104293i;
        if (z12) {
            i19 = i15 + i15 + i16 + i17 + i18;
        } else if (z13) {
            i19 = i14 + i15 + i16 + i17 + i17;
        }
        int i21 = i19;
        int iM111456a = (int) m111456a(iArr, i12);
        float fM111467b = m111467b(i11, iM111456a, iArr[2], i21, z11);
        boolean z14 = f104292h;
        boolean z15 = f104293i;
        if (!Float.isNaN(fM111467b)) {
            float f11 = i21 / 7.0f;
            int i22 = (int) fM111467b;
            float fM111455a = m111455a(iM111456a, i22, iArr[2], i21, z11);
            if (!Float.isNaN(fM111455a) && (m111461a(i22, (int) fM111455a) || (z11 && (z12 || z13 || z14 || z15)))) {
                if (z11) {
                    return m111463a(false, fM111467b, fM111455a, f11);
                }
                while (true) {
                    if (i13 < this.f104296b.size()) {
                        C27617e3 c27617e3 = this.f104296b.get(i13);
                        if (c27617e3.m111291b(f11, fM111467b, fM111455a)) {
                            this.f104296b.set(i13, c27617e3.m111290a(fM111467b, fM111455a, f11, true));
                            break;
                        }
                        i13++;
                    } else {
                        C27617e3 c27617e32 = new C27617e3(fM111455a, fM111467b, f11, true);
                        this.f104296b.add(c27617e32);
                        InterfaceC27785v6 interfaceC27785v6 = this.f104299e;
                        if (interfaceC27785v6 != null) {
                            interfaceC27785v6.mo110856a(c27617e32);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static double m111452a(C27617e3 c27617e3, C27617e3 c27617e32) {
        double dM112153b = c27617e3.m112153b() - c27617e32.m112153b();
        double dM112154c = c27617e3.m112154c() - c27617e32.m112154c();
        return (dM112153b * dM112153b) + (dM112154c * dM112154c);
    }

    /* renamed from: a */
    private static void m111459a(C27617e3 c27617e3, C27617e3 c27617e32, C27617e3 c27617e33, float[] fArr) {
        float fM112153b = c27617e3.m112153b() - c27617e32.m112153b();
        float fM112154c = c27617e3.m112154c() - c27617e32.m112154c();
        float f11 = (fM112153b * fM112153b) + (fM112154c * fM112154c);
        float fM112153b2 = c27617e3.m112153b() - c27617e33.m112153b();
        float fM112154c2 = c27617e3.m112154c() - c27617e33.m112154c();
        float f12 = (fM112153b2 * fM112153b2) + (fM112154c2 * fM112154c2);
        float fM112153b3 = c27617e32.m112153b() - c27617e33.m112153b();
        float fM112154c3 = c27617e32.m112154c() - c27617e33.m112154c();
        float f13 = (fM112153b3 * fM112153b3) + (fM112154c3 * fM112154c3);
        if (f11 > f13 && f11 > f12) {
            fArr[0] = f11;
            fArr[1] = f12;
            fArr[2] = f13;
        } else if (f13 > f11 && f13 > f12) {
            fArr[0] = f13;
            fArr[1] = f11;
            fArr[2] = f12;
        } else {
            fArr[0] = f12;
            fArr[1] = f11;
            fArr[2] = f13;
        }
    }

    /* renamed from: a */
    private float m111453a(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        C27751s c27751s = this.f104295a;
        int iM111981c = c27751s.m111981c();
        int[] iArrM111476d = m111476d();
        if (m111472c(i11, i12, i13, iArrM111476d)) {
            return Float.NaN;
        }
        int i17 = i11 + 1;
        while (i17 < iM111981c && !c27751s.m111980b(i12, i17)) {
            int i18 = iArrM111476d[1];
            if (i18 > i13) {
                break;
            }
            iArrM111476d[1] = i18 + 1;
            i17++;
        }
        if (i17 >= 0 && iArrM111476d[1] <= i13) {
            while (i17 < iM111981c && c27751s.m111980b(i12, i17)) {
                iArrM111476d[2] = iArrM111476d[2] + 1;
                i17++;
            }
            if (i17 == iM111981c) {
                return Float.NaN;
            }
            while (i17 < iM111981c && !c27751s.m111980b(i12, i17) && (i16 = iArrM111476d[3]) < i13) {
                iArrM111476d[3] = i16 + 1;
                i17++;
            }
            if (i17 != iM111981c && iArrM111476d[3] < i13) {
                while (i17 < iM111981c && c27751s.m111980b(i12, i17) && (i15 = iArrM111476d[4]) < i13) {
                    iArrM111476d[4] = i15 + 1;
                    i17++;
                }
                int i19 = iArrM111476d[4];
                if (i19 >= i13 || Math.abs(((((iArrM111476d[0] + iArrM111476d[1]) + iArrM111476d[2]) + iArrM111476d[3]) + i19) - i14) * 5 >= i14 * 2) {
                    return Float.NaN;
                }
                if (C27746r3.f104638h) {
                    if (m111464a(iArrM111476d, true)) {
                        return m111456a(iArrM111476d, i17);
                    }
                    return Float.NaN;
                }
                if (m111464a(iArrM111476d, false)) {
                    return m111456a(iArrM111476d, i17);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private float m111454a(int i11, int i12, int i13, int i14, int i15) {
        int i16;
        int i17;
        C27751s c27751s = this.f104295a;
        int iM111981c = c27751s.m111981c();
        int i18 = i12;
        while (i18 <= i13) {
            int[] iArrM111476d = m111476d();
            int i19 = i11;
            while (i19 >= 0 && !c27751s.m111980b(i18, i19) && (i17 = iArrM111476d[1]) <= i14) {
                iArrM111476d[1] = i17 + 1;
                i19--;
            }
            if (i19 >= 0) {
                double d11 = i14 * 1.5d;
                if (iArrM111476d[1] > d11) {
                    continue;
                } else {
                    while (i19 >= 0 && c27751s.m111980b(i18, i19) && (i16 = iArrM111476d[0]) <= i14) {
                        iArrM111476d[0] = i16 + 1;
                        i19--;
                    }
                    if (iArrM111476d[0] > i14 / 2) {
                        continue;
                    } else {
                        int i21 = i11 + 1;
                        while (i21 < iM111981c && !c27751s.m111980b(i18, i21)) {
                            int i22 = iArrM111476d[1];
                            if (i22 > i14) {
                                break;
                            }
                            iArrM111476d[1] = i22 + 1;
                            i21++;
                        }
                        if (i21 >= 0 && iArrM111476d[1] <= d11) {
                            while (i21 < iM111981c && c27751s.m111980b(i18, i21)) {
                                iArrM111476d[2] = iArrM111476d[2] + 1;
                                i21++;
                            }
                            if (Math.abs(((iArrM111476d[0] + iArrM111476d[1]) + iArrM111476d[2]) - i15) * 5 < i15 * 2 && m111470b(iArrM111476d)) {
                                return (i21 - (iArrM111476d[1] / 2)) - iArrM111476d[2];
                            }
                        }
                    }
                }
            }
            i18 += i13 - i12;
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final boolean m111481a(int[] iArr, int i11, int i12) {
        int i13 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        float fM111456a = m111456a(iArr, i12);
        float fM111467b = m111467b(i11, (int) fM111456a, iArr[2], i13, false);
        if (Float.isNaN(fM111467b)) {
            int i14 = iArr[2];
            int i15 = iArr[1];
            fM111467b = m111454a(i11, (int) ((fM111456a - (i14 / 2)) - (i15 / 2)), (int) ((i14 / 2) + fM111456a + (r13 / 2)), i15 + i14 + iArr[3], i13);
            i13 = i13;
        }
        if (Float.isNaN(fM111467b)) {
            return false;
        }
        return m111463a(false, fM111467b, fM111456a, i13 / 7.0f);
    }

    /* renamed from: a */
    private boolean m111463a(boolean z11, float f11, float f12, float f13) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f104297c.size()) {
                break;
            }
            C27617e3 c27617e3 = this.f104297c.get(i11);
            if (c27617e3.m111291b(f13, f11, f12)) {
                this.f104297c.set(i11, c27617e3.m111290a(f11, f12, f13, false));
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11) {
            C27617e3 c27617e32 = new C27617e3(f12, f11, f13, false);
            this.f104297c.add(c27617e32);
            InterfaceC27785v6 interfaceC27785v6 = this.f104299e;
            if (interfaceC27785v6 != null) {
                interfaceC27785v6.mo110856a(c27617e32);
            }
        }
        return true;
    }

    /* renamed from: a */
    private C27617e3[] m111465a() throws C27573a {
        C27617e3 c27617e3 = this.f104296b.get(0);
        C27617e3 c27617e32 = this.f104296b.get(1);
        float[] fArr = c27617e3.m112153b() < c27617e32.m112153b() ? new float[]{c27617e3.m112153b(), c27617e32.m112153b()} : new float[]{c27617e32.m112153b(), c27617e3.m112153b()};
        float[] fArr2 = c27617e3.m112153b() < c27617e32.m112153b() ? new float[]{c27617e3.m112154c(), c27617e32.m112154c()} : new float[]{c27617e32.m112154c(), c27617e3.m112154c()};
        float fM111293e = (c27617e3.m111293e() + c27617e32.m111293e()) / 2.0f;
        float fM111293e2 = ((c27617e3.m111293e() + c27617e32.m111293e()) * 7.0f) / 1.5f;
        if (Math.abs(fArr[0] - fArr[1]) > fM111293e2 && Math.abs(fArr2[0] - fArr2[1]) <= fM111293e2) {
            float f11 = fArr[0];
            float f12 = fArr2[0];
            this.f104296b.add(new C27617e3((f11 + f12) - fArr2[1], (f12 + fArr[1]) - f11, fM111293e, false, 0));
        } else if (Math.abs(fArr[0] - fArr[1]) <= fM111293e2 && Math.abs(fArr2[0] - fArr2[1]) > fM111293e2) {
            float f13 = fArr[0];
            float f14 = fArr[1];
            if (f13 < f14) {
                float f15 = fArr2[0] + f14;
                float f16 = fArr2[1];
                this.f104296b.add(new C27617e3(f15 - f16, (f16 + f14) - f13, fM111293e, false, 0));
            } else {
                float f17 = fArr2[1] + f13;
                float f18 = fArr2[0];
                this.f104296b.add(new C27617e3(f17 - f18, (f18 + f13) - f14, fM111293e, false, 0));
            }
        } else if (Math.abs(fArr[0] - fArr[1]) > fM111293e2 && Math.abs(fArr2[0] - fArr2[1]) > fM111293e2) {
            float f19 = fArr[0];
            float f21 = fArr[1];
            float f22 = fArr2[1];
            float f23 = fArr2[0];
            this.f104296b.add(new C27617e3((((f19 + f21) + f22) - f23) / 2.0f, (((f23 + f22) + f19) - f21) / 2.0f, fM111293e, false, 0));
        }
        if (this.f104296b.size() == 3) {
            return new C27617e3[]{this.f104296b.get(0), this.f104296b.get(1), this.f104296b.get(2)};
        }
        throw C27573a.m110993a();
    }
}
