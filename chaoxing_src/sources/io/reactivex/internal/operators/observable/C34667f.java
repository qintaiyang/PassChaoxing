package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34667f<T> extends AbstractC34356i0<Boolean> implements InterfaceC40180d<Boolean> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131303a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131304b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.f$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f131305a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f131306b;

        /* renamed from: c */
        public InterfaceC34340b f131307c;

        /* renamed from: d */
        public boolean f131308d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131307c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131307c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131308d) {
                return;
            }
            this.f131308d = true;
            this.f131305a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131308d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131308d = true;
                this.f131305a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131308d) {
                return;
            }
            try {
                if (this.f131306b.test(t11)) {
                    return;
                }
                this.f131308d = true;
                this.f131307c.dispose();
                this.f131305a.onSuccess(Boolean.FALSE);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131307c.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131307c, interfaceC34340b)) {
                this.f131307c = interfaceC34340b;
                this.f131305a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f131305a = interfaceC34826l0;
            this.f131306b = interfaceC39443r;
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<Boolean> mo138299a() {
        return C41128a.m166343R(new C34664e(this.f131303a, this.f131304b));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f131303a.subscribe(new a(interfaceC34826l0, this.f131304b));
    }

    public C34667f(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39443r<? super T> interfaceC39443r) {
        this.f131303a = interfaceC34344e0;
        this.f131304b = interfaceC39443r;
    }
}
