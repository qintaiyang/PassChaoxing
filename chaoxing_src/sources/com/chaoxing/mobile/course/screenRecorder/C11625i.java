package com.chaoxing.mobile.course.screenRecorder;

import android.os.Handler;
import android.os.Looper;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.screenRecorder.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11625i {

    /* renamed from: a */
    public Timer f39897a;

    /* renamed from: b */
    public TimerTask f39898b;

    /* renamed from: c */
    public Handler f39899c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public SimpleDateFormat f39900d = new SimpleDateFormat("H:mm:ss");

    /* renamed from: e */
    public long f39901e = 0;

    /* renamed from: f */
    public b f39902f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.i$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C11625i.m44847c(C11625i.this, 1000L);
            C11625i c11625i = C11625i.this;
            c11625i.m44849e(c11625i.f39901e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.i$b */
    public interface b {
        /* renamed from: a */
        void mo44754a(long time, String formatTime);
    }

    /* renamed from: c */
    public static /* synthetic */ long m44847c(C11625i c11625i, long j11) {
        long j12 = c11625i.f39901e + j11;
        c11625i.f39901e = j12;
        return j12;
    }

    /* renamed from: e */
    public final void m44849e(final long time) {
        if (this.f39902f != null) {
            this.f39899c.post(new Runnable() { // from class: com.chaoxing.mobile.course.screenRecorder.h
                @Override // java.lang.Runnable
                public final void run() {
                    C11625i c11625i = this.f39895a;
                    long j11 = time;
                    c11625i.f39902f.mo44754a(j11, c11625i.m44850f(j11));
                }
            });
        }
    }

    /* renamed from: g */
    public void m44851g(b timerCallback) {
        this.f39902f = timerCallback;
    }

    /* renamed from: h */
    public void m44852h() {
        if (this.f39897a == null) {
            this.f39897a = new Timer();
        }
        if (this.f39898b == null) {
            this.f39898b = new a();
        }
        this.f39897a.scheduleAtFixedRate(this.f39898b, 0L, 1000L);
    }

    /* renamed from: i */
    public void m44853i() {
        Timer timer = this.f39897a;
        if (timer != null) {
            timer.cancel();
            this.f39897a = null;
        }
        TimerTask timerTask = this.f39898b;
        if (timerTask != null) {
            timerTask.cancel();
            this.f39898b = null;
        }
        this.f39901e = 0L;
    }

    /* renamed from: f */
    public final String m44850f(long time) {
        if (time >= 3600000) {
            this.f39900d.applyPattern("H:mm:ss");
        } else {
            this.f39900d.applyPattern("mm:ss");
        }
        this.f39900d.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return this.f39900d.format(Long.valueOf(time));
    }
}
