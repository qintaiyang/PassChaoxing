package io.reactivex.subjects;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.C34772a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UnicastSubject<T> extends AbstractC34870c<T> {

    /* renamed from: a */
    public final C34772a<T> f132214a;

    /* renamed from: b */
    public final AtomicReference<InterfaceC34352g0<? super T>> f132215b;

    /* renamed from: c */
    public final AtomicReference<Runnable> f132216c;

    /* renamed from: d */
    public final boolean f132217d;

    /* renamed from: e */
    public volatile boolean f132218e;

    /* renamed from: f */
    public volatile boolean f132219f;

    /* renamed from: g */
    public Throwable f132220g;

    /* renamed from: h */
    public final AtomicBoolean f132221h;

    /* renamed from: i */
    public final BasicIntQueueDisposable<T> f132222i;

    /* renamed from: j */
    public boolean f132223j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f132223j = true;
            return 2;
        }

        public UnicastQueueDisposable() {
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            UnicastSubject.this.f132214a.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (UnicastSubject.this.f132218e) {
                return;
            }
            UnicastSubject.this.f132218e = true;
            UnicastSubject.this.m138746p();
            UnicastSubject.this.f132215b.lazySet(null);
            if (UnicastSubject.this.f132222i.getAndIncrement() == 0) {
                UnicastSubject.this.f132215b.lazySet(null);
                UnicastSubject unicastSubject = UnicastSubject.this;
                if (unicastSubject.f132223j) {
                    return;
                }
                unicastSubject.f132214a.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return UnicastSubject.this.f132218e;
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return UnicastSubject.this.f132214a.isEmpty();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            return UnicastSubject.this.f132214a.poll();
        }
    }

    public UnicastSubject(int i11, boolean z11) {
        this.f132214a = new C34772a<>(C34394a.m138171h(i11, "capacityHint"));
        this.f132216c = new AtomicReference<>();
        this.f132217d = z11;
        this.f132215b = new AtomicReference<>();
        this.f132221h = new AtomicBoolean();
        this.f132222i = new UnicastQueueDisposable();
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: k */
    public static <T> UnicastSubject<T> m138741k() {
        return new UnicastSubject<>(AbstractC34882z.bufferSize(), true);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: l */
    public static <T> UnicastSubject<T> m138742l(int i11) {
        return new UnicastSubject<>(i11, true);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: m */
    public static <T> UnicastSubject<T> m138743m(int i11, Runnable runnable) {
        return new UnicastSubject<>(i11, runnable, true);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> UnicastSubject<T> m138744n(int i11, Runnable runnable, boolean z11) {
        return new UnicastSubject<>(i11, runnable, z11);
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: o */
    public static <T> UnicastSubject<T> m138745o(boolean z11) {
        return new UnicastSubject<>(AbstractC34882z.bufferSize(), z11);
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    @InterfaceC38910f
    /* renamed from: f */
    public Throwable mo138685f() {
        if (this.f132219f) {
            return this.f132220g;
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: g */
    public boolean mo138686g() {
        return this.f132219f && this.f132220g == null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: h */
    public boolean mo138687h() {
        return this.f132215b.get() != null;
    }

    @Override // io.reactivex.subjects.AbstractC34870c
    /* renamed from: i */
    public boolean mo138688i() {
        return this.f132219f && this.f132220g != null;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        if (this.f132219f || this.f132218e) {
            return;
        }
        this.f132219f = true;
        m138746p();
        m138747q();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132219f || this.f132218e) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132220g = th2;
        this.f132219f = true;
        m138746p();
        m138747q();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132219f || this.f132218e) {
            return;
        }
        this.f132214a.offer(t11);
        m138747q();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (this.f132219f || this.f132218e) {
            interfaceC34340b.dispose();
        }
    }

    /* renamed from: p */
    public void m138746p() {
        Runnable runnable = this.f132216c.get();
        if (runnable == null || !C0959k.m1530a(this.f132216c, runnable, null)) {
            return;
        }
        runnable.run();
    }

    /* renamed from: q */
    public void m138747q() {
        if (this.f132222i.getAndIncrement() != 0) {
            return;
        }
        InterfaceC34352g0<? super T> interfaceC34352g0 = this.f132215b.get();
        int iAddAndGet = 1;
        while (interfaceC34352g0 == null) {
            iAddAndGet = this.f132222i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                interfaceC34352g0 = this.f132215b.get();
            }
        }
        if (this.f132223j) {
            m138748r(interfaceC34352g0);
        } else {
            m138749s(interfaceC34352g0);
        }
    }

    /* renamed from: r */
    public void m138748r(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34772a<T> c34772a = this.f132214a;
        boolean z11 = this.f132217d;
        int iAddAndGet = 1;
        while (!this.f132218e) {
            boolean z12 = this.f132219f;
            if (!z11 && z12 && m138751u(c34772a, interfaceC34352g0)) {
                return;
            }
            interfaceC34352g0.onNext(null);
            if (z12) {
                m138750t(interfaceC34352g0);
                return;
            } else {
                iAddAndGet = this.f132222i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f132215b.lazySet(null);
    }

    /* renamed from: s */
    public void m138749s(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34772a<T> c34772a = this.f132214a;
        boolean z11 = this.f132217d;
        boolean z12 = true;
        int iAddAndGet = 1;
        while (!this.f132218e) {
            boolean z13 = this.f132219f;
            T tPoll = this.f132214a.poll();
            boolean z14 = tPoll == null;
            if (z13) {
                if (!z11 && z12) {
                    if (m138751u(c34772a, interfaceC34352g0)) {
                        return;
                    } else {
                        z12 = false;
                    }
                }
                if (z14) {
                    m138750t(interfaceC34352g0);
                    return;
                }
            }
            if (z14) {
                iAddAndGet = this.f132222i.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                interfaceC34352g0.onNext(tPoll);
            }
        }
        this.f132215b.lazySet(null);
        c34772a.clear();
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        if (this.f132221h.get() || !this.f132221h.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), interfaceC34352g0);
            return;
        }
        interfaceC34352g0.onSubscribe(this.f132222i);
        this.f132215b.lazySet(interfaceC34352g0);
        if (this.f132218e) {
            this.f132215b.lazySet(null);
        } else {
            m138747q();
        }
    }

    /* renamed from: t */
    public void m138750t(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f132215b.lazySet(null);
        Throwable th2 = this.f132220g;
        if (th2 != null) {
            interfaceC34352g0.onError(th2);
        } else {
            interfaceC34352g0.onComplete();
        }
    }

    /* renamed from: u */
    public boolean m138751u(InterfaceC40191o<T> interfaceC40191o, InterfaceC34352g0<? super T> interfaceC34352g0) {
        Throwable th2 = this.f132220g;
        if (th2 == null) {
            return false;
        }
        this.f132215b.lazySet(null);
        interfaceC40191o.clear();
        interfaceC34352g0.onError(th2);
        return true;
    }

    public UnicastSubject(int i11, Runnable runnable) {
        this(i11, runnable, true);
    }

    public UnicastSubject(int i11, Runnable runnable, boolean z11) {
        this.f132214a = new C34772a<>(C34394a.m138171h(i11, "capacityHint"));
        this.f132216c = new AtomicReference<>(C34394a.m138170g(runnable, "onTerminate"));
        this.f132217d = z11;
        this.f132215b = new AtomicReference<>();
        this.f132221h = new AtomicBoolean();
        this.f132222i = new UnicastQueueDisposable();
    }
}
