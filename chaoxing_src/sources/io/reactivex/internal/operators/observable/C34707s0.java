package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34707s0<T> extends AbstractC34329a implements InterfaceC40180d<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131495a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.s0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34337d f131496a;

        /* renamed from: b */
        public InterfaceC34340b f131497b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131497b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131497b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131496a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131496a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131497b = interfaceC34340b;
            this.f131496a.onSubscribe(this);
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f131496a = interfaceC34337d;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f131495a.subscribe(new a(interfaceC34337d));
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<T> mo138299a() {
        return C41128a.m166343R(new C34704r0(this.f131495a));
    }

    public C34707s0(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131495a = interfaceC34344e0;
    }
}
