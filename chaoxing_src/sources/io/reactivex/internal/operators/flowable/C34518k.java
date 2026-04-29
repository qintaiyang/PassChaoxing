package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC34799h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34818n;
import io.reactivex.subscribers.C34875e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34518k<T, U extends Collection<? super T>> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final long f130509b;

    /* renamed from: c */
    public final long f130510c;

    /* renamed from: d */
    public final TimeUnit f130511d;

    /* renamed from: e */
    public final AbstractC34354h0 f130512e;

    /* renamed from: f */
    public final Callable<U> f130513f;

    /* renamed from: g */
    public final int f130514g;

    /* renamed from: h */
    public final boolean f130515h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.k$a */
    public static final class a<T, U extends Collection<? super T>> extends AbstractC34799h<T, U, U> implements Subscription, Runnable, InterfaceC34340b {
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
        Subscription upstream;

        /* renamed from: w */
        final AbstractC34354h0.c f130516w;

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public /* bridge */ /* synthetic */ boolean accept(Subscriber subscriber, Object obj) {
            return accept((Subscriber<? super Subscriber>) subscriber, (Subscriber) obj);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            synchronized (this) {
                this.buffer = null;
            }
            this.upstream.cancel();
            this.f130516w.dispose();
        }

        @Override // org.reactivestreams.Subscriber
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
                    C34818n.m138493e(this.queue, this.downstream, false, this, this);
                }
                this.f130516w.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(th2);
            this.f130516w.dispose();
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x0079
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // org.reactivestreams.Subscriber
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
                r7.fastPathOrderedEmitMax(r0, r8, r7)
                java.util.concurrent.Callable<U extends java.util.Collection<? super T>> r8 = r7.bufferSupplier     // Catch: java.lang.Throwable -> L65
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L65
                java.lang.String r0 = "The supplied buffer is null"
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
                io.reactivex.h0$c r0 = r7.f130516w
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
                r7.cancel()
                org.reactivestreams.Subscriber<? super V> r0 = r1.downstream
                r0.onError(r8)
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.C34518k.a.onNext(java.lang.Object):void");
        }

        public a(Subscriber<? super U> subscriber, Callable<U> callable, long j11, TimeUnit timeUnit, int i11, boolean z11, AbstractC34354h0.c cVar) {
            super(subscriber, new MpscLinkedQueue());
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.unit = timeUnit;
            this.maxSize = i11;
            this.restartTimerOnMaxSize = z11;
            this.f130516w = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(Subscriber<? super U> subscriber, U u11) {
            subscriber.onNext(u11);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130516w.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                try {
                    this.buffer = (U) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                    this.downstream.onSubscribe(this);
                    AbstractC34354h0.c cVar = this.f130516w;
                    long j11 = this.timespan;
                    this.timer = cVar.schedulePeriodically(this, j11, j11, this.unit);
                    subscription.request(Long.MAX_VALUE);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f130516w.dispose();
                    subscription.cancel();
                    EmptySubscription.error(th2, this.downstream);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                U u11 = (U) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        U u12 = this.buffer;
                        if (u12 != null && this.producerIndex == this.consumerIndex) {
                            this.buffer = u11;
                            fastPathOrderedEmitMax(u12, false, this);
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
                cancel();
                this.downstream.onError(th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.k$b */
    public static final class b<T, U extends Collection<? super T>> extends AbstractC34799h<T, U, U> implements Subscription, Runnable, InterfaceC34340b {
        U buffer;
        final Callable<U> bufferSupplier;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        final AtomicReference<InterfaceC34340b> timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public /* bridge */ /* synthetic */ boolean accept(Subscriber subscriber, Object obj) {
            return accept((Subscriber<? super Subscriber>) subscriber, (Subscriber) obj);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            DisposableHelper.dispose(this.timer);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    U u11 = this.buffer;
                    if (u11 != null) {
                        u11.add(t11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(Subscriber<? super U> subscriber, Callable<U> callable, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            super(subscriber, new MpscLinkedQueue());
            this.timer = new AtomicReference<>();
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        public boolean accept(Subscriber<? super U> subscriber, U u11) {
            this.downstream.onNext(u11);
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.timer.get() == DisposableHelper.DISPOSED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            DisposableHelper.dispose(this.timer);
            synchronized (this) {
                try {
                    U u11 = this.buffer;
                    if (u11 == null) {
                        return;
                    }
                    this.buffer = null;
                    this.queue.offer(u11);
                    this.done = true;
                    if (enter()) {
                        C34818n.m138493e(this.queue, this.downstream, false, null, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.timer);
            synchronized (this) {
                this.buffer = null;
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                try {
                    this.buffer = (U) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                    this.downstream.onSubscribe(this);
                    if (!this.cancelled) {
                        subscription.request(Long.MAX_VALUE);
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
                    cancel();
                    EmptySubscription.error(th2, this.downstream);
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            cancel();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                U u11 = (U) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        U u12 = this.buffer;
                        if (u12 == null) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        this.buffer = u11;
                        fastPathEmitMax(u12, false, this);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                cancel();
                this.downstream.onError(th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.k$c */
    public static final class c<T, U extends Collection<? super T>> extends AbstractC34799h<T, U, U> implements Subscription, Runnable {
        final Callable<U> bufferSupplier;
        final List<U> buffers;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;

        /* renamed from: w */
        final AbstractC34354h0.c f130517w;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.k$c$a */
        public final class a implements Runnable {
            private final U buffer;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(U u11) {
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
                cVar.fastPathOrderedEmitMax(this.buffer, false, cVar.f130517w);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34799h, io.reactivex.internal.util.InterfaceC34817m
        public /* bridge */ /* synthetic */ boolean accept(Subscriber subscriber, Object obj) {
            return accept((Subscriber<? super Subscriber>) subscriber, (Subscriber) obj);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.f130517w.dispose();
            clear();
        }

        public void clear() {
            synchronized (this) {
                this.buffers.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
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
                C34818n.m138493e(this.queue, this.downstream, false, this.f130517w, this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.done = true;
            this.f130517w.dispose();
            clear();
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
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

        public c(Subscriber<? super U> subscriber, Callable<U> callable, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0.c cVar) {
            super(subscriber, new MpscLinkedQueue());
            this.bufferSupplier = callable;
            this.timespan = j11;
            this.timeskip = j12;
            this.unit = timeUnit;
            this.f130517w = cVar;
            this.buffers = new LinkedList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(Subscriber<? super U> subscriber, U u11) {
            subscriber.onNext(u11);
            return true;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                try {
                    Collection collection = (Collection) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                    this.buffers.add(collection);
                    this.downstream.onSubscribe(this);
                    subscription.request(Long.MAX_VALUE);
                    AbstractC34354h0.c cVar = this.f130517w;
                    long j11 = this.timeskip;
                    cVar.schedulePeriodically(this, j11, j11, this.unit);
                    this.f130517w.schedule(new a(collection), this.timespan, this.unit);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f130517w.dispose();
                    subscription.cancel();
                    EmptySubscription.error(th2, this.downstream);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.cancelled) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                Collection collection = (Collection) C34394a.m138170g(this.bufferSupplier.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        if (this.cancelled) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        this.buffers.add(collection);
                        this.f130517w.schedule(new a(collection), this.timespan, this.unit);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                cancel();
                this.downstream.onError(th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        if (this.f130509b == this.f130510c && this.f130514g == Integer.MAX_VALUE) {
            this.f130373a.subscribe((InterfaceC34831o) new b(new C34875e(subscriber), this.f130513f, this.f130509b, this.f130511d, this.f130512e));
            return;
        }
        AbstractC34354h0.c cVarMo137964d = this.f130512e.mo137964d();
        if (this.f130509b == this.f130510c) {
            this.f130373a.subscribe((InterfaceC34831o) new a(new C34875e(subscriber), this.f130513f, this.f130509b, this.f130511d, this.f130514g, this.f130515h, cVarMo137964d));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new c(new C34875e(subscriber), this.f130513f, this.f130509b, this.f130510c, this.f130511d, cVarMo137964d));
        }
    }

    public C34518k(AbstractC34821j<T> abstractC34821j, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, Callable<U> callable, int i11, boolean z11) {
        super(abstractC34821j);
        this.f130509b = j11;
        this.f130510c = j12;
        this.f130511d = timeUnit;
        this.f130512e = abstractC34354h0;
        this.f130513f = callable;
        this.f130514g = i11;
        this.f130515h = z11;
    }
}
