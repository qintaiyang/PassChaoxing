package p336rx.internal.producers;

import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleDelayedProducer<T> extends AtomicInteger implements InterfaceC6888g {
    static final int HAS_REQUEST_HAS_VALUE = 3;
    static final int HAS_REQUEST_NO_VALUE = 2;
    static final int NO_REQUEST_HAS_VALUE = 1;
    static final int NO_REQUEST_NO_VALUE = 0;
    private static final long serialVersionUID = -2873467947112093874L;
    final AbstractC7140l<? super T> child;
    T value;

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j9 == 0) {
            return;
        }
        do {
            int i9 = get();
            if (i9 != 0) {
                if (i9 == 1 && compareAndSet(1, 3)) {
                    emit(this.child, this.value);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 2));
    }

    public SingleDelayedProducer(AbstractC7140l<? super T> abstractC7140l) {
        this.child = abstractC7140l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void emit(AbstractC7140l<? super T> abstractC7140l, T t9) {
        if (!abstractC7140l.isUnsubscribed()) {
            try {
                abstractC7140l.onNext(t9);
                if (abstractC7140l.isUnsubscribed()) {
                    return;
                }
                abstractC7140l.onCompleted();
            } catch (Throwable th) {
                C6847a.m22958g(th, abstractC7140l, t9);
            }
        }
    }

    public void setValue(T t9) {
        do {
            int i9 = get();
            if (i9 == 0) {
                this.value = t9;
            } else {
                if (i9 == 2 && compareAndSet(2, 3)) {
                    emit(this.child, t9);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 1));
    }
}
