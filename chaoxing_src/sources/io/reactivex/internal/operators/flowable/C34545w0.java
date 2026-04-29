package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import p001a0.AbstractC0000a;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34545w0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.w0$a */
    public static final class a<T, R> extends AbstractC34821j<R> {

        /* renamed from: a */
        public final T f130654a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends Publisher<? extends R>> f130655b;

        @Override // io.reactivex.AbstractC34821j
        public void subscribeActual(Subscriber<? super R> subscriber) {
            try {
                Publisher publisher = (Publisher) C34394a.m138170g(this.f130655b.apply(this.f130654a), "The mapper returned a null Publisher");
                if (!(publisher instanceof Callable)) {
                    publisher.subscribe(subscriber);
                    return;
                }
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall == null) {
                        EmptySubscription.complete(subscriber);
                    } else {
                        subscriber.onSubscribe(new ScalarSubscription(subscriber, objCall));
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    EmptySubscription.error(th2, subscriber);
                }
            } catch (Throwable th3) {
                EmptySubscription.error(th3, subscriber);
            }
        }

        public a(T t11, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
            this.f130654a = t11;
            this.f130655b = interfaceC39440o;
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC34821j<U> m138270a(T t11, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o) {
        return C41128a.m166341P(new a(t11, interfaceC39440o));
    }

    /* renamed from: b */
    public static <T, R> boolean m138271b(Publisher<T> publisher, Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        if (!(publisher instanceof Callable)) {
            return false;
        }
        try {
            AbstractC0000a.a aVar = (Object) ((Callable) publisher).call();
            if (aVar == null) {
                EmptySubscription.complete(subscriber);
                return true;
            }
            try {
                Publisher publisher2 = (Publisher) C34394a.m138170g(interfaceC39440o.apply(aVar), "The mapper returned a null Publisher");
                if (publisher2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) publisher2).call();
                        if (objCall == null) {
                            EmptySubscription.complete(subscriber);
                            return true;
                        }
                        subscriber.onSubscribe(new ScalarSubscription(subscriber, objCall));
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        EmptySubscription.error(th2, subscriber);
                        return true;
                    }
                } else {
                    publisher2.subscribe(subscriber);
                }
                return true;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                EmptySubscription.error(th3, subscriber);
                return true;
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            EmptySubscription.error(th4, subscriber);
            return true;
        }
    }

    public C34545w0() {
        throw new IllegalStateException("No instances!");
    }
}
