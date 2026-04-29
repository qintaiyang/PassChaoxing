package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30962a {

    /* renamed from: e */
    private static final int f119378e = 1;

    /* renamed from: a */
    private final long f119379a;

    /* renamed from: b */
    private final long f119380b;

    /* renamed from: c */
    private long f119381c;

    /* renamed from: f */
    private HandlerThread f119383f;

    /* renamed from: g */
    private Handler f119384g;

    /* renamed from: d */
    private boolean f119382d = false;

    /* renamed from: h */
    private Handler.Callback f119385h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (AbstractC30962a.this) {
                try {
                    if (AbstractC30962a.this.f119382d) {
                        return true;
                    }
                    long jElapsedRealtime = AbstractC30962a.this.f119381c - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        AbstractC30962a.this.m126492c();
                        if (AbstractC30962a.this.f119383f != null) {
                            AbstractC30962a.this.f119383f.quit();
                        }
                    } else if (jElapsedRealtime < AbstractC30962a.this.f119380b) {
                        AbstractC30962a.this.f119384g.sendMessageDelayed(AbstractC30962a.this.f119384g.obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        AbstractC30962a.this.m126490a(jElapsedRealtime);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + AbstractC30962a.this.f119380b) - SystemClock.elapsedRealtime();
                        while (jElapsedRealtime3 < 0) {
                            jElapsedRealtime3 += AbstractC30962a.this.f119380b;
                        }
                        AbstractC30962a.this.f119384g.sendMessageDelayed(AbstractC30962a.this.f119384g.obtainMessage(1), jElapsedRealtime3);
                    }
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    /* renamed from: a */
    public abstract void m126490a(long j11);

    /* renamed from: c */
    public abstract void m126492c();

    /* renamed from: d */
    private boolean m126487d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    /* renamed from: a */
    public final synchronized void m126489a() {
        this.f119382d = true;
        this.f119384g.removeMessages(1);
    }

    /* renamed from: b */
    public final synchronized AbstractC30962a m126491b() {
        this.f119382d = false;
        if (this.f119379a <= 0) {
            m126492c();
            return this;
        }
        this.f119381c = SystemClock.elapsedRealtime() + this.f119379a;
        Handler handler = this.f119384g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public AbstractC30962a(long j11, long j12) {
        this.f119379a = j11;
        this.f119380b = j12;
        if (!m126487d()) {
            HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
            this.f119383f = handlerThread;
            handlerThread.start();
            this.f119384g = new Handler(this.f119383f.getLooper(), this.f119385h);
            return;
        }
        this.f119384g = new Handler(this.f119385h);
    }
}
