package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39427b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34579h<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39427b<? super T, ? super Throwable> f130814b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.h$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130815a;

        /* renamed from: b */
        public final InterfaceC39427b<? super T, ? super Throwable> f130816b;

        /* renamed from: c */
        public InterfaceC34340b f130817c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130817c.dispose();
            this.f130817c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130817c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130817c = DisposableHelper.DISPOSED;
            try {
                this.f130816b.accept(null, null);
                this.f130815a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130815a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130817c = DisposableHelper.DISPOSED;
            try {
                this.f130816b.accept(null, th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f130815a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130817c, interfaceC34340b)) {
                this.f130817c = interfaceC34340b;
                this.f130815a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130817c = DisposableHelper.DISPOSED;
            try {
                this.f130816b.accept(t11, null);
                this.f130815a.onSuccess(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130815a.onError(th2);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39427b<? super T, ? super Throwable> interfaceC39427b) {
            this.f130815a = interfaceC34876t;
            this.f130816b = interfaceC39427b;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130814b));
    }

    public C34579h(InterfaceC34879w<T> interfaceC34879w, InterfaceC39427b<? super T, ? super Throwable> interfaceC39427b) {
        super(interfaceC34879w);
        this.f130814b = interfaceC39427b;
    }
}
