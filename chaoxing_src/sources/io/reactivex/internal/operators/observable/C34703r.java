package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.observers.AbstractC34843d;
import io.reactivex.observers.C34851l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34703r<T, U> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> f131477b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.r$a */
    public static final class a<T, U> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131478a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> f131479b;

        /* renamed from: c */
        public InterfaceC34340b f131480c;

        /* renamed from: d */
        public final AtomicReference<InterfaceC34340b> f131481d = new AtomicReference<>();

        /* renamed from: e */
        public volatile long f131482e;

        /* renamed from: f */
        public boolean f131483f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.observable.r$a$a, reason: collision with other inner class name */
        public static final class C42239a<T, U> extends AbstractC34843d<U> {

            /* renamed from: b */
            public final a<T, U> f131484b;

            /* renamed from: c */
            public final long f131485c;

            /* renamed from: d */
            public final T f131486d;

            /* renamed from: e */
            public boolean f131487e;

            /* renamed from: f */
            public final AtomicBoolean f131488f = new AtomicBoolean();

            /* renamed from: b */
            public void m138361b() {
                if (this.f131488f.compareAndSet(false, true)) {
                    this.f131484b.m138360a(this.f131485c, this.f131486d);
                }
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onComplete() {
                if (this.f131487e) {
                    return;
                }
                this.f131487e = true;
                m138361b();
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onError(Throwable th2) {
                if (this.f131487e) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f131487e = true;
                    this.f131484b.onError(th2);
                }
            }

            @Override // io.reactivex.InterfaceC34352g0
            public void onNext(U u11) {
                if (this.f131487e) {
                    return;
                }
                this.f131487e = true;
                dispose();
                m138361b();
            }

            public C42239a(a<T, U> aVar, long j11, T t11) {
                this.f131484b = aVar;
                this.f131485c = j11;
                this.f131486d = t11;
            }
        }

        /* renamed from: a */
        public void m138360a(long j11, T t11) {
            if (j11 == this.f131482e) {
                this.f131478a.onNext(t11);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131480c.dispose();
            DisposableHelper.dispose(this.f131481d);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131480c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131483f) {
                return;
            }
            this.f131483f = true;
            InterfaceC34340b interfaceC34340b = this.f131481d.get();
            if (interfaceC34340b != DisposableHelper.DISPOSED) {
                C42239a c42239a = (C42239a) interfaceC34340b;
                if (c42239a != null) {
                    c42239a.m138361b();
                }
                DisposableHelper.dispose(this.f131481d);
                this.f131478a.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.f131481d);
            this.f131478a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131483f) {
                return;
            }
            long j11 = this.f131482e + 1;
            this.f131482e = j11;
            InterfaceC34340b interfaceC34340b = this.f131481d.get();
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            try {
                InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131479b.apply(t11), "The ObservableSource supplied is null");
                C42239a c42239a = new C42239a(this, j11, t11);
                if (C0959k.m1530a(this.f131481d, interfaceC34340b, c42239a)) {
                    interfaceC34344e0.subscribe(c42239a);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                dispose();
                this.f131478a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131480c, interfaceC34340b)) {
                this.f131480c = interfaceC34340b;
                this.f131478a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
            this.f131478a = interfaceC34352g0;
            this.f131479b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(new C34851l(interfaceC34352g0), this.f131477b));
    }

    public C34703r(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
        super(interfaceC34344e0);
        this.f131477b = interfaceC39440o;
    }
}
