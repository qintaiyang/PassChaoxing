package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34860q;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import p40.InterfaceC38908d;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38908d
/* renamed from: io.reactivex.internal.operators.single.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34750e<T, R> extends AbstractC34860q<R> {

    /* renamed from: a */
    public final AbstractC34356i0<T> f131825a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, C34881y<R>> f131826b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.e$a */
    public static final class a<T, R> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super R> f131827a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, C34881y<R>> f131828b;

        /* renamed from: c */
        public InterfaceC34340b f131829c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131829c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131829c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f131827a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131829c, interfaceC34340b)) {
                this.f131829c = interfaceC34340b;
                this.f131827a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                C34881y c34881y = (C34881y) C34394a.m138170g(this.f131828b.apply(t11), "The selector returned a null Notification");
                if (c34881y.m138805h()) {
                    this.f131827a.onSuccess((Object) c34881y.m138802e());
                } else if (c34881y.m138803f()) {
                    this.f131827a.onComplete();
                } else {
                    this.f131827a.onError(c34881y.m138801d());
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131827a.onError(th2);
            }
        }

        public a(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, C34881y<R>> interfaceC39440o) {
            this.f131827a = interfaceC34876t;
            this.f131828b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f131825a.mo138075d(new a(interfaceC34876t, this.f131826b));
    }

    public C34750e(AbstractC34356i0<T> abstractC34356i0, InterfaceC39440o<? super T, C34881y<R>> interfaceC39440o) {
        this.f131825a = abstractC34356i0;
        this.f131826b = interfaceC39440o;
    }
}
