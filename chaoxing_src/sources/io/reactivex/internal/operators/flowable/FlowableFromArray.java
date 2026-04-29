package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableFromArray<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final T[] f130147a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final InterfaceC40177a<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        public void fastPath() {
            T[] tArr = this.array;
            int length = tArr.length;
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            for (int i11 = this.index; i11 != length; i11++) {
                if (this.cancelled) {
                    return;
                }
                T t11 = tArr[i11];
                if (t11 == null) {
                    interfaceC40177a.onError(new NullPointerException("The element at index " + i11 + " is null"));
                    return;
                }
                interfaceC40177a.tryOnNext(t11);
            }
            if (this.cancelled) {
                return;
            }
            interfaceC40177a.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
        
            r10.index = r2;
            r11 = addAndGet(-r6);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            T[] tArr = this.array;
            int length = tArr.length;
            int i11 = this.index;
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11 || i11 == length) {
                        if (i11 == length) {
                            if (this.cancelled) {
                                return;
                            }
                            interfaceC40177a.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j12 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        T t11 = tArr[i11];
                        if (t11 == null) {
                            interfaceC40177a.onError(new NullPointerException("The element at index " + i11 + " is null"));
                            return;
                        }
                        if (interfaceC40177a.tryOnNext(t11)) {
                            j12++;
                        }
                        i11++;
                    }
                }
            } while (j11 != 0);
        }

        public ArrayConditionalSubscription(InterfaceC40177a<? super T> interfaceC40177a, T[] tArr) {
            super(tArr);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ArraySubscription<T> extends BaseArraySubscription<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        public void fastPath() {
            T[] tArr = this.array;
            int length = tArr.length;
            Subscriber<? super T> subscriber = this.downstream;
            for (int i11 = this.index; i11 != length; i11++) {
                if (this.cancelled) {
                    return;
                }
                T t11 = tArr[i11];
                if (t11 == null) {
                    subscriber.onError(new NullPointerException("The element at index " + i11 + " is null"));
                    return;
                }
                subscriber.onNext(t11);
            }
            if (this.cancelled) {
                return;
            }
            subscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
        
            r10.index = r2;
            r11 = addAndGet(-r6);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            T[] tArr = this.array;
            int length = tArr.length;
            int i11 = this.index;
            Subscriber<? super T> subscriber = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11 || i11 == length) {
                        if (i11 == length) {
                            if (this.cancelled) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j12 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        T t11 = tArr[i11];
                        if (t11 == null) {
                            subscriber.onError(new NullPointerException("The element at index " + i11 + " is null"));
                            return;
                        }
                        subscriber.onNext(t11);
                        j12++;
                        i11++;
                    }
                }
            } while (j11 != 0);
        }

        public ArraySubscription(Subscriber<? super T> subscriber, T[] tArr) {
            super(tArr);
            this.downstream = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        final T[] array;
        volatile boolean cancelled;
        int index;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        public abstract void fastPath();

        public abstract void slowPath(long j11);

        @Override // t40.InterfaceC40191o
        public final void clear() {
            this.index = this.array.length;
        }

        @Override // t40.InterfaceC40191o
        public final boolean isEmpty() {
            return this.index == this.array.length;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public final T poll() {
            int i11 = this.index;
            T[] tArr = this.array;
            if (i11 == tArr.length) {
                return null;
            }
            this.index = i11 + 1;
            return (T) C34394a.m138170g(tArr[i11], "array element is null");
        }

        @Override // t40.InterfaceC40187k
        public final int requestFusion(int i11) {
            return i11 & 1;
        }

        public BaseArraySubscription(T[] tArr) {
            this.array = tArr;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            if (SubscriptionHelper.validate(j11) && C34806b.m138454a(this, j11) == 0) {
                if (j11 == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j11);
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            subscriber.onSubscribe(new ArrayConditionalSubscription((InterfaceC40177a) subscriber, this.f130147a));
        } else {
            subscriber.onSubscribe(new ArraySubscription(subscriber, this.f130147a));
        }
    }

    public FlowableFromArray(T[] tArr) {
        this.f130147a = tArr;
    }
}
