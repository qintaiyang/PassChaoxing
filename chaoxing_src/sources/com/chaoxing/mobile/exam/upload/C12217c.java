package com.chaoxing.mobile.exam.upload;

import androidx.annotation.NonNull;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.upload.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12217c {

    /* renamed from: a */
    public ThreadPoolExecutor f42057a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.upload.c$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f42058a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            return new Thread(r11, "preload_thread_" + this.f42058a.incrementAndGet());
        }
    }

    /* renamed from: a */
    public boolean m47178a(Runnable task) {
        try {
            this.f42057a.execute(task);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public C12217c(int maxPoolSize) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, maxPoolSize + 1, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new a());
        this.f42057a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
