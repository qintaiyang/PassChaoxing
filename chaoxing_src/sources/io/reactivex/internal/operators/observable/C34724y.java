package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.observers.AbstractC34395a;
import p40.InterfaceC38910f;
import r40.InterfaceC39429d;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34724y<T, K> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, K> f131584b;

    /* renamed from: c */
    public final InterfaceC39429d<? super K, ? super K> f131585c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.y$a */
    public static final class a<T, K> extends AbstractC34395a<T, T> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, K> f131586f;

        /* renamed from: g */
        public final InterfaceC39429d<? super K, ? super K> f131587g;

        /* renamed from: h */
        public K f131588h;

        /* renamed from: i */
        public boolean f131589i;

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f129898d) {
                return;
            }
            if (this.f129899e != 0) {
                this.f129895a.onNext(t11);
                return;
            }
            try {
                K kApply = this.f131586f.apply(t11);
                if (this.f131589i) {
                    boolean zTest = this.f131587g.test(this.f131588h, kApply);
                    this.f131588h = kApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.f131589i = true;
                    this.f131588h = kApply;
                }
                this.f129895a.onNext(t11);
            } catch (Throwable th2) {
                m138175c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f129897c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f131586f.apply(tPoll);
                if (!this.f131589i) {
                    this.f131589i = true;
                    this.f131588h = kApply;
                    return tPoll;
                }
                if (!this.f131587g.test(this.f131588h, kApply)) {
                    this.f131588h = kApply;
                    return tPoll;
                }
                this.f131588h = kApply;
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, K> interfaceC39440o, InterfaceC39429d<? super K, ? super K> interfaceC39429d) {
            super(interfaceC34352g0);
            this.f131586f = interfaceC39440o;
            this.f131587g = interfaceC39429d;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138176d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131584b, this.f131585c));
    }

    public C34724y(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, K> interfaceC39440o, InterfaceC39429d<? super K, ? super K> interfaceC39429d) {
        super(interfaceC34344e0);
        this.f131584b = interfaceC39440o;
        this.f131585c = interfaceC39429d;
    }
}
