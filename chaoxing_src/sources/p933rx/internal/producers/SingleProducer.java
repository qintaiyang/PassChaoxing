package p933rx.internal.producers;

import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39923l;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleProducer<T> extends AtomicBoolean implements InterfaceC39671g {
    private static final long serialVersionUID = -3353584923995471404L;
    final AbstractC39923l<? super T> child;
    final T value;

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j11 != 0 && compareAndSet(false, true)) {
            AbstractC39923l<? super T> abstractC39923l = this.child;
            if (abstractC39923l.isUnsubscribed()) {
                return;
            }
            T t11 = this.value;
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

    public SingleProducer(AbstractC39923l<? super T> abstractC39923l, T t11) {
        this.child = abstractC39923l;
        this.value = t11;
    }
}
