package com.huawei.hms.feature.dynamic;

import com.huawei.hms.common.util.Logger;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27330c {

    /* renamed from: a */
    public static final String f103005a = "ExecutorsManager";

    /* renamed from: b */
    public static final long f103006b = 60;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.c$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f103007a = new AtomicInteger(1);

        /* renamed from: b */
        public final String f103008b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.huawei.hms.feature.dynamic.c$a$a, reason: collision with other inner class name */
        public class C42211a implements Thread.UncaughtExceptionHandler {
            public C42211a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th2) {
                Logger.m109752e(C27330c.f103005a, thread.getName() + " : " + th2.getMessage());
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f103008b + this.f103007a.getAndIncrement());
            thread.setUncaughtExceptionHandler(new C42211a());
            return thread;
        }

        public a(String str) {
            this.f103008b = str + "-thread-";
        }
    }

    /* renamed from: a */
    public static ExecutorService m109833a(int i11, String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, i11, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(str));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
