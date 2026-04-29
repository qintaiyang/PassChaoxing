package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableAndThenCompletable extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129931a;

    /* renamed from: b */
    public final InterfaceC34351g f129932b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SourceObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = -4101678820158072998L;
        final InterfaceC34337d actualObserver;
        final InterfaceC34351g next;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.next.mo137903d(new C34411a(this, this.actualObserver));
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.actualObserver.onError(th2);
        }

        public SourceObserver(InterfaceC34337d interfaceC34337d, InterfaceC34351g interfaceC34351g) {
            this.actualObserver = interfaceC34337d;
            this.next = interfaceC34351g;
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
                this.actualObserver.onSubscribe(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.CompletableAndThenCompletable$a */
    public static final class C34411a implements InterfaceC34337d {

        /* renamed from: a */
        public final AtomicReference<InterfaceC34340b> f129933a;

        /* renamed from: b */
        public final InterfaceC34337d f129934b;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.f129934b.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.f129934b.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.replace(this.f129933a, interfaceC34340b);
        }

        public C34411a(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34337d interfaceC34337d) {
            this.f129933a = atomicReference;
            this.f129934b = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129931a.mo137903d(new SourceObserver(interfaceC34337d, this.f129932b));
    }

    public CompletableAndThenCompletable(InterfaceC34351g interfaceC34351g, InterfaceC34351g interfaceC34351g2) {
        this.f129931a = interfaceC34351g;
        this.f129932b = interfaceC34351g2;
    }
}
