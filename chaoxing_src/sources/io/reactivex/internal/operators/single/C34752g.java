package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34752g<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131833a;

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f131834b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.g$a */
    public static final class a<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131835a;

        /* renamed from: b */
        public final InterfaceC39432g<? super T> f131836b;

        /* renamed from: c */
        public InterfaceC34340b f131837c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131837c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131837c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131835a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131837c, interfaceC34340b)) {
                this.f131837c = interfaceC34340b;
                this.f131835a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131835a.onSuccess(t11);
            try {
                this.f131836b.accept(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC39432g<? super T> interfaceC39432g) {
            this.f131835a = interfaceC34826l0;
            this.f131836b = interfaceC39432g;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131833a.mo138075d(new a(interfaceC34826l0, this.f131834b));
    }

    public C34752g(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39432g<? super T> interfaceC39432g) {
        this.f131833a = interfaceC34832o0;
        this.f131834b = interfaceC39432g;
    }
}
