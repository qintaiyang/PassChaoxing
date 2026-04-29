package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import s40.InterfaceC39990c;
import t40.InterfaceC40183g;
import u40.AbstractC40440a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservablePublishAlt<T> extends AbstractC40440a<T> implements InterfaceC40183g<T>, InterfaceC39990c {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131077a;

    /* renamed from: b */
    public final AtomicReference<PublishConnection<T>> f131078b = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishConnection<T> extends AtomicReference<InnerDisposable<T>[]> implements InterfaceC34352g0<T>, InterfaceC34340b {
        static final InnerDisposable[] EMPTY = new InnerDisposable[0];
        static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
        private static final long serialVersionUID = -3251430252873581268L;
        final AtomicReference<PublishConnection<T>> current;
        Throwable error;
        final AtomicBoolean connect = new AtomicBoolean();
        final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            getAndSet(TERMINATED);
            C0959k.m1530a(this.current, this, null);
            DisposableHelper.dispose(this.upstream);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.upstream.lazySet(DisposableHelper.DISPOSED);
            for (InnerDisposable<T> innerDisposable : getAndSet(TERMINATED)) {
                innerDisposable.downstream.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.error = th2;
            this.upstream.lazySet(DisposableHelper.DISPOSED);
            for (InnerDisposable<T> innerDisposable : getAndSet(TERMINATED)) {
                innerDisposable.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            DisposableHelper.setOnce(this.upstream, interfaceC34340b);
        }

        public PublishConnection(AtomicReference<PublishConnection<T>> atomicReference) {
            this.current = atomicReference;
            lazySet(EMPTY);
        }

        public boolean add(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = get();
                if (innerDisposableArr == TERMINATED) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == TERMINATED) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            for (InnerDisposable<T> innerDisposable : get()) {
                innerDisposable.downstream.onNext(t11);
            }
        }

        public void remove(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            if (innerDisposableArr[i11] == innerDisposable) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                            break;
                        }
                    }
                    if (i11 >= 0) {
                        innerDisposableArr2 = EMPTY;
                        if (length != 1) {
                            innerDisposableArr2 = new InnerDisposable[length - 1];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, i11);
                            System.arraycopy(innerDisposableArr, i11 + 1, innerDisposableArr2, i11, (length - i11) - 1);
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(innerDisposableArr, innerDisposableArr2));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerDisposable<T> extends AtomicReference<PublishConnection<T>> implements InterfaceC34340b {
        private static final long serialVersionUID = 7463222674719692880L;
        final InterfaceC34352g0<? super T> downstream;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            PublishConnection<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.remove(this);
            }
        }

        public InnerDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, PublishConnection<T> publishConnection) {
            this.downstream = interfaceC34352g0;
            lazySet(publishConnection);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }
    }

    @Override // s40.InterfaceC39990c
    /* renamed from: b */
    public void mo138230b(InterfaceC34340b interfaceC34340b) {
        C0959k.m1530a(this.f131078b, (PublishConnection) interfaceC34340b, null);
    }

    @Override // u40.AbstractC40440a
    /* renamed from: j */
    public void mo138325j(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        PublishConnection<T> publishConnection;
        while (true) {
            publishConnection = this.f131078b.get();
            if (publishConnection != null && !publishConnection.isDisposed()) {
                break;
            }
            PublishConnection<T> publishConnection2 = new PublishConnection<>(this.f131078b);
            if (C0959k.m1530a(this.f131078b, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        boolean z11 = false;
        if (!publishConnection.connect.get() && publishConnection.connect.compareAndSet(false, true)) {
            z11 = true;
        }
        try {
            interfaceC39432g.accept(publishConnection);
            if (z11) {
                this.f131077a.subscribe(publishConnection);
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @Override // t40.InterfaceC40183g
    public InterfaceC34344e0<T> source() {
        return this.f131077a;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        PublishConnection<T> publishConnection;
        while (true) {
            publishConnection = this.f131078b.get();
            if (publishConnection != null) {
                break;
            }
            PublishConnection<T> publishConnection2 = new PublishConnection<>(this.f131078b);
            if (C0959k.m1530a(this.f131078b, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        InnerDisposable<T> innerDisposable = new InnerDisposable<>(interfaceC34352g0, publishConnection);
        interfaceC34352g0.onSubscribe(innerDisposable);
        if (publishConnection.add(innerDisposable)) {
            if (innerDisposable.isDisposed()) {
                publishConnection.remove(innerDisposable);
            }
        } else {
            Throwable th2 = publishConnection.error;
            if (th2 != null) {
                interfaceC34352g0.onError(th2);
            } else {
                interfaceC34352g0.onComplete();
            }
        }
    }

    public ObservablePublishAlt(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131077a = interfaceC34344e0;
    }
}
