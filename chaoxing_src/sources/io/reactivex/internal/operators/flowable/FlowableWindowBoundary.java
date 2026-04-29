package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.AbstractC34872b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableWindowBoundary<T, B> extends AbstractC34488a<T, AbstractC34821j<T>> {

    /* renamed from: b */
    public final Publisher<B> f130352b;

    /* renamed from: c */
    public final int f130353c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        static final Object NEXT_WINDOW = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final int capacityHint;
        volatile boolean done;
        final Subscriber<? super AbstractC34821j<T>> downstream;
        long emitted;
        UnicastProcessor<T> window;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final C34484a<T, B> boundarySubscriber = new C34484a<>(this);
        final AtomicReference<Subscription> upstream = new AtomicReference<>();
        final AtomicInteger windows = new AtomicInteger(1);
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();

        public WindowBoundaryMainSubscriber(Subscriber<? super AbstractC34821j<T>> subscriber, int i11) {
            this.downstream = subscriber;
            this.capacityHint = i11;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                this.boundarySubscriber.dispose();
                if (this.windows.decrementAndGet() == 0) {
                    SubscriptionHelper.cancel(this.upstream);
                }
            }
        }

        public void innerComplete() {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            drain();
        }

        public void innerError(Throwable th2) {
            SubscriptionHelper.cancel(this.upstream);
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        public void innerNext() {
            this.queue.offer(NEXT_WINDOW);
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.boundarySubscriber.dispose();
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.boundarySubscriber.dispose();
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this.upstream, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            C34806b.m138454a(this.requested, j11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                Subscriber<? super AbstractC34821j<T>> subscriber = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                long j11 = this.emitted;
                int iAddAndGet = 1;
                while (this.windows.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.window;
                    boolean z12 = this.done;
                    if (z12 && atomicThrowable.get() != null) {
                        mpscLinkedQueue.clear();
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (unicastProcessor != 0) {
                            this.window = null;
                            unicastProcessor.onError(thTerminate);
                        }
                        subscriber.onError(thTerminate);
                        return;
                    }
                    Object objPoll = mpscLinkedQueue.poll();
                    if (objPoll == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        Throwable thTerminate2 = atomicThrowable.terminate();
                        if (thTerminate2 == null) {
                            if (unicastProcessor != 0) {
                                this.window = null;
                                unicastProcessor.onComplete();
                            }
                            subscriber.onComplete();
                            return;
                        }
                        if (unicastProcessor != 0) {
                            this.window = null;
                            unicastProcessor.onError(thTerminate2);
                        }
                        subscriber.onError(thTerminate2);
                        return;
                    }
                    if (z11) {
                        this.emitted = j11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (objPoll != NEXT_WINDOW) {
                        unicastProcessor.onNext(objPoll);
                    } else {
                        if (unicastProcessor != 0) {
                            this.window = null;
                            unicastProcessor.onComplete();
                        }
                        if (!this.stopWindows.get()) {
                            UnicastProcessor<T> unicastProcessorM138653o = UnicastProcessor.m138653o(this.capacityHint, this);
                            this.window = unicastProcessorM138653o;
                            this.windows.getAndIncrement();
                            if (j11 != this.requested.get()) {
                                j11++;
                                subscriber.onNext(unicastProcessorM138653o);
                            } else {
                                SubscriptionHelper.cancel(this.upstream);
                                this.boundarySubscriber.dispose();
                                atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                this.done = true;
                            }
                        }
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.windows.decrementAndGet() == 0) {
                SubscriptionHelper.cancel(this.upstream);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWindowBoundary$a */
    public static final class C34484a<T, B> extends AbstractC34872b<B> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, B> f130354b;

        /* renamed from: c */
        public boolean f130355c;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130355c) {
                return;
            }
            this.f130355c = true;
            this.f130354b.innerComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130355c) {
                C41128a.m166350Y(th2);
            } else {
                this.f130355c = true;
                this.f130354b.innerError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b11) {
            if (this.f130355c) {
                return;
            }
            this.f130354b.innerNext();
        }

        public C34484a(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f130354b = windowBoundaryMainSubscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC34821j<T>> subscriber) {
        WindowBoundaryMainSubscriber windowBoundaryMainSubscriber = new WindowBoundaryMainSubscriber(subscriber, this.f130353c);
        subscriber.onSubscribe(windowBoundaryMainSubscriber);
        windowBoundaryMainSubscriber.innerNext();
        this.f130352b.subscribe(windowBoundaryMainSubscriber.boundarySubscriber);
        this.f130373a.subscribe((InterfaceC34831o) windowBoundaryMainSubscriber);
    }

    public FlowableWindowBoundary(AbstractC34821j<T> abstractC34821j, Publisher<B> publisher, int i11) {
        super(abstractC34821j);
        this.f130352b = publisher;
        this.f130353c = i11;
    }
}
