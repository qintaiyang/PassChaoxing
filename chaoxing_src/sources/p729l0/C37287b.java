package p729l0;

import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3738f;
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
public class C37287b extends ThreadPoolExecutor {

    /* renamed from: a */
    public static final int f137613a;

    /* renamed from: b */
    public static final int f137614b;

    /* renamed from: c */
    public static final int f137615c;

    /* renamed from: d */
    public static final long f137616d = 30;

    /* renamed from: e */
    public static volatile C37287b f137617e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l0.b$a */
    public class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C3731a.f7370e.error("ARouter::", "Task rejected, too many task!");
        }
    }

    public C37287b(int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i11, i12, j11, timeUnit, blockingQueue, threadFactory, new a());
    }

    /* renamed from: a */
    public static C37287b m153251a() {
        if (f137617e == null) {
            synchronized (C37287b.class) {
                try {
                    if (f137617e == null) {
                        f137617e = new C37287b(f137614b, f137615c, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new ThreadFactoryC37288c());
                    }
                } finally {
                }
            }
        }
        return f137617e;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f137613a = iAvailableProcessors;
        int i11 = iAvailableProcessors + 1;
        f137614b = i11;
        f137615c = i11;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) throws ExecutionException, InterruptedException {
        super.afterExecute(runnable, th2);
        if (th2 == null && (runnable instanceof Future)) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException e11) {
                th2 = e11;
            } catch (ExecutionException e12) {
                th2 = e12.getCause();
            }
        }
        if (th2 != null) {
            C3731a.f7370e.warning("ARouter::", "Running task appeared exception! Thread [" + Thread.currentThread().getName() + "], because [" + th2.getMessage() + "]\n" + C3738f.m9735a(th2.getStackTrace()));
        }
    }
}
