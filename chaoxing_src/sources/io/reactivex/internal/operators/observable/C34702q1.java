package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34702q1<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131472b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.q1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131473a;

        /* renamed from: b */
        public boolean f131474b;

        /* renamed from: c */
        public InterfaceC34340b f131475c;

        /* renamed from: d */
        public long f131476d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131475c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131475c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131474b) {
                return;
            }
            this.f131474b = true;
            this.f131475c.dispose();
            this.f131473a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131474b) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131474b = true;
            this.f131475c.dispose();
            this.f131473a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131474b) {
                return;
            }
            long j11 = this.f131476d;
            long j12 = j11 - 1;
            this.f131476d = j12;
            if (j11 > 0) {
                boolean z11 = j12 == 0;
                this.f131473a.onNext(t11);
                if (z11) {
                    onComplete();
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131475c, interfaceC34340b)) {
                this.f131475c = interfaceC34340b;
                if (this.f131476d != 0) {
                    this.f131473a.onSubscribe(this);
                    return;
                }
                this.f131474b = true;
                interfaceC34340b.dispose();
                EmptyDisposable.complete(this.f131473a);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, long j11) {
            this.f131473a = interfaceC34352g0;
            this.f131476d = j11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131472b));
    }

    public C34702q1(InterfaceC34344e0<T> interfaceC34344e0, long j11) {
        super(interfaceC34344e0);
        this.f131472b = j11;
    }
}
