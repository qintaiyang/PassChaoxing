package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34764s<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131880a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.s$a */
    public static final class a<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131881a;

        /* renamed from: b */
        public InterfaceC34340b f131882b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131882b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131882b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131881a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131882b, interfaceC34340b)) {
                this.f131882b = interfaceC34340b;
                this.f131881a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131881a.onSuccess(t11);
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131881a = interfaceC34826l0;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131880a.mo138075d(new a(interfaceC34826l0));
    }

    public C34764s(InterfaceC34832o0<? extends T> interfaceC34832o0) {
        this.f131880a = interfaceC34832o0;
    }
}
