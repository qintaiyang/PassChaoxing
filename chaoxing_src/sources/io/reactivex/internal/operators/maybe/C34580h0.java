package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34580h0<T> extends AbstractC34565a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super InterfaceC34340b> f130818b;

    /* renamed from: c */
    public final InterfaceC39432g<? super T> f130819c;

    /* renamed from: d */
    public final InterfaceC39432g<? super Throwable> f130820d;

    /* renamed from: e */
    public final InterfaceC39426a f130821e;

    /* renamed from: f */
    public final InterfaceC39426a f130822f;

    /* renamed from: g */
    public final InterfaceC39426a f130823g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.h0$a */
    public static final class a<T> implements InterfaceC34876t<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130824a;

        /* renamed from: b */
        public final C34580h0<T> f130825b;

        /* renamed from: c */
        public InterfaceC34340b f130826c;

        /* renamed from: a */
        public void m138277a() {
            try {
                this.f130825b.f130822f.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        /* renamed from: b */
        public void m138278b(Throwable th2) {
            try {
                this.f130825b.f130820d.accept(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f130826c = DisposableHelper.DISPOSED;
            this.f130824a.onError(th2);
            m138277a();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            try {
                this.f130825b.f130823g.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            this.f130826c.dispose();
            this.f130826c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130826c.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            InterfaceC34340b interfaceC34340b = this.f130826c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper) {
                return;
            }
            try {
                this.f130825b.f130821e.run();
                this.f130826c = disposableHelper;
                this.f130824a.onComplete();
                m138277a();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                m138278b(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            if (this.f130826c == DisposableHelper.DISPOSED) {
                C41128a.m166350Y(th2);
            } else {
                m138278b(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130826c, interfaceC34340b)) {
                try {
                    this.f130825b.f130818b.accept(interfaceC34340b);
                    this.f130826c = interfaceC34340b;
                    this.f130824a.onSubscribe(this);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    interfaceC34340b.dispose();
                    this.f130826c = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th2, this.f130824a);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            InterfaceC34340b interfaceC34340b = this.f130826c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper) {
                return;
            }
            try {
                this.f130825b.f130819c.accept(t11);
                this.f130826c = disposableHelper;
                this.f130824a.onSuccess(t11);
                m138277a();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                m138278b(th2);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, C34580h0<T> c34580h0) {
            this.f130824a = interfaceC34876t;
            this.f130825b = c34580h0;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130777a.subscribe(new a(interfaceC34876t, this));
    }

    public C34580h0(InterfaceC34879w<T> interfaceC34879w, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39432g<? super T> interfaceC39432g2, InterfaceC39432g<? super Throwable> interfaceC39432g3, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2, InterfaceC39426a interfaceC39426a3) {
        super(interfaceC34879w);
        this.f130818b = interfaceC39432g;
        this.f130819c = interfaceC39432g2;
        this.f130820d = interfaceC39432g3;
        this.f130821e = interfaceC39426a;
        this.f130822f = interfaceC39426a2;
        this.f130823g = interfaceC39426a3;
    }
}
