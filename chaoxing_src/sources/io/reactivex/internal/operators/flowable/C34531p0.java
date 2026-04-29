package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.AbstractC34792a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34531p0<T, U> extends AbstractC34488a<T, U> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends U> f130583b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.p0$a */
    public static final class a<T, U> extends AbstractC34792a<T, U> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, ? extends U> f130584f;

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131997d) {
                return;
            }
            if (this.f131998e != 0) {
                this.f131994a.onNext(null);
                return;
            }
            try {
                this.f131994a.onNext(C34394a.m138170g(this.f130584f.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                m138435c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public U poll() throws Exception {
            T tPoll = this.f131996c.poll();
            if (tPoll != null) {
                return (U) C34394a.m138170g(this.f130584f.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f131997d) {
                return false;
            }
            try {
                return this.f131994a.tryOnNext(C34394a.m138170g(this.f130584f.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                m138435c(th2);
                return true;
            }
        }

        public a(InterfaceC40177a<? super U> interfaceC40177a, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
            super(interfaceC40177a);
            this.f130584f = interfaceC39440o;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138436d(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.p0$b */
    public static final class b<T, U> extends AbstractC34793b<T, U> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, ? extends U> f130585f;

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
                this.f131999a.onNext(C34394a.m138170g(this.f130585f.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                m138439c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public U poll() throws Exception {
            T tPoll = this.f132001c.poll();
            if (tPoll != null) {
                return (U) C34394a.m138170g(this.f130585f.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        public b(Subscriber<? super U> subscriber, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
            super(subscriber);
            this.f130585f = interfaceC39440o;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138440d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super U> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new a((InterfaceC40177a) subscriber, this.f130583b));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new b(subscriber, this.f130583b));
        }
    }

    public C34531p0(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
        super(abstractC34821j);
        this.f130583b = interfaceC39440o;
    }
}
