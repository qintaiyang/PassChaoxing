package com.baidu.location.indoor;

import android.location.Location;
import android.os.Handler;
import com.baidu.location.BDLocation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.indoor.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4819m {

    /* renamed from: a */
    private a f12225a;

    /* renamed from: c */
    private BDLocation f12227c;

    /* renamed from: b */
    private long f12226b = 450;

    /* renamed from: d */
    private b f12228d = null;

    /* renamed from: e */
    private b f12229e = null;

    /* renamed from: f */
    private b f12230f = new b();

    /* renamed from: g */
    private b f12231g = new b();

    /* renamed from: h */
    private b f12232h = new b();

    /* renamed from: i */
    private b f12233i = new b();

    /* renamed from: j */
    private BDLocation f12234j = null;

    /* renamed from: k */
    private long f12235k = -1;

    /* renamed from: l */
    private boolean f12236l = false;

    /* renamed from: m */
    private Handler f12237m = new Handler();

    /* renamed from: n */
    private Runnable f12238n = new Runnable() { // from class: com.baidu.location.indoor.m.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4819m c4819m = C4819m.this;
            b bVarM14138a = c4819m.m14138a(c4819m.f12229e);
            if (bVarM14138a != null && C4819m.this.f12225a != null) {
                C4819m c4819m2 = C4819m.this;
                c4819m2.f12229e = c4819m2.f12229e.m14156b(bVarM14138a);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!bVarM14138a.m14157b(2.0E-6d) && jCurrentTimeMillis - C4819m.this.f12235k > C4819m.this.f12226b) {
                    BDLocation bDLocation = new BDLocation(C4819m.this.f12227c);
                    bDLocation.setLatitude(C4819m.this.f12229e.f12242a);
                    bDLocation.setLongitude(C4819m.this.f12229e.f12243b);
                    C4819m.this.f12225a.mo14075a(bDLocation);
                    C4819m.this.f12235k = jCurrentTimeMillis;
                }
            }
            C4819m.this.f12237m.postDelayed(C4819m.this.f12239o, 450L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: o */
    private Runnable f12239o = new Runnable() { // from class: com.baidu.location.indoor.m.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C4819m.this.f12234j != null && C4819m.this.f12225a != null) {
                BDLocation bDLocation = new BDLocation(C4819m.this.f12227c);
                bDLocation.setLatitude(C4819m.this.f12234j.getLatitude());
                bDLocation.setLongitude(C4819m.this.f12234j.getLongitude());
                C4819m.this.f12225a.mo14075a(bDLocation);
            }
            C4819m.this.f12237m.postDelayed(C4819m.this.f12239o, C4819m.this.f12226b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: com.baidu.location.indoor.m$a */
    public interface a {
        /* renamed from: a */
        void mo14075a(BDLocation bDLocation);
    }

    /* renamed from: com.baidu.location.indoor.m$b */
    public class b {

        /* renamed from: a */
        public double f12242a;

        /* renamed from: b */
        public double f12243b;

        public b() {
            this.f12242a = 0.0d;
            this.f12243b = 0.0d;
        }

        /* renamed from: a */
        public b m14154a(double d11) {
            return C4819m.this.new b(this.f12242a * d11, this.f12243b * d11);
        }

        /* renamed from: b */
        public b m14156b(b bVar) {
            return C4819m.this.new b(this.f12242a + bVar.f12242a, this.f12243b + bVar.f12243b);
        }

        public b(double d11, double d12) {
            this.f12242a = d11;
            this.f12243b = d12;
        }

        /* renamed from: a */
        public b m14155a(b bVar) {
            return C4819m.this.new b(this.f12242a - bVar.f12242a, this.f12243b - bVar.f12243b);
        }

        /* renamed from: b */
        public boolean m14157b(double d11) {
            double dAbs = Math.abs(this.f12242a);
            double dAbs2 = Math.abs(this.f12243b);
            return dAbs > 0.0d && dAbs < d11 && dAbs2 > 0.0d && dAbs2 < d11;
        }

        public b(b bVar) {
            this.f12242a = bVar.f12242a;
            this.f12243b = bVar.f12243b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public b m14138a(b bVar) {
        b bVar2 = this.f12228d;
        if (bVar2 == null || bVar == null) {
            return null;
        }
        b bVarM14155a = bVar2.m14155a(bVar);
        this.f12233i = this.f12233i.m14156b(bVarM14155a);
        b bVarM14155a2 = this.f12232h.m14155a(this.f12230f);
        this.f12230f = new b(this.f12232h);
        this.f12232h = new b(bVarM14155a);
        b bVarM14154a = bVarM14155a.m14154a(0.2d);
        b bVarM14154a2 = this.f12233i.m14154a(0.01d);
        return bVarM14154a.m14156b(bVarM14154a2).m14156b(bVarM14155a2.m14154a(-0.02d));
    }

    /* renamed from: c */
    public boolean m14153c() {
        return this.f12236l;
    }

    /* renamed from: b */
    public void m14152b() {
        this.f12235k = -1L;
        this.f12229e = null;
        this.f12228d = null;
        this.f12230f = new b();
        this.f12231g = new b();
        this.f12232h = new b();
        this.f12233i = new b();
    }

    /* renamed from: a */
    public void m14149a() {
        if (this.f12236l) {
            this.f12236l = false;
            this.f12237m.removeCallbacks(this.f12239o);
            m14152b();
        }
    }

    /* renamed from: a */
    public void m14150a(long j11) {
        this.f12226b = j11;
    }

    /* renamed from: a */
    public synchronized void m14151a(BDLocation bDLocation) {
        try {
            try {
                double latitude = bDLocation.getLatitude();
                double longitude = bDLocation.getLongitude();
                this.f12227c = bDLocation;
                this.f12228d = new b(latitude, longitude);
                if (this.f12229e == null) {
                    this.f12229e = new b(latitude, longitude);
                }
                BDLocation bDLocation2 = this.f12234j;
                if (bDLocation2 == null) {
                    this.f12234j = new BDLocation(bDLocation);
                } else {
                    double latitude2 = bDLocation2.getLatitude();
                    double longitude2 = this.f12234j.getLongitude();
                    double latitude3 = bDLocation.getLatitude();
                    double longitude3 = bDLocation.getLongitude();
                    float[] fArr = new float[2];
                    Location.distanceBetween(latitude2, longitude2, latitude3, longitude3, fArr);
                    if (fArr[0] > 10.0f) {
                        this.f12234j.setLatitude(latitude3);
                        this.f12234j.setLongitude(longitude3);
                    } else {
                        this.f12234j.setLatitude((latitude2 + latitude3) / 2.0d);
                        this.f12234j.setLongitude((longitude2 + longitude3) / 2.0d);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
