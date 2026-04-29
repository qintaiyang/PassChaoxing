package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableOnErrorReturn<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends T> f130213b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
        private static final long serialVersionUID = -3740826063558713822L;
        final InterfaceC39440o<? super Throwable, ? extends T> valueSupplier;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            try {
                complete(C34394a.m138170g(this.valueSupplier.apply(th2), "The valueSupplier returned a null value"));
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(t11);
        }

        public OnErrorReturnSubscriber(Subscriber<? super T> subscriber, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
            super(subscriber);
            this.valueSupplier = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new OnErrorReturnSubscriber(subscriber, this.f130213b));
    }

    public FlowableOnErrorReturn(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        super(abstractC34821j);
        this.f130213b = interfaceC39440o;
    }
}
