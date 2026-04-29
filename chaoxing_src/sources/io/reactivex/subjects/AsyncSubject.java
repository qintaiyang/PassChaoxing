package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AsyncSubject<T> extends AbstractC34870c<T> {

    /* renamed from: d */
    public static final AsyncDisposable[] f132182d = new AsyncDisposable[0];

    /* renamed from: e */
    public static final AsyncDisposable[] f132183e = new AsyncDisposable[0];

    /* renamed from: a */
    public final AtomicReference<AsyncDisposable<T>[]> f132184a = new AtomicReference<>(f132182d);

    /* renamed from: b */
    public Throwable f132185b;

    /* renamed from: c */
    public T f132186c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;

        public AsyncDisposable(InterfaceC34352g0<? super T> interfaceC34352g0, AsyncSubject<T> asyncSubject) {
            super(interfaceC34352g0);
            this.parent = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (super.tryDispose()) {
                this.parent.m138694q(this);
            }
        }

        public void onComplete() {
            if (!isDisposed()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (isDisposed()) {
                C41128a.m166350Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: l */
    public static <T> AsyncSubject<T> m138684l() {
        return new AsyncSubject<>();
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: f */
    public Throwable mo138685f() {
        if (this.f132184a.get() == f132183e) {
            return this.f132185b;
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return this.f132184a.get() == f132183e && this.f132185b == null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132184a.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return this.f132184a.get() == f132183e && this.f132185b != null;
    }

    /* renamed from: k */
    public boolean m138689k(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f132184a.get();
            if (asyncDisposableArr == f132183e) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!C0959k.m1530a(this.f132184a, asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    @InterfaceC38910f
    /* renamed from: m */
    public T m138690m() {
        if (this.f132184a.get() == f132183e) {
            return this.f132186c;
        }
        return null;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.f132184a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f132183e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            return;
        }
        T t11 = this.f132186c;
        AsyncDisposable<T>[] andSet = this.f132184a.getAndSet(asyncDisposableArr2);
        int i11 = 0;
        if (t11 == null) {
            int length = andSet.length;
            while (i11 < length) {
                andSet[i11].onComplete();
                i11++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i11 < length2) {
            andSet[i11].complete(t11);
            i11++;
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.f132184a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f132183e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132186c = null;
        this.f132185b = th2;
        for (AsyncDisposable<T> asyncDisposable : this.f132184a.getAndSet(asyncDisposableArr2)) {
            asyncDisposable.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132184a.get() == f132183e) {
            return;
        }
        this.f132186c = t11;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132184a.get() == f132183e) {
            interfaceC34340b.dispose();
        }
    }

    /* renamed from: p */
    public boolean m138693p() {
        return this.f132184a.get() == f132183e && this.f132186c != null;
    }

    /* renamed from: q */
    public void m138694q(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f132184a.get();
            int length = asyncDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (asyncDisposableArr[i11] == asyncDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                asyncDisposableArr2 = f132182d;
            } else {
                AsyncDisposable[] asyncDisposableArr3 = new AsyncDisposable[length - 1];
                System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i11);
                System.arraycopy(asyncDisposableArr, i11 + 1, asyncDisposableArr3, i11, (length - i11) - 1);
                asyncDisposableArr2 = asyncDisposableArr3;
            }
        } while (!C0959k.m1530a(this.f132184a, asyncDisposableArr, asyncDisposableArr2));
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(interfaceC34352g0, this);
        interfaceC34352g0.onSubscribe(asyncDisposable);
        if (m138689k(asyncDisposable)) {
            if (asyncDisposable.isDisposed()) {
                m138694q(asyncDisposable);
                return;
            }
            return;
        }
        Throwable th2 = this.f132185b;
        if (th2 != null) {
            interfaceC34352g0.onError(th2);
            return;
        }
        T t11 = this.f132186c;
        if (t11 != null) {
            asyncDisposable.complete(t11);
        } else {
            asyncDisposable.onComplete();
        }
    }

    @Deprecated
    /* renamed from: n */
    public Object[] m138691n() {
        T tM138690m = m138690m();
        if (tM138690m != null) {
            return new Object[]{tM138690m};
        }
        return new Object[0];
    }

    @Deprecated
    /* renamed from: o */
    public T[] m138692o(T[] tArr) {
        T tM138690m = m138690m();
        if (tM138690m == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = tM138690m;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }
}
