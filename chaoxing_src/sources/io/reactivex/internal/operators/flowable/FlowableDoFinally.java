package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import r40.InterfaceC39426a;
import t40.InterfaceC40177a;
import t40.InterfaceC40188l;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableDoFinally<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39426a f130121b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC40177a<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final InterfaceC40177a<? super T> downstream;
        final InterfaceC39426a onFinally;

        /* renamed from: qs */
        InterfaceC40188l<T> f130122qs;
        boolean syncFused;
        Subscription upstream;

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            runFinally();
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f130122qs.clear();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f130122qs.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    this.f130122qs = (InterfaceC40188l) subscription;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.f130122qs.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.upstream.request(j11);
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            InterfaceC40188l<T> interfaceC40188l = this.f130122qs;
            if (interfaceC40188l == null || (i11 & 4) != 0) {
                return 0;
            }
            int iRequestFusion = interfaceC40188l.requestFusion(i11);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            return this.downstream.tryOnNext(t11);
        }

        public DoFinallyConditionalSubscriber(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39426a interfaceC39426a) {
            this.downstream = interfaceC40177a;
            this.onFinally = interfaceC39426a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final Subscriber<? super T> downstream;
        final InterfaceC39426a onFinally;

        /* renamed from: qs */
        InterfaceC40188l<T> f130123qs;
        boolean syncFused;
        Subscription upstream;

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            runFinally();
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f130123qs.clear();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f130123qs.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    this.f130123qs = (InterfaceC40188l) subscription;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.f130123qs.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.upstream.request(j11);
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            InterfaceC40188l<T> interfaceC40188l = this.f130123qs;
            if (interfaceC40188l == null || (i11 & 4) != 0) {
                return 0;
            }
            int iRequestFusion = interfaceC40188l.requestFusion(i11);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        public DoFinallySubscriber(Subscriber<? super T> subscriber, InterfaceC39426a interfaceC39426a) {
            this.downstream = subscriber;
            this.onFinally = interfaceC39426a;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new DoFinallyConditionalSubscriber((InterfaceC40177a) subscriber, this.f130121b));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new DoFinallySubscriber(subscriber, this.f130121b));
        }
    }

    public FlowableDoFinally(AbstractC34821j<T> abstractC34821j, InterfaceC39426a interfaceC39426a) {
        super(abstractC34821j);
        this.f130121b = interfaceC39426a;
    }
}
