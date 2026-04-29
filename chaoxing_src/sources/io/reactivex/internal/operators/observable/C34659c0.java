package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34659c0<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final long f131251b;

    /* renamed from: c */
    public final T f131252c;

    /* renamed from: d */
    public final boolean f131253d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.c0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131254a;

        /* renamed from: b */
        public final long f131255b;

        /* renamed from: c */
        public final T f131256c;

        /* renamed from: d */
        public final boolean f131257d;

        /* renamed from: e */
        public InterfaceC34340b f131258e;

        /* renamed from: f */
        public long f131259f;

        /* renamed from: g */
        public boolean f131260g;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131258e.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131258e.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131260g) {
                return;
            }
            this.f131260g = true;
            T t11 = this.f131256c;
            if (t11 == null && this.f131257d) {
                this.f131254a.onError(new NoSuchElementException());
                return;
            }
            if (t11 != null) {
                this.f131254a.onNext(t11);
            }
            this.f131254a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131260g) {
                C41128a.m166350Y(th2);
            } else {
                this.f131260g = true;
                this.f131254a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131260g) {
                return;
            }
            long j11 = this.f131259f;
            if (j11 != this.f131255b) {
                this.f131259f = j11 + 1;
                return;
            }
            this.f131260g = true;
            this.f131258e.dispose();
            this.f131254a.onNext(t11);
            this.f131254a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131258e, interfaceC34340b)) {
                this.f131258e = interfaceC34340b;
                this.f131254a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, long j11, T t11, boolean z11) {
            this.f131254a = interfaceC34352g0;
            this.f131255b = j11;
            this.f131256c = t11;
            this.f131257d = z11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131251b, this.f131252c, this.f131253d));
    }

    public C34659c0(InterfaceC34344e0<T> interfaceC34344e0, long j11, T t11, boolean z11) {
        super(interfaceC34344e0);
        this.f131251b = j11;
        this.f131252c = t11;
        this.f131253d = z11;
    }
}
