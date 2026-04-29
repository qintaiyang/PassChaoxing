package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34570c0<T, R> extends AbstractC34565a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends R> f130790b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.c0$a */
    public static final class a<T, R> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super R> f130791a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f130792b;

        /* renamed from: c */
        public InterfaceC34340b f130793c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC34340b interfaceC34340b = this.f130793c;
            this.f130793c = DisposableHelper.DISPOSED;
            interfaceC34340b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130793c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130791a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130791a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130793c, interfaceC34340b)) {
                this.f130793c = interfaceC34340b;
                this.f130791a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                this.f130791a.onSuccess(C34394a.m138170g(this.f130792b.apply(t11), "The mapper returned a null item"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130791a.onError(th2);
            }
        }

        public a(InterfaceC34876t<? super R> interfaceC34876t, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
            this.f130791a = interfaceC34876t;
            this.f130792b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this.f130790b));
    }

    public C34570c0(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        super(interfaceC34879w);
        this.f130790b = interfaceC39440o;
    }
}
