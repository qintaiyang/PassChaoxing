package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34675h1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39428c<T, T, T> f131333b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.h1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131334a;

        /* renamed from: b */
        public final InterfaceC39428c<T, T, T> f131335b;

        /* renamed from: c */
        public InterfaceC34340b f131336c;

        /* renamed from: d */
        public T f131337d;

        /* renamed from: e */
        public boolean f131338e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131336c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131336c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131338e) {
                return;
            }
            this.f131338e = true;
            this.f131334a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131338e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131338e = true;
                this.f131334a.onError(th2);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131338e) {
                return;
            }
            InterfaceC34352g0<? super T> interfaceC34352g0 = this.f131334a;
            T t12 = this.f131337d;
            if (t12 == null) {
                this.f131337d = t11;
                interfaceC34352g0.onNext(t11);
                return;
            }
            try {
                ?? r42 = (T) C34394a.m138170g(this.f131335b.apply(t12, t11), "The value returned by the accumulator is null");
                this.f131337d = r42;
                interfaceC34352g0.onNext(r42);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131336c.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131336c, interfaceC34340b)) {
                this.f131336c = interfaceC34340b;
                this.f131334a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39428c<T, T, T> interfaceC39428c) {
            this.f131334a = interfaceC34352g0;
            this.f131335b = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131333b));
    }

    public C34675h1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39428c<T, T, T> interfaceC39428c) {
        super(interfaceC34344e0);
        this.f131333b = interfaceC39428c;
    }
}
