package p336rx.internal.producers;

import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7140l;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleProducer<T> extends AtomicBoolean implements InterfaceC6888g {
    private static final long serialVersionUID = -3353584923995471404L;
    final AbstractC7140l<? super T> child;
    final T value;

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j9 != 0 && compareAndSet(false, true)) {
            AbstractC7140l<? super T> abstractC7140l = this.child;
            if (abstractC7140l.isUnsubscribed()) {
                return;
            }
            T t9 = this.value;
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

    public SingleProducer(AbstractC7140l<? super T> abstractC7140l, T t9) {
        this.child = abstractC7140l;
        this.value = t9;
    }
}
