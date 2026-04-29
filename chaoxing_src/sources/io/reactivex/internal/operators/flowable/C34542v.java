package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscribers.AbstractC34792a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39432g;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34542v<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f130636b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.v$a */
    public static final class a<T> extends AbstractC34792a<T, T> {

        /* renamed from: f */
        public final InterfaceC39432g<? super T> f130637f;

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f131994a.onNext(t11);
            if (this.f131998e == 0) {
                try {
                    this.f130637f.accept(t11);
                } catch (Throwable th2) {
                    m138435c(th2);
                }
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.f131996c.poll();
            if (tPoll != null) {
                this.f130637f.accept(tPoll);
            }
            return tPoll;
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            boolean zTryOnNext = this.f131994a.tryOnNext(t11);
            try {
                this.f130637f.accept(t11);
                return zTryOnNext;
            } catch (Throwable th2) {
                m138435c(th2);
                return zTryOnNext;
            }
        }

        public a(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39432g<? super T> interfaceC39432g) {
            super(interfaceC40177a);
            this.f130637f = interfaceC39432g;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138436d(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.v$b */
    public static final class b<T> extends AbstractC34793b<T, T> {

        /* renamed from: f */
        public final InterfaceC39432g<? super T> f130638f;

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f132002d) {
                return;
            }
            this.f131999a.onNext(t11);
            if (this.f132003e == 0) {
                try {
                    this.f130638f.accept(t11);
                } catch (Throwable th2) {
                    m138439c(th2);
                }
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll = this.f132001c.poll();
            if (tPoll != null) {
                this.f130638f.accept(tPoll);
            }
            return tPoll;
        }

        public b(Subscriber<? super T> subscriber, InterfaceC39432g<? super T> interfaceC39432g) {
            super(subscriber);
            this.f130638f = interfaceC39432g;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138440d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new a((InterfaceC40177a) subscriber, this.f130636b));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new b(subscriber, this.f130636b));
        }
    }

    public C34542v(AbstractC34821j<T> abstractC34821j, InterfaceC39432g<? super T> interfaceC39432g) {
        super(abstractC34821j);
        this.f130636b = interfaceC39432g;
    }
}
