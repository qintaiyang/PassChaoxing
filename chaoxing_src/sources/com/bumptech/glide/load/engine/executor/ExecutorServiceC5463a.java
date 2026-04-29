package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.executor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class ExecutorServiceC5463a implements ExecutorService {

    /* renamed from: b */
    public static final String f15945b = "source";

    /* renamed from: c */
    public static final String f15946c = "disk-cache";

    /* renamed from: d */
    public static final int f15947d = 1;

    /* renamed from: e */
    public static final String f15948e = "GlideExecutor";

    /* renamed from: f */
    public static final String f15949f = "source-unlimited";

    /* renamed from: g */
    public static final String f15950g = "animation";

    /* renamed from: h */
    public static final long f15951h = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: i */
    public static final int f15952i = 4;

    /* renamed from: j */
    public static volatile int f15953j;

    /* renamed from: a */
    public final ExecutorService f15954a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$b */
    public static final class b {

        /* renamed from: h */
        public static final long f15955h = 0;

        /* renamed from: a */
        public final boolean f15956a;

        /* renamed from: b */
        public int f15957b;

        /* renamed from: c */
        public int f15958c;

        /* renamed from: d */
        @NonNull
        public final ThreadFactory f15959d = new c();

        /* renamed from: e */
        @NonNull
        public e f15960e = e.f15972d;

        /* renamed from: f */
        public String f15961f;

        /* renamed from: g */
        public long f15962g;

        /* renamed from: a */
        public ExecutorServiceC5463a m17796a() {
            if (TextUtils.isEmpty(this.f15961f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f15961f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f15957b, this.f15958c, this.f15962g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f15959d, this.f15961f, this.f15960e, this.f15956a));
            if (this.f15962g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC5463a(threadPoolExecutor);
        }

        /* renamed from: b */
        public b m17797b(String str) {
            this.f15961f = str;
            return this;
        }

        /* renamed from: c */
        public b m17798c(@IntRange(from = 1) int i11) {
            this.f15957b = i11;
            this.f15958c = i11;
            return this;
        }

        /* renamed from: d */
        public b m17799d(long j11) {
            this.f15962g = j11;
            return this;
        }

        /* renamed from: e */
        public b m17800e(@NonNull e eVar) {
            this.f15960e = eVar;
            return this;
        }

        public b(boolean z11) {
            this.f15956a = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$c */
    public static final class c implements ThreadFactory {

        /* renamed from: a */
        public static final int f15963a = 9;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$c$a */
        public class a extends Thread {
            public a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new a(runnable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$d */
    public static final class d implements ThreadFactory {

        /* renamed from: a */
        public final ThreadFactory f15964a;

        /* renamed from: b */
        public final String f15965b;

        /* renamed from: c */
        public final e f15966c;

        /* renamed from: d */
        public final boolean f15967d;

        /* renamed from: e */
        public final AtomicInteger f15968e = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.load.engine.executor.a$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Runnable val$runnable;

            public a(Runnable runnable) {
                this.val$runnable = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (d.this.f15967d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.val$runnable.run();
                } catch (Throwable th2) {
                    d.this.f15966c.mo17801a(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = this.f15964a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f15965b + "-thread-" + this.f15968e.getAndIncrement());
            return threadNewThread;
        }

        public d(ThreadFactory threadFactory, String str, e eVar, boolean z11) {
            this.f15964a = threadFactory;
            this.f15965b = str;
            this.f15966c = eVar;
            this.f15967d = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$e */
    public interface e {

        /* renamed from: a */
        public static final e f15969a = new a();

        /* renamed from: b */
        public static final e f15970b;

        /* renamed from: c */
        public static final e f15971c;

        /* renamed from: d */
        public static final e f15972d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$b */
        public class b implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a.e
            /* renamed from: a */
            public void mo17801a(Throwable th2) {
                if (th2 == null || !Log.isLoggable(ExecutorServiceC5463a.f15948e, 6)) {
                    return;
                }
                Log.e(ExecutorServiceC5463a.f15948e, "Request threw uncaught throwable", th2);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$c */
        public class c implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a.e
            /* renamed from: a */
            public void mo17801a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        /* renamed from: a */
        void mo17801a(Throwable th2);

        static {
            b bVar = new b();
            f15970b = bVar;
            f15971c = new c();
            f15972d = bVar;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$a */
        public class a implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a.e
            /* renamed from: a */
            public void mo17801a(Throwable th2) {
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f15954a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f15954a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f15954a.submit(runnable);
    }

    /* renamed from: a */
    public static int m17783a() {
        if (f15953j == 0) {
            f15953j = Math.min(4, C5464b.m17802a());
        }
        return f15953j;
    }

    /* renamed from: e */
    public static b m17787e() {
        return new b(true).m17798c(1).m17797b(f15946c);
    }

    /* renamed from: i */
    public static b m17791i() {
        return new b(false).m17798c(m17783a()).m17797b("source");
    }

    /* renamed from: m */
    public static ExecutorServiceC5463a m17795m() {
        return new ExecutorServiceC5463a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f15951h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), f15949f, e.f15972d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f15954a.awaitTermination(j11, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f15954a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f15954a.invokeAll(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f15954a.invokeAny(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f15954a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f15954a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f15954a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f15954a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t11) {
        return this.f15954a.submit(runnable, t11);
    }

    public String toString() {
        return this.f15954a.toString();
    }

    @VisibleForTesting
    public ExecutorServiceC5463a(ExecutorService executorService) {
        this.f15954a = executorService;
    }

    /* renamed from: b */
    public static b m17784b() {
        int i11;
        if (m17783a() >= 4) {
            i11 = 2;
        } else {
            i11 = 1;
        }
        return new b(true).m17798c(i11).m17797b(f15950g);
    }

    /* renamed from: c */
    public static ExecutorServiceC5463a m17785c() {
        return m17784b().m17796a();
    }

    @Deprecated
    /* renamed from: d */
    public static ExecutorServiceC5463a m17786d(int i11, e eVar) {
        return m17784b().m17798c(i11).m17800e(eVar).m17796a();
    }

    /* renamed from: f */
    public static ExecutorServiceC5463a m17788f() {
        return m17787e().m17796a();
    }

    @Deprecated
    /* renamed from: g */
    public static ExecutorServiceC5463a m17789g(int i11, String str, e eVar) {
        return m17787e().m17798c(i11).m17797b(str).m17800e(eVar).m17796a();
    }

    @Deprecated
    /* renamed from: h */
    public static ExecutorServiceC5463a m17790h(e eVar) {
        return m17787e().m17800e(eVar).m17796a();
    }

    /* renamed from: j */
    public static ExecutorServiceC5463a m17792j() {
        return m17791i().m17796a();
    }

    @Deprecated
    /* renamed from: k */
    public static ExecutorServiceC5463a m17793k(int i11, String str, e eVar) {
        return m17791i().m17798c(i11).m17797b(str).m17800e(eVar).m17796a();
    }

    @Deprecated
    /* renamed from: l */
    public static ExecutorServiceC5463a m17794l(e eVar) {
        return m17791i().m17800e(eVar).m17796a();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f15954a.submit(callable);
    }
}
