package io.reactivex.internal.operators.observable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.AbstractC34405k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.AbstractC34843d;
import io.reactivex.observers.C34851l;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34723x1<T, B, V> extends AbstractC34652a<T, AbstractC34882z<T>> {

    /* renamed from: b */
    public final InterfaceC34344e0<B> f131566b;

    /* renamed from: c */
    public final InterfaceC39440o<? super B, ? extends InterfaceC34344e0<V>> f131567c;

    /* renamed from: d */
    public final int f131568d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x1$a */
    public static final class a<T, V> extends AbstractC34843d<V> {

        /* renamed from: b */
        public final c<T, ?, V> f131569b;

        /* renamed from: c */
        public final UnicastSubject<T> f131570c;

        /* renamed from: d */
        public boolean f131571d;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.f131571d) {
                return;
            }
            this.f131571d = true;
            this.f131569b.m138363a(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.f131571d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131571d = true;
                this.f131569b.m138365c(th2);
            }
        }

        public a(c<T, ?, V> cVar, UnicastSubject<T> unicastSubject) {
            this.f131569b = cVar;
            this.f131570c = unicastSubject;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(V v11) {
            dispose();
            onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x1$b */
    public static final class b<T, B> extends AbstractC34843d<B> {

        /* renamed from: b */
        public final c<T, B, ?> f131572b;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f131572b.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f131572b.m138365c(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(B b11) {
            this.f131572b.m138366d(b11);
        }

        public b(c<T, B, ?> cVar) {
            this.f131572b = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x1$c */
    public static final class c<T, B, V> extends AbstractC34405k<T, Object, AbstractC34882z<T>> implements InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34344e0<B> f131573a;

        /* renamed from: b */
        public final InterfaceC39440o<? super B, ? extends InterfaceC34344e0<V>> f131574b;

        /* renamed from: c */
        public final int f131575c;

        /* renamed from: d */
        public final C34339a f131576d;

        /* renamed from: e */
        public InterfaceC34340b f131577e;

        /* renamed from: f */
        public final AtomicReference<InterfaceC34340b> f131578f;

        /* renamed from: g */
        public final List<UnicastSubject<T>> f131579g;

        /* renamed from: h */
        public final AtomicLong f131580h;

        /* renamed from: i */
        public final AtomicBoolean f131581i;

        public c(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, InterfaceC34344e0<B> interfaceC34344e0, InterfaceC39440o<? super B, ? extends InterfaceC34344e0<V>> interfaceC39440o, int i11) {
            super(interfaceC34352g0, new MpscLinkedQueue());
            this.f131578f = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.f131580h = atomicLong;
            this.f131581i = new AtomicBoolean();
            this.f131573a = interfaceC34344e0;
            this.f131574b = interfaceC39440o;
            this.f131575c = i11;
            this.f131576d = new C34339a();
            this.f131579g = new ArrayList();
            atomicLong.lazySet(1L);
        }

        /* renamed from: a */
        public void m138363a(a<T, V> aVar) {
            this.f131576d.mo137939b(aVar);
            this.queue.offer(new d(aVar.f131570c, null));
            if (enter()) {
                drainLoop();
            }
        }

        /* renamed from: b */
        public void m138364b() {
            this.f131576d.dispose();
            DisposableHelper.dispose(this.f131578f);
        }

        /* renamed from: c */
        public void m138365c(Throwable th2) {
            this.f131577e.dispose();
            this.f131576d.dispose();
            onError(th2);
        }

        /* renamed from: d */
        public void m138366d(B b11) {
            this.queue.offer(new d(null, b11));
            if (enter()) {
                drainLoop();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f131581i.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.f131578f);
                if (this.f131580h.decrementAndGet() == 0) {
                    this.f131577e.dispose();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.queue;
            InterfaceC34352g0<? super V> interfaceC34352g0 = this.downstream;
            List<UnicastSubject<T>> list = this.f131579g;
            int iLeave = 1;
            while (true) {
                boolean z11 = this.done;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z12 = objPoll == null;
                if (z11 && z12) {
                    m138364b();
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th2);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z12) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll instanceof d) {
                    d dVar = (d) objPoll;
                    UnicastSubject<T> unicastSubject = dVar.f131582a;
                    if (unicastSubject != null) {
                        if (list.remove(unicastSubject)) {
                            dVar.f131582a.onComplete();
                            if (this.f131580h.decrementAndGet() == 0) {
                                m138364b();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f131581i.get()) {
                        UnicastSubject<T> unicastSubjectM138742l = UnicastSubject.m138742l(this.f131575c);
                        list.add(unicastSubjectM138742l);
                        interfaceC34352g0.onNext(unicastSubjectM138742l);
                        try {
                            InterfaceC34344e0 interfaceC34344e0 = (InterfaceC34344e0) C34394a.m138170g(this.f131574b.apply(dVar.f131583b), "The ObservableSource supplied is null");
                            a aVar = new a(this, unicastSubjectM138742l);
                            if (this.f131576d.mo137940c(aVar)) {
                                this.f131580h.getAndIncrement();
                                interfaceC34344e0.subscribe(aVar);
                            }
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            this.f131581i.set(true);
                            interfaceC34352g0.onError(th3);
                        }
                    }
                } else {
                    Iterator<UnicastSubject<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(NotificationLite.getValue(objPoll));
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131581i.get();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            if (this.f131580h.decrementAndGet() == 0) {
                this.f131576d.dispose();
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            if (enter()) {
                drainLoop();
            }
            if (this.f131580h.decrementAndGet() == 0) {
                this.f131576d.dispose();
            }
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.f131577e, interfaceC34340b)) {
                this.f131577e = interfaceC34340b;
                this.downstream.onSubscribe(this);
                if (this.f131581i.get()) {
                    return;
                }
                b bVar = new b(this);
                if (C0959k.m1530a(this.f131578f, null, bVar)) {
                    this.f131573a.subscribe(bVar);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            if (fastEnter()) {
                Iterator<UnicastSubject<T>> it = this.f131579g.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t11);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.queue.offer(NotificationLite.next(t11));
                if (!enter()) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.internal.observers.AbstractC34405k, io.reactivex.internal.util.InterfaceC34814j
        public void accept(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0, Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.x1$d */
    public static final class d<T, B> {

        /* renamed from: a */
        public final UnicastSubject<T> f131582a;

        /* renamed from: b */
        public final B f131583b;

        public d(UnicastSubject<T> unicastSubject, B b11) {
            this.f131582a = unicastSubject;
            this.f131583b = b11;
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super AbstractC34882z<T>> interfaceC34352g0) {
        this.f131219a.subscribe(new c(new C34851l(interfaceC34352g0), this.f131566b, this.f131567c, this.f131568d));
    }

    public C34723x1(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34344e0<B> interfaceC34344e02, InterfaceC39440o<? super B, ? extends InterfaceC34344e0<V>> interfaceC39440o, int i11) {
        super(interfaceC34344e0);
        this.f131566b = interfaceC34344e02;
        this.f131567c = interfaceC39440o;
        this.f131568d = i11;
    }
}
