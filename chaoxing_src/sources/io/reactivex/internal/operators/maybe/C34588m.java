package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34588m<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130841b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.m$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130842a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130843b;

        /* renamed from: c */
        public InterfaceC34340b f130844c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC34340b interfaceC34340b = this.f130844c;
            this.f130844c = DisposableHelper.DISPOSED;
            interfaceC34340b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130844c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130842a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130842a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130844c, interfaceC34340b)) {
                this.f130844c = interfaceC34340b;
                this.f130842a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                if (this.f130843b.test(t11)) {
                    this.f130842a.onSuccess(t11);
                } else {
                    this.f130842a.onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130842a.onError(th2);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130842a = interfaceC34876t;
            this.f130843b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130841b));
    }

    public C34588m(InterfaceC34879w<T> interfaceC34879w, InterfaceC39443r<? super T> interfaceC39443r) {
        super(interfaceC34879w);
        this.f130841b = interfaceC39443r;
    }
}
