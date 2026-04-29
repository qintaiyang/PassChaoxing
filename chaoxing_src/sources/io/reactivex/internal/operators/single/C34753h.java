package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34753h<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131838a;

    /* renamed from: b */
    public final InterfaceC39426a f131839b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.h$a */
    public static final class a<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131840a;

        /* renamed from: b */
        public final InterfaceC39426a f131841b;

        /* renamed from: c */
        public InterfaceC34340b f131842c;

        /* renamed from: a */
        private void m138385a() {
            try {
                this.f131841b.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131842c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131842c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131840a.onError(th2);
            m138385a();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131842c, interfaceC34340b)) {
                this.f131842c = interfaceC34340b;
                this.f131840a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131840a.onSuccess(t11);
            m138385a();
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC39426a interfaceC39426a) {
            this.f131840a = interfaceC34826l0;
            this.f131841b = interfaceC39426a;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131838a.mo138075d(new a(interfaceC34826l0, this.f131839b));
    }

    public C34753h(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39426a interfaceC39426a) {
        this.f131838a = interfaceC34832o0;
        this.f131839b = interfaceC39426a;
    }
}
