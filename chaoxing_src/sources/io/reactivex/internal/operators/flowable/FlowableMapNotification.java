package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableMapNotification<T, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends R> f130193b;

    /* renamed from: c */
    public final InterfaceC39440o<? super Throwable, ? extends R> f130194c;

    /* renamed from: d */
    public final Callable<? extends R> f130195d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
        private static final long serialVersionUID = 2757120512858778108L;
        final Callable<? extends R> onCompleteSupplier;
        final InterfaceC39440o<? super Throwable, ? extends R> onErrorMapper;
        final InterfaceC39440o<? super T, ? extends R> onNextMapper;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            try {
                complete(C34394a.m138170g(this.onCompleteSupplier.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            try {
                complete(C34394a.m138170g(this.onErrorMapper.apply(th2), "The onError publisher returned is null"));
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            try {
                Object objM138170g = C34394a.m138170g(this.onNextMapper.apply(t11), "The onNext publisher returned is null");
                this.produced++;
                this.downstream.onNext(objM138170g);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        public MapNotificationSubscriber(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends R> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends R> interfaceC39440o2, Callable<? extends R> callable) {
            super(subscriber);
            this.onNextMapper = interfaceC39440o;
            this.onErrorMapper = interfaceC39440o2;
            this.onCompleteSupplier = callable;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new MapNotificationSubscriber(subscriber, this.f130193b, this.f130194c, this.f130195d));
    }

    public FlowableMapNotification(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends R> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends R> interfaceC39440o2, Callable<? extends R> callable) {
        super(abstractC34821j);
        this.f130193b = interfaceC39440o;
        this.f130194c = interfaceC39440o2;
        this.f130195d = callable;
    }
}
