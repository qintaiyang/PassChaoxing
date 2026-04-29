package com.chaoxing.aicore.asr.audio;

import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.asr.audio.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5148b {

    /* renamed from: a */
    public Timer f15140a;

    /* renamed from: b */
    public TimerTask f15141b;

    /* renamed from: c */
    public c f15142c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.b$b */
    public class b extends TimerTask {
        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C5148b.this.f15142c != null) {
                C5148b.this.f15142c.onTimeReady();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.b$c */
    public interface c {
        void onTimeReady();
    }

    /* renamed from: b */
    public void m15680b() {
        TimerTask timerTask = this.f15141b;
        if (timerTask != null) {
            timerTask.cancel();
            this.f15141b = null;
        }
        Timer timer = this.f15140a;
        if (timer != null) {
            timer.cancel();
            this.f15140a = null;
        }
    }

    /* renamed from: d */
    public void m15682d(c onTimerListener) {
        this.f15142c = onTimerListener;
    }

    /* renamed from: e */
    public void m15683e(int delay, int period) {
        if (this.f15140a == null) {
            this.f15140a = new Timer();
            this.f15141b = new b();
        }
        this.f15140a.schedule(this.f15141b, delay, period);
    }

    /* renamed from: c */
    public void m15681c() {
        m15680b();
        this.f15142c = null;
    }
}
