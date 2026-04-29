package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableResumeNext extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f129962a;

    /* renamed from: b */
    public final InterfaceC39440o<? super Throwable, ? extends InterfaceC34351g> f129963b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResumeNextObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = 5018523762564524046L;
        final InterfaceC34337d downstream;
        final InterfaceC39440o<? super Throwable, ? extends InterfaceC34351g> errorMapper;
        boolean once;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (this.once) {
                this.downstream.onError(th2);
                return;
            }
            this.once = true;
            try {
                ((InterfaceC34351g) C34394a.m138170g(this.errorMapper.apply(th2), "The errorMapper returned a null CompletableSource")).mo137903d(this);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        public ResumeNextObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super Throwable, ? extends InterfaceC34351g> interfaceC39440o) {
            this.downstream = interfaceC34337d;
            this.errorMapper = interfaceC39440o;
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
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(interfaceC34337d, this.f129963b);
        interfaceC34337d.onSubscribe(resumeNextObserver);
        this.f129962a.mo137903d(resumeNextObserver);
    }

    public CompletableResumeNext(InterfaceC34351g interfaceC34351g, InterfaceC39440o<? super Throwable, ? extends InterfaceC34351g> interfaceC39440o) {
        this.f129962a = interfaceC34351g;
        this.f129963b = interfaceC39440o;
    }
}
