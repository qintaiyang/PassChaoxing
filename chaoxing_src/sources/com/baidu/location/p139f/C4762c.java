package com.baidu.location.p139f;

import android.location.Location;
import android.os.Build;
import com.baidu.location.p135b.C4691p;
import com.baidu.location.p143h.C4806i;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.baidu.location.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4762c {

    /* renamed from: a */
    public b f11470a = null;

    /* renamed from: b */
    public Location f11471b = null;

    /* renamed from: c */
    public Location f11472c = null;

    /* renamed from: d */
    public long f11473d = 0;

    /* renamed from: e */
    public long f11474e = 0;

    /* renamed from: f */
    private Timer f11475f = null;

    /* renamed from: g */
    private TimerTask f11476g = null;

    /* renamed from: com.baidu.location.f.c$a */
    public static class a {

        /* renamed from: a */
        private static C4762c f11478a = new C4762c();
    }

    /* renamed from: com.baidu.location.f.c$b */
    public class b implements C4691p.c {
        private b() {
        }

        @Override // com.baidu.location.p135b.C4691p.c
        /* renamed from: a */
        public void mo13111a(Location location) {
            if (location == null) {
                return;
            }
            C4762c c4762c = C4762c.this;
            c4762c.f11471b = location;
            c4762c.f11474e = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    public static C4762c m13598a() {
        return a.f11478a;
    }

    /* renamed from: e */
    private synchronized void m13599e() {
        try {
            TimerTask timerTask = this.f11476g;
            if (timerTask != null) {
                timerTask.cancel();
                this.f11476g = null;
            }
            Timer timer = this.f11475f;
            if (timer != null) {
                timer.cancel();
                this.f11475f.purge();
                this.f11475f = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public String m13602b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (location.getSpeed() * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    /* renamed from: c */
    public synchronized void m13604c() {
        try {
            if (this.f11470a != null) {
                C4691p.m13105a().m13108b(this.f11470a);
                this.f11470a = null;
            }
            m13599e();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public void m13600a(Location location) {
        this.f11472c = location;
        this.f11473d = System.currentTimeMillis();
    }

    /* renamed from: b */
    public void m13603b() {
        if (Build.VERSION.SDK_INT >= 31 && C4806i.f11831aF != 0) {
            if (!C4806i.m13907l()) {
                m13604c();
                return;
            }
            m13599e();
            if (this.f11475f == null && this.f11476g == null) {
                this.f11475f = new Timer();
                TimerTask timerTask = new TimerTask() { // from class: com.baidu.location.f.c.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C4762c.this.m13604c();
                    }
                };
                this.f11476g = timerTask;
                this.f11475f.schedule(timerTask, 60000L);
            }
            if (this.f11470a == null) {
                this.f11470a = new b();
                C4691p.m13105a().m13106a(this.f11470a);
            }
        }
    }

    /* renamed from: a */
    public boolean m13601a(Location location, Location location2) {
        float[] fArr;
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
        } catch (Exception unused) {
        }
        return fArr[0] >= 100.0f;
    }

    /* renamed from: d */
    public Location m13605d() {
        Location location;
        if (System.currentTimeMillis() - this.f11474e < 30000) {
            location = this.f11471b;
        } else {
            location = null;
        }
        if (System.currentTimeMillis() - this.f11473d < 30000) {
            return this.f11472c;
        }
        return location;
    }
}
