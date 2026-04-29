package io.reactivex.internal.schedulers;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34784e extends AbstractC34354h0 {

    /* renamed from: e */
    public static final String f131948e = "RxCachedThreadScheduler";

    /* renamed from: f */
    public static final RxThreadFactory f131949f;

    /* renamed from: g */
    public static final String f131950g = "RxCachedWorkerPoolEvictor";

    /* renamed from: h */
    public static final RxThreadFactory f131951h;

    /* renamed from: j */
    public static final long f131953j = 60;

    /* renamed from: m */
    public static final c f131956m;

    /* renamed from: n */
    public static final String f131957n = "rx2.io-priority";

    /* renamed from: o */
    public static final String f131958o = "rx2.io-scheduled-release";

    /* renamed from: p */
    public static boolean f131959p;

    /* renamed from: q */
    public static final a f131960q;

    /* renamed from: c */
    public final ThreadFactory f131961c;

    /* renamed from: d */
    public final AtomicReference<a> f131962d;

    /* renamed from: l */
    public static final TimeUnit f131955l = TimeUnit.SECONDS;

    /* renamed from: i */
    public static final String f131952i = "rx2.io-keep-alive-time";

    /* renamed from: k */
    public static final long f131954k = Long.getLong(f131952i, 60).longValue();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.e$a */
    public static final class a implements Runnable {
        final C34339a allWorkers;
        private final ScheduledExecutorService evictorService;
        private final Future<?> evictorTask;
        private final ConcurrentLinkedQueue<c> expiringWorkerQueue;
        private final long keepAliveTime;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final ThreadFactory threadFactory;

        public a(long j11, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j11) : 0L;
            this.keepAliveTime = nanos;
            this.expiringWorkerQueue = new ConcurrentLinkedQueue<>();
            this.allWorkers = new C34339a();
            this.threadFactory = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, C34784e.f131951h);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.evictorService = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.evictorTask = scheduledFutureScheduleWithFixedDelay;
        }

        public void evictExpiredWorkers() {
            if (this.expiringWorkerQueue.isEmpty()) {
                return;
            }
            long jNow = now();
            Iterator<c> it = this.expiringWorkerQueue.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.m138415e() > jNow) {
                    return;
                }
                if (this.expiringWorkerQueue.remove(next)) {
                    this.allWorkers.mo137938a(next);
                }
            }
        }

        public c get() {
            if (this.allWorkers.isDisposed()) {
                return C34784e.f131956m;
            }
            while (!this.expiringWorkerQueue.isEmpty()) {
                c cVarPoll = this.expiringWorkerQueue.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.threadFactory);
            this.allWorkers.mo137940c(cVar);
            return cVar;
        }

        public void shutdown() {
            this.allWorkers.dispose();
            Future<?> future = this.evictorTask;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.evictorService;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        public long now() {
            return System.nanoTime();
        }

        public void release(c cVar) {
            cVar.m138416f(now() + this.keepAliveTime);
            this.expiringWorkerQueue.offer(cVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            evictExpiredWorkers();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.e$b */
    public static final class b extends AbstractC34354h0.c implements Runnable {
        private final a pool;
        private final c threadWorker;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicBoolean once = new AtomicBoolean();
        private final C34339a tasks = new C34339a();

        public b(a aVar) {
            this.pool = aVar;
            this.threadWorker = aVar.get();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.once.compareAndSet(false, true)) {
                this.tasks.dispose();
                if (C34784e.f131959p) {
                    this.threadWorker.m138417a(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.pool.release(this.threadWorker);
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.once.get();
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            return this.tasks.isDisposed() ? EmptyDisposable.INSTANCE : this.threadWorker.m138417a(runnable, j11, timeUnit, this.tasks);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.pool.release(this.threadWorker);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.e$c */
    public static final class c extends C34786g {

        /* renamed from: c */
        public long f131963c;

        /* renamed from: e */
        public long m138415e() {
            return this.f131963c;
        }

        /* renamed from: f */
        public void m138416f(long j11) {
            this.f131963c = j11;
        }

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f131963c = 0L;
        }
    }

    public C34784e() {
        this(f131949f);
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f131956m = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger(f131957n, 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory(f131948e, iMax);
        f131949f = rxThreadFactory;
        f131951h = new RxThreadFactory(f131950g, iMax);
        f131959p = Boolean.getBoolean(f131958o);
        a aVar = new a(0L, null, rxThreadFactory);
        f131960q = aVar;
        aVar.shutdown();
    }

    public C34784e(ThreadFactory threadFactory) {
        this.f131961c = threadFactory;
        this.f131962d = new AtomicReference<>(f131960q);
        mo137970j();
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new b(this.f131962d.get());
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: i */
    public void mo137969i() {
        a aVar;
        a aVar2;
        do {
            aVar = this.f131962d.get();
            aVar2 = f131960q;
            if (aVar == aVar2) {
                return;
            }
        } while (!C0959k.m1530a(this.f131962d, aVar, aVar2));
        aVar.shutdown();
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: j */
    public void mo137970j() {
        a aVar = new a(f131954k, f131955l, this.f131961c);
        if (C0959k.m1530a(this.f131962d, f131960q, aVar)) {
            return;
        }
        aVar.shutdown();
    }

    /* renamed from: l */
    public int m138414l() {
        return this.f131962d.get().allWorkers.m137944g();
    }
}
