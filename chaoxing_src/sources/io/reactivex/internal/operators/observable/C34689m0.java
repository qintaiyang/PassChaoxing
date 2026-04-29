package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34396b;
import java.util.Iterator;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34689m0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Iterable<? extends T> f131402a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.m0$a */
    public static final class a<T> extends AbstractC34396b<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<? super T> f131403a;

        /* renamed from: b */
        public final Iterator<? extends T> f131404b;

        /* renamed from: c */
        public volatile boolean f131405c;

        /* renamed from: d */
        public boolean f131406d;

        /* renamed from: e */
        public boolean f131407e;

        /* renamed from: f */
        public boolean f131408f;

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f131407e = true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131405c = true;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 1) == 0) {
                return 0;
            }
            this.f131406d = true;
            return 1;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131405c;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f131407e;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() {
            if (this.f131407e) {
                return null;
            }
            if (!this.f131408f) {
                this.f131408f = true;
            } else if (!this.f131404b.hasNext()) {
                this.f131407e = true;
                return null;
            }
            return (T) C34394a.m138170g(this.f131404b.next(), "The iterator returned a null value");
        }

        public a(InterfaceC34352g0<? super T> interfaceC34352g0, Iterator<? extends T> it) {
            this.f131403a = interfaceC34352g0;
            this.f131404b = it;
        }

        /* renamed from: a */
        public void m138357a() {
            while (!isDisposed()) {
                try {
                    this.f131403a.onNext(C34394a.m138170g(this.f131404b.next(), "The iterator returned a null value"));
                    if (!isDisposed()) {
                        try {
                            if (!this.f131404b.hasNext()) {
                                if (!isDisposed()) {
                                    this.f131403a.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.f131403a.onError(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.f131403a.onError(th3);
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            Iterator<? extends T> it = this.f131402a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(interfaceC34352g0);
                    return;
                }
                a aVar = new a(interfaceC34352g0, it);
                interfaceC34352g0.onSubscribe(aVar);
                if (aVar.f131406d) {
                    return;
                }
                aVar.m138357a();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptyDisposable.error(th2, interfaceC34352g0);
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            EmptyDisposable.error(th3, interfaceC34352g0);
        }
    }

    public C34689m0(Iterable<? extends T> iterable) {
        this.f131402a = iterable;
    }
}
