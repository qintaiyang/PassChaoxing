package cn.com.chinatelecom.account.api.p021b;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.com.chinatelecom.account.api.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2638d extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final BlockingQueue<Runnable> f2147a = new LinkedBlockingQueue(256);

    /* renamed from: b */
    private static final ThreadFactory f2148b = new ThreadFactory() { // from class: cn.com.chinatelecom.account.api.b.d.1

        /* renamed from: a */
        private final AtomicInteger f2149a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    };

    public C2638d() {
        this(5);
    }

    public C2638d(int i2) {
        this(i2, i2 * 2, 1L, TimeUnit.SECONDS, f2147a, f2148b);
    }

    public C2638d(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i2, i3, j2, timeUnit, blockingQueue, threadFactory);
    }

    /* renamed from: a */
    public void m2129a(AbstractRunnableC2639e abstractRunnableC2639e) {
        execute(abstractRunnableC2639e);
    }
}
