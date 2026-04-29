package com.chaoxing.facedetection.p211rw.capture.video;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.capture.video.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6888c {

    /* renamed from: a */
    public ExecutorService f21625a;

    /* renamed from: b */
    public Handler f21626b;

    public C6888c() {
        this(Executors.newSingleThreadExecutor());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m25342e() {
        boolean z11;
        ExecutorService executorService = this.f21625a;
        if (executorService != null) {
            z11 = !executorService.isShutdown();
        }
        return z11;
    }

    public C6888c(ExecutorService executorService) {
        this.f21625a = executorService;
    }

    /* renamed from: a */
    public void m25338a() {
        ExecutorService executorService = this.f21625a;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.f21625a.shutdownNow();
    }

    /* renamed from: b */
    public void m25339b() {
        Handler handler = this.f21626b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: d */
    public void m25341d(Runnable runnable) {
        this.f21625a.execute(runnable);
    }

    /* renamed from: f */
    public void m25343f(Runnable runnable) {
        if (this.f21626b == null) {
            synchronized (C6888c.class) {
                try {
                    if (this.f21626b == null) {
                        this.f21626b = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f21626b.post(runnable);
    }

    /* renamed from: g */
    public void m25344g(Runnable runnable, long j11) {
        if (this.f21626b == null) {
            synchronized (C6888c.class) {
                try {
                    if (this.f21626b == null) {
                        this.f21626b = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f21626b.postDelayed(runnable, j11);
    }

    /* renamed from: c */
    public void m25340c() {
        m25338a();
        m25339b();
    }
}
