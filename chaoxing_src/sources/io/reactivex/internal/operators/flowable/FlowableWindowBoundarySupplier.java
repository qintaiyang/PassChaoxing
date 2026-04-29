package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.AbstractC34872b;
import java.util.concurrent.Callable;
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
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractC34488a<T, AbstractC34821j<T>> {

    /* renamed from: b */
    public final Callable<? extends Publisher<B>> f130356b;

    /* renamed from: c */
    public final int f130357c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements InterfaceC34831o<T>, Subscription, Runnable {
        static final C34485a<Object, Object> BOUNDARY_DISPOSED = new C34485a<>(null);
        static final Object NEXT_WINDOW = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final int capacityHint;
        volatile boolean done;
        final Subscriber<? super AbstractC34821j<T>> downstream;
        long emitted;
        final Callable<? extends Publisher<B>> other;
        Subscription upstream;
        UnicastProcessor<T> window;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final AtomicReference<C34485a<T, B>> boundarySubscriber = new AtomicReference<>();
        final AtomicInteger windows = new AtomicInteger(1);
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();

        public WindowBoundaryMainSubscriber(Subscriber<? super AbstractC34821j<T>> subscriber, int i11, Callable<? extends Publisher<B>> callable) {
            this.downstream = subscriber;
            this.capacityHint = i11;
            this.other = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                disposeBoundary();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        public void disposeBoundary() {
            AtomicReference<C34485a<T, B>> atomicReference = this.boundarySubscriber;
            C34485a<Object, Object> c34485a = BOUNDARY_DISPOSED;
            InterfaceC34340b interfaceC34340b = (InterfaceC34340b) atomicReference.getAndSet(c34485a);
            if (interfaceC34340b == null || interfaceC34340b == c34485a) {
                return;
            }
            interfaceC34340b.dispose();
        }

        public void innerComplete() {
            this.upstream.cancel();
            this.done = true;
            drain();
        }

        public void innerError(Throwable th2) {
            this.upstream.cancel();
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        public void innerNext(C34485a<T, B> c34485a) {
            C0959k.m1530a(this.boundarySubscriber, c34485a, null);
            this.queue.offer(NEXT_WINDOW);
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.queue.offer(t11);
            drain();
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                this.queue.offer(NEXT_WINDOW);
                drain();
                subscription.request(Long.MAX_VALUE);
            }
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
                            if (j11 != this.requested.get()) {
                                UnicastProcessor<T> unicastProcessorM138653o = UnicastProcessor.m138653o(this.capacityHint, this);
                                this.window = unicastProcessorM138653o;
                                this.windows.getAndIncrement();
                                try {
                                    Publisher publisher = (Publisher) C34394a.m138170g(this.other.call(), "The other Callable returned a null Publisher");
                                    C34485a c34485a = new C34485a(this);
                                    if (C0959k.m1530a(this.boundarySubscriber, null, c34485a)) {
                                        publisher.subscribe(c34485a);
                                        j11++;
                                        subscriber.onNext(unicastProcessorM138653o);
                                    }
                                } catch (Throwable th2) {
                                    C34348a.m137958b(th2);
                                    atomicThrowable.addThrowable(th2);
                                    this.done = true;
                                }
                            } else {
                                this.upstream.cancel();
                                disposeBoundary();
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

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            disposeBoundary();
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            disposeBoundary();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier$a */
    public static final class C34485a<T, B> extends AbstractC34872b<B> {

        /* renamed from: b */
        public final WindowBoundaryMainSubscriber<T, B> f130358b;

        /* renamed from: c */
        public boolean f130359c;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130359c) {
                return;
            }
            this.f130359c = true;
            this.f130358b.innerComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130359c) {
                C41128a.m166350Y(th2);
            } else {
                this.f130359c = true;
                this.f130358b.innerError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(B b11) {
            if (this.f130359c) {
                return;
            }
            this.f130359c = true;
            dispose();
            this.f130358b.innerNext(this);
        }

        public C34485a(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f130358b = windowBoundaryMainSubscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super AbstractC34821j<T>> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new WindowBoundaryMainSubscriber(subscriber, this.f130357c, this.f130356b));
    }

    public FlowableWindowBoundarySupplier(AbstractC34821j<T> abstractC34821j, Callable<? extends Publisher<B>> callable, int i11) {
        super(abstractC34821j);
        this.f130356b = callable;
        this.f130357c = i11;
    }
}
