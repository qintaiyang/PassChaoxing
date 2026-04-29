package com.huawei.hms.scankit.p319p;

import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27822z7 {

    /* renamed from: h */
    private static final int[][] f104977h = {new int[]{1, 10, 10, 8, 8, 5, 1, 3}, new int[]{2, 12, 12, 10, 10, 7, 1, 5}, new int[]{3, 14, 14, 12, 12, 10, 1, 8}, new int[]{4, 16, 16, 14, 14, 12, 1, 12}, new int[]{5, 18, 18, 16, 16, 14, 1, 18}, new int[]{6, 20, 20, 18, 18, 18, 1, 22}, new int[]{7, 22, 22, 20, 20, 20, 1, 30}, new int[]{8, 24, 24, 22, 22, 24, 1, 36}, new int[]{9, 26, 26, 24, 24, 28, 1, 44}, new int[]{10, 32, 32, 14, 14, 36, 1, 62}, new int[]{11, 36, 36, 16, 16, 42, 1, 86}, new int[]{12, 40, 40, 18, 18, 48, 1, 114}, new int[]{13, 44, 44, 20, 20, 56, 1, 144}, new int[]{14, 48, 48, 22, 22, 68, 1, InterfaceC32369r.f125186a1}, new int[]{15, 52, 52, 24, 24, 42, 2, 102}, new int[]{16, 64, 64, 14, 14, 56, 2, 140}, new int[]{17, 72, 72, 16, 16, 36, 4, 92}, new int[]{18, 80, 80, 18, 18, 48, 4, 114}, new int[]{19, 88, 88, 20, 20, 56, 4, 144}, new int[]{20, 96, 96, 22, 22, 68, 4, InterfaceC32369r.f125186a1}, new int[]{21, 104, 104, 24, 24, 56, 6, InterfaceC32369r.f125245u0}, new int[]{22, 120, 120, 18, 18, 68, 6, InterfaceC32369r.f125189b1}, new int[]{23, InterfaceC32369r.f125242t0, InterfaceC32369r.f125242t0, 20, 20, 62, 8, InterfaceC32369r.f125165Q0}, new int[]{24, 144, 144, 22, 22, 62, 8, InterfaceC32369r.f125151J0, 2, InterfaceC32369r.f125149I0}, new int[]{25, 8, 18, 6, 16, 7, 1, 5}, new int[]{26, 8, 32, 6, 14, 11, 1, 10}, new int[]{27, 12, 26, 10, 24, 14, 1, 16}, new int[]{28, 12, 36, 10, 16, 18, 1, 22}, new int[]{29, 16, 36, 14, 16, 24, 1, 32}, new int[]{30, 16, 48, 14, 22, 28, 1, 49}};

    /* renamed from: i */
    private static final C27822z7[] f104978i = m112462a();

    /* renamed from: a */
    private final int f104979a;

    /* renamed from: b */
    private final int f104980b;

    /* renamed from: c */
    private final int f104981c;

    /* renamed from: d */
    private final int f104982d;

    /* renamed from: e */
    private final int f104983e;

    /* renamed from: f */
    private final c f104984f;

    /* renamed from: g */
    private final int f104985g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.z7$b */
    public static final class b {

        /* renamed from: a */
        private final int f104986a;

        /* renamed from: b */
        private final int f104987b;

        private b(int i11, int i12) {
            this.f104986a = i11;
            this.f104987b = i12;
        }

        /* renamed from: a */
        public int m112470a() {
            return this.f104986a;
        }

        /* renamed from: b */
        public int m112471b() {
            return this.f104987b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.z7$c */
    public static final class c {

        /* renamed from: a */
        private final int f104988a;

        /* renamed from: b */
        private final b[] f104989b;

        /* renamed from: a */
        public b[] m112472a() {
            return this.f104989b;
        }

        /* renamed from: b */
        public int m112473b() {
            return this.f104988a;
        }

        private c(int i11, b bVar) {
            this.f104988a = i11;
            this.f104989b = new b[]{bVar};
        }

        private c(int i11, b bVar, b bVar2) {
            this.f104988a = i11;
            this.f104989b = new b[]{bVar, bVar2};
        }
    }

    /* renamed from: a */
    public static C27822z7 m112461a(int i11, int i12) throws C27573a {
        if ((i11 & 1) != 0 || (i12 & 1) != 0) {
            throw C27573a.m110993a();
        }
        for (C27822z7 c27822z7 : f104978i) {
            if (c27822z7.f104980b == i11 && c27822z7.f104981c == i12) {
                return c27822z7;
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    public int m112463b() {
        return this.f104983e;
    }

    /* renamed from: c */
    public int m112464c() {
        return this.f104982d;
    }

    /* renamed from: d */
    public c m112465d() {
        return this.f104984f;
    }

    /* renamed from: e */
    public int m112466e() {
        return this.f104981c;
    }

    /* renamed from: f */
    public int m112467f() {
        return this.f104980b;
    }

    /* renamed from: g */
    public int m112468g() {
        return this.f104985g;
    }

    /* renamed from: h */
    public int m112469h() {
        return this.f104979a;
    }

    public String toString() {
        return String.valueOf(this.f104979a);
    }

    private C27822z7(int i11, int i12, int i13, int i14, int i15, c cVar) {
        this.f104979a = i11;
        this.f104980b = i12;
        this.f104981c = i13;
        this.f104982d = i14;
        this.f104983e = i15;
        this.f104984f = cVar;
        int iM112473b = cVar.m112473b();
        int iM112470a = 0;
        for (b bVar : cVar.m112472a()) {
            iM112470a += bVar.m112470a() * (bVar.m112471b() + iM112473b);
        }
        this.f104985g = iM112470a;
    }

    /* renamed from: a */
    private static C27822z7[] m112462a() {
        C27822z7[] c27822z7Arr = new C27822z7[f104977h.length];
        int i11 = 0;
        while (true) {
            int[][] iArr = f104977h;
            if (i11 >= iArr.length) {
                return c27822z7Arr;
            }
            int[] iArr2 = iArr[i11];
            if (i11 == 23) {
                c27822z7Arr[i11] = new C27822z7(iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], new c(iArr2[5], new b(iArr2[6], iArr2[7]), new b(iArr2[8], iArr2[9])));
            } else {
                c27822z7Arr[i11] = new C27822z7(iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], new c(iArr2[5], new b(iArr2[6], iArr2[7])));
            }
            i11++;
        }
    }
}
