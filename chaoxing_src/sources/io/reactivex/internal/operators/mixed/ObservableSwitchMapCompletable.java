package io.reactivex.internal.operators.mixed;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableSwitchMapCompletable<T> extends AbstractC34329a {

    /* renamed from: a */
    public final AbstractC34882z<T> f130928a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130929b;

    /* renamed from: c */
    public final boolean f130930c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchMapCompletableObserver<T> implements InterfaceC34352g0<T>, InterfaceC34340b {

        /* renamed from: h */
        public static final SwitchMapInnerObserver f130931h = new SwitchMapInnerObserver(null);

        /* renamed from: a */
        public final InterfaceC34337d f130932a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130933b;

        /* renamed from: c */
        public final boolean f130934c;

        /* renamed from: d */
        public final AtomicThrowable f130935d = new AtomicThrowable();

        /* renamed from: e */
        public final AtomicReference<SwitchMapInnerObserver> f130936e = new AtomicReference<>();

        /* renamed from: f */
        public volatile boolean f130937f;

        /* renamed from: g */
        public InterfaceC34340b f130938g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class SwitchMapInnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = -8003404460084760287L;
            final SwitchMapCompletableObserver<?> parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.m138284b(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.m138285c(this, th2);
            }

            public SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.parent = switchMapCompletableObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f130937f = true;
            if (this.f130936e.get() == null) {
                Throwable thTerminate = this.f130935d.terminate();
                if (thTerminate == null) {
                    this.f130932a.onComplete();
                } else {
                    this.f130932a.onError(thTerminate);
                }
            }
        }

        /* renamed from: a */
        public void m138283a() {
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.f130936e;
            SwitchMapInnerObserver switchMapInnerObserver = f130931h;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet == null || andSet == switchMapInnerObserver) {
                return;
            }
            andSet.dispose();
        }

        /* renamed from: b */
        public void m138284b(SwitchMapInnerObserver switchMapInnerObserver) {
            if (C0959k.m1530a(this.f130936e, switchMapInnerObserver, null) && this.f130937f) {
                Throwable thTerminate = this.f130935d.terminate();
                if (thTerminate == null) {
                    this.f130932a.onComplete();
                } else {
                    this.f130932a.onError(thTerminate);
                }
            }
        }

        /* renamed from: c */
        public void m138285c(SwitchMapInnerObserver switchMapInnerObserver, Throwable th2) {
            if (!C0959k.m1530a(this.f130936e, switchMapInnerObserver, null) || !this.f130935d.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.f130934c) {
                if (this.f130937f) {
                    this.f130932a.onError(this.f130935d.terminate());
                    return;
                }
                return;
            }
            dispose();
            Throwable thTerminate = this.f130935d.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.f130932a.onError(thTerminate);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130938g.dispose();
            m138283a();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130936e.get() == f130931h;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (!this.f130935d.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.f130934c) {
                onComplete();
                return;
            }
            m138283a();
            Throwable thTerminate = this.f130935d.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.f130932a.onError(thTerminate);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.f130933b.apply(t11), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f130936e.get();
                    if (switchMapInnerObserver == f130931h) {
                        return;
                    }
                } while (!C0959k.m1530a(this.f130936e, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.dispose();
                }
                interfaceC34351g.mo137903d(switchMapInnerObserver2);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130938g.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f130938g, interfaceC34340b)) {
                this.f130938g = interfaceC34340b;
                this.f130932a.onSubscribe(this);
            }
        }

        public SwitchMapCompletableObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
            this.f130932a = interfaceC34337d;
            this.f130933b = interfaceC39440o;
            this.f130934c = z11;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        if (C34603b.m138286a(this.f130928a, this.f130929b, interfaceC34337d)) {
            return;
        }
        this.f130928a.subscribe(new SwitchMapCompletableObserver(interfaceC34337d, this.f130929b, this.f130930c));
    }

    public ObservableSwitchMapCompletable(AbstractC34882z<T> abstractC34882z, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        this.f130928a = abstractC34882z;
        this.f130929b = interfaceC39440o;
        this.f130930c = z11;
    }
}
