package com.tencent.aai.task.net.networktime;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.net.networktime.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30305c {

    /* renamed from: c */
    public static volatile C30305c f115363c;

    /* renamed from: a */
    public long f115364a = 0;

    /* renamed from: b */
    public long f115365b = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.net.networktime.c$a */
    public class a implements InterfaceC30304b {
        public a() {
        }

        @Override // com.tencent.aai.task.net.networktime.InterfaceC30304b
        /* renamed from: a */
        public void mo122603a(long j11) {
            C30305c.this.m122756a(j11 != 0 ? j11 - (System.currentTimeMillis() / 1000) : 0L);
        }
    }

    /* renamed from: a */
    public long m122755a() {
        return this.f115364a;
    }

    /* renamed from: c */
    public static C30305c m122754c() {
        if (f115363c == null) {
            synchronized (C30305c.class) {
                try {
                    if (f115363c == null) {
                        f115363c = new C30305c();
                    }
                } finally {
                }
            }
        }
        return f115363c;
    }

    /* renamed from: a */
    public void m122756a(long j11) {
        this.f115364a = j11;
        this.f115365b = System.currentTimeMillis() / 1000;
    }

    /* renamed from: b */
    public long m122757b() {
        return this.f115365b;
    }

    /* renamed from: d */
    public void m122758d() {
        if (Math.abs((System.currentTimeMillis() / 1000) - m122757b()) < 36000) {
            return;
        }
        C30303a c30303a = new C30303a();
        c30303a.m122752a(new a());
        c30303a.m122751a();
    }
}
