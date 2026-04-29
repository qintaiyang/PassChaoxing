package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34335c;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34343e;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39431f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableCreate extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34343e f129947a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Emitter extends AtomicReference<InterfaceC34340b> implements InterfaceC34335c, InterfaceC34340b {
        private static final long serialVersionUID = -2467358622224974244L;
        final InterfaceC34337d downstream;

        @Override // io.reactivex.InterfaceC34335c
        public void setCancellable(InterfaceC39431f interfaceC39431f) {
            setDisposable(new CancellableDisposable(interfaceC39431f));
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }

        @Override // io.reactivex.InterfaceC34335c
        public boolean tryOnError(Throwable th2) {
            InterfaceC34340b andSet;
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return false;
            }
            try {
                this.downstream.onError(th2);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        public Emitter(InterfaceC34337d interfaceC34337d) {
            this.downstream = interfaceC34337d;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34335c, io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34335c
        public void onComplete() {
            InterfaceC34340b andSet;
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && (andSet = getAndSet(disposableHelper)) != disposableHelper) {
                try {
                    this.downstream.onComplete();
                } finally {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            }
        }

        @Override // io.reactivex.InterfaceC34335c
        public void onError(Throwable th2) {
            if (!tryOnError(th2)) {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34335c
        public void setDisposable(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.set(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        Emitter emitter = new Emitter(interfaceC34337d);
        interfaceC34337d.onSubscribe(emitter);
        try {
            this.f129947a.mo137955a(emitter);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            emitter.onError(th2);
        }
    }

    public CompletableCreate(InterfaceC34343e interfaceC34343e) {
        this.f129947a = interfaceC34343e;
    }
}
