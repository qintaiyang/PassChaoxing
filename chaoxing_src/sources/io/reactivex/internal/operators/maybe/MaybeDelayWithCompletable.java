package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeDelayWithCompletable<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130712a;

    /* renamed from: b */
    public final InterfaceC34351g f130713b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OtherObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = 703409937383992161L;
        final InterfaceC34876t<? super T> downstream;
        final InterfaceC34879w<T> source;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.source.subscribe(new C34554a(this, this.downstream));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public OtherObserver(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC34879w<T> interfaceC34879w) {
            this.downstream = interfaceC34876t;
            this.source = interfaceC34879w;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable$a */
    public static final class C34554a<T> implements InterfaceC34876t<T> {

        /* renamed from: a */
        public final AtomicReference<InterfaceC34340b> f130714a;

        /* renamed from: b */
        public final InterfaceC34876t<? super T> f130715b;

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.f130715b.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.f130715b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f130714a, interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.f130715b.onSuccess(t11);
        }

        public C34554a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130714a = atomicReference;
            this.f130715b = interfaceC34876t;
        }
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130713b.mo137903d(new OtherObserver(interfaceC34876t, this.f130712a));
    }

    public MaybeDelayWithCompletable(InterfaceC34879w<T> interfaceC34879w, InterfaceC34351g interfaceC34351g) {
        this.f130712a = interfaceC34879w;
        this.f130713b = interfaceC34351g;
    }
}
