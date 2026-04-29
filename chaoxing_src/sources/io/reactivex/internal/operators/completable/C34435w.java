package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34435w extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f130027a;

    /* renamed from: b */
    public final InterfaceC39432g<? super InterfaceC34340b> f130028b;

    /* renamed from: c */
    public final InterfaceC39432g<? super Throwable> f130029c;

    /* renamed from: d */
    public final InterfaceC39426a f130030d;

    /* renamed from: e */
    public final InterfaceC39426a f130031e;

    /* renamed from: f */
    public final InterfaceC39426a f130032f;

    /* renamed from: g */
    public final InterfaceC39426a f130033g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.w$a */
    public final class a implements InterfaceC34337d, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34337d f130034a;

        /* renamed from: b */
        public InterfaceC34340b f130035b;

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130034a = interfaceC34337d;
        }

        /* renamed from: a */
        public void m138187a() {
            try {
                C34435w.this.f130032f.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            try {
                C34435w.this.f130033g.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            this.f130035b.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130035b.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.f130035b == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                C34435w.this.f130030d.run();
                C34435w.this.f130031e.run();
                this.f130034a.onComplete();
                m138187a();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130034a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (this.f130035b == DisposableHelper.DISPOSED) {
                C41128a.m166350Y(th2);
                return;
            }
            try {
                C34435w.this.f130029c.accept(th2);
                C34435w.this.f130031e.run();
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f130034a.onError(th2);
            m138187a();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            try {
                C34435w.this.f130028b.accept(interfaceC34340b);
                if (DisposableHelper.validate(this.f130035b, interfaceC34340b)) {
                    this.f130035b = interfaceC34340b;
                    this.f130034a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                interfaceC34340b.dispose();
                this.f130035b = DisposableHelper.DISPOSED;
                EmptyDisposable.error(th2, this.f130034a);
            }
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130027a.mo137903d(new a(interfaceC34337d));
    }

    public C34435w(InterfaceC34351g interfaceC34351g, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2, InterfaceC39426a interfaceC39426a3, InterfaceC39426a interfaceC39426a4) {
        this.f130027a = interfaceC34351g;
        this.f130028b = interfaceC39432g;
        this.f130029c = interfaceC39432g2;
        this.f130030d = interfaceC39426a;
        this.f130031e = interfaceC39426a2;
        this.f130032f = interfaceC39426a3;
        this.f130033g = interfaceC39426a4;
    }
}
