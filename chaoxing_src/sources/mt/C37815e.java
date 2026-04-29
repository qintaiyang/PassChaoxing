package mt;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mt.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37815e {

    /* renamed from: a */
    public static final int f139602a = 5;

    /* renamed from: b */
    public static final int f139603b = 5;

    /* renamed from: c */
    public static final long f139604c = 0;

    /* renamed from: d */
    public static final int f139605d = 5;

    /* renamed from: e */
    public static ExecutorService f139606e = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    public static ExecutorService f139607f = new ThreadPoolExecutor(5, 5, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: a */
    public static void m155570a(Runnable runnable) {
        f139607f.execute(runnable);
    }

    /* renamed from: b */
    public static void m155571b(Runnable runnable) {
        f139606e.execute(runnable);
    }

    /* renamed from: c */
    public static void m155572c() {
        f139607f.shutdown();
        try {
            ExecutorService executorService = f139607f;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (executorService.awaitTermination(10L, timeUnit)) {
                return;
            }
            f139607f.shutdownNow();
            if (f139607f.awaitTermination(10L, timeUnit)) {
                return;
            }
            System.err.println("Pool did not terminate");
        } catch (InterruptedException unused) {
            f139607f.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: d */
    public static void m155573d(ExecutorService pool) {
        pool.shutdown();
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!pool.awaitTermination(10L, timeUnit)) {
                pool.shutdownNow();
                if (!pool.awaitTermination(10L, timeUnit)) {
                    System.err.println("Pool did not terminate");
                }
            }
        } catch (InterruptedException unused) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
