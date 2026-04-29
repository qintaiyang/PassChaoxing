package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34653a0<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f131220b;

    /* renamed from: c */
    public final InterfaceC39432g<? super Throwable> f131221c;

    /* renamed from: d */
    public final InterfaceC39426a f131222d;

    /* renamed from: e */
    public final InterfaceC39426a f131223e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.a0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131224a;

        /* renamed from: b */
        public final InterfaceC39432g<? super T> f131225b;

        /* renamed from: c */
        public final InterfaceC39432g<? super Throwable> f131226c;

        /* renamed from: d */
        public final InterfaceC39426a f131227d;

        /* renamed from: e */
        public final InterfaceC39426a f131228e;

        /* renamed from: f */
        public InterfaceC34340b f131229f;

        /* renamed from: g */
        public boolean f131230g;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131229f.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131229f.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131230g) {
                return;
            }
            try {
                this.f131227d.run();
                this.f131230g = true;
                this.f131224a.onComplete();
                try {
                    this.f131228e.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                onError(th3);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131230g) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131230g = true;
            try {
                this.f131226c.accept(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f131224a.onError(th2);
            try {
                this.f131228e.run();
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(th4);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (this.f131230g) {
                return;
            }
            try {
                this.f131225b.accept(t11);
                this.f131224a.onNext(t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f131229f.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131229f, interfaceC34340b)) {
                this.f131229f = interfaceC34340b;
                this.f131224a.onSubscribe(this);
            }
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
            this.f131224a = interfaceC34352g0;
            this.f131225b = interfaceC39432g;
            this.f131226c = interfaceC39432g2;
            this.f131227d = interfaceC39426a;
            this.f131228e = interfaceC39426a2;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new a(interfaceC34352g0, this.f131220b, this.f131221c, this.f131222d, this.f131223e));
    }

    public C34653a0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
        super(interfaceC34344e0);
        this.f131220b = interfaceC39432g;
        this.f131221c = interfaceC39432g2;
        this.f131222d = interfaceC39426a;
        this.f131223e = interfaceC39426a2;
    }
}
