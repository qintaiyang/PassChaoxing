package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34405k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.C34818n;
import io.reactivex.observers.C34851l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34688m<T, U extends Collection<? super T>> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final long f131392b;

    /* renamed from: c */
    public final long f131393c;

    /* renamed from: d */
    public final TimeUnit f131394d;

    /* renamed from: e */
    public final AbstractC34354h0 f131395e;

    /* renamed from: f */
    public final Callable<U> f131396f;

    /* renamed from: g */
    public final int f131397g;

    /* renamed from: h */
    public final boolean f131398h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.m$a */
    public static final class a<T, U extends Collection<? super T>> extends AbstractC34405k<T, U, U> implements Runnable, InterfaceC34340b {
        U buffer;
        final Callable<U> bufferSupplier;
        long consumerIndex;
        final int maxSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        InterfaceC34340b timer;
        final long timespan;
        final TimeUnit unit;
        InterfaceC34340b upstream;

        /* renamed from: w */
        final AbstractC34354h0.c f131399w;

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public /* bridge */ /* synthetic */ void accept(InterfaceC34352g0 interfaceC34352g0, Object obj) {
            accept((InterfaceC34352g0<? super InterfaceC34352g0>) interfaceC34352g0, (InterfaceC34352g0) obj);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(th2);
            this.f131399w.dispose();
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x0079
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U extends java.util.Collection<? super T> r0 = r7.buffer     // Catch: java.lang.Throwable -> L74
                if (r0 != 0) goto Lc
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r0 = move-exception
                r8 = r0
                r1 = r7
                goto L77
            Lc:
                r0.add(r8)     // Catch: java.lang.Throwable -> L74
                int r8 = r0.size()     // Catch: java.lang.Throwable -> L74
                int r1 = r7.maxSize     // Catch: java.lang.Throwable -> L74
                if (r8 >= r1) goto L19
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L19:
                r8 = 0
                r7.buffer = r8     // Catch: java.lang.Throwable -> L74
                long r1 = r7.producerIndex     // Catch: java.lang.Throwable -> L74
                r3 = 1
                long r1 = r1 + r3
                r7.producerIndex = r1     // Catch: java.lang.Throwable -> L74
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L74
                boolean r8 = r7.restartTimerOnMaxSize
                if (r8 == 0) goto L2d
                io.reactivex.disposables.b r8 = r7.timer
                r8.dispose()
            L2d:
                r8 = 0
                r7.fastPathOrderedEmit(r0, r8, r7)
                java.util.concurrent.Callable<U extends java.util.Collection<? super T>> r8 = r7.bufferSupplier     // Catch: java.lang.Throwable -> L65
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L65
                java.lang.String r0 = "The buffer supplied is null"
                java.lang.Object r8 = io.reactivex.internal.functions.C34394a.m138170g(r8, r0)     // Catch: java.lang.Throwable -> L65
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L65
                monitor-enter(r7)
                r7.buffer = r8     // Catch: java.lang.Throwable -> L5e
                long r0 = r7.consumerIndex     // Catch: java.lang.Throwable -> L5e
                long r0 = r0 + r3
                r7.consumerIndex = r0     // Catch: java.lang.Throwable -> L5e
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L5e
                boolean r8 = r7.restartTimerOnMaxSize
                if (r8 == 0) goto L5c
                io.reactivex.h0$c r0 = r7.f131399w
                long r2 = r7.timespan
                java.util.concurrent.TimeUnit r6 = r7.unit
                r4 = r2
                r1 = r7
                io.reactivex.disposables.b r8 = r0.schedulePeriodically(r1, r2, r4, r6)
                r1.timer = r8
                return
            L5c:
                r1 = r7
                return
            L5e:
                r0 = move-exception
                r1 = r7
            L60:
                r8 = r0
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L63
                throw r8
            L63:
                r0 = move-exception
                goto L60
            L65:
                r0 = move-exception
                r1 = r7
                r8 = r0
                io.reactivex.exceptions.C34348a.m137958b(r8)
                io.reactivex.g0<? super V> r0 = r1.downstream
                r0.onError(r8)
                r7.dispose()
                return
            L74:
                r0 = move-exception
                r1 = r7
            L76:
                r8 = r0
            L77:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L79
                throw r8
            L79:
                r0 = move-exception
                goto L76
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.C34688m.a.onNext(java.lang.Object):void");
        }

        public a(InterfaceC34352g0<? super U> interfaceC34352g0, Callable<U> callable, long j11, TimeUnit timeUnit, int i11, boolean z11, AbstractC34354h0.c cVar) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.unit = timeUnit;
            this.maxSize = i11;
            this.restartTimerOnMaxSize = z11;
            this.f131399w = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            interfaceC34352g0.onNext(u11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            this.f131399w.dispose();
            synchronized (this) {
                this.buffer = null;
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            U u11;
            this.f131399w.dispose();
            synchronized (this) {
                u11 = this.buffer;
                this.buffer = null;
            }
            if (u11 != null) {
                this.queue.offer(u11);
                this.done = true;
                if (enter()) {
                    C34818n.m138492d(this.queue, this.downstream, false, this, this);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                try {
                    this.buffer = (U) C34394a.m138170g(this.bufferSupplier.call(), "The buffer supplied is null");
                    this.downstream.onSubscribe(this);
                    AbstractC34354h0.c cVar = this.f131399w;
                    long j11 = this.timespan;
                    this.timer = cVar.schedulePeriodically(this, j11, j11, this.unit);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    interfaceC34340b.dispose();
                    EmptyDisposable.error(th2, this.downstream);
                    this.f131399w.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                U u11 = (U) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        U u12 = this.buffer;
                        if (u12 != null && this.producerIndex == this.consumerIndex) {
                            this.buffer = u11;
                            fastPathOrderedEmit(u12, false, this);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                dispose();
                this.downstream.onError(th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.m$b */
    public static final class b<T, U extends Collection<? super T>> extends AbstractC34405k<T, U, U> implements Runnable, InterfaceC34340b {
        U buffer;
        final Callable<U> bufferSupplier;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        final AtomicReference<InterfaceC34340b> timer;
        final long timespan;
        final TimeUnit unit;
        InterfaceC34340b upstream;

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public /* bridge */ /* synthetic */ void accept(InterfaceC34352g0 interfaceC34352g0, Object obj) {
            accept((InterfaceC34352g0<? super InterfaceC34352g0>) interfaceC34352g0, (InterfaceC34352g0) obj);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            U u11;
            synchronized (this) {
                u11 = this.buffer;
                this.buffer = null;
            }
            if (u11 != null) {
                this.queue.offer(u11);
                this.done = true;
                if (enter()) {
                    C34818n.m138492d(this.queue, this.downstream, false, null, this);
                }
            }
            DisposableHelper.dispose(this.timer);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(th2);
            DisposableHelper.dispose(this.timer);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    U u11 = this.buffer;
                    if (u11 == null) {
                        return;
                    }
                    u11.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(InterfaceC34352g0<? super U> interfaceC34352g0, Callable<U> callable, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.timer = new AtomicReference<>();
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        public void accept(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            this.downstream.onNext(u11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.timer);
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.timer.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                try {
                    this.buffer = (U) C34394a.m138170g(this.bufferSupplier.call(), "The buffer supplied is null");
                    this.downstream.onSubscribe(this);
                    if (!this.cancelled) {
                        AbstractC34354h0 abstractC34354h0 = this.scheduler;
                        long j11 = this.timespan;
                        InterfaceC34340b interfaceC34340bMo137968h = abstractC34354h0.mo137968h(this, j11, j11, this.unit);
                        if (C0959k.m1530a(this.timer, null, interfaceC34340bMo137968h)) {
                            return;
                        }
                        interfaceC34340bMo137968h.dispose();
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    dispose();
                    EmptyDisposable.error(th2, this.downstream);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u11;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                U u12 = (U) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        u11 = this.buffer;
                        if (u11 != null) {
                            this.buffer = u12;
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                if (u11 == null) {
                    DisposableHelper.dispose(this.timer);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    fastPathEmit(u11, false, this);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(th3);
                dispose();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.m$c */
    public static final class c<T, U extends Collection<? super T>> extends AbstractC34405k<T, U, U> implements Runnable, InterfaceC34340b {
        final Callable<U> bufferSupplier;
        final List<U> buffers;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        InterfaceC34340b upstream;

        /* renamed from: w */
        final AbstractC34354h0.c f131400w;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.observable.m$c$a */
        public final class a implements Runnable {

            /* renamed from: b */
            private final U f131401b;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(U u11) {
                this.f131401b = u11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (c.this) {
                    try {
                        c.this.buffers.remove(this.f131401b);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                c cVar = c.this;
                cVar.fastPathOrderedEmit(this.f131401b, false, cVar.f131400w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.observable.m$c$b */
        public final class b implements Runnable {
            private final U buffer;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b(U u11) {
                this.buffer = u11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (c.this) {
                    try {
                        c.this.buffers.remove(this.buffer);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                c cVar = c.this;
                cVar.fastPathOrderedEmit(this.buffer, false, cVar.f131400w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public /* bridge */ /* synthetic */ void accept(InterfaceC34352g0 interfaceC34352g0, Object obj) {
            accept((InterfaceC34352g0<? super InterfaceC34352g0>) interfaceC34352g0, (InterfaceC34352g0) obj);
        }

        public void clear() {
            synchronized (this) {
                this.buffers.clear();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.buffers);
                this.buffers.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.queue.offer((Collection) it.next());
            }
            this.done = true;
            if (enter()) {
                C34818n.m138492d(this.queue, this.downstream, false, this.f131400w, this);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.done = true;
            clear();
            this.downstream.onError(th2);
            this.f131400w.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.buffers.iterator();
                    while (it.hasNext()) {
                        it.next().add(t11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public c(InterfaceC34352g0<? super U> interfaceC34352g0, Callable<U> callable, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0.c cVar) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.timeskip = j12;
            this.unit = timeUnit;
            this.f131400w = cVar;
            this.buffers = new LinkedList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(InterfaceC34352g0<? super U> interfaceC34352g0, U u11) {
            interfaceC34352g0.onNext(u11);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            clear();
            this.upstream.dispose();
            this.f131400w.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                try {
                    Collection collection = (Collection) C34394a.m138170g(this.bufferSupplier.call(), "The buffer supplied is null");
                    this.buffers.add(collection);
                    this.downstream.onSubscribe(this);
                    AbstractC34354h0.c cVar = this.f131400w;
                    long j11 = this.timeskip;
                    cVar.schedulePeriodically(this, j11, j11, this.unit);
                    this.f131400w.schedule(new b(collection), this.timespan, this.unit);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    interfaceC34340b.dispose();
                    EmptyDisposable.error(th2, this.downstream);
                    this.f131400w.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.cancelled) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                Collection collection = (Collection) C34394a.m138170g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        if (this.cancelled) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        this.buffers.add(collection);
                        this.f131400w.schedule(new a(collection), this.timespan, this.unit);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(th3);
                dispose();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        if (this.f131392b == this.f131393c && this.f131397g == Integer.MAX_VALUE) {
            this.f131219a.subscribe(new b(new C34851l(interfaceC34352g0), this.f131396f, this.f131392b, this.f131394d, this.f131395e));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = this.f131395e.mo137964d();
        if (this.f131392b == this.f131393c) {
            this.f131219a.subscribe(new a(new C34851l(interfaceC34352g0), this.f131396f, this.f131392b, this.f131394d, this.f131397g, this.f131398h, cVarMo137964d));
        } else {
            this.f131219a.subscribe(new c(new C34851l(interfaceC34352g0), this.f131396f, this.f131392b, this.f131393c, this.f131394d, cVarMo137964d));
        }
    }

    public C34688m(InterfaceC34344e0<T> interfaceC34344e0, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, Callable<U> callable, int i11, boolean z11) {
        super(interfaceC34344e0);
        this.f131392b = j11;
        this.f131393c = j12;
        this.f131394d = timeUnit;
        this.f131395e = abstractC34354h0;
        this.f131396f = callable;
        this.f131397g = i11;
        this.f131398h = z11;
    }
}
