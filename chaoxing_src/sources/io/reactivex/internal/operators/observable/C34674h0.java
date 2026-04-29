package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.observers.AbstractC34395a;
import p40.InterfaceC38910f;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34674h0<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131331b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.h0$a */
    public static final class a<T> extends AbstractC34395a<T, T> {

        /* renamed from: f */
        public final InterfaceC39443r<? super T> f131332f;

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f129899e != 0) {
                this.f129895a.onNext(null);
                return;
            }
            try {
                if (this.f131332f.test(t11)) {
                    this.f129895a.onNext(t11);
                }
            } catch (Throwable th2) {
                m138175c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.f129897c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f131332f.test(tPoll));
            return tPoll;
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39443r<? super T> interfaceC39443r) {
            super(interfaceC34352g0);
            this.f131332f = interfaceC39443r;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138176d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131331b));
    }

    public C34674h0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39443r<? super T> interfaceC39443r) {
        super(interfaceC34344e0);
        this.f131331b = interfaceC39443r;
    }
}
