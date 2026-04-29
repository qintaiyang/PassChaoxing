package com.alibaba.sdk.android.httpdns.p074p;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p063e.C3798a;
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
public class C3872c {

    /* renamed from: a */
    private static int f7696a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ String f7697a;

        public a(String str) {
            this.f7697a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f7697a + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$b */
    public class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_worker" + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$c */
    public class c implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns" + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$d */
    public class d implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_db" + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$e */
    public class e implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_observable" + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$f */
    public class f implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "httpdns_observable_report" + C3872c.m8436a());
            thread.setPriority(4);
            thread.setUncaughtExceptionHandler(new C3798a());
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.p.c$g */
    public static class g implements ExecutorService {

        /* renamed from: a */
        private final ThreadPoolExecutor f7698a;

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
            try {
                return this.f7698a.invokeAll(collection);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
            try {
                return (T) this.f7698a.invokeAny(collection);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            try {
                return this.f7698a.submit(runnable);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j9, TimeUnit timeUnit) {
            return this.f7698a.awaitTermination(j9, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) throws Exception {
            try {
                this.f7698a.execute(runnable);
            } catch (Exception e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j9, TimeUnit timeUnit) {
            try {
                return this.f7698a.invokeAll(collection, j9, timeUnit);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j9, TimeUnit timeUnit) {
            try {
                return (T) this.f7698a.invokeAny(collection, j9, timeUnit);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.f7698a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.f7698a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            this.f7698a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            return this.f7698a.shutdownNow();
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t9) {
            try {
                return this.f7698a.submit(runnable, t9);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }

        public g(ThreadPoolExecutor threadPoolExecutor) {
            this.f7698a = threadPoolExecutor;
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            try {
                return this.f7698a.submit(callable);
            } catch (RejectedExecutionException e10) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8382a("too many request ?", e10);
                }
                throw e10;
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m8436a() {
        int i9 = f7696a;
        f7696a = i9 + 1;
        return i9;
    }

    /* renamed from: a */
    public static ExecutorService m8437a() {
        return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new d(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: b */
    public static ExecutorService m8439b() {
        return new g(new ThreadPoolExecutor(0, 10, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new b(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: c */
    public static ExecutorService m8440c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(20), new e(), new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return new g(threadPoolExecutor);
    }

    /* renamed from: d */
    public static ExecutorService m8441d() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new f(), new ThreadPoolExecutor.AbortPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return new g(threadPoolExecutor);
    }

    /* renamed from: e */
    public static ExecutorService m8442e() {
        return new g(new ThreadPoolExecutor(0, 20, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new c(), new ThreadPoolExecutor.AbortPolicy()));
    }

    /* renamed from: a */
    public static ExecutorService m8438a(String str) {
        return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new a(str), new ThreadPoolExecutor.AbortPolicy()));
    }
}
