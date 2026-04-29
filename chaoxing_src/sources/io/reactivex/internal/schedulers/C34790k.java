package io.reactivex.internal.schedulers;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34790k extends AbstractC34354h0 {

    /* renamed from: e */
    public static final String f131976e = "rx2.single-priority";

    /* renamed from: f */
    public static final String f131977f = "RxSingleScheduler";

    /* renamed from: g */
    public static final RxThreadFactory f131978g;

    /* renamed from: h */
    public static final ScheduledExecutorService f131979h;

    /* renamed from: c */
    public final ThreadFactory f131980c;

    /* renamed from: d */
    public final AtomicReference<ScheduledExecutorService> f131981d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.k$a */
    public static final class a extends AbstractC34354h0.c {

        /* renamed from: a */
        public final ScheduledExecutorService f131982a;

        /* renamed from: b */
        public final C34339a f131983b = new C34339a();

        /* renamed from: c */
        public volatile boolean f131984c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f131984c) {
                return;
            }
            this.f131984c = true;
            this.f131983b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131984c;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            if (this.f131984c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(C41128a.m166355b0(runnable), this.f131983b);
            this.f131983b.mo137940c(scheduledRunnable);
            try {
                scheduledRunnable.setFuture(j11 <= 0 ? this.f131982a.submit((Callable) scheduledRunnable) : this.f131982a.schedule((Callable) scheduledRunnable, j11, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e11) {
                dispose();
                C41128a.m166350Y(e11);
                return EmptyDisposable.INSTANCE;
            }
        }

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f131982a = scheduledExecutorService;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f131979h = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f131978g = new RxThreadFactory(f131977f, Math.max(1, Math.min(10, Integer.getInteger(f131976e, 5).intValue())), true);
    }

    public C34790k() {
        this(f131978g);
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: j */
    public void mo137970j() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceM138429l = null;
        do {
            scheduledExecutorService = this.f131981d.get();
            if (scheduledExecutorService != f131979h) {
                if (scheduledExecutorServiceM138429l != null) {
                    scheduledExecutorServiceM138429l.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceM138429l == null) {
                scheduledExecutorServiceM138429l = m138429l(this.f131980c);
            }
        } while (!C0959k.m1530a(this.f131981d, scheduledExecutorService, scheduledExecutorServiceM138429l));
    }

    public C34790k(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f131981d = atomicReference;
        this.f131980c = threadFactory;
        atomicReference.lazySet(m138429l(threadFactory));
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new a(this.f131981d.get());
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(C41128a.m166355b0(runnable));
        try {
            scheduledDirectTask.setFuture(j11 <= 0 ? this.f131981d.get().submit(scheduledDirectTask) : this.f131981d.get().schedule(scheduledDirectTask, j11, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e11) {
            C41128a.m166350Y(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: i */
    public void mo137969i() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.f131981d.get();
        ScheduledExecutorService scheduledExecutorService2 = f131979h;
        if (scheduledExecutorService == scheduledExecutorService2 || (andSet = this.f131981d.getAndSet(scheduledExecutorService2)) == scheduledExecutorService2) {
            return;
        }
        andSet.shutdownNow();
    }

    /* renamed from: l */
    public static ScheduledExecutorService m138429l(ThreadFactory threadFactory) {
        return C34789j.m138421a(threadFactory);
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: h */
    public InterfaceC34340b mo137968h(@InterfaceC38909e Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
        if (j12 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f131981d.get();
            CallableC34783d callableC34783d = new CallableC34783d(runnableM166355b0, scheduledExecutorService);
            try {
                if (j11 <= 0) {
                    futureSchedule = scheduledExecutorService.submit(callableC34783d);
                } else {
                    futureSchedule = scheduledExecutorService.schedule(callableC34783d, j11, timeUnit);
                }
                callableC34783d.setFirst(futureSchedule);
                return callableC34783d;
            } catch (RejectedExecutionException e11) {
                C41128a.m166350Y(e11);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableM166355b0);
        try {
            scheduledDirectPeriodicTask.setFuture(this.f131981d.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e12) {
            C41128a.m166350Y(e12);
            return EmptyDisposable.INSTANCE;
        }
    }
}
