package com.chaoxing.mobile.webapp.preload.internal;

import androidx.annotation.NonNull;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.preload.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23286b {

    /* renamed from: a */
    public ThreadPoolExecutor f85886a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.internal.b$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f85887a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            return new Thread(r11, "preload_thread_" + this.f85887a.incrementAndGet());
        }
    }

    /* renamed from: a */
    public boolean m93285a(Runnable task) {
        try {
            this.f85886a.execute(task);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public C23286b(int maxPoolSize) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, maxPoolSize + 1, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new a());
        this.f85886a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
