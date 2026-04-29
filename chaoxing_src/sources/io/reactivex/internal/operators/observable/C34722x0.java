package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34395a;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34722x0<T, U> extends AbstractC34652a<T, U> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends U> f131564b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x0$a */
    public static final class a<T, U> extends AbstractC34395a<T, U> {

        /* renamed from: f */
        public final InterfaceC39440o<? super T, ? extends U> f131565f;

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f129898d) {
                return;
            }
            if (this.f129899e != 0) {
                this.f129895a.onNext(null);
                return;
            }
            try {
                this.f129895a.onNext(C34394a.m138170g(this.f131565f.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                m138175c(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public U poll() throws Exception {
            T tPoll = this.f129897c.poll();
            if (tPoll != null) {
                return (U) C34394a.m138170g(this.f131565f.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        public a(InterfaceC34352g0<? super U> interfaceC34352g0, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
            super(interfaceC34352g0);
            this.f131565f = interfaceC39440o;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return m138176d(i11);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super U> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131564b));
    }

    public C34722x0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends U> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131564b = interfaceC39440o;
    }
}
