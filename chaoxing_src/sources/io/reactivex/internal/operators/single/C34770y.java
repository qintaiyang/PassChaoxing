package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34770y<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131892a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends T> f131893b;

    /* renamed from: c */
    public final T f131894c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.y$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131895a;

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131895a = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            T tApply;
            C34770y c34770y = C34770y.this;
            InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o = c34770y.f131893b;
            if (interfaceC39440o != null) {
                try {
                    tApply = interfaceC39440o.apply(th2);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.f131895a.onError(new CompositeException(th2, th3));
                    return;
                }
            } else {
                tApply = c34770y.f131894c;
            }
            if (tApply != null) {
                this.f131895a.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th2);
            this.f131895a.onError(nullPointerException);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131895a.onSubscribe(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.f131895a.onSuccess(t11);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131892a.mo138075d(new a(interfaceC34826l0));
    }

    public C34770y(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o, T t11) {
        this.f131892a = interfaceC34832o0;
        this.f131893b = interfaceC39440o;
        this.f131894c = t11;
    }
}
