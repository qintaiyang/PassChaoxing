package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27574a0 {

    /* renamed from: a */
    private final C27751s f103854a;

    /* renamed from: b */
    private final C27776u6 f103855b;

    /* renamed from: c */
    private final C27776u6 f103856c;

    /* renamed from: d */
    private final C27776u6 f103857d;

    /* renamed from: e */
    private final C27776u6 f103858e;

    /* renamed from: f */
    private final int f103859f;

    /* renamed from: g */
    private final int f103860g;

    /* renamed from: h */
    private final int f103861h;

    /* renamed from: i */
    private final int f103862i;

    public C27574a0(C27751s c27751s, C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64) throws C27573a {
        boolean z11 = c27776u6 == null || c27776u62 == null;
        boolean z12 = c27776u63 == null || c27776u64 == null;
        if (z11 && z12) {
            throw C27573a.m110993a();
        }
        if (z11) {
            c27776u6 = new C27776u6(0.0f, c27776u63.m112154c());
            c27776u62 = new C27776u6(0.0f, c27776u64.m112154c());
        } else if (z12) {
            c27776u63 = new C27776u6(c27751s.m111984e() - 1, c27776u6.m112154c());
            c27776u64 = new C27776u6(c27751s.m111984e() - 1, c27776u62.m112154c());
        }
        this.f103854a = c27751s;
        this.f103855b = c27776u6;
        this.f103856c = c27776u62;
        this.f103857d = c27776u63;
        this.f103858e = c27776u64;
        this.f103859f = (int) Math.min(c27776u6.m112153b(), c27776u62.m112153b());
        this.f103860g = (int) Math.max(c27776u63.m112153b(), c27776u64.m112153b());
        this.f103861h = (int) Math.min(c27776u6.m112154c(), c27776u63.m112154c());
        this.f103862i = (int) Math.max(c27776u62.m112154c(), c27776u64.m112154c());
    }

    /* renamed from: a */
    public static C27574a0 m110995a(C27574a0 c27574a0, C27574a0 c27574a02) throws C27573a {
        return c27574a0 == null ? c27574a02 : c27574a02 == null ? c27574a0 : new C27574a0(c27574a0.f103854a, c27574a0.f103855b, c27574a0.f103856c, c27574a02.f103857d, c27574a02.f103858e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27574a0 m110996a(int i11, int i12, boolean z11) throws C27573a {
        C27776u6 c27776u6;
        C27776u6 c27776u62;
        C27776u6 c27776u63;
        C27776u6 c27776u64;
        C27776u6 c27776u65 = this.f103855b;
        C27776u6 c27776u66 = this.f103856c;
        C27776u6 c27776u67 = this.f103857d;
        C27776u6 c27776u68 = this.f103858e;
        if (i11 > 0) {
            C27776u6 c27776u69 = z11 ? c27776u65 : c27776u67;
            int iM112154c = ((int) c27776u69.m112154c()) - i11;
            if (iM112154c < 0) {
                iM112154c = 0;
            }
            C27776u6 c27776u610 = new C27776u6(c27776u69.m112153b(), iM112154c);
            if (!z11) {
                c27776u62 = c27776u610;
                c27776u6 = c27776u65;
                if (i12 <= 0) {
                    C27776u6 c27776u611 = z11 ? this.f103856c : this.f103858e;
                    int iM112154c2 = ((int) c27776u611.m112154c()) + i12;
                    if (iM112154c2 >= this.f103854a.m111981c()) {
                        iM112154c2 = this.f103854a.m111981c() - 1;
                    }
                    C27776u6 c27776u612 = new C27776u6(c27776u611.m112153b(), iM112154c2);
                    if (!z11) {
                        c27776u64 = c27776u612;
                        c27776u63 = c27776u66;
                        return new C27574a0(this.f103854a, c27776u6, c27776u63, c27776u62, c27776u64);
                    }
                    c27776u63 = c27776u612;
                } else {
                    c27776u63 = c27776u66;
                }
                c27776u64 = c27776u68;
                return new C27574a0(this.f103854a, c27776u6, c27776u63, c27776u62, c27776u64);
            }
            c27776u6 = c27776u610;
        } else {
            c27776u6 = c27776u65;
        }
        c27776u62 = c27776u67;
        if (i12 <= 0) {
        }
        c27776u64 = c27776u68;
        return new C27574a0(this.f103854a, c27776u6, c27776u63, c27776u62, c27776u64);
    }

    /* renamed from: b */
    public C27776u6 m110998b() {
        return this.f103858e;
    }

    /* renamed from: c */
    public int m110999c() {
        return this.f103860g;
    }

    /* renamed from: d */
    public int m111000d() {
        return this.f103862i;
    }

    /* renamed from: e */
    public int m111001e() {
        return this.f103859f;
    }

    /* renamed from: f */
    public int m111002f() {
        return this.f103861h;
    }

    /* renamed from: g */
    public C27776u6 m111003g() {
        return this.f103855b;
    }

    /* renamed from: h */
    public C27776u6 m111004h() {
        return this.f103857d;
    }

    /* renamed from: a */
    public C27776u6 m110997a() {
        return this.f103856c;
    }

    public C27574a0(C27574a0 c27574a0) {
        this.f103854a = c27574a0.f103854a;
        this.f103855b = c27574a0.m111003g();
        this.f103856c = c27574a0.m110997a();
        this.f103857d = c27574a0.m111004h();
        this.f103858e = c27574a0.m110998b();
        this.f103859f = c27574a0.m111001e();
        this.f103860g = c27574a0.m110999c();
        this.f103861h = c27574a0.m111002f();
        this.f103862i = c27574a0.m111000d();
    }
}
