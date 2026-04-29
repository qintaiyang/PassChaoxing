package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34576f0<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super Throwable> f130802b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.f0$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130803a;

        /* renamed from: b */
        public final InterfaceC39443r<? super Throwable> f130804b;

        /* renamed from: c */
        public InterfaceC34340b f130805c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130805c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130805c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130803a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            try {
                if (this.f130804b.test(th2)) {
                    this.f130803a.onComplete();
                } else {
                    this.f130803a.onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f130803a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130805c, interfaceC34340b)) {
                this.f130805c = interfaceC34340b;
                this.f130803a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130803a.onSuccess(t11);
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39443r<? super Throwable> interfaceC39443r) {
            this.f130803a = interfaceC34876t;
            this.f130804b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130802b));
    }

    public C34576f0(InterfaceC34879w<T> interfaceC34879w, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        super(interfaceC34879w);
        this.f130802b = interfaceC39443r;
    }
}
