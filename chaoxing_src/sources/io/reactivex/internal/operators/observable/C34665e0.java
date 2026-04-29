package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34665e0<T> extends AbstractC34356i0<T> implements InterfaceC40180d<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131287a;

    /* renamed from: b */
    public final long f131288b;

    /* renamed from: c */
    public final T f131289c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.e0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131290a;

        /* renamed from: b */
        public final long f131291b;

        /* renamed from: c */
        public final T f131292c;

        /* renamed from: d */
        public InterfaceC34340b f131293d;

        /* renamed from: e */
        public long f131294e;

        /* renamed from: f */
        public boolean f131295f;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131293d.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131293d.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131295f) {
                return;
            }
            this.f131295f = true;
            T t11 = this.f131292c;
            if (t11 != null) {
                this.f131290a.onSuccess(t11);
            } else {
                this.f131290a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131295f) {
                C41128a.m166350Y(th2);
            } else {
                this.f131295f = true;
                this.f131290a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131295f) {
                return;
            }
            long j11 = this.f131294e;
            if (j11 != this.f131291b) {
                this.f131294e = j11 + 1;
                return;
            }
            this.f131295f = true;
            this.f131293d.dispose();
            this.f131290a.onSuccess(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131293d, interfaceC34340b)) {
                this.f131293d = interfaceC34340b;
                this.f131290a.onSubscribe(this);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, long j11, T t11) {
            this.f131290a = interfaceC34826l0;
            this.f131291b = j11;
            this.f131292c = t11;
        }
    }

    @Override // t40.InterfaceC40180d
    /* renamed from: a */
    public AbstractC34882z<T> mo138299a() {
        return C41128a.m166343R(new C34659c0(this.f131287a, this.f131288b, this.f131289c, true));
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131287a.subscribe(new a(interfaceC34826l0, this.f131288b, this.f131289c));
    }

    public C34665e0(InterfaceC34344e0<T> interfaceC34344e0, long j11, T t11) {
        this.f131287a = interfaceC34344e0;
        this.f131288b = j11;
        this.f131289c = t11;
    }
}
