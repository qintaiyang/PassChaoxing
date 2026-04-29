package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableDoFinally extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129953a;

    /* renamed from: b */
    public final InterfaceC39426a f129954b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DoFinallyObserver extends AtomicInteger implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = 4109457741734051389L;
        final InterfaceC34337d downstream;
        final InterfaceC39426a onFinally;
        InterfaceC34340b upstream;

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            runFinally();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public DoFinallyObserver(InterfaceC34337d interfaceC34337d, InterfaceC39426a interfaceC39426a) {
            this.downstream = interfaceC34337d;
            this.onFinally = interfaceC39426a;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f129953a.mo137903d(new DoFinallyObserver(interfaceC34337d, this.f129954b));
    }

    public CompletableDoFinally(InterfaceC34351g interfaceC34351g, InterfaceC39426a interfaceC39426a) {
        this.f129953a = interfaceC34351g;
        this.f129954b = interfaceC39426a;
    }
}
