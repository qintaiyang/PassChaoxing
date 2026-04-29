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
public final class ExecutorServiceC4937a implements ExecutorService {

    /* renamed from: b */
    public static final String f14218b = "source";

    /* renamed from: c */
    public static final String f14219c = "disk-cache";

    /* renamed from: d */
    public static final int f14220d = 1;

    /* renamed from: e */
    public static final String f14221e = "GlideExecutor";

    /* renamed from: f */
    public static final String f14222f = "source-unlimited";

    /* renamed from: g */
    public static final String f14223g = "animation";

    /* renamed from: h */
    public static final long f14224h = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: i */
    public static final int f14225i = 4;

    /* renamed from: j */
    public static volatile int f14226j;

    /* renamed from: a */
    public final ExecutorService f14227a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$b */
    public static final class b {

        /* renamed from: h */
        public static final long f14228h = 0;

        /* renamed from: a */
        public final boolean f14229a;

        /* renamed from: b */
        public int f14230b;

        /* renamed from: c */
        public int f14231c;

        /* renamed from: d */
        @NonNull
        public final ThreadFactory f14232d = new c();

        /* renamed from: e */
        @NonNull
        public e f14233e = e.f14245d;

        /* renamed from: f */
        public String f14234f;

        /* renamed from: g */
        public long f14235g;

        /* renamed from: a */
        public ExecutorServiceC4937a m14526a() {
            if (TextUtils.isEmpty(this.f14234f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f14234f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f14230b, this.f14231c, this.f14235g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f14232d, this.f14234f, this.f14233e, this.f14229a));
            if (this.f14235g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC4937a(threadPoolExecutor);
        }

        /* renamed from: b */
        public b m14527b(String str) {
            this.f14234f = str;
            return this;
        }

        /* renamed from: c */
        public b m14528c(@IntRange(from = 1) int i9) {
            this.f14230b = i9;
            this.f14231c = i9;
            return this;
        }

        /* renamed from: d */
        public b m14529d(long j9) {
            this.f14235g = j9;
            return this;
        }

        /* renamed from: e */
        public b m14530e(@NonNull e eVar) {
            this.f14233e = eVar;
            return this;
        }

        public b(boolean z9) {
            this.f14229a = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$c */
    public static final class c implements ThreadFactory {

        /* renamed from: a */
        public static final int f14236a = 9;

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
        public final ThreadFactory f14237a;

        /* renamed from: b */
        public final String f14238b;

        /* renamed from: c */
        public final e f14239c;

        /* renamed from: d */
        public final boolean f14240d;

        /* renamed from: e */
        public final AtomicInteger f14241e = new AtomicInteger();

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
                if (d.this.f14240d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.val$runnable.run();
                } catch (Throwable th) {
                    d.this.f14239c.mo14531a(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = this.f14237a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f14238b + "-thread-" + this.f14241e.getAndIncrement());
            return threadNewThread;
        }

        public d(ThreadFactory threadFactory, String str, e eVar, boolean z9) {
            this.f14237a = threadFactory;
            this.f14238b = str;
            this.f14239c = eVar;
            this.f14240d = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.a$e */
    public interface e {

        /* renamed from: a */
        public static final e f14242a = new a();

        /* renamed from: b */
        public static final e f14243b;

        /* renamed from: c */
        public static final e f14244c;

        /* renamed from: d */
        public static final e f14245d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$b */
        public class b implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a.e
            /* renamed from: a */
            public void mo14531a(Throwable th) {
                if (th == null || !Log.isLoggable(ExecutorServiceC4937a.f14221e, 6)) {
                    return;
                }
                Log.e(ExecutorServiceC4937a.f14221e, "Request threw uncaught throwable", th);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$c */
        public class c implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a.e
            /* renamed from: a */
            public void mo14531a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        /* renamed from: a */
        void mo14531a(Throwable th);

        static {
            b bVar = new b();
            f14243b = bVar;
            f14244c = new c();
            f14245d = bVar;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$a */
        public class a implements e {
            @Override // com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a.e
            /* renamed from: a */
            public void mo14531a(Throwable th) {
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f14227a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f14227a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f14227a.submit(runnable);
    }

    /* renamed from: a */
    public static int m14513a() {
        if (f14226j == 0) {
            f14226j = Math.min(4, C4938b.m14532a());
        }
        return f14226j;
    }

    /* renamed from: e */
    public static b m14517e() {
        return new b(true).m14528c(1).m14527b(f14219c);
    }

    /* renamed from: i */
    public static b m14521i() {
        return new b(false).m14528c(m14513a()).m14527b(f14218b);
    }

    /* renamed from: m */
    public static ExecutorServiceC4937a m14525m() {
        return new ExecutorServiceC4937a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f14224h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), f14222f, e.f14245d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j9, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f14227a.awaitTermination(j9, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f14227a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j9, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f14227a.invokeAll(collection, j9, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j9, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f14227a.invokeAny(collection, j9, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f14227a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f14227a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f14227a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f14227a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t9) {
        return this.f14227a.submit(runnable, t9);
    }

    public String toString() {
        return this.f14227a.toString();
    }

    @VisibleForTesting
    public ExecutorServiceC4937a(ExecutorService executorService) {
        this.f14227a = executorService;
    }

    /* renamed from: b */
    public static b m14514b() {
        int i9;
        if (m14513a() >= 4) {
            i9 = 2;
        } else {
            i9 = 1;
        }
        return new b(true).m14528c(i9).m14527b(f14223g);
    }

    /* renamed from: c */
    public static ExecutorServiceC4937a m14515c() {
        return m14514b().m14526a();
    }

    @Deprecated
    /* renamed from: d */
    public static ExecutorServiceC4937a m14516d(int i9, e eVar) {
        return m14514b().m14528c(i9).m14530e(eVar).m14526a();
    }

    /* renamed from: f */
    public static ExecutorServiceC4937a m14518f() {
        return m14517e().m14526a();
    }

    @Deprecated
    /* renamed from: g */
    public static ExecutorServiceC4937a m14519g(int i9, String str, e eVar) {
        return m14517e().m14528c(i9).m14527b(str).m14530e(eVar).m14526a();
    }

    @Deprecated
    /* renamed from: h */
    public static ExecutorServiceC4937a m14520h(e eVar) {
        return m14517e().m14530e(eVar).m14526a();
    }

    /* renamed from: j */
    public static ExecutorServiceC4937a m14522j() {
        return m14521i().m14526a();
    }

    @Deprecated
    /* renamed from: k */
    public static ExecutorServiceC4937a m14523k(int i9, String str, e eVar) {
        return m14521i().m14528c(i9).m14527b(str).m14530e(eVar).m14526a();
    }

    @Deprecated
    /* renamed from: l */
    public static ExecutorServiceC4937a m14524l(e eVar) {
        return m14521i().m14530e(eVar).m14526a();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f14227a.submit(callable);
    }
}
