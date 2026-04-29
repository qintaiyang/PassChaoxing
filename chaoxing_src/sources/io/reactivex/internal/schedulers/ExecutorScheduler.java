package io.reactivex.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.schedulers.C34864b;
import io.reactivex.schedulers.InterfaceC34863a;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import s40.InterfaceC39988a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ExecutorScheduler extends AbstractC34354h0 {

    /* renamed from: e */
    public static final AbstractC34354h0 f131912e = C34864b.m138672g();

    /* renamed from: c */
    public final boolean f131913c;

    /* renamed from: d */
    @InterfaceC38909e
    public final Executor f131914d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, InterfaceC34340b, InterfaceC34863a {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable direct;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final SequentialDisposable timed;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }

        @Override // io.reactivex.schedulers.InterfaceC34863a
        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            if (runnable != null) {
                return runnable;
            }
            return Functions.f129856b;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    SequentialDisposable sequentialDisposable = this.timed;
                    DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                    sequentialDisposable.lazySet(disposableHelper);
                    this.direct.lazySet(disposableHelper);
                } catch (Throwable th2) {
                    lazySet(null);
                    this.timed.lazySet(DisposableHelper.DISPOSED);
                    this.direct.lazySet(DisposableHelper.DISPOSED);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ExecutorWorker extends AbstractC34354h0.c implements Runnable {
        volatile boolean disposed;
        final Executor executor;
        final boolean interruptibleWorker;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicInteger wip = new AtomicInteger();
        final C34339a tasks = new C34339a();
        final MpscLinkedQueue<Runnable> queue = new MpscLinkedQueue<>();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        public static final class BooleanRunnable extends AtomicBoolean implements Runnable, InterfaceC34340b {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // io.reactivex.disposables.InterfaceC34340b
            public void dispose() {
                lazySet(true);
            }

            public BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (get()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                try {
                    this.actual.run();
                } finally {
                    lazySet(true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        public static final class InterruptibleRunnable extends AtomicInteger implements Runnable, InterfaceC34340b {
            static final int FINISHED = 2;
            static final int INTERRUPTED = 4;
            static final int INTERRUPTING = 3;
            static final int READY = 0;
            static final int RUNNING = 1;
            private static final long serialVersionUID = -3603436687413320876L;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final Runnable run;
            final InterfaceC39988a tasks;
            volatile Thread thread;

            public InterruptibleRunnable(Runnable runnable, InterfaceC39988a interfaceC39988a) {
                this.run = runnable;
                this.tasks = interfaceC39988a;
            }

            public void cleanup() {
                InterfaceC39988a interfaceC39988a = this.tasks;
                if (interfaceC39988a != null) {
                    interfaceC39988a.mo137939b(this);
                }
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public void dispose() {
                while (true) {
                    int i11 = get();
                    if (i11 >= 2) {
                        return;
                    }
                    if (i11 == 0) {
                        if (compareAndSet(0, 4)) {
                            cleanup();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        cleanup();
                        return;
                    }
                }
            }

            @Override // io.reactivex.disposables.InterfaceC34340b
            public boolean isDisposed() {
                if (get() >= 2) {
                    return true;
                }
                return false;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (compareAndSet(0, 1)) {
                        try {
                            this.run.run();
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                        } catch (Throwable th2) {
                            this.thread = null;
                            if (!compareAndSet(1, 2)) {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            } else {
                                cleanup();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    } else {
                        this.thread = null;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.schedulers.ExecutorScheduler$ExecutorWorker$a */
        public final class RunnableC34773a implements Runnable {
            private final Runnable decoratedRun;
            private final SequentialDisposable mar;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC34773a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.mar = sequentialDisposable;
                this.decoratedRun = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.mar.replace(ExecutorWorker.this.schedule(this.decoratedRun));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            InterfaceC34340b booleanRunnable;
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
            if (this.interruptibleWorker) {
                booleanRunnable = new InterruptibleRunnable(runnableM166355b0, this.tasks);
                this.tasks.mo137940c(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableM166355b0);
            }
            this.queue.offer(booleanRunnable);
            if (this.wip.getAndIncrement() != 0) {
                return booleanRunnable;
            }
            try {
                this.executor.execute(this);
                return booleanRunnable;
            } catch (RejectedExecutionException e11) {
                this.disposed = true;
                this.queue.clear();
                C41128a.m166350Y(e11);
                return EmptyDisposable.INSTANCE;
            }
        }

        public ExecutorWorker(Executor executor, boolean z11) {
            this.executor = executor;
            this.interruptibleWorker = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.tasks.dispose();
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.queue;
            int iAddAndGet = 1;
            while (!this.disposed) {
                do {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll == null) {
                        if (this.disposed) {
                            mpscLinkedQueue.clear();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            iAddAndGet = this.wip.addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        }
                    } else {
                        runnablePoll.run();
                    }
                } while (!this.disposed);
                mpscLinkedQueue.clear();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            mpscLinkedQueue.clear();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            if (j11 <= 0) {
                return schedule(runnable);
            }
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new RunnableC34773a(sequentialDisposable2, C41128a.m166355b0(runnable)), this.tasks);
            this.tasks.mo137940c(scheduledRunnable);
            Executor executor = this.executor;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j11, timeUnit));
                } catch (RejectedExecutionException e11) {
                    this.disposed = true;
                    C41128a.m166350Y(e11);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new FutureC34781b(ExecutorScheduler.f131912e.mo137967g(scheduledRunnable, j11, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.ExecutorScheduler$a */
    public final class RunnableC34774a implements Runnable {

        /* renamed from: dr */
        private final DelayedRunnable f131915dr;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC34774a(DelayedRunnable delayedRunnable) {
            this.f131915dr = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DelayedRunnable delayedRunnable = this.f131915dr;
            delayedRunnable.direct.replace(ExecutorScheduler.this.mo137966f(delayedRunnable));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new ExecutorWorker(this.f131914d, this.f131913c);
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: h */
    public InterfaceC34340b mo137968h(@InterfaceC38909e Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        if (!(this.f131914d instanceof ScheduledExecutorService)) {
            return super.mo137968h(runnable, j11, j12, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(C41128a.m166355b0(runnable));
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.f131914d).scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e11) {
            C41128a.m166350Y(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    public ExecutorScheduler(@InterfaceC38909e Executor executor, boolean z11) {
        this.f131914d = executor;
        this.f131913c = z11;
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: f */
    public InterfaceC34340b mo137966f(@InterfaceC38909e Runnable runnable) {
        Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
        try {
            if (this.f131914d instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM166355b0);
                scheduledDirectTask.setFuture(((ExecutorService) this.f131914d).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.f131913c) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableM166355b0, null);
                this.f131914d.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableM166355b0);
            this.f131914d.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e11) {
            C41128a.m166350Y(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, TimeUnit timeUnit) {
        Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
        if (this.f131914d instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM166355b0);
                scheduledDirectTask.setFuture(((ScheduledExecutorService) this.f131914d).schedule(scheduledDirectTask, j11, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e11) {
                C41128a.m166350Y(e11);
                return EmptyDisposable.INSTANCE;
            }
        }
        DelayedRunnable delayedRunnable = new DelayedRunnable(runnableM166355b0);
        delayedRunnable.timed.replace(f131912e.mo137967g(new RunnableC34774a(delayedRunnable), j11, timeUnit));
        return delayedRunnable;
    }
}
