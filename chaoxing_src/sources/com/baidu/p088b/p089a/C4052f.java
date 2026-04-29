package com.baidu.p088b.p089a;

/* renamed from: com.baidu.b.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4052f {

    /* renamed from: a */
    public static int f8257a = 5;

    /* renamed from: b */
    public static int f8258b = 40;

    /* renamed from: c */
    private C4048b f8259c;

    /* renamed from: a */
    public void m9105a(C4048b c4048b, int i9, int i10, int i11) {
        C4048b c4048bM9087c = this.f8259c.m9087c(i9, i9 + i10);
        if (i11 == 0) {
            c4048bM9087c.m9080a(c4048b);
        } else if (i11 == 2) {
            c4048bM9087c.m9091d(c4048b);
        } else if (i11 != 3) {
            c4048bM9087c.m9088c(c4048b);
        } else {
            c4048bM9087c.m9085b(c4048b);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            this.f8259c.m9079a(i9 + i12, c4048bM9087c.m9089c(i12));
        }
    }

    /* renamed from: a */
    public byte[] m9106a() {
        return this.f8259c.m9081a();
    }

    public C4052f() {
        C4048b c4048b = new C4048b(f8258b);
        this.f8259c = c4048b;
        c4048b.m9078a(0, f8258b, true);
    }
}
