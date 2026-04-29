package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34811g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableMergeWithCompletable<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34351g f131061b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeWithObserver<T> extends AtomicInteger implements InterfaceC34352g0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -4592979584110982903L;
        final InterfaceC34352g0<? super T> downstream;
        volatile boolean mainDone;
        volatile boolean otherDone;
        final AtomicReference<InterfaceC34340b> mainDisposable = new AtomicReference<>();
        final OtherObserver otherObserver = new OtherObserver(this);
        final AtomicThrowable error = new AtomicThrowable();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class OtherObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<?> parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.otherComplete();
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.otherError(th2);
            }

            public OtherObserver(MergeWithObserver<?> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                C34811g.m138470a(this.downstream, this, this.error);
            }
        }

        public void otherComplete() {
            this.otherDone = true;
            if (this.mainDone) {
                C34811g.m138470a(this.downstream, this, this.error);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.otherObserver);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            C34811g.m138474e(this.downstream, t11, this, this.error);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.mainDisposable, interfaceC34340b);
        }

        public void otherError(Throwable th2) {
            DisposableHelper.dispose(this.mainDisposable);
            C34811g.m138472c(this.downstream, th2, this, this.error);
        }

        public MergeWithObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
            this.downstream = interfaceC34352g0;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(mergeWithObserver);
        this.f131219a.subscribe(mergeWithObserver);
        this.f131061b.mo137903d(mergeWithObserver.otherObserver);
    }

    public ObservableMergeWithCompletable(AbstractC34882z<T> abstractC34882z, InterfaceC34351g interfaceC34351g) {
        super(abstractC34882z);
        this.f131061b = interfaceC34351g;
    }
}
