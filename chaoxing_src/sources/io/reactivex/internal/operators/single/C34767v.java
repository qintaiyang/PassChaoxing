package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34767v<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131886a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends R> f131887b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.v$a */
    public static final class a<T, R> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super R> f131888a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f131889b;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131888a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131888a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                this.f131888a.onSuccess(C34394a.m138170g(this.f131889b.apply(t11), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(th2);
            }
        }

        public a(InterfaceC34826l0<? super R> interfaceC34826l0, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
            this.f131888a = interfaceC34826l0;
            this.f131889b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        this.f131886a.mo138075d(new a(interfaceC34826l0, this.f131887b));
    }

    public C34767v(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        this.f131886a = interfaceC34832o0;
        this.f131887b = interfaceC39440o;
    }
}
