package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39427b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34755j<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131847a;

    /* renamed from: b */
    public final InterfaceC39427b<? super T, ? super Throwable> f131848b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.j$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131849a;

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131849a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            try {
                C34755j.this.f131848b.accept(null, th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f131849a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131849a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                C34755j.this.f131848b.accept(t11, null);
                this.f131849a.onSuccess(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131849a.onError(th2);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131847a.mo138075d(new a(interfaceC34826l0));
    }

    public C34755j(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39427b<? super T, ? super Throwable> interfaceC39427b) {
        this.f131847a = interfaceC34832o0;
        this.f131848b = interfaceC39427b;
    }
}
