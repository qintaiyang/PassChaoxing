package io.reactivex.observers;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39432g;
import t40.InterfaceC40186j;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements InterfaceC34352g0<T>, InterfaceC34340b, InterfaceC34876t<T>, InterfaceC34826l0<T>, InterfaceC34337d {

    /* renamed from: k */
    public final InterfaceC34352g0<? super T> f132062k;

    /* renamed from: l */
    public final AtomicReference<InterfaceC34340b> f132063l;

    /* renamed from: m */
    public InterfaceC40186j<T> f132064m;

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    public TestObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f132063l = new AtomicReference<>();
        this.f132062k = interfaceC34352g0;
    }

    /* renamed from: h0 */
    public static <T> TestObserver<T> m138562h0() {
        return new TestObserver<>();
    }

    /* renamed from: i0 */
    public static <T> TestObserver<T> m138563i0(InterfaceC34352g0<? super T> interfaceC34352g0) {
        return new TestObserver<>(interfaceC34352g0);
    }

    /* renamed from: j0 */
    public static String m138564j0(int i11) {
        if (i11 == 0) {
            return C41767e.f151484g;
        }
        if (i11 == 1) {
            return "SYNC";
        }
        if (i11 == 2) {
            return "ASYNC";
        }
        return "Unknown(" + i11 + ")";
    }

    /* renamed from: b0 */
    public final TestObserver<T> m138565b0() {
        if (this.f132064m != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    /* renamed from: c0 */
    public final TestObserver<T> m138566c0(int i11) {
        int i12 = this.f132059h;
        if (i12 == i11) {
            return this;
        }
        if (this.f132064m == null) {
            throw m138528S("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + m138564j0(i11) + ", actual: " + m138564j0(i12));
    }

    /* renamed from: d0 */
    public final TestObserver<T> m138567d0() {
        if (this.f132064m == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        DisposableHelper.dispose(this.f132063l);
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final TestObserver<T> mo138551p() {
        if (this.f132063l.get() != null) {
            throw m138528S("Subscribed!");
        }
        if (this.f132054c.isEmpty()) {
            return this;
        }
        throw m138528S("Not subscribed but errors found");
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final TestObserver<T> mo138554s() {
        if (this.f132063l.get() != null) {
            return this;
        }
        throw m138528S("Not subscribed!");
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f132063l.get());
    }

    /* renamed from: k0 */
    public final boolean m138571k0() {
        return this.f132063l.get() != null;
    }

    /* renamed from: m0 */
    public final TestObserver<T> m138573m0(int i11) {
        this.f132058g = i11;
        return this;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132063l.get() == null) {
                this.f132054c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f132056e = Thread.currentThread();
            this.f132055d++;
            this.f132062k.onComplete();
        } finally {
            this.f132052a.countDown();
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132063l.get() == null) {
                this.f132054c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f132056e = Thread.currentThread();
            if (th2 == null) {
                this.f132054c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f132054c.add(th2);
            }
            this.f132062k.onError(th2);
            this.f132052a.countDown();
        } catch (Throwable th3) {
            this.f132052a.countDown();
            throw th3;
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132063l.get() == null) {
                this.f132054c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f132056e = Thread.currentThread();
        if (this.f132059h != 2) {
            this.f132053b.add(t11);
            if (t11 == null) {
                this.f132054c.add(new NullPointerException("onNext received a null value"));
            }
            this.f132062k.onNext(t11);
            return;
        }
        while (true) {
            try {
                T tPoll = this.f132064m.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.f132053b.add(tPoll);
                }
            } catch (Throwable th2) {
                this.f132054c.add(th2);
                this.f132064m.dispose();
                return;
            }
        }
    }

    public final void cancel() {
        dispose();
    }

    /* renamed from: f0 */
    public final TestObserver<T> m138569f0(InterfaceC39432g<? super TestObserver<T>> interfaceC39432g) {
        try {
            interfaceC39432g.accept(this);
            return this;
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* renamed from: l0 */
    public final boolean m138572l0() {
        return isDisposed();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        this.f132056e = Thread.currentThread();
        if (interfaceC34340b == null) {
            this.f132054c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!C0959k.m1530a(this.f132063l, null, interfaceC34340b)) {
            interfaceC34340b.dispose();
            if (this.f132063l.get() != DisposableHelper.DISPOSED) {
                this.f132054c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + interfaceC34340b));
                return;
            }
            return;
        }
        int i11 = this.f132058g;
        if (i11 != 0 && (interfaceC34340b instanceof InterfaceC40186j)) {
            InterfaceC40186j<T> interfaceC40186j = (InterfaceC40186j) interfaceC34340b;
            this.f132064m = interfaceC40186j;
            int iRequestFusion = interfaceC40186j.requestFusion(i11);
            this.f132059h = iRequestFusion;
            if (iRequestFusion == 1) {
                this.f132057f = true;
                this.f132056e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.f132064m.poll();
                        if (tPoll != null) {
                            this.f132053b.add(tPoll);
                        } else {
                            this.f132055d++;
                            this.f132063l.lazySet(DisposableHelper.DISPOSED);
                            return;
                        }
                    } catch (Throwable th2) {
                        this.f132054c.add(th2);
                        return;
                    }
                }
            }
        }
        this.f132062k.onSubscribe(interfaceC34340b);
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSuccess(T t11) {
        onNext(t11);
        onComplete();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EmptyObserver implements InterfaceC34352g0<Object> {
        INSTANCE;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        }
    }
}
