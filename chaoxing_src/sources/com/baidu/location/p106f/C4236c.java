package com.baidu.location.p106f;

import android.location.Location;
import android.os.Build;
import com.baidu.location.p102b.C4165p;
import com.baidu.location.p110h.C4280i;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.baidu.location.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4236c {

    /* renamed from: a */
    public b f9743a = null;

    /* renamed from: b */
    public Location f9744b = null;

    /* renamed from: c */
    public Location f9745c = null;

    /* renamed from: d */
    public long f9746d = 0;

    /* renamed from: e */
    public long f9747e = 0;

    /* renamed from: f */
    private Timer f9748f = null;

    /* renamed from: g */
    private TimerTask f9749g = null;

    /* renamed from: com.baidu.location.f.c$a */
    public static class a {

        /* renamed from: a */
        private static C4236c f9751a = new C4236c();
    }

    /* renamed from: com.baidu.location.f.c$b */
    public class b implements C4165p.c {
        private b() {
        }

        @Override // com.baidu.location.p102b.C4165p.c
        /* renamed from: a */
        public void mo9830a(Location location) {
            if (location == null) {
                return;
            }
            C4236c c4236c = C4236c.this;
            c4236c.f9744b = location;
            c4236c.f9747e = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    public static C4236c m10317a() {
        return a.f9751a;
    }

    /* renamed from: e */
    private synchronized void m10318e() {
        try {
            TimerTask timerTask = this.f9749g;
            if (timerTask != null) {
                timerTask.cancel();
                this.f9749g = null;
            }
            Timer timer = this.f9748f;
            if (timer != null) {
                timer.cancel();
                this.f9748f.purge();
                this.f9748f = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public String m10321b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (location.getSpeed() * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    /* renamed from: c */
    public synchronized void m10323c() {
        try {
            if (this.f9743a != null) {
                C4165p.m9824a().m9827b(this.f9743a);
                this.f9743a = null;
            }
            m10318e();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public void m10319a(Location location) {
        this.f9745c = location;
        this.f9746d = System.currentTimeMillis();
    }

    /* renamed from: b */
    public void m10322b() {
        if (Build.VERSION.SDK_INT >= 31 && C4280i.f10104aF != 0) {
            if (!C4280i.m10626l()) {
                m10323c();
                return;
            }
            m10318e();
            if (this.f9748f == null && this.f9749g == null) {
                this.f9748f = new Timer();
                TimerTask timerTask = new TimerTask() { // from class: com.baidu.location.f.c.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C4236c.this.m10323c();
                    }
                };
                this.f9749g = timerTask;
                this.f9748f.schedule(timerTask, 60000L);
            }
            if (this.f9743a == null) {
                this.f9743a = new b();
                C4165p.m9824a().m9825a(this.f9743a);
            }
        }
    }

    /* renamed from: a */
    public boolean m10320a(Location location, Location location2) {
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
    public Location m10324d() {
        Location location;
        if (System.currentTimeMillis() - this.f9747e < 30000) {
            location = this.f9744b;
        } else {
            location = null;
        }
        if (System.currentTimeMillis() - this.f9746d < 30000) {
            return this.f9745c;
        }
        return location;
    }
}
