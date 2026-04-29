package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.C34409o;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleResumeNext<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131778a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34832o0<? extends T>> f131779b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResumeMainSingleObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -5314538511045349925L;
        final InterfaceC34826l0<? super T> downstream;
        final InterfaceC39440o<? super Throwable, ? extends InterfaceC34832o0<? extends T>> nextFunction;

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            try {
                ((InterfaceC34832o0) C34394a.m138170g(this.nextFunction.apply(th2), "The nextFunction returned a null SingleSource.")).mo138075d(new C34409o(this, this.downstream));
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }

        public ResumeMainSingleObserver(InterfaceC34826l0<? super T> interfaceC34826l0, InterfaceC39440o<? super Throwable, ? extends InterfaceC34832o0<? extends T>> interfaceC39440o) {
            this.downstream = interfaceC34826l0;
            this.nextFunction = interfaceC39440o;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131778a.mo138075d(new ResumeMainSingleObserver(interfaceC34826l0, this.f131779b));
    }

    public SingleResumeNext(InterfaceC34832o0<? extends T> interfaceC34832o0, InterfaceC39440o<? super Throwable, ? extends InterfaceC34832o0<? extends T>> interfaceC39440o) {
        this.f131778a = interfaceC34832o0;
        this.f131779b = interfaceC39440o;
    }
}
