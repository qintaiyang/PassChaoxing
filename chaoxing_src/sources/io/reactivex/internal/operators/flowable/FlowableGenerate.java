package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34355i;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableGenerate<T, S> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Callable<S> f130150a;

    /* renamed from: b */
    public final InterfaceC39428c<S, InterfaceC34355i<T>, S> f130151b;

    /* renamed from: c */
    public final InterfaceC39432g<? super S> f130152c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GeneratorSubscription<T, S> extends AtomicLong implements InterfaceC34355i<T>, Subscription {
        private static final long serialVersionUID = 7565982551505011832L;
        volatile boolean cancelled;
        final InterfaceC39432g<? super S> disposeState;
        final Subscriber<? super T> downstream;
        final InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> generator;
        boolean hasNext;
        S state;
        boolean terminate;

        private void dispose(S s11) {
            try {
                this.disposeState.accept(s11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (C34806b.m138454a(this, 1L) == 0) {
                S s11 = this.state;
                this.state = null;
                dispose(s11);
            }
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onComplete() {
            if (this.terminate) {
                return;
            }
            this.terminate = true;
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onError(Throwable th2) {
            if (this.terminate) {
                C41128a.m166350Y(th2);
                return;
            }
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.terminate = true;
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34355i
        public void onNext(T t11) {
            if (this.terminate) {
                return;
            }
            if (this.hasNext) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t11 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.hasNext = true;
                this.downstream.onNext(t11);
            }
        }

        public GeneratorSubscription(Subscriber<? super T> subscriber, InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g, S s11) {
            this.downstream = subscriber;
            this.generator = interfaceC39428c;
            this.disposeState = interfaceC39432g;
            this.state = s11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        
            r9.state = r0;
            r10 = addAndGet(-r4);
         */
        @Override // org.reactivestreams.Subscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11) && C34806b.m138454a(this, j11) == 0) {
                S sApply = this.state;
                InterfaceC39428c<S, ? super InterfaceC34355i<T>, S> interfaceC39428c = this.generator;
                do {
                    long j12 = 0;
                    while (true) {
                        if (j12 != j11) {
                            if (this.cancelled) {
                                this.state = null;
                                dispose(sApply);
                                return;
                            }
                            this.hasNext = false;
                            try {
                                sApply = interfaceC39428c.apply(sApply, this);
                                if (this.terminate) {
                                    this.cancelled = true;
                                    this.state = null;
                                    dispose(sApply);
                                    return;
                                }
                                j12++;
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                this.cancelled = true;
                                this.state = null;
                                onError(th2);
                                dispose(sApply);
                                return;
                            }
                        } else {
                            j11 = get();
                            if (j12 == j11) {
                                break;
                            }
                        }
                    }
                } while (j11 != 0);
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            subscriber.onSubscribe(new GeneratorSubscription(subscriber, this.f130151b, this.f130152c, this.f130150a.call()));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowableGenerate(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g) {
        this.f130150a = callable;
        this.f130151b = interfaceC39428c;
        this.f130152c = interfaceC39432g;
    }
}
