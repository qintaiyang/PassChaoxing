package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27143b1 {

    /* renamed from: d */
    public static final C27143b1 f102237d = new C27143b1();

    /* renamed from: a */
    public volatile Executor f102238a;

    /* renamed from: b */
    public volatile ExecutorService f102239b;

    /* renamed from: c */
    public final Object f102240c = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hihonor.push.sdk.b1$a */
    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    /* renamed from: a */
    public static Executor m109278a() {
        C27143b1 c27143b1 = f102237d;
        if (c27143b1.f102238a == null) {
            synchronized (c27143b1.f102240c) {
                try {
                    if (c27143b1.f102238a == null) {
                        c27143b1.f102238a = new a();
                    }
                } finally {
                }
            }
        }
        return c27143b1.f102238a;
    }

    /* renamed from: c */
    public static ExecutorService m109280c() {
        return f102237d.m109281b();
    }

    /* renamed from: b */
    public final ExecutorService m109281b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: a */
    public static void m109279a(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            m109278a().execute(runnable);
        }
    }
}
