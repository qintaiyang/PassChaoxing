package io.reactivex.internal.operators.parallel;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelReduceFull<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final AbstractC40645a<? extends T> f131648a;

    /* renamed from: b */
    public final InterfaceC39428c<T, T, T> f131649b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        boolean done;
        final ParallelReduceFullMainSubscriber<T> parent;
        final InterfaceC39428c<T, T, T> reducer;
        T value;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.innerComplete(this.value);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                this.parent.innerError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            T t12 = this.value;
            if (t12 == null) {
                this.value = t11;
                return;
            }
            try {
                this.value = (T) C34394a.m138170g(this.reducer.apply(t12, t11), "The reducer returned a null value");
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                get().cancel();
                onError(th2);
            }
        }

        public ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> parallelReduceFullMainSubscriber, InterfaceC39428c<T, T, T> interfaceC39428c) {
            this.parent = parallelReduceFullMainSubscriber;
            this.reducer = interfaceC39428c;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = -5370107872170712765L;
        final AtomicReference<SlotPair<T>> current;
        final AtomicReference<Throwable> error;
        final InterfaceC39428c<T, T, T> reducer;
        final AtomicInteger remaining;
        final ParallelReduceFullInnerSubscriber<T>[] subscribers;

        public SlotPair<T> addValue(T t11) {
            SlotPair<T> slotPair;
            int iTryAcquireSlot;
            while (true) {
                slotPair = this.current.get();
                if (slotPair == null) {
                    slotPair = new SlotPair<>();
                    if (!C0959k.m1530a(this.current, null, slotPair)) {
                        continue;
                    }
                }
                iTryAcquireSlot = slotPair.tryAcquireSlot();
                if (iTryAcquireSlot >= 0) {
                    break;
                }
                C0959k.m1530a(this.current, slotPair, null);
            }
            if (iTryAcquireSlot == 0) {
                slotPair.first = t11;
            } else {
                slotPair.second = t11;
            }
            if (!slotPair.releaseSlot()) {
                return null;
            }
            C0959k.m1530a(this.current, slotPair, null);
            return slotPair;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            for (ParallelReduceFullInnerSubscriber<T> parallelReduceFullInnerSubscriber : this.subscribers) {
                parallelReduceFullInnerSubscriber.cancel();
            }
        }

        public void innerComplete(T t11) {
            if (t11 != null) {
                while (true) {
                    SlotPair<T> slotPairAddValue = addValue(t11);
                    if (slotPairAddValue == null) {
                        break;
                    }
                    try {
                        t11 = (T) C34394a.m138170g(this.reducer.apply(slotPairAddValue.first, slotPairAddValue.second), "The reducer returned a null value");
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        innerError(th2);
                        return;
                    }
                }
            }
            if (this.remaining.decrementAndGet() == 0) {
                SlotPair<T> slotPair = this.current.get();
                this.current.lazySet(null);
                if (slotPair != null) {
                    complete(slotPair.first);
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        public void innerError(Throwable th2) {
            if (C0959k.m1530a(this.error, null, th2)) {
                cancel();
                this.downstream.onError(th2);
            } else if (th2 != this.error.get()) {
                C41128a.m166350Y(th2);
            }
        }

        public ParallelReduceFullMainSubscriber(Subscriber<? super T> subscriber, int i11, InterfaceC39428c<T, T, T> interfaceC39428c) {
            super(subscriber);
            this.current = new AtomicReference<>();
            this.remaining = new AtomicInteger();
            this.error = new AtomicReference<>();
            ParallelReduceFullInnerSubscriber<T>[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                parallelReduceFullInnerSubscriberArr[i12] = new ParallelReduceFullInnerSubscriber<>(this, interfaceC39428c);
            }
            this.subscribers = parallelReduceFullInnerSubscriberArr;
            this.reducer = interfaceC39428c;
            this.remaining.lazySet(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SlotPair<T> extends AtomicInteger {
        private static final long serialVersionUID = 473971317683868662L;
        T first;
        final AtomicInteger releaseIndex = new AtomicInteger();
        T second;

        public boolean releaseSlot() {
            return this.releaseIndex.incrementAndGet() == 2;
        }

        public int tryAcquireSlot() {
            int i11;
            do {
                i11 = get();
                if (i11 >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i11, i11 + 1));
            return i11;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(subscriber, this.f131648a.mo138371F(), this.f131649b);
        subscriber.onSubscribe(parallelReduceFullMainSubscriber);
        this.f131648a.mo138372Q(parallelReduceFullMainSubscriber.subscribers);
    }

    public ParallelReduceFull(AbstractC40645a<? extends T> abstractC40645a, InterfaceC39428c<T, T, T> interfaceC39428c) {
        this.f131648a = abstractC40645a;
        this.f131649b = interfaceC39428c;
    }
}
