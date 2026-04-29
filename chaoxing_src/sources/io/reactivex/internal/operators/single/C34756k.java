package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34756k<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131851a;

    /* renamed from: b */
    public final InterfaceC39432g<? super InterfaceC34340b> f131852b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.k$a */
    public static final class a<T> implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131853a;

        /* renamed from: b */
        public final InterfaceC39432g<? super InterfaceC34340b> f131854b;

        /* renamed from: c */
        public boolean f131855c;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            if (this.f131855c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131853a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            try {
                this.f131854b.accept(interfaceC34340b);
                this.f131853a.onSubscribe(interfaceC34340b);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131855c = true;
                interfaceC34340b.dispose();
                EmptyDisposable.error(th2, this.f131853a);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            if (this.f131855c) {
                return;
            }
            this.f131853a.onSuccess(t11);
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
            this.f131853a = interfaceC34826l0;
            this.f131854b = interfaceC39432g;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131851a.mo138075d(new a(interfaceC34826l0, this.f131852b));
    }

    public C34756k(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        this.f131851a = interfaceC34832o0;
        this.f131852b = interfaceC39432g;
    }
}
