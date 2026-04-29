package com.alibaba.sdk.android.httpdns.p107p;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p096e.C4324a;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.p.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4398c {

    /* renamed from: a */
    private static int f9423a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ String f9424a;

        public a(String str) {
            this.f9424a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f9424a + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$b */
    public class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_worker" + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$c */
    public class c implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns" + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$d */
    public class d implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_db" + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$e */
    public class e implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_observable" + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$f */
    public class f implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_observable_report" + C4398c.m11718a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C4324a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$g */
    public static class g implements ExecutorService {

        /* renamed from: a */
        private final ThreadPoolExecutor f9425a;

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
            try {
                return this.f9425a.invokeAll(collection);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
            try {
                return (T) this.f9425a.invokeAny(collection);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            try {
                return this.f9425a.submit(runnable);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j11, TimeUnit timeUnit) {
            return this.f9425a.awaitTermination(j11, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) throws Exception {
            try {
                this.f9425a.execute(runnable);
            } catch (Exception e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j11, TimeUnit timeUnit) {
            try {
                return this.f9425a.invokeAll(collection, j11, timeUnit);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j11, TimeUnit timeUnit) {
            try {
                return (T) this.f9425a.invokeAny(collection, j11, timeUnit);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.f9425a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.f9425a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            this.f9425a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            return this.f9425a.shutdownNow();
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t11) {
            try {
                return this.f9425a.submit(runnable, t11);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }

        public g(ThreadPoolExecutor threadPoolExecutor) {
            this.f9425a = threadPoolExecutor;
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            try {
                return this.f9425a.submit(callable);
            } catch (RejectedExecutionException e11) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11664a("too many request ?", e11);
                }
                throw e11;
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m11718a() {
        int i11 = f9423a;
        f9423a = i11 + 1;
        return i11;
    }

    /* renamed from: a */
    public static ExecutorService m11719a() {
        return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new d(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: b */
    public static ExecutorService m11721b() {
        return new g(new ThreadPoolExecutor(0, 10, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new b(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: c */
    public static ExecutorService m11722c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(20), new e(), new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return new g(threadPoolExecutor);
    }

    /* renamed from: d */
    public static ExecutorService m11723d() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new f(), new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return new g(threadPoolExecutor);
    }

    /* renamed from: e */
    public static ExecutorService m11724e() {
        return new g(new ThreadPoolExecutor(0, 20, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new c(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: a */
    public static ExecutorService m11720a(String str) {
        return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new a(str), new ThreadPoolExecutor.AbortPolicy()));
    }
}
