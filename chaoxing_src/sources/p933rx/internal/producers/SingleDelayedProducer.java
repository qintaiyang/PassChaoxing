package p933rx.internal.producers;

import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleDelayedProducer<T> extends AtomicInteger implements InterfaceC39671g {
    static final int HAS_REQUEST_HAS_VALUE = 3;
    static final int HAS_REQUEST_NO_VALUE = 2;
    static final int NO_REQUEST_HAS_VALUE = 1;
    static final int NO_REQUEST_NO_VALUE = 0;
    private static final long serialVersionUID = -2873467947112093874L;
    final AbstractC39923l<? super T> child;
    T value;

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j11 == 0) {
            return;
        }
        do {
            int i11 = get();
            if (i11 != 0) {
                if (i11 == 1 && compareAndSet(1, 3)) {
                    emit(this.child, this.value);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 2));
    }

    public SingleDelayedProducer(AbstractC39923l<? super T> abstractC39923l) {
        this.child = abstractC39923l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void emit(AbstractC39923l<? super T> abstractC39923l, T t11) {
        if (!abstractC39923l.isUnsubscribed()) {
            try {
                abstractC39923l.onNext(t11);
                if (abstractC39923l.isUnsubscribed()) {
                    return;
                }
                abstractC39923l.onCompleted();
            } catch (Throwable th2) {
                C39630a.m161404g(th2, abstractC39923l, t11);
            }
        }
    }

    public void setValue(T t11) {
        do {
            int i11 = get();
            if (i11 == 0) {
                this.value = t11;
            } else {
                if (i11 == 2 && compareAndSet(2, 3)) {
                    emit(this.child, t11);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 1));
    }
}
