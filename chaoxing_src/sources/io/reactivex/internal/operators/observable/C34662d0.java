package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34860q;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34662d0<T> extends AbstractC34860q<T> implements InterfaceC40180d<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131275a;

    /* renamed from: b */
    public final long f131276b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.d0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f131277a;

        /* renamed from: b */
        public final long f131278b;

        /* renamed from: c */
        public InterfaceC34340b f131279c;

        /* renamed from: d */
        public long f131280d;

        /* renamed from: e */
        public boolean f131281e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131279c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131279c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131281e) {
                return;
            }
            this.f131281e = true;
            this.f131277a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131281e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131281e = true;
                this.f131277a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131281e) {
                return;
            }
            long j11 = this.f131280d;
            if (j11 != this.f131278b) {
                this.f131280d = j11 + 1;
                return;
            }
            this.f131281e = true;
            this.f131279c.dispose();
            this.f131277a.onSuccess(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131279c, interfaceC34340b)) {
                this.f131279c = interfaceC34340b;
                this.f131277a.onSubscribe(this);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, long j11) {
            this.f131277a = interfaceC34876t;
            this.f131278b = j11;
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<T> mo138299a() {
        return C41128a.m166343R(new C34659c0(this.f131275a, this.f131276b, null, false));
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f131275a.subscribe(new a(interfaceC34876t, this.f131276b));
    }

    public C34662d0(InterfaceC34344e0<T> interfaceC34344e0, long j11) {
        this.f131275a = interfaceC34344e0;
        this.f131276b = j11;
    }
}
