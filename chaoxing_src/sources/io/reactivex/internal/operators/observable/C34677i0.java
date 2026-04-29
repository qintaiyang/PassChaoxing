package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.Iterator;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34677i0<T, R> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f131343b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.i0$a */
    public static final class a<T, R> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super R> f131344a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f131345b;

        /* renamed from: c */
        public InterfaceC34340b f131346c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131346c.dispose();
            this.f131346c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131346c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            InterfaceC34340b interfaceC34340b = this.f131346c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper) {
                return;
            }
            this.f131346c = disposableHelper;
            this.f131344a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            InterfaceC34340b interfaceC34340b = this.f131346c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper) {
                C41128a.m166350Y(th2);
            } else {
                this.f131346c = disposableHelper;
                this.f131344a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131346c == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                Iterator<? extends R> it = this.f131345b.apply(t11).iterator();
                InterfaceC34352g0<? super R> interfaceC34352g0 = this.f131344a;
                while (it.hasNext()) {
                    try {
                        try {
                            interfaceC34352g0.onNext((Object) C34394a.m138170g(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.f131346c.dispose();
                            onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        this.f131346c.dispose();
                        onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                this.f131346c.dispose();
                onError(th4);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131346c, interfaceC34340b)) {
                this.f131346c = interfaceC34340b;
                this.f131344a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
            this.f131344a = interfaceC34352g0;
            this.f131345b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131343b));
    }

    public C34677i0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131343b = interfaceC39440o;
    }
}
