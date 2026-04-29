package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34670g<T> extends AbstractC34652a<T, Boolean> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131316b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.g$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super Boolean> f131317a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f131318b;

        /* renamed from: c */
        public InterfaceC34340b f131319c;

        /* renamed from: d */
        public boolean f131320d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131319c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131319c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131320d) {
                return;
            }
            this.f131320d = true;
            this.f131317a.onNext(Boolean.FALSE);
            this.f131317a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131320d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131320d = true;
                this.f131317a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131320d) {
                return;
            }
            try {
                if (this.f131318b.test(t11)) {
                    this.f131320d = true;
                    this.f131319c.dispose();
                    this.f131317a.onNext(Boolean.TRUE);
                    this.f131317a.onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131319c.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131319c, interfaceC34340b)) {
                this.f131319c = interfaceC34340b;
                this.f131317a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super Boolean> interfaceC34352g0, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f131317a = interfaceC34352g0;
            this.f131318b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super Boolean> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131316b));
    }

    public C34670g(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39443r<? super T> interfaceC39443r) {
        super(interfaceC34344e0);
        this.f131316b = interfaceC39443r;
    }
}
