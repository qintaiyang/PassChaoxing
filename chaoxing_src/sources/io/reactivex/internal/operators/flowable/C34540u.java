package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscribers.AbstractC34792a;
import io.reactivex.internal.subscribers.AbstractC34793b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39429d;
import r40.InterfaceC39440o;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34540u<T, K> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, K> f130619b;

    /* renamed from: c */
    public final InterfaceC39429d<? super K, ? super K> f130620c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.u$a */
    public static final class a<T, K> extends AbstractC34792a<T, T> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, K> f130621f;

        /* renamed from: g */
        public final InterfaceC39429d<? super K, ? super K> f130622g;

        /* renamed from: h */
        public K f130623h;

        /* renamed from: i */
        public boolean f130624i;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f131996c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f130621f.apply(tPoll);
                if (!this.f130624i) {
                    this.f130624i = true;
                    this.f130623h = kApply;
                    return tPoll;
                }
                if (!this.f130622g.test(this.f130623h, kApply)) {
                    this.f130623h = kApply;
                    return tPoll;
                }
                this.f130623h = kApply;
                if (this.f131998e != 1) {
                    this.f131995b.request(1L);
                }
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f131997d) {
                return false;
            }
            if (this.f131998e != 0) {
                return this.f131994a.tryOnNext(t11);
            }
            try {
                K kApply = this.f130621f.apply(t11);
                if (this.f130624i) {
                    boolean zTest = this.f130622g.test(this.f130623h, kApply);
                    this.f130623h = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.f130624i = true;
                    this.f130623h = kApply;
                }
                this.f131994a.onNext(t11);
                return true;
            } catch (Throwable th2) {
                m138435c(th2);
                return true;
            }
        }

        public a(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39440o<? super T, K> interfaceC39440o, InterfaceC39429d<? super K, ? super K> interfaceC39429d) {
            super(interfaceC40177a);
            this.f130621f = interfaceC39440o;
            this.f130622g = interfaceC39429d;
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
    /* renamed from: io.reactivex.internal.operators.flowable.u$b */
    public static final class b<T, K> extends AbstractC34793b<T, T> implements InterfaceC40177a<T> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, K> f130625f;

        /* renamed from: g */
        public final InterfaceC39429d<? super K, ? super K> f130626g;

        /* renamed from: h */
        public K f130627h;

        /* renamed from: i */
        public boolean f130628i;

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f132001c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f130625f.apply(tPoll);
                if (!this.f130628i) {
                    this.f130628i = true;
                    this.f130627h = kApply;
                    return tPoll;
                }
                if (!this.f130626g.test(this.f130627h, kApply)) {
                    this.f130627h = kApply;
                    return tPoll;
                }
                this.f130627h = kApply;
                if (this.f132003e != 1) {
                    this.f132000b.request(1L);
                }
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f132002d) {
                return false;
            }
            if (this.f132003e != 0) {
                this.f131999a.onNext(t11);
                return true;
            }
            try {
                K kApply = this.f130625f.apply(t11);
                if (this.f130628i) {
                    boolean zTest = this.f130626g.test(this.f130627h, kApply);
                    this.f130627h = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.f130628i = true;
                    this.f130627h = kApply;
                }
                this.f131999a.onNext(t11);
                return true;
            } catch (Throwable th2) {
                m138439c(th2);
                return true;
            }
        }

        public b(Subscriber<? super T> subscriber, InterfaceC39440o<? super T, K> interfaceC39440o, InterfaceC39429d<? super K, ? super K> interfaceC39429d) {
            super(subscriber);
            this.f130625f = interfaceC39440o;
            this.f130626g = interfaceC39429d;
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
            this.f130373a.subscribe((InterfaceC34831o) new a((InterfaceC40177a) subscriber, this.f130619b, this.f130620c));
        } else {
            this.f130373a.subscribe((InterfaceC34831o) new b(subscriber, this.f130619b, this.f130620c));
        }
    }

    public C34540u(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, K> interfaceC39440o, InterfaceC39429d<? super K, ? super K> interfaceC39429d) {
        super(abstractC34821j);
        this.f130619b = interfaceC39440o;
        this.f130620c = interfaceC39429d;
    }
}
