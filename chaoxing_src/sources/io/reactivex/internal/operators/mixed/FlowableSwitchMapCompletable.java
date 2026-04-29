package io.reactivex.internal.operators.mixed;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableSwitchMapCompletable<T> extends AbstractC34329a {

    /* renamed from: a */
    public final AbstractC34821j<T> f130895a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130896b;

    /* renamed from: c */
    public final boolean f130897c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SwitchMapCompletableObserver<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: h */
        public static final SwitchMapInnerObserver f130898h = new SwitchMapInnerObserver(null);

        /* renamed from: a */
        public final InterfaceC34337d f130899a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130900b;

        /* renamed from: c */
        public final boolean f130901c;

        /* renamed from: d */
        public final AtomicThrowable f130902d = new AtomicThrowable();

        /* renamed from: e */
        public final AtomicReference<SwitchMapInnerObserver> f130903e = new AtomicReference<>();

        /* renamed from: f */
        public volatile boolean f130904f;

        /* renamed from: g */
        public Subscription f130905g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class SwitchMapInnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = -8003404460084760287L;
            final SwitchMapCompletableObserver<?> parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.m138281b(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.m138282c(this, th2);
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

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130904f = true;
            if (this.f130903e.get() == null) {
                Throwable thTerminate = this.f130902d.terminate();
                if (thTerminate == null) {
                    this.f130899a.onComplete();
                } else {
                    this.f130899a.onError(thTerminate);
                }
            }
        }

        /* renamed from: a */
        public void m138280a() {
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.f130903e;
            SwitchMapInnerObserver switchMapInnerObserver = f130898h;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet == null || andSet == switchMapInnerObserver) {
                return;
            }
            andSet.dispose();
        }

        /* renamed from: b */
        public void m138281b(SwitchMapInnerObserver switchMapInnerObserver) {
            if (C0959k.m1530a(this.f130903e, switchMapInnerObserver, null) && this.f130904f) {
                Throwable thTerminate = this.f130902d.terminate();
                if (thTerminate == null) {
                    this.f130899a.onComplete();
                } else {
                    this.f130899a.onError(thTerminate);
                }
            }
        }

        /* renamed from: c */
        public void m138282c(SwitchMapInnerObserver switchMapInnerObserver, Throwable th2) {
            if (!C0959k.m1530a(this.f130903e, switchMapInnerObserver, null) || !this.f130902d.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.f130901c) {
                if (this.f130904f) {
                    this.f130899a.onError(this.f130902d.terminate());
                    return;
                }
                return;
            }
            dispose();
            Throwable thTerminate = this.f130902d.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.f130899a.onError(thTerminate);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130905g.cancel();
            m138280a();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130903e.get() == f130898h;
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!this.f130902d.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.f130901c) {
                onComplete();
                return;
            }
            m138280a();
            Throwable thTerminate = this.f130902d.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.f130899a.onError(thTerminate);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.f130900b.apply(t11), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f130903e.get();
                    if (switchMapInnerObserver == f130898h) {
                        return;
                    }
                } while (!C0959k.m1530a(this.f130903e, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.dispose();
                }
                interfaceC34351g.mo137903d(switchMapInnerObserver2);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130905g.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130905g, subscription)) {
                this.f130905g = subscription;
                this.f130899a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public SwitchMapCompletableObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
            this.f130899a = interfaceC34337d;
            this.f130900b = interfaceC39440o;
            this.f130901c = z11;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130895a.subscribe((InterfaceC34831o) new SwitchMapCompletableObserver(interfaceC34337d, this.f130896b, this.f130897c));
    }

    public FlowableSwitchMapCompletable(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        this.f130895a = abstractC34821j;
        this.f130896b = interfaceC39440o;
        this.f130897c = z11;
    }
}
