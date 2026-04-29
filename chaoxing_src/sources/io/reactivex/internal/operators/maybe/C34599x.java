package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40179c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34599x<T> extends AbstractC34329a implements InterfaceC40179c<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130871a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.x$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34337d f130872a;

        /* renamed from: b */
        public InterfaceC34340b f130873b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130873b.dispose();
            this.f130873b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130873b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130873b = DisposableHelper.DISPOSED;
            this.f130872a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130873b = DisposableHelper.DISPOSED;
            this.f130872a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130873b, interfaceC34340b)) {
                this.f130873b = interfaceC34340b;
                this.f130872a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130873b = DisposableHelper.DISPOSED;
            this.f130872a.onComplete();
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130872a = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130871a.subscribe(new a(interfaceC34337d));
    }

    @Override // t40.InterfaceC40179c
    /* renamed from: b */
    public AbstractC34860q<T> mo138279b() {
        return C41128a.m166342Q(new C34598w(this.f130871a));
    }

    public C34599x(InterfaceC34879w<T> interfaceC34879w) {
        this.f130871a = interfaceC34879w;
    }
}
