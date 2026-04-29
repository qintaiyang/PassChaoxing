package com.baidu.location.indoor;

import android.location.Location;
import android.os.Handler;
import com.baidu.location.BDLocation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.indoor.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4293m {

    /* renamed from: a */
    private a f10498a;

    /* renamed from: c */
    private BDLocation f10500c;

    /* renamed from: b */
    private long f10499b = 450;

    /* renamed from: d */
    private b f10501d = null;

    /* renamed from: e */
    private b f10502e = null;

    /* renamed from: f */
    private b f10503f = new b();

    /* renamed from: g */
    private b f10504g = new b();

    /* renamed from: h */
    private b f10505h = new b();

    /* renamed from: i */
    private b f10506i = new b();

    /* renamed from: j */
    private BDLocation f10507j = null;

    /* renamed from: k */
    private long f10508k = -1;

    /* renamed from: l */
    private boolean f10509l = false;

    /* renamed from: m */
    private Handler f10510m = new Handler();

    /* renamed from: n */
    private Runnable f10511n = new Runnable() { // from class: com.baidu.location.indoor.m.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4293m c4293m = C4293m.this;
            b bVarM10857a = c4293m.m10857a(c4293m.f10502e);
            if (bVarM10857a != null && C4293m.this.f10498a != null) {
                C4293m c4293m2 = C4293m.this;
                c4293m2.f10502e = c4293m2.f10502e.m10875b(bVarM10857a);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!bVarM10857a.m10876b(2.0E-6d) && jCurrentTimeMillis - C4293m.this.f10508k > C4293m.this.f10499b) {
                    BDLocation bDLocation = new BDLocation(C4293m.this.f10500c);
                    bDLocation.setLatitude(C4293m.this.f10502e.f10515a);
                    bDLocation.setLongitude(C4293m.this.f10502e.f10516b);
                    C4293m.this.f10498a.mo10794a(bDLocation);
                    C4293m.this.f10508k = jCurrentTimeMillis;
                }
            }
            C4293m.this.f10510m.postDelayed(C4293m.this.f10512o, 450L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: o */
    private Runnable f10512o = new Runnable() { // from class: com.baidu.location.indoor.m.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C4293m.this.f10507j != null && C4293m.this.f10498a != null) {
                BDLocation bDLocation = new BDLocation(C4293m.this.f10500c);
                bDLocation.setLatitude(C4293m.this.f10507j.getLatitude());
                bDLocation.setLongitude(C4293m.this.f10507j.getLongitude());
                C4293m.this.f10498a.mo10794a(bDLocation);
            }
            C4293m.this.f10510m.postDelayed(C4293m.this.f10512o, C4293m.this.f10499b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: com.baidu.location.indoor.m$a */
    public interface a {
        /* renamed from: a */
        void mo10794a(BDLocation bDLocation);
    }

    /* renamed from: com.baidu.location.indoor.m$b */
    public class b {

        /* renamed from: a */
        public double f10515a;

        /* renamed from: b */
        public double f10516b;

        public b() {
            this.f10515a = 0.0d;
            this.f10516b = 0.0d;
        }

        /* renamed from: a */
        public b m10873a(double d10) {
            return C4293m.this.new b(this.f10515a * d10, this.f10516b * d10);
        }

        /* renamed from: b */
        public b m10875b(b bVar) {
            return C4293m.this.new b(this.f10515a + bVar.f10515a, this.f10516b + bVar.f10516b);
        }

        public b(double d10, double d11) {
            this.f10515a = d10;
            this.f10516b = d11;
        }

        /* renamed from: a */
        public b m10874a(b bVar) {
            return C4293m.this.new b(this.f10515a - bVar.f10515a, this.f10516b - bVar.f10516b);
        }

        /* renamed from: b */
        public boolean m10876b(double d10) {
            double dAbs = Math.abs(this.f10515a);
            double dAbs2 = Math.abs(this.f10516b);
            return dAbs > 0.0d && dAbs < d10 && dAbs2 > 0.0d && dAbs2 < d10;
        }

        public b(b bVar) {
            this.f10515a = bVar.f10515a;
            this.f10516b = bVar.f10516b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public b m10857a(b bVar) {
        b bVar2 = this.f10501d;
        if (bVar2 == null || bVar == null) {
            return null;
        }
        b bVarM10874a = bVar2.m10874a(bVar);
        this.f10506i = this.f10506i.m10875b(bVarM10874a);
        b bVarM10874a2 = this.f10505h.m10874a(this.f10503f);
        this.f10503f = new b(this.f10505h);
        this.f10505h = new b(bVarM10874a);
        b bVarM10873a = bVarM10874a.m10873a(0.2d);
        b bVarM10873a2 = this.f10506i.m10873a(0.01d);
        return bVarM10873a.m10875b(bVarM10873a2).m10875b(bVarM10874a2.m10873a(-0.02d));
    }

    /* renamed from: c */
    public boolean m10872c() {
        return this.f10509l;
    }

    /* renamed from: b */
    public void m10871b() {
        this.f10508k = -1L;
        this.f10502e = null;
        this.f10501d = null;
        this.f10503f = new b();
        this.f10504g = new b();
        this.f10505h = new b();
        this.f10506i = new b();
    }

    /* renamed from: a */
    public void m10868a() {
        if (this.f10509l) {
            this.f10509l = false;
            this.f10510m.removeCallbacks(this.f10512o);
            m10871b();
        }
    }

    /* renamed from: a */
    public void m10869a(long j9) {
        this.f10499b = j9;
    }

    /* renamed from: a */
    public synchronized void m10870a(BDLocation bDLocation) throws Throwable {
        try {
            try {
                double latitude = bDLocation.getLatitude();
                double longitude = bDLocation.getLongitude();
                this.f10500c = bDLocation;
                this.f10501d = new b(latitude, longitude);
                if (this.f10502e == null) {
                    this.f10502e = new b(latitude, longitude);
                }
                BDLocation bDLocation2 = this.f10507j;
                if (bDLocation2 == null) {
                    this.f10507j = new BDLocation(bDLocation);
                } else {
                    double latitude2 = bDLocation2.getLatitude();
                    double longitude2 = this.f10507j.getLongitude();
                    double latitude3 = bDLocation.getLatitude();
                    double longitude3 = bDLocation.getLongitude();
                    float[] fArr = new float[2];
                    Location.distanceBetween(latitude2, longitude2, latitude3, longitude3, fArr);
                    if (fArr[0] > 10.0f) {
                        this.f10507j.setLatitude(latitude3);
                        this.f10507j.setLongitude(longitude3);
                    } else {
                        this.f10507j.setLatitude((latitude2 + latitude3) / 2.0d);
                        this.f10507j.setLongitude((longitude2 + longitude3) / 2.0d);
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
