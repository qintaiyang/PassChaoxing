package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34577g<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f130806b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.g$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130807a;

        /* renamed from: b */
        public final InterfaceC39432g<? super T> f130808b;

        /* renamed from: c */
        public InterfaceC34340b f130809c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130809c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130809c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130807a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130807a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130809c, interfaceC34340b)) {
                this.f130809c = interfaceC34340b;
                this.f130807a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130807a.onSuccess(t11);
            try {
                this.f130808b.accept(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39432g<? super T> interfaceC39432g) {
            this.f130807a = interfaceC34876t;
            this.f130808b = interfaceC39432g;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130806b));
    }

    public C34577g(InterfaceC34879w<T> interfaceC34879w, InterfaceC39432g<? super T> interfaceC39432g) {
        super(interfaceC34879w);
        this.f130806b = interfaceC39432g;
    }
}
