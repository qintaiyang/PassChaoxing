package p262l0;

import com.alibaba.android.arouter.launcher.C3206a;
import com.alibaba.android.arouter.utils.C3213f;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6117b extends ThreadPoolExecutor {

    /* renamed from: a */
    public static final int f18882a;

    /* renamed from: b */
    public static final int f18883b;

    /* renamed from: c */
    public static final int f18884c;

    /* renamed from: d */
    public static final long f18885d = 30;

    /* renamed from: e */
    public static volatile C6117b f18886e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l0.b$a */
    public class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C3206a.f5643e.error("ARouter::", "Task rejected, too many task!");
        }
    }

    public C6117b(int i9, int i10, long j9, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i9, i10, j9, timeUnit, blockingQueue, threadFactory, new a());
    }

    /* renamed from: a */
    public static C6117b m20498a() {
        if (f18886e == null) {
            synchronized (C6117b.class) {
                try {
                    if (f18886e == null) {
                        f18886e = new C6117b(f18883b, f18884c, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new ThreadFactoryC6118c());
                    }
                } finally {
                }
            }
        }
        return f18886e;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f18882a = iAvailableProcessors;
        int i9 = iAvailableProcessors + 1;
        f18883b = i9;
        f18884c = i9;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) throws ExecutionException, InterruptedException {
        super.afterExecute(runnable, th);
        if (th == null && (runnable instanceof Future)) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException e10) {
                th = e10;
            } catch (ExecutionException e11) {
                th = e11.getCause();
            }
        }
        if (th != null) {
            C3206a.f5643e.warning("ARouter::", "Running task appeared exception! Thread [" + Thread.currentThread().getName() + "], because [" + th.getMessage() + "]\n" + C3213f.m6447a(th.getStackTrace()));
        }
    }
}
