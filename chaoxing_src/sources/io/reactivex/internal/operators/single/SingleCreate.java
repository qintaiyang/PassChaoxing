package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34824k0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34828m0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39431f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleCreate<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34828m0<T> f131743a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Emitter<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34824k0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -2467358622224974244L;
        final InterfaceC34826l0<? super T> downstream;

        @Override // io.reactivex.InterfaceC34824k0
        public void setCancellable(InterfaceC39431f interfaceC39431f) {
            setDisposable(new CancellableDisposable(interfaceC39431f));
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }

        @Override // io.reactivex.InterfaceC34824k0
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

        public Emitter(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.downstream = interfaceC34826l0;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.InterfaceC34824k0, io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34824k0
        public void onError(Throwable th2) {
            if (!tryOnError(th2)) {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34824k0
        public void onSuccess(T t11) {
            InterfaceC34340b andSet;
            InterfaceC34340b interfaceC34340b = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (interfaceC34340b != disposableHelper && (andSet = getAndSet(disposableHelper)) != disposableHelper) {
                try {
                    if (t11 == null) {
                        this.downstream.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        this.downstream.onSuccess(t11);
                    }
                    if (andSet != null) {
                        andSet.dispose();
                    }
                } catch (Throwable th2) {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                    throw th2;
                }
            }
        }

        @Override // io.reactivex.InterfaceC34824k0
        public void setDisposable(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.set(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        Emitter emitter = new Emitter(interfaceC34826l0);
        interfaceC34826l0.onSubscribe(emitter);
        try {
            this.f131743a.mo2140a(emitter);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            emitter.onError(th2);
        }
    }

    public SingleCreate(InterfaceC34828m0<T> interfaceC34828m0) {
        this.f131743a = interfaceC34828m0;
    }
}
