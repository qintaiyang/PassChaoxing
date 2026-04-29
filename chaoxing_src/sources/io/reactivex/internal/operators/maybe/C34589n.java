package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34589n<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f130845a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130846b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.n$a */
    public static final class a<T> implements InterfaceC34826l0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130847a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130848b;

        /* renamed from: c */
        public InterfaceC34340b f130849c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC34340b interfaceC34340b = this.f130849c;
            this.f130849c = DisposableHelper.DISPOSED;
            interfaceC34340b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130849c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            this.f130847a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130849c, interfaceC34340b)) {
                this.f130849c = interfaceC34340b;
                this.f130847a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            try {
                if (this.f130848b.test(t11)) {
                    this.f130847a.onSuccess(t11);
                } else {
                    this.f130847a.onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130847a.onError(th2);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130847a = interfaceC34876t;
            this.f130848b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130845a.mo138075d(new a(interfaceC34876t, this.f130846b));
    }

    public C34589n(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC39443r<? super T> interfaceC39443r) {
        this.f130845a = interfaceC34832o0;
        this.f130846b = interfaceC39443r;
    }
}
