package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscribers.AbstractC34792a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39443r;
import t40.InterfaceC40177a;
import t40.InterfaceC40188l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34495c0<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130395b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.c0$a */
    public static final class a<T> extends AbstractC34792a<T, T> {

        /* renamed from: f */
        public final InterfaceC39443r<? super T> f130396f;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            InterfaceC40188l<T> interfaceC40188l = this.f131996c;
            InterfaceC39443r<? super T> interfaceC39443r = this.f130396f;
            while (true) {
                T tPoll = interfaceC40188l.poll();
                if (tPoll == null) {
                    return null;
                }
                if (interfaceC39443r.test(tPoll)) {
                    return tPoll;
                }
                if (this.f131998e == 2) {
                    interfaceC40188l.request(1L);
                }
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f131997d) {
                return false;
            }
            if (this.f131998e != 0) {
                return this.f131994a.tryOnNext(null);
            }
            try {
                return this.f130396f.test(t11) && this.f131994a.tryOnNext(t11);
            } catch (Throwable th2) {
                m138435c(th2);
                return true;
            }
        }

        public a(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39443r<? super T> interfaceC39443r) {
            super(interfaceC40177a);
            this.f130396f = interfaceC39443r;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11)) {
                this.f131995b.request(1L);
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138436d(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.c0$b */
    public static final class b<T> extends AbstractC34793b<T, T> implements InterfaceC40177a<T> {

        /* renamed from: f */
        public final InterfaceC39443r<? super T> f130397f;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            InterfaceC40188l<T> interfaceC40188l = this.f132001c;
            InterfaceC39443r<? super T> interfaceC39443r = this.f130397f;
            while (true) {
                T tPoll = interfaceC40188l.poll();
                if (tPoll == null) {
                    return null;
                }
                if (interfaceC39443r.test(tPoll)) {
                    return tPoll;
                }
                if (this.f132003e == 2) {
                    interfaceC40188l.request(1L);
                }
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f132002d) {
                return false;
            }
            if (this.f132003e != 0) {
                this.f131999a.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f130397f.test(t11);
                if (zTest) {
                    this.f131999a.onNext(t11);
                }
                return zTest;
            } catch (Throwable th2) {
                m138439c(th2);
                return true;
            }
        }

        public b(Subscriber<? super T> subscriber, InterfaceC39443r<? super T> interfaceC39443r) {
            super(subscriber);
            this.f130397f = interfaceC39443r;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11)) {
                this.f132000b.request(1L);
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138440d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            this.f130373a.subscribe((InterfaceC34831o) new a((InterfaceC40177a) subscriber, this.f130395b));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new b(subscriber, this.f130395b));
        }
    }

    public C34495c0(AbstractC34821j<T> abstractC34821j, InterfaceC39443r<? super T> interfaceC39443r) {
        super(abstractC34821j);
        this.f130395b = interfaceC39443r;
    }
}
