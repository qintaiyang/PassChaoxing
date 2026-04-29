package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC34799h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.C34875e;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import t40.InterfaceC40191o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34520k1<T> extends AbstractC34488a<T, AbstractC34821j<T>> {

    /* renamed from: b */
    public final long f130521b;

    /* renamed from: c */
    public final long f130522c;

    /* renamed from: d */
    public final TimeUnit f130523d;

    /* renamed from: e */
    public final AbstractC34354h0 f130524e;

    /* renamed from: f */
    public final long f130525f;

    /* renamed from: g */
    public final int f130526g;

    /* renamed from: h */
    public final boolean f130527h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.k1$a */
    public static final class a<T> extends AbstractC34799h<T, Object, AbstractC34821j<T>> implements Subscription {

        /* renamed from: a */
        public final long f130528a;

        /* renamed from: b */
        public final TimeUnit f130529b;

        /* renamed from: c */
        public final AbstractC34354h0 f130530c;

        /* renamed from: d */
        public final int f130531d;

        /* renamed from: e */
        public final boolean f130532e;

        /* renamed from: f */
        public final long f130533f;

        /* renamed from: g */
        public final AbstractC34354h0.c f130534g;

        /* renamed from: h */
        public long f130535h;

        /* renamed from: i */
        public long f130536i;

        /* renamed from: j */
        public Subscription f130537j;

        /* renamed from: k */
        public UnicastProcessor<T> f130538k;

        /* renamed from: l */
        public volatile boolean f130539l;

        /* renamed from: m */
        public final SequentialDisposable f130540m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.k1$a$a, reason: collision with other inner class name */
        public static final class RunnableC42236a implements Runnable {
            final long index;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final a<?> parent;

            public RunnableC42236a(long j11, a<?> aVar) {
                this.index = j11;
                this.parent = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a<?> aVar = this.parent;
                if (!((AbstractC34799h) aVar).cancelled) {
                    ((AbstractC34799h) aVar).queue.offer(this);
                } else {
                    aVar.f130539l = true;
                }
                if (aVar.enter()) {
                    aVar.drainLoop();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        public a(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, long j12, boolean z11) {
            super(subscriber, new MpscLinkedQueue());
            this.f130540m = new SequentialDisposable();
            this.f130528a = j11;
            this.f130529b = timeUnit;
            this.f130530c = abstractC34354h0;
            this.f130531d = i11;
            this.f130533f = j12;
            this.f130532e = z11;
            if (z11) {
                this.f130534g = abstractC34354h0.mo137964d();
            } else {
                this.f130534g = null;
            }
        }

        /* renamed from: c */
        public void m138268c() {
            this.f130540m.dispose();
            AbstractC34354h0.c cVar = this.f130534g;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            InterfaceC40191o interfaceC40191o = this.queue;
            Subscriber<? super V> subscriber = this.downstream;
            UnicastProcessor<T> unicastProcessor = this.f130538k;
            int iLeave = 1;
            while (!this.f130539l) {
                boolean z11 = this.done;
                Object objPoll = interfaceC40191o.poll();
                boolean z12 = objPoll == null;
                boolean z13 = objPoll instanceof RunnableC42236a;
                if (z11 && (z12 || z13)) {
                    this.f130538k = null;
                    interfaceC40191o.clear();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        ((UnicastProcessor) unicastProcessor).onError(th2);
                    } else {
                        ((UnicastProcessor) unicastProcessor).onComplete();
                    }
                    m138268c();
                    return;
                }
                if (z12) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else {
                    int i11 = iLeave;
                    if (z13) {
                        RunnableC42236a runnableC42236a = (RunnableC42236a) objPoll;
                        if (this.f130532e) {
                            unicastProcessor = unicastProcessor;
                            if (this.f130536i == runnableC42236a.index) {
                                ((UnicastProcessor) unicastProcessor).onComplete();
                                this.f130535h = 0L;
                                UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.f130531d);
                                this.f130538k = unicastProcessorM138652n;
                                long jRequested = requested();
                                if (jRequested == 0) {
                                    this.f130538k = null;
                                    this.queue.clear();
                                    this.f130537j.cancel();
                                    subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                    m138268c();
                                    return;
                                }
                                subscriber.onNext(unicastProcessorM138652n);
                                unicastProcessor = unicastProcessorM138652n;
                                if (jRequested != Long.MAX_VALUE) {
                                    produced(1L);
                                    unicastProcessor = unicastProcessorM138652n;
                                }
                            }
                        }
                    } else {
                        ((UnicastProcessor) unicastProcessor).onNext(NotificationLite.getValue(objPoll));
                        long j11 = this.f130535h + 1;
                        if (j11 >= this.f130533f) {
                            this.f130536i++;
                            this.f130535h = 0L;
                            ((UnicastProcessor) unicastProcessor).onComplete();
                            long jRequested2 = requested();
                            if (jRequested2 == 0) {
                                this.f130538k = null;
                                this.f130537j.cancel();
                                this.downstream.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                m138268c();
                                return;
                            }
                            UnicastProcessor<T> unicastProcessorM138652n2 = UnicastProcessor.m138652n(this.f130531d);
                            this.f130538k = unicastProcessorM138652n2;
                            this.downstream.onNext(unicastProcessorM138652n2);
                            if (jRequested2 != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            unicastProcessor = unicastProcessorM138652n2;
                            if (this.f130532e) {
                                this.f130540m.get().dispose();
                                AbstractC34354h0.c cVar = this.f130534g;
                                RunnableC42236a runnableC42236a2 = new RunnableC42236a(this.f130536i, this);
                                long j12 = this.f130528a;
                                this.f130540m.replace(cVar.schedulePeriodically(runnableC42236a2, j12, j12, this.f130529b));
                                unicastProcessor = unicastProcessorM138652n2;
                            }
                        } else {
                            this.f130535h = j11;
                            unicastProcessor = unicastProcessor;
                        }
                    }
                    iLeave = i11;
                }
            }
            this.f130537j.cancel();
            interfaceC40191o.clear();
            m138268c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130539l) {
                return;
            }
            if (fastEnter()) {
                UnicastProcessor<T> unicastProcessor = this.f130538k;
                unicastProcessor.onNext(t11);
                long j11 = this.f130535h + 1;
                if (j11 >= this.f130533f) {
                    this.f130536i++;
                    this.f130535h = 0L;
                    unicastProcessor.onComplete();
                    long jRequested = requested();
                    if (jRequested == 0) {
                        this.f130538k = null;
                        this.f130537j.cancel();
                        this.downstream.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                        m138268c();
                        return;
                    }
                    UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.f130531d);
                    this.f130538k = unicastProcessorM138652n;
                    this.downstream.onNext(unicastProcessorM138652n);
                    if (jRequested != Long.MAX_VALUE) {
                        produced(1L);
                    }
                    if (this.f130532e) {
                        this.f130540m.get().dispose();
                        AbstractC34354h0.c cVar = this.f130534g;
                        RunnableC42236a runnableC42236a = new RunnableC42236a(this.f130536i, this);
                        long j12 = this.f130528a;
                        this.f130540m.replace(cVar.schedulePeriodically(runnableC42236a, j12, j12, this.f130529b));
                    }
                } else {
                    this.f130535h = j11;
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

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            InterfaceC34340b interfaceC34340bMo137968h;
            if (SubscriptionHelper.validate(this.f130537j, subscription)) {
                this.f130537j = subscription;
                Subscriber<? super V> subscriber = this.downstream;
                subscriber.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.f130531d);
                this.f130538k = unicastProcessorM138652n;
                long jRequested = requested();
                if (jRequested == 0) {
                    this.cancelled = true;
                    subscription.cancel();
                    subscriber.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                    return;
                }
                subscriber.onNext(unicastProcessorM138652n);
                if (jRequested != Long.MAX_VALUE) {
                    produced(1L);
                }
                RunnableC42236a runnableC42236a = new RunnableC42236a(this.f130536i, this);
                if (this.f130532e) {
                    AbstractC34354h0.c cVar = this.f130534g;
                    long j11 = this.f130528a;
                    interfaceC34340bMo137968h = cVar.schedulePeriodically(runnableC42236a, j11, j11, this.f130529b);
                } else {
                    AbstractC34354h0 abstractC34354h0 = this.f130530c;
                    long j12 = this.f130528a;
                    interfaceC34340bMo137968h = abstractC34354h0.mo137968h(runnableC42236a, j12, j12, this.f130529b);
                }
                if (this.f130540m.replace(interfaceC34340bMo137968h)) {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.k1$b */
    public static final class b<T> extends AbstractC34799h<T, Object, AbstractC34821j<T>> implements InterfaceC34831o<T>, Subscription, Runnable {
        static final Object NEXT = new Object();
        final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AbstractC34354h0 scheduler;
        volatile boolean terminated;
        final SequentialDisposable timer;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;
        UnicastProcessor<T> window;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        public b(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
            super(subscriber, new MpscLinkedQueue());
            this.timer = new SequentialDisposable();
            this.timespan = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
            this.bufferSize = i11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            r10.timer.dispose();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r10.window = null;
            r0.clear();
            r0 = r10.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.processors.UnicastProcessor<T>] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            InterfaceC40191o interfaceC40191o = this.queue;
            Subscriber<? super V> subscriber = this.downstream;
            UnicastProcessor<T> unicastProcessor = this.window;
            int iLeave = 1;
            while (true) {
                boolean z11 = this.terminated;
                boolean z12 = this.done;
                Object objPoll = interfaceC40191o.poll();
                if (z12 && (objPoll == null || objPoll == NEXT)) {
                    break;
                }
                if (objPoll == null) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll == NEXT) {
                    unicastProcessor.onComplete();
                    if (z11) {
                        this.upstream.cancel();
                    } else {
                        unicastProcessor = (UnicastProcessor<T>) UnicastProcessor.m138652n(this.bufferSize);
                        this.window = unicastProcessor;
                        long jRequested = requested();
                        if (jRequested == 0) {
                            this.window = null;
                            this.queue.clear();
                            this.upstream.cancel();
                            subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                            this.timer.dispose();
                            return;
                        }
                        subscriber.onNext(unicastProcessor);
                        if (jRequested != Long.MAX_VALUE) {
                            produced(1L);
                        }
                    }
                } else {
                    unicastProcessor.onNext(NotificationLite.getValue(objPoll));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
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

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.window = UnicastProcessor.m138652n(this.bufferSize);
                Subscriber<? super V> subscriber = this.downstream;
                subscriber.onSubscribe(this);
                long jRequested = requested();
                if (jRequested == 0) {
                    this.cancelled = true;
                    subscription.cancel();
                    subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                    return;
                }
                subscriber.onNext(this.window);
                if (jRequested != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (!this.cancelled) {
                    SequentialDisposable sequentialDisposable = this.timer;
                    AbstractC34354h0 abstractC34354h0 = this.scheduler;
                    long j11 = this.timespan;
                    if (sequentialDisposable.replace(abstractC34354h0.mo137968h(this, j11, j11, this.unit))) {
                        subscription.request(Long.MAX_VALUE);
                    }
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
    /* renamed from: io.reactivex.internal.operators.flowable.k1$c */
    public static final class c<T> extends AbstractC34799h<T, Object, AbstractC34821j<T>> implements Subscription, Runnable {
        final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        volatile boolean terminated;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Subscription upstream;
        final List<UnicastProcessor<T>> windows;
        final AbstractC34354h0.c worker;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.k1$c$a */
        public final class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            private final UnicastProcessor<T> processor;

            public a(UnicastProcessor<T> unicastProcessor) {
                this.processor = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.complete(this.processor);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onComplete();
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.flowable.k1$c$b */
        public static final class b<T> {

            /* renamed from: a */
            public final UnicastProcessor<T> f130541a;

            /* renamed from: b */
            public final boolean f130542b;

            public b(UnicastProcessor<T> unicastProcessor, boolean z11) {
                this.f130541a = unicastProcessor;
                this.f130542b = z11;
            }
        }

        public c(Subscriber<? super AbstractC34821j<T>> subscriber, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0.c cVar, int i11) {
            super(subscriber, new MpscLinkedQueue());
            this.timespan = j11;
            this.timeskip = j12;
            this.unit = timeUnit;
            this.worker = cVar;
            this.bufferSize = i11;
            this.windows = new LinkedList();
        }

        public void complete(UnicastProcessor<T> unicastProcessor) {
            this.queue.offer(new b(unicastProcessor, false));
            if (enter()) {
                drainLoop();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() {
            InterfaceC40191o interfaceC40191o = this.queue;
            Subscriber<? super V> subscriber = this.downstream;
            List<UnicastProcessor<T>> list = this.windows;
            int iLeave = 1;
            while (!this.terminated) {
                boolean z11 = this.done;
                Object objPoll = interfaceC40191o.poll();
                boolean z12 = objPoll == null;
                boolean z13 = objPoll instanceof b;
                if (z11 && (z12 || z13)) {
                    interfaceC40191o.clear();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        Iterator<UnicastProcessor<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th2);
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it2 = list.iterator();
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
                    if (!bVar.f130542b) {
                        list.remove(bVar.f130541a);
                        bVar.f130541a.onComplete();
                        if (list.isEmpty() && this.cancelled) {
                            this.terminated = true;
                        }
                    } else if (!this.cancelled) {
                        long jRequested = requested();
                        if (jRequested != 0) {
                            UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.bufferSize);
                            list.add(unicastProcessorM138652n);
                            subscriber.onNext(unicastProcessorM138652n);
                            if (jRequested != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            this.worker.schedule(new a(unicastProcessorM138652n), this.timespan, this.unit);
                        } else {
                            subscriber.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<UnicastProcessor<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.upstream.cancel();
            interfaceC40191o.clear();
            list.clear();
            this.worker.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                if (!this.cancelled) {
                    long jRequested = requested();
                    if (jRequested == 0) {
                        subscription.cancel();
                        this.downstream.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                        return;
                    }
                    UnicastProcessor<T> unicastProcessorM138652n = UnicastProcessor.m138652n(this.bufferSize);
                    this.windows.add(unicastProcessorM138652n);
                    this.downstream.onNext(unicastProcessorM138652n);
                    if (jRequested != Long.MAX_VALUE) {
                        produced(1L);
                    }
                    this.worker.schedule(new a(unicastProcessorM138652n), this.timespan, this.unit);
                    AbstractC34354h0.c cVar = this.worker;
                    long j11 = this.timeskip;
                    cVar.schedulePeriodically(this, j11, j11, this.unit);
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (fastEnter()) {
                Iterator<UnicastProcessor<T>> it = this.windows.iterator();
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

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            requested(j11);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            b bVar = new b(UnicastProcessor.m138652n(this.bufferSize), true);
            if (!this.cancelled) {
                this.queue.offer(bVar);
            }
            if (enter()) {
                drainLoop();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC34821j<T>> subscriber) {
        C34875e c34875e = new C34875e(subscriber);
        long j11 = this.f130521b;
        long j12 = this.f130522c;
        if (j11 != j12) {
            this.f130373a.subscribe((InterfaceC34831o) new c(c34875e, j11, j12, this.f130523d, this.f130524e.mo137964d(), this.f130526g));
            return;
        }
        long j13 = this.f130525f;
        if (j13 == Long.MAX_VALUE) {
            this.f130373a.subscribe((InterfaceC34831o) new b(c34875e, this.f130521b, this.f130523d, this.f130524e, this.f130526g));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new a(c34875e, j11, this.f130523d, this.f130524e, this.f130526g, j13, this.f130527h));
        }
    }

    public C34520k1(AbstractC34821j<T> abstractC34821j, long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j13, int i11, boolean z11) {
        super(abstractC34821j);
        this.f130521b = j11;
        this.f130522c = j12;
        this.f130523d = timeUnit;
        this.f130524e = abstractC34354h0;
        this.f130525f = j13;
        this.f130526g = i11;
        this.f130527h = z11;
    }
}
