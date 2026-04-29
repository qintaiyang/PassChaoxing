package io.reactivex.internal.subscriptions;

import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {
    static final int CANCELLED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int HAS_REQUEST_HAS_VALUE = 3;
    static final int HAS_REQUEST_NO_VALUE = 2;
    static final int NO_REQUEST_HAS_VALUE = 1;
    static final int NO_REQUEST_NO_VALUE = 0;
    private static final long serialVersionUID = -2151279923272604993L;
    protected final Subscriber<? super T> downstream;
    protected T value;

    public void cancel() {
        set(4);
        this.value = null;
    }

    @Override // t40.InterfaceC40187k
    public final int requestFusion(int i11) {
        if ((i11 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryCancel() {
        return getAndSet(4) != 4;
    }

    @Override // t40.InterfaceC40191o
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public DeferredScalarSubscription(Subscriber<? super T> subscriber) {
        this.downstream = subscriber;
    }

    public final void complete(T t11) {
        int i11 = get();
        while (i11 != 8) {
            if ((i11 & (-3)) == 0) {
                if (i11 == 2) {
                    lazySet(3);
                    Subscriber<? super T> subscriber = this.downstream;
                    subscriber.onNext(t11);
                    if (get() != 4) {
                        subscriber.onComplete();
                        return;
                    }
                    return;
                }
                this.value = t11;
                if (compareAndSet(0, 1)) {
                    return;
                }
                i11 = get();
                if (i11 == 4) {
                    this.value = null;
                    return;
                }
            } else {
                return;
            }
        }
        this.value = t11;
        lazySet(16);
        Subscriber<? super T> subscriber2 = this.downstream;
        subscriber2.onNext(t11);
        if (get() != 4) {
            subscriber2.onComplete();
        }
    }

    public final boolean isCancelled() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // t40.InterfaceC40191o
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // t40.InterfaceC40191o
    @InterfaceC38910f
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t11 = this.value;
        this.value = null;
        return t11;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j11) {
        T t11;
        if (SubscriptionHelper.validate(j11)) {
            do {
                int i11 = get();
                if ((i11 & (-2)) == 0) {
                    if (i11 == 1) {
                        if (compareAndSet(1, 3) && (t11 = this.value) != null) {
                            this.value = null;
                            Subscriber<? super T> subscriber = this.downstream;
                            subscriber.onNext(t11);
                            if (get() != 4) {
                                subscriber.onComplete();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
