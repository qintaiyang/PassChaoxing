package cn.com.chinatelecom.account.api.p069b;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.com.chinatelecom.account.api.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3234d extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final BlockingQueue<Runnable> f4090a = new LinkedBlockingQueue(256);

    /* renamed from: b */
    private static final ThreadFactory f4091b = new ThreadFactory() { // from class: cn.com.chinatelecom.account.api.b.d.1

        /* renamed from: a */
        private final AtomicInteger f4092a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    };

    public C3234d() {
        this(5);
    }

    public C3234d(int i11) {
        this(i11, i11 * 2, 1L, TimeUnit.SECONDS, f4090a, f4091b);
    }

    public C3234d(int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i11, i12, j11, timeUnit, blockingQueue, threadFactory);
    }

    /* renamed from: a */
    public void m5725a(AbstractRunnableC3235e abstractRunnableC3235e) {
        execute(abstractRunnableC3235e);
    }
}
