package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34413a0<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34351g f129981a;

    /* renamed from: b */
    public final Callable<? extends T> f129982b;

    /* renamed from: c */
    public final T f129983c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.a0$a */
    public final class a implements InterfaceC34337d {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f129984a;

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f129984a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            T tCall;
            C34413a0 c34413a0 = C34413a0.this;
            Callable<? extends T> callable = c34413a0.f129982b;
            if (callable != null) {
                try {
                    tCall = callable.call();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f129984a.onError(th2);
                    return;
                }
            } else {
                tCall = c34413a0.f129983c;
            }
            if (tCall == null) {
                this.f129984a.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.f129984a.onSuccess(tCall);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f129984a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f129984a.onSubscribe(interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f129981a.mo137903d(new a(interfaceC34826l0));
    }

    public C34413a0(InterfaceC34351g interfaceC34351g, Callable<? extends T> callable, T t11) {
        this.f129981a = interfaceC34351g;
        this.f129983c = t11;
        this.f129982b = callable;
    }
}
