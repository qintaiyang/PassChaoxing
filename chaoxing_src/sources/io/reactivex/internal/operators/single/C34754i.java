package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34754i<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131843a;

    /* renamed from: b */
    public final InterfaceC39432g<? super Throwable> f131844b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.i$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131845a;

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131845a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            try {
                C34754i.this.f131844b.accept(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f131845a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131845a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131845a.onSuccess(t11);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131843a.mo138075d(new a(interfaceC34826l0));
    }

    public C34754i(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39432g<? super Throwable> interfaceC39432g) {
        this.f131843a = interfaceC34832o0;
        this.f131844b = interfaceC39432g;
    }
}
