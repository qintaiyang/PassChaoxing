package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.observers.AbstractC34405k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.C34851l;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34726y1<T> extends AbstractC34652a<T, AbstractC34882z<T>> {

    /* renamed from: b */
    public final long f131598b;

    /* renamed from: c */
    public final long f131599c;

    /* renamed from: d */
    public final TimeUnit f131600d;

    /* renamed from: e */
    public final AbstractC34354h0 f131601e;

    /* renamed from: f */
    public final long f131602f;

    /* renamed from: g */
    public final int f131603g;

    /* renamed from: h */
    public final boolean f131604h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.y1$a */
    public static final class a<T> extends AbstractC34405k<T, Object, AbstractC34882z<T>> implements InterfaceC34340b {

        /* renamed from: a */
        public final long f131605a;

        /* renamed from: b */
        public final TimeUnit f131606b;

        /* renamed from: c */
        public final AbstractC34354h0 f131607c;

        /* renamed from: d */
        public final int f131608d;

        /* renamed from: e */
        public final boolean f131609e;

        /* renamed from: f */
        public final long f131610f;

        /* renamed from: g */
        public final AbstractC34354h0.c f131611g;

        /* renamed from: h */
        public long f131612h;

        /* renamed from: i */
        public long f131613i;

        /* renamed from: j */
        public InterfaceC34340b f131614j;

        /* renamed from: k */
        public UnicastSubject<T> f131615k;

        /* renamed from: l */
        public volatile boolean f131616l;

        /* renamed from: m */
        public final SequentialDisposable f131617m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.observable.y1$a$a, reason: collision with other inner class name */
        public static final class RunnableC42242a implements Runnable {
            final long index;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final a<?> parent;

            public RunnableC42242a(long j11, a<?> aVar) {
                this.index = j11;
                this.parent = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a<?> aVar = this.parent;
                if (!((AbstractC34405k) aVar).cancelled) {
                    ((AbstractC34405k) aVar).queue.offer(this);
                } else {
                    aVar.f131616l = true;
                }
                if (aVar.enter()) {
                    aVar.drainLoop();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        public a(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, long j12, boolean z11) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.f131617m = new SequentialDisposable();
            this.f131605a = j11;
            this.f131606b = timeUnit;
            this.f131607c = abstractC34354h0;
            this.f131608d = i11;
            this.f131610f = j12;
            this.f131609e = z11;
            if (z11) {
                this.f131611g = abstractC34354h0.mo137964d();
            } else {
                this.f131611g = null;
            }
        }

        /* renamed from: c */
        public void m138369c() {
            DisposableHelper.dispose(this.f131617m);
            AbstractC34354h0.c cVar = this.f131611g;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
        public void drainLoop() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.queue;
            InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
            UnicastSubject<T> unicastSubject = this.f131615k;
            int iLeave = 1;
            while (!this.f131616l) {
                boolean z11 = this.done;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z12 = objPoll == null;
                boolean z13 = objPoll instanceof RunnableC42242a;
                if (z11 && (z12 || z13)) {
                    this.f131615k = null;
                    mpscLinkedQueue.clear();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        unicastSubject.onError(th2);
                    } else {
                        unicastSubject.onComplete();
                    }
                    m138369c();
                    return;
                }
                if (z12) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (z13) {
                    RunnableC42242a runnableC42242a = (RunnableC42242a) objPoll;
                    if (!this.f131609e || this.f131613i == runnableC42242a.index) {
                        unicastSubject.onComplete();
                        this.f131612h = 0L;
                        unicastSubject = (UnicastSubject<T>) UnicastSubject.m138742l(this.f131608d);
                        this.f131615k = unicastSubject;
                        interfaceC34352g0.onNext(unicastSubject);
                    }
                } else {
                    unicastSubject.onNext(NotificationLite.getValue(objPoll));
                    long j11 = this.f131612h + 1;
                    if (j11 >= this.f131610f) {
                        this.f131613i++;
                        this.f131612h = 0L;
                        unicastSubject.onComplete();
                        unicastSubject = (UnicastSubject<T>) UnicastSubject.m138742l(this.f131608d);
                        this.f131615k = unicastSubject;
                        this.downstream.onNext(unicastSubject);
                        if (this.f131609e) {
                            InterfaceC34340b interfaceC34340b = this.f131617m.get();
                            interfaceC34340b.dispose();
                            AbstractC34354h0.c cVar = this.f131611g;
                            RunnableC42242a runnableC42242a2 = new RunnableC42242a(this.f131613i, this);
                            long j12 = this.f131605a;
                            InterfaceC34340b interfaceC34340bSchedulePeriodically = cVar.schedulePeriodically(runnableC42242a2, j12, j12, this.f131606b);
                            if (!this.f131617m.compareAndSet(interfaceC34340b, interfaceC34340bSchedulePeriodically)) {
                                interfaceC34340bSchedulePeriodically.dispose();
                            }
                        }
                    } else {
                        this.f131612h = j11;
                    }
                }
            }
            this.f131614j.dispose();
            mpscLinkedQueue.clear();
            m138369c();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131616l) {
                return;
            }
            if (fastEnter()) {
                UnicastSubject<T> unicastSubject = this.f131615k;
                unicastSubject.onNext(t11);
                long j11 = this.f131612h + 1;
                if (j11 >= this.f131610f) {
                    this.f131613i++;
                    this.f131612h = 0L;
                    unicastSubject.onComplete();
                    UnicastSubject<T> unicastSubjectM138742l = UnicastSubject.m138742l(this.f131608d);
                    this.f131615k = unicastSubjectM138742l;
                    this.downstream.onNext(unicastSubjectM138742l);
                    if (this.f131609e) {
                        this.f131617m.get().dispose();
                        AbstractC34354h0.c cVar = this.f131611g;
                        RunnableC42242a runnableC42242a = new RunnableC42242a(this.f131613i, this);
                        long j12 = this.f131605a;
                        DisposableHelper.replace(this.f131617m, cVar.schedulePeriodically(runnableC42242a, j12, j12, this.f131606b));
                    }
                } else {
                    this.f131612h = j11;
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.queue.offer(NotificationLite.next(t11));
                if (!enter()) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            InterfaceC34340b interfaceC34340bMo137968h;
            if (DisposableHelper.validate(this.f131614j, interfaceC34340b)) {
                this.f131614j = interfaceC34340b;
                InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
                interfaceC34352g0.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                UnicastSubject<T> unicastSubjectM138742l = UnicastSubject.m138742l(this.f131608d);
                this.f131615k = unicastSubjectM138742l;
                interfaceC34352g0.onNext(unicastSubjectM138742l);
                RunnableC42242a runnableC42242a = new RunnableC42242a(this.f131613i, this);
                if (this.f131609e) {
                    AbstractC34354h0.c cVar = this.f131611g;
                    long j11 = this.f131605a;
                    interfaceC34340bMo137968h = cVar.schedulePeriodically(runnableC42242a, j11, j11, this.f131606b);
                } else {
                    AbstractC34354h0 abstractC34354h0 = this.f131607c;
                    long j12 = this.f131605a;
                    interfaceC34340bMo137968h = abstractC34354h0.mo137968h(runnableC42242a, j12, j12, this.f131606b);
                }
                this.f131617m.replace(interfaceC34340bMo137968h);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.y1$b */
    public static final class b<T> extends AbstractC34405k<T, Object, AbstractC34882z<T>> implements InterfaceC34352g0<T>, InterfaceC34340b, Runnable {
        static final Object NEXT = new Object();
        final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        InterfaceC34340b upstream;
        UnicastSubject<T> window;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        public b(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.timer = new SequentialDisposable();
            this.timespan = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.bufferSize = i11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
        
            r7.timer.dispose();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r7.window = null;
            r0.clear();
            r0 = r7.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.queue;
            InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
            UnicastSubject<T> unicastSubject = this.window;
            int iLeave = 1;
            while (true) {
                boolean z11 = this.terminated;
                boolean z12 = this.done;
                Object objPoll = mpscLinkedQueue.poll();
                if (z12 && (objPoll == null || objPoll == NEXT)) {
                    break;
                }
                if (objPoll == null) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll == NEXT) {
                    unicastSubject.onComplete();
                    if (z11) {
                        this.upstream.dispose();
                    } else {
                        unicastSubject = (UnicastSubject<T>) UnicastSubject.m138742l(this.bufferSize);
                        this.window = unicastSubject;
                        interfaceC34352g0.onNext(unicastSubject);
                    }
                } else {
                    unicastSubject.onNext(NotificationLite.getValue(objPoll));
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.terminated) {
                return;
            }
            if (fastEnter()) {
                this.window.onNext(t11);
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.queue.offer(NotificationLite.next(t11));
                if (!enter()) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.window = UnicastSubject.m138742l(this.bufferSize);
                InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
                interfaceC34352g0.onSubscribe(this);
                interfaceC34352g0.onNext(this.window);
                if (!this.cancelled) {
                    AbstractC34354h0 abstractC34354h0 = this.scheduler;
                    long j11 = this.timespan;
                    this.timer.replace(abstractC34354h0.mo137968h(this, j11, j11, this.unit));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.cancelled) {
                this.terminated = true;
            }
            this.queue.offer(NEXT);
            if (enter()) {
                drainLoop();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.y1$c */
    public static final class c<T> extends AbstractC34405k<T, Object, AbstractC34882z<T>> implements InterfaceC34340b, Runnable {
        final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        InterfaceC34340b upstream;
        final List<UnicastSubject<T>> windows;
        final AbstractC34354h0.c worker;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.observable.y1$c$a */
        public final class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: w */
            private final UnicastSubject<T> f131618w;

            public a(UnicastSubject<T> unicastSubject) {
                this.f131618w = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.complete(this.f131618w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.cancelled = true;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.observable.y1$c$b */
        public static final class b<T> {

            /* renamed from: a */
            public final UnicastSubject<T> f131619a;

            /* renamed from: b */
            public final boolean f131620b;

            public b(UnicastSubject<T> unicastSubject, boolean z11) {
                this.f131619a = unicastSubject;
                this.f131620b = z11;
            }
        }

        public c(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0.c cVar, int i11) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.timespan = j11;
            this.timeskip = j12;
            this.unit = timeUnit;
            this.worker = cVar;
            this.bufferSize = i11;
            this.windows = new LinkedList();
        }

        public void complete(UnicastSubject<T> unicastSubject) {
            this.queue.offer(new b(unicastSubject, false));
            if (enter()) {
                drainLoop();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.queue;
            InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
            List<UnicastSubject<T>> list = this.windows;
            int iLeave = 1;
            while (!this.terminated) {
                boolean z11 = this.done;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z12 = objPoll == null;
                boolean z13 = objPoll instanceof b;
                if (z11 && (z12 || z13)) {
                    mpscLinkedQueue.clear();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th2);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    this.worker.dispose();
                    return;
                }
                if (z12) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (z13) {
                    b bVar = (b) objPoll;
                    if (!bVar.f131620b) {
                        list.remove(bVar.f131619a);
                        bVar.f131619a.onComplete();
                        if (list.isEmpty() && this.cancelled) {
                            this.terminated = true;
                        }
                    } else if (!this.cancelled) {
                        UnicastSubject<T> unicastSubjectM138742l = UnicastSubject.m138742l(this.bufferSize);
                        list.add(unicastSubjectM138742l);
                        interfaceC34352g0.onNext(unicastSubjectM138742l);
                        this.worker.schedule(new a(unicastSubjectM138742l), this.timespan, this.unit);
                    }
                } else {
                    Iterator<UnicastSubject<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.upstream.dispose();
            mpscLinkedQueue.clear();
            list.clear();
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                UnicastSubject<T> unicastSubjectM138742l = UnicastSubject.m138742l(this.bufferSize);
                this.windows.add(unicastSubjectM138742l);
                this.downstream.onNext(unicastSubjectM138742l);
                this.worker.schedule(new a(unicastSubjectM138742l), this.timespan, this.unit);
                AbstractC34354h0.c cVar = this.worker;
                long j11 = this.timeskip;
                cVar.schedulePeriodically(this, j11, j11, this.unit);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (fastEnter()) {
                Iterator<UnicastSubject<T>> it = this.windows.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t11);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.queue.offer(t11);
                if (!enter()) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            b bVar = new b(UnicastSubject.m138742l(this.bufferSize), true);
            if (!this.cancelled) {
                this.queue.offer(bVar);
            }
            if (enter()) {
                drainLoop();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0) {
        C34851l c34851l = new C34851l(interfaceC34352g0);
        long j11 = this.f131598b;
        long j12 = this.f131599c;
        if (j11 != j12) {
            this.f131219a.subscribe(new c(c34851l, j11, j12, this.f131600d, this.f131601e.mo137964d(), this.f131603g));
            return;
        }
        long j13 = this.f131602f;
        if (j13 == Long.MAX_VALUE) {
            this.f131219a.subscribe(new b(c34851l, this.f131598b, this.f131600d, this.f131601e, this.f131603g));
        } else {
            this.f131219a.subscribe(new a(c34851l, j11, this.f131600d, this.f131601e, this.f131603g, j13, this.f131604h));
        }
    }

    public C34726y1(InterfaceC34344e0<T> interfaceC34344e0, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j13, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131598b = j11;
        this.f131599c = j12;
        this.f131600d = timeUnit;
        this.f131601e = abstractC34354h0;
        this.f131602f = j13;
        this.f131603g = i11;
        this.f131604h = z11;
    }
}
