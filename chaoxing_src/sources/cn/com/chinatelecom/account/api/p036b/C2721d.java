package cn.com.chinatelecom.account.api.p036b;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.com.chinatelecom.account.api.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2721d extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final BlockingQueue<Runnable> f2389a = new LinkedBlockingQueue(256);

    /* renamed from: b */
    private static final ThreadFactory f2390b = new ThreadFactory() { // from class: cn.com.chinatelecom.account.api.b.d.1

        /* renamed from: a */
        private final AtomicInteger f2391a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    };

    public C2721d() {
        this(5);
    }

    public C2721d(int i9) {
        this(i9, i9 * 2, 1L, TimeUnit.SECONDS, f2389a, f2390b);
    }

    public C2721d(int i9, int i10, long j9, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i9, i10, j9, timeUnit, blockingQueue, threadFactory);
    }

    /* renamed from: a */
    public void m2434a(AbstractRunnableC2722e abstractRunnableC2722e) {
        execute(abstractRunnableC2722e);
    }
}
