package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34538t<T, K> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, K> f130608b;

    /* renamed from: c */
    public final Callable<? extends Collection<? super K>> f130609c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.t$a */
    public static final class a<T, K> extends AbstractC34793b<T, T> {

        /* renamed from: f */
        public final Collection<? super K> f130610f;

        /* renamed from: g */
        public final InterfaceC39440o<? super T, K> f130611g;

        @Override // io.reactivex.internal.subscribers.AbstractC34793b, t40.InterfaceC40191o
        public void clear() {
            this.f130610f.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34793b, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f132002d) {
                return;
            }
            this.f132002d = true;
            this.f130610f.clear();
            this.f131999a.onComplete();
        }

        @Override // io.reactivex.internal.subscribers.AbstractC34793b, org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f132002d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f132002d = true;
            this.f130610f.clear();
            this.f131999a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f132002d) {
                return;
            }
            if (this.f132003e != 0) {
                this.f131999a.onNext(null);
                return;
            }
            try {
                if (this.f130610f.add(C34394a.m138170g(this.f130611g.apply(t11), "The keySelector returned a null key"))) {
                    this.f131999a.onNext(t11);
                } else {
                    this.f132000b.request(1L);
                }
            } catch (Throwable th2) {
                m138439c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll;
            while (true) {
                tPoll = this.f132001c.poll();
                if (tPoll == null || this.f130610f.add((Object) C34394a.m138170g(this.f130611g.apply(tPoll), "The keySelector returned a null key"))) {
                    break;
                }
                if (this.f132003e == 2) {
                    this.f132000b.request(1L);
                }
            }
            return tPoll;
        }

        public a(Subscriber<? super T> subscriber, InterfaceC39440o<? super T, K> interfaceC39440o, Collection<? super K> collection) {
            super(subscriber);
            this.f130611g = interfaceC39440o;
            this.f130610f = collection;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138440d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130608b, (Collection) C34394a.m138170g(this.f130609c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public C34538t(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, K> interfaceC39440o, Callable<? extends Collection<? super K>> callable) {
        super(abstractC34821j);
        this.f130608b = interfaceC39440o;
        this.f130609c = callable;
    }
}
