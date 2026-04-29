package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30791cg extends C30798cn {

    /* renamed from: a */
    public static final int f118159a = 0;

    /* renamed from: b */
    public static final int f118160b = 1;

    /* renamed from: c */
    public static final int f118161c = 2;

    /* renamed from: d */
    public static final int f118162d = 3;

    /* renamed from: e */
    public static final int f118163e = 4;

    /* renamed from: f */
    public static final int f118164f = 5;

    /* renamed from: g */
    public static final int f118165g = 6;

    /* renamed from: h */
    public static final int f118166h = 7;

    /* renamed from: j */
    private static final C30823dl f118167j = new C30823dl("TApplicationException");

    /* renamed from: k */
    private static final C30813db f118168k = new C30813db("message", (byte) 11, 1);

    /* renamed from: l */
    private static final C30813db f118169l = new C30813db("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f118170m = 1;

    /* renamed from: i */
    protected int f118171i;

    public C30791cg() {
        this.f118171i = 0;
    }

    /* renamed from: a */
    public int m125438a() {
        return this.f118171i;
    }

    /* renamed from: a */
    public static C30791cg m125437a(AbstractC30818dg abstractC30818dg) throws C30798cn {
        abstractC30818dg.mo125544j();
        String strMo125560z = null;
        int iMo125557w = 0;
        while (true) {
            C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
            byte b11 = c30813dbMo125546l.f118254b;
            if (b11 == 0) {
                abstractC30818dg.mo125545k();
                return new C30791cg(iMo125557w, strMo125560z);
            }
            short s11 = c30813dbMo125546l.f118255c;
            if (s11 != 1) {
                if (s11 != 2) {
                    C30821dj.m125597a(abstractC30818dg, b11);
                } else if (b11 == 8) {
                    iMo125557w = abstractC30818dg.mo125557w();
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
            } else if (b11 == 11) {
                strMo125560z = abstractC30818dg.mo125560z();
            } else {
                C30821dj.m125597a(abstractC30818dg, b11);
            }
            abstractC30818dg.mo125547m();
        }
    }

    /* renamed from: b */
    public void m125439b(AbstractC30818dg abstractC30818dg) throws C30798cn {
        abstractC30818dg.mo125528a(f118167j);
        if (getMessage() != null) {
            abstractC30818dg.mo125523a(f118168k);
            abstractC30818dg.mo125529a(getMessage());
            abstractC30818dg.mo125535c();
        }
        abstractC30818dg.mo125523a(f118169l);
        abstractC30818dg.mo125521a(this.f118171i);
        abstractC30818dg.mo125535c();
        abstractC30818dg.mo125537d();
        abstractC30818dg.mo125534b();
    }

    public C30791cg(int i11) {
        this.f118171i = i11;
    }

    public C30791cg(int i11, String str) {
        super(str);
        this.f118171i = i11;
    }

    public C30791cg(String str) {
        super(str);
        this.f118171i = 0;
    }
}
