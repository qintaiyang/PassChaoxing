package com.baidu.p121b.p122a;

/* renamed from: com.baidu.b.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4578f {

    /* renamed from: a */
    public static int f9984a = 5;

    /* renamed from: b */
    public static int f9985b = 40;

    /* renamed from: c */
    private C4574b f9986c;

    /* renamed from: a */
    public void m12386a(C4574b c4574b, int i11, int i12, int i13) {
        C4574b c4574bM12368c = this.f9986c.m12368c(i11, i11 + i12);
        if (i13 == 0) {
            c4574bM12368c.m12361a(c4574b);
        } else if (i13 == 2) {
            c4574bM12368c.m12372d(c4574b);
        } else if (i13 != 3) {
            c4574bM12368c.m12369c(c4574b);
        } else {
            c4574bM12368c.m12366b(c4574b);
        }
        for (int i14 = 0; i14 < i12; i14++) {
            this.f9986c.m12360a(i11 + i14, c4574bM12368c.m12370c(i14));
        }
    }

    /* renamed from: a */
    public byte[] m12387a() {
        return this.f9986c.m12362a();
    }

    public C4578f() {
        C4574b c4574b = new C4574b(f9985b);
        this.f9986c = c4574b;
        c4574b.m12359a(0, f9985b, true);
    }
}
