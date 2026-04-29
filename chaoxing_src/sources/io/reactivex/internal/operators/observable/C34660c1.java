package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34660c1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends T> f131261b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.c1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131262a;

        /* renamed from: b */
        public final InterfaceC39440o<? super Throwable, ? extends T> f131263b;

        /* renamed from: c */
        public InterfaceC34340b f131264c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131264c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131264c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131262a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            try {
                T tApply = this.f131263b.apply(th2);
                if (tApply != null) {
                    this.f131262a.onNext(tApply);
                    this.f131262a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th2);
                    this.f131262a.onError(nullPointerException);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131262a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f131262a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131264c, interfaceC34340b)) {
                this.f131264c = interfaceC34340b;
                this.f131262a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
            this.f131262a = interfaceC34352g0;
            this.f131263b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131261b));
    }

    public C34660c1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131261b = interfaceC39440o;
    }
}
