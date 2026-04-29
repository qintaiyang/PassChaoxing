package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34757l<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131856a;

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f131857b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.l$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131858a;

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131858a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131858a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131858a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                C34757l.this.f131857b.accept(t11);
                this.f131858a.onSuccess(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131858a.onError(th2);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131856a.mo138075d(new a(interfaceC34826l0));
    }

    public C34757l(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39432g<? super T> interfaceC39432g) {
        this.f131856a = interfaceC34832o0;
        this.f131857b = interfaceC39432g;
    }
}
