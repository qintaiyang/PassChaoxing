package lu;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37563a {

    /* renamed from: c */
    public static final int f138565c = 10;

    /* renamed from: d */
    public static volatile C37563a f138566d;

    /* renamed from: a */
    public final ThreadPoolExecutor f138568a;

    /* renamed from: b */
    public static final int f138564b = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    public static final ThreadFactory f138567e = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lu.a$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f138569a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r11) {
            Thread thread = new Thread(r11, "Apm_AsyncTask #" + this.f138569a.getAndIncrement());
            thread.setPriority(10);
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lu.a$b */
    public static abstract class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public abstract void safeRun();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                safeRun();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static C37563a m154464b() {
        if (f138566d == null) {
            synchronized (C37563a.class) {
                try {
                    if (f138566d == null) {
                        f138566d = new C37563a();
                    }
                } finally {
                }
            }
        }
        return f138566d;
    }

    /* renamed from: a */
    public <T extends Runnable> void m154465a(T runnable) {
        this.f138568a.execute(runnable);
    }

    public C37563a() {
        int i11 = f138564b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11 + 1, i11 + 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue(1000), f138567e, new ThreadPoolExecutor.DiscardOldestPolicy());
        this.f138568a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
