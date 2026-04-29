package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.schedulers.C34866d;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34714u1<T> extends AbstractC34652a<T, C34866d<T>> {

    /* renamed from: b */
    public final AbstractC34354h0 f131530b;

    /* renamed from: c */
    public final TimeUnit f131531c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.u1$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super C34866d<T>> f131532a;

        /* renamed from: b */
        public final TimeUnit f131533b;

        /* renamed from: c */
        public final AbstractC34354h0 f131534c;

        /* renamed from: d */
        public long f131535d;

        /* renamed from: e */
        public InterfaceC34340b f131536e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131536e.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131536e.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131532a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131532a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            long jMo137965e = this.f131534c.mo137965e(this.f131533b);
            long j11 = this.f131535d;
            this.f131535d = jMo137965e;
            this.f131532a.onNext(new C34866d(t11, jMo137965e - j11, this.f131533b));
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131536e, interfaceC34340b)) {
                this.f131536e = interfaceC34340b;
                this.f131535d = this.f131534c.mo137965e(this.f131533b);
                this.f131532a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super C34866d<T>> interfaceC34352g0, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.f131532a = interfaceC34352g0;
            this.f131534c = abstractC34354h0;
            this.f131533b = timeUnit;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super C34866d<T>> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131531c, this.f131530b));
    }

    public C34714u1(InterfaceC34344e0<T> interfaceC34344e0, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        super(interfaceC34344e0);
        this.f131530b = abstractC34354h0;
        this.f131531c = timeUnit;
    }
}
