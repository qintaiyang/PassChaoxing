package com.chaoxing.aicore.asr.audio;

import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.asr.audio.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5674b {

    /* renamed from: a */
    public Timer f16867a;

    /* renamed from: b */
    public TimerTask f16868b;

    /* renamed from: c */
    public c f16869c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.b$b */
    public class b extends TimerTask {
        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C5674b.this.f16869c != null) {
                C5674b.this.f16869c.onTimeReady();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.b$c */
    public interface c {
        void onTimeReady();
    }

    /* renamed from: b */
    public void m18940b() {
        TimerTask timerTask = this.f16868b;
        if (timerTask != null) {
            timerTask.cancel();
            this.f16868b = null;
        }
        Timer timer = this.f16867a;
        if (timer != null) {
            timer.cancel();
            this.f16867a = null;
        }
    }

    /* renamed from: d */
    public void m18942d(c onTimerListener) {
        this.f16869c = onTimerListener;
    }

    /* renamed from: e */
    public void m18943e(int delay, int period) {
        if (this.f16867a == null) {
            this.f16867a = new Timer();
            this.f16868b = new b();
        }
        this.f16867a.schedule(this.f16868b, delay, period);
    }

    /* renamed from: c */
    public void m18941c() {
        m18940b();
        this.f16869c = null;
    }
}
