package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableTakeUntilCompletable extends AbstractC34329a {

    /* renamed from: a */
    public final AbstractC34329a f129966a;

    /* renamed from: b */
    public final InterfaceC34351g f129967b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TakeUntilMainObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = 3533011714830024923L;
        final InterfaceC34337d downstream;
        final OtherObserver other = new OtherObserver(this);
        final AtomicBoolean once = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class OtherObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = 5176264485428790318L;
            final TakeUntilMainObserver parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.innerError(th2);
            }

            public OtherObserver(TakeUntilMainObserver takeUntilMainObserver) {
                this.parent = takeUntilMainObserver;
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                DisposableHelper.dispose(this.other);
            }
        }

        public void innerComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
            }
        }

        public void innerError(Throwable th2) {
            if (!this.once.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this);
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.once.get();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (!this.once.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this.other);
                this.downstream.onError(th2);
            }
        }

        public TakeUntilMainObserver(InterfaceC34337d interfaceC34337d) {
            this.downstream = interfaceC34337d;
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(interfaceC34337d);
        interfaceC34337d.onSubscribe(takeUntilMainObserver);
        this.f129967b.mo137903d(takeUntilMainObserver.other);
        this.f129966a.mo137903d(takeUntilMainObserver);
    }

    public CompletableTakeUntilCompletable(AbstractC34329a abstractC34329a, InterfaceC34351g interfaceC34351g) {
        this.f129966a = abstractC34329a;
        this.f129967b = interfaceC34351g;
    }
}
