package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import org.reactivestreams.Subscriber;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableMaterialize<T> extends AbstractC34488a<T, C34881y<T>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, C34881y<T>> {
        private static final long serialVersionUID = -3740826063558713822L;

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        public void onDrop(C34881y<T> c34881y) {
            if (c34881y.m138804g()) {
                C41128a.m166350Y(c34881y.m138801d());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(C34881y.m138800c(t11));
        }

        public MaterializeSubscriber(Subscriber<? super C34881y<T>> subscriber) {
            super(subscriber);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            complete(C34881y.m138798a());
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            complete(C34881y.m138799b(th2));
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super C34881y<T>> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new MaterializeSubscriber(subscriber));
    }

    public FlowableMaterialize(AbstractC34821j<T> abstractC34821j) {
        super(abstractC34821j);
    }
}
