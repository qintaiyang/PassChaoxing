package io.reactivex;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.C34786g;
import io.reactivex.internal.schedulers.SchedulerWhen;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.schedulers.InterfaceC34863a;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34354h0 {

    /* renamed from: a */
    public static boolean f129851a = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* renamed from: b */
    public static final long f129852b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.h0$a */
    public static final class a implements InterfaceC34340b, Runnable, InterfaceC34863a {

        @InterfaceC38909e
        final Runnable decoratedRun;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @InterfaceC38910f
        Thread runner;

        /* renamed from: w */
        @InterfaceC38909e
        final c f129853w;

        public a(@InterfaceC38909e Runnable runnable, @InterfaceC38909e c cVar) {
            this.decoratedRun = runnable;
            this.f129853w = cVar;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.runner == Thread.currentThread()) {
                c cVar = this.f129853w;
                if (cVar instanceof C34786g) {
                    ((C34786g) cVar).m138420d();
                    return;
                }
            }
            this.f129853w.dispose();
        }

        @Override // io.reactivex.schedulers.InterfaceC34863a
        public Runnable getWrappedRunnable() {
            return this.decoratedRun;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f129853w.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.runner = Thread.currentThread();
            try {
                this.decoratedRun.run();
            } finally {
                dispose();
                this.runner = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.h0$b */
    public static final class b implements InterfaceC34340b, Runnable, InterfaceC34863a {
        volatile boolean disposed;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @InterfaceC38909e
        final Runnable run;

        @InterfaceC38909e
        final c worker;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.worker.dispose();
        }

        public b(@InterfaceC38909e Runnable runnable, @InterfaceC38909e c cVar) {
            this.run = runnable;
            this.worker = cVar;
        }

        @Override // io.reactivex.schedulers.InterfaceC34863a
        public Runnable getWrappedRunnable() {
            return this.run;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.disposed) {
                try {
                    this.run.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.worker.dispose();
                    RuntimeException runtimeExceptionM138447f = ExceptionHelper.m138447f(th2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw runtimeExceptionM138447f;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.h0$c */
    public static abstract class c implements InterfaceC34340b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.h0$c$a */
        public final class a implements Runnable, InterfaceC34863a {
            long count;

            @InterfaceC38909e
            final Runnable decoratedRun;
            long lastNowNanoseconds;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final long periodInNanoseconds;

            /* renamed from: sd */
            @InterfaceC38909e
            final SequentialDisposable f129854sd;
            long startInNanoseconds;

            public a(long j11, @InterfaceC38909e Runnable runnable, long j12, @InterfaceC38909e SequentialDisposable sequentialDisposable, long j13) {
                this.decoratedRun = runnable;
                this.f129854sd = sequentialDisposable;
                this.periodInNanoseconds = j13;
                this.lastNowNanoseconds = j12;
                this.startInNanoseconds = j11;
            }

            @Override // io.reactivex.schedulers.InterfaceC34863a
            public Runnable getWrappedRunnable() {
                return this.decoratedRun;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                long j11;
                NBSRunnableInstrumentation.preRunMethod(this);
                this.decoratedRun.run();
                if (!this.f129854sd.isDisposed()) {
                    c cVar = c.this;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jNow = cVar.now(timeUnit);
                    long j12 = AbstractC34354h0.f129852b;
                    long j13 = jNow + j12;
                    long j14 = this.lastNowNanoseconds;
                    if (j13 >= j14) {
                        long j15 = this.periodInNanoseconds;
                        if (jNow < j14 + j15 + j12) {
                            long j16 = this.startInNanoseconds;
                            long j17 = this.count + 1;
                            this.count = j17;
                            j11 = j16 + (j17 * j15);
                        } else {
                            long j18 = this.periodInNanoseconds;
                            long j19 = jNow + j18;
                            long j21 = this.count + 1;
                            this.count = j21;
                            this.startInNanoseconds = j19 - (j18 * j21);
                            j11 = j19;
                        }
                        this.lastNowNanoseconds = jNow;
                        this.f129854sd.replace(c.this.schedule(this, j11 - jNow, timeUnit));
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @InterfaceC38909e
        public abstract InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit);

        @InterfaceC38909e
        public InterfaceC34340b schedulePeriodically(@InterfaceC38909e Runnable runnable, long j11, long j12, @InterfaceC38909e TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
            long nanos = timeUnit.toNanos(j12);
            long jNow = now(TimeUnit.NANOSECONDS);
            InterfaceC34340b interfaceC34340bSchedule = schedule(new a(jNow + timeUnit.toNanos(j11), runnableM166355b0, jNow, sequentialDisposable2, nanos), j11, timeUnit);
            if (interfaceC34340bSchedule == EmptyDisposable.INSTANCE) {
                return interfaceC34340bSchedule;
            }
            sequentialDisposable.replace(interfaceC34340bSchedule);
            return sequentialDisposable2;
        }

        public long now(@InterfaceC38909e TimeUnit timeUnit) {
            return AbstractC34354h0.m137963c(timeUnit);
        }
    }

    @InterfaceC38909e
    /* renamed from: d */
    public abstract c mo137964d();

    /* renamed from: b */
    public static long m137962b() {
        return f129852b;
    }

    /* renamed from: c */
    public static long m137963c(TimeUnit timeUnit) {
        return !f129851a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    @InterfaceC38909e
    /* renamed from: f */
    public InterfaceC34340b mo137966f(@InterfaceC38909e Runnable runnable) {
        return mo137967g(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @InterfaceC38909e
    /* renamed from: k */
    public <S extends AbstractC34354h0 & InterfaceC34340b> S m137971k(@InterfaceC38909e InterfaceC39440o<AbstractC34821j<AbstractC34821j<AbstractC34329a>>, AbstractC34329a> interfaceC39440o) {
        return new SchedulerWhen(interfaceC39440o, this);
    }

    /* renamed from: e */
    public long mo137965e(@InterfaceC38909e TimeUnit timeUnit) {
        return m137963c(timeUnit);
    }

    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
        c cVarMo137964d = mo137964d();
        a aVar = new a(C41128a.m166355b0(runnable), cVarMo137964d);
        cVarMo137964d.schedule(aVar, j11, timeUnit);
        return aVar;
    }

    @InterfaceC38909e
    /* renamed from: h */
    public InterfaceC34340b mo137968h(@InterfaceC38909e Runnable runnable, long j11, long j12, @InterfaceC38909e TimeUnit timeUnit) {
        c cVarMo137964d = mo137964d();
        b bVar = new b(C41128a.m166355b0(runnable), cVarMo137964d);
        InterfaceC34340b interfaceC34340bSchedulePeriodically = cVarMo137964d.schedulePeriodically(bVar, j11, j12, timeUnit);
        if (interfaceC34340bSchedulePeriodically == EmptyDisposable.INSTANCE) {
            return interfaceC34340bSchedulePeriodically;
        }
        return bVar;
    }

    /* renamed from: i */
    public void mo137969i() {
    }

    /* renamed from: j */
    public void mo137970j() {
    }
}
