package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.atomic.C39906e;
import p933rx.subjects.AbstractC39943d;
import p933rx.subjects.UnicastSubject;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorWindowWithSize<T> implements C39625e.b<C39625e<T>, T> {

    /* renamed from: a */
    public final int f144351a;

    /* renamed from: b */
    public final int f144352b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowOverlap<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f144353f;

        /* renamed from: g */
        public final int f144354g;

        /* renamed from: h */
        public final int f144355h;

        /* renamed from: j */
        public final InterfaceC39924m f144357j;

        /* renamed from: n */
        public final Queue<AbstractC39943d<T, T>> f144361n;

        /* renamed from: o */
        public Throwable f144362o;

        /* renamed from: p */
        public volatile boolean f144363p;

        /* renamed from: q */
        public int f144364q;

        /* renamed from: r */
        public int f144365r;

        /* renamed from: i */
        public final AtomicInteger f144356i = new AtomicInteger(1);

        /* renamed from: k */
        public final ArrayDeque<AbstractC39943d<T, T>> f144358k = new ArrayDeque<>();

        /* renamed from: m */
        public final AtomicInteger f144360m = new AtomicInteger();

        /* renamed from: l */
        public final AtomicLong f144359l = new AtomicLong();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class WindowOverlapProducer extends AtomicBoolean implements InterfaceC39671g {
            private static final long serialVersionUID = 4625807964358024108L;

            public WindowOverlapProducer() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j11);
                }
                if (j11 != 0) {
                    WindowOverlap windowOverlap = WindowOverlap.this;
                    if (get() || !compareAndSet(false, true)) {
                        WindowOverlap.this.m162244E(C39729a.m161740c(windowOverlap.f144355h, j11));
                    } else {
                        windowOverlap.m162244E(C39729a.m161738a(C39729a.m161740c(windowOverlap.f144355h, j11 - 1), windowOverlap.f144354g));
                    }
                    C39729a.m161739b(windowOverlap.f144359l, j11);
                    windowOverlap.m161728T();
                }
            }
        }

        /* renamed from: S */
        public InterfaceC39671g m161727S() {
            return new WindowOverlapProducer();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: T */
        public void m161728T() {
            AtomicInteger atomicInteger = this.f144360m;
            if (atomicInteger.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super C39625e<T>> abstractC39923l = this.f144353f;
            Queue<AbstractC39943d<T, T>> queue = this.f144361n;
            int iAddAndGet = 1;
            do {
                long j11 = this.f144359l.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z11 = this.f144363p;
                    AbstractC39943d<T, T> abstractC39943dPoll = queue.poll();
                    boolean z12 = abstractC39943dPoll == null;
                    if (m161726Q(z11, z12, abstractC39923l, queue)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    abstractC39923l.onNext(abstractC39943dPoll);
                    j12++;
                }
                if (j12 == j11 && m161726Q(this.f144363p, queue.isEmpty(), abstractC39923l, queue)) {
                    return;
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    this.f144359l.addAndGet(-j12);
                }
                iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            Iterator<AbstractC39943d<T, T>> it = this.f144358k.iterator();
            while (it.hasNext()) {
                it.next().onCompleted();
            }
            this.f144358k.clear();
            this.f144363p = true;
            m161728T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            Iterator<AbstractC39943d<T, T>> it = this.f144358k.iterator();
            while (it.hasNext()) {
                it.next().onError(th2);
            }
            this.f144358k.clear();
            this.f144362o = th2;
            this.f144363p = true;
            m161728T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int i11 = this.f144364q;
            ArrayDeque<AbstractC39943d<T, T>> arrayDeque = this.f144358k;
            if (i11 == 0 && !this.f144353f.isUnsubscribed()) {
                this.f144356i.getAndIncrement();
                UnicastSubject unicastSubjectM162361y7 = UnicastSubject.m162361y7(16, this);
                arrayDeque.offer(unicastSubjectM162361y7);
                this.f144361n.offer(unicastSubjectM162361y7);
                m161728T();
            }
            Iterator<AbstractC39943d<T, T>> it = this.f144358k.iterator();
            while (it.hasNext()) {
                it.next().onNext(t11);
            }
            int i12 = this.f144365r + 1;
            if (i12 == this.f144354g) {
                this.f144365r = i12 - this.f144355h;
                AbstractC39943d<T, T> abstractC39943dPoll = arrayDeque.poll();
                if (abstractC39943dPoll != null) {
                    abstractC39943dPoll.onCompleted();
                }
            } else {
                this.f144365r = i12;
            }
            int i13 = i11 + 1;
            if (i13 == this.f144355h) {
                this.f144364q = 0;
            } else {
                this.f144364q = i13;
            }
        }

        public WindowOverlap(AbstractC39923l<? super C39625e<T>> abstractC39923l, int i11, int i12) {
            this.f144353f = abstractC39923l;
            this.f144354g = i11;
            this.f144355h = i12;
            InterfaceC39924m interfaceC39924mM162410a = C39950e.m162410a(this);
            this.f144357j = interfaceC39924mM162410a;
            m162245l(interfaceC39924mM162410a);
            m162244E(0L);
            this.f144361n = new C39906e((i11 + (i12 - 1)) / i12);
        }

        /* renamed from: Q */
        public boolean m161726Q(boolean z11, boolean z12, AbstractC39923l<? super AbstractC39943d<T, T>> abstractC39923l, Queue<AbstractC39943d<T, T>> queue) {
            if (abstractC39923l.isUnsubscribed()) {
                queue.clear();
                return true;
            }
            if (z11) {
                Throwable th2 = this.f144362o;
                if (th2 != null) {
                    queue.clear();
                    abstractC39923l.onError(th2);
                    return true;
                }
                if (z12) {
                    abstractC39923l.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144356i.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowSkip<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f144366f;

        /* renamed from: g */
        public final int f144367g;

        /* renamed from: h */
        public final int f144368h;

        /* renamed from: i */
        public final AtomicInteger f144369i = new AtomicInteger(1);

        /* renamed from: j */
        public final InterfaceC39924m f144370j;

        /* renamed from: k */
        public int f144371k;

        /* renamed from: l */
        public AbstractC39943d<T, T> f144372l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class WindowSkipProducer extends AtomicBoolean implements InterfaceC39671g {
            private static final long serialVersionUID = 4625807964358024108L;

            public WindowSkipProducer() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j11);
                }
                if (j11 != 0) {
                    WindowSkip windowSkip = WindowSkip.this;
                    if (get() || !compareAndSet(false, true)) {
                        windowSkip.m162244E(C39729a.m161740c(j11, windowSkip.f144368h));
                    } else {
                        windowSkip.m162244E(C39729a.m161738a(C39729a.m161740c(j11, windowSkip.f144367g), C39729a.m161740c(windowSkip.f144368h - windowSkip.f144367g, j11 - 1)));
                    }
                }
            }
        }

        /* renamed from: Q */
        public InterfaceC39671g m161731Q() {
            return new WindowSkipProducer();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            AbstractC39943d<T, T> abstractC39943d = this.f144372l;
            if (abstractC39943d != null) {
                this.f144372l = null;
                abstractC39943d.onCompleted();
            }
            this.f144366f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            AbstractC39943d<T, T> abstractC39943d = this.f144372l;
            if (abstractC39943d != null) {
                this.f144372l = null;
                abstractC39943d.onError(th2);
            }
            this.f144366f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int i11 = this.f144371k;
            UnicastSubject unicastSubjectM162361y7 = this.f144372l;
            if (i11 == 0) {
                this.f144369i.getAndIncrement();
                unicastSubjectM162361y7 = UnicastSubject.m162361y7(this.f144367g, this);
                this.f144372l = unicastSubjectM162361y7;
                this.f144366f.onNext(unicastSubjectM162361y7);
            }
            int i12 = i11 + 1;
            if (unicastSubjectM162361y7 != null) {
                unicastSubjectM162361y7.onNext(t11);
            }
            if (i12 == this.f144367g) {
                this.f144371k = i12;
                this.f144372l = null;
                unicastSubjectM162361y7.onCompleted();
            } else if (i12 == this.f144368h) {
                this.f144371k = 0;
            } else {
                this.f144371k = i12;
            }
        }

        public WindowSkip(AbstractC39923l<? super C39625e<T>> abstractC39923l, int i11, int i12) {
            this.f144366f = abstractC39923l;
            this.f144367g = i11;
            this.f144368h = i12;
            InterfaceC39924m interfaceC39924mM162410a = C39950e.m162410a(this);
            this.f144370j = interfaceC39924mM162410a;
            m162245l(interfaceC39924mM162410a);
            m162244E(0L);
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144369i.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorWindowWithSize$a */
    public static final class C39726a<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f144373f;

        /* renamed from: g */
        public final int f144374g;

        /* renamed from: h */
        public final AtomicInteger f144375h = new AtomicInteger(1);

        /* renamed from: i */
        public final InterfaceC39924m f144376i;

        /* renamed from: j */
        public int f144377j;

        /* renamed from: k */
        public AbstractC39943d<T, T> f144378k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorWindowWithSize$a$a */
        public class a implements InterfaceC39671g {
            public a() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j11);
                }
                if (j11 != 0) {
                    C39726a.this.m162244E(C39729a.m161740c(C39726a.this.f144374g, j11));
                }
            }
        }

        /* renamed from: K */
        public InterfaceC39671g m161733K() {
            return new a();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            AbstractC39943d<T, T> abstractC39943d = this.f144378k;
            if (abstractC39943d != null) {
                this.f144378k = null;
                abstractC39943d.onCompleted();
            }
            this.f144373f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            AbstractC39943d<T, T> abstractC39943d = this.f144378k;
            if (abstractC39943d != null) {
                this.f144378k = null;
                abstractC39943d.onError(th2);
            }
            this.f144373f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int i11 = this.f144377j;
            UnicastSubject unicastSubjectM162361y7 = this.f144378k;
            if (i11 == 0) {
                this.f144375h.getAndIncrement();
                unicastSubjectM162361y7 = UnicastSubject.m162361y7(this.f144374g, this);
                this.f144378k = unicastSubjectM162361y7;
                this.f144373f.onNext(unicastSubjectM162361y7);
            }
            int i12 = i11 + 1;
            unicastSubjectM162361y7.onNext(t11);
            if (i12 != this.f144374g) {
                this.f144377j = i12;
                return;
            }
            this.f144377j = 0;
            this.f144378k = null;
            unicastSubjectM162361y7.onCompleted();
        }

        public C39726a(AbstractC39923l<? super C39625e<T>> abstractC39923l, int i11) {
            this.f144373f = abstractC39923l;
            this.f144374g = i11;
            InterfaceC39924m interfaceC39924mM162410a = C39950e.m162410a(this);
            this.f144376i = interfaceC39924mM162410a;
            m162245l(interfaceC39924mM162410a);
            m162244E(0L);
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144375h.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OperatorWindowWithSize(int i11, int i12) {
        this.f144351a = i11;
        this.f144352b = i12;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161723f = m161723f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161723f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161723f(AbstractC39923l<? super C39625e<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = this.f144352b;
        int i12 = this.f144351a;
        if (i11 == i12) {
            C39726a c39726a = new C39726a(abstractC39923l, i12);
            abstractC39923l.m162245l(c39726a.f144376i);
            abstractC39923l.setProducer(c39726a.m161733K());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39726a;
        }
        if (i11 > i12) {
            WindowSkip windowSkip = new WindowSkip(abstractC39923l, i12, i11);
            abstractC39923l.m162245l(windowSkip.f144370j);
            abstractC39923l.setProducer(windowSkip.m161731Q());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return windowSkip;
        }
        WindowOverlap windowOverlap = new WindowOverlap(abstractC39923l, i12, i11);
        abstractC39923l.m162245l(windowOverlap.f144357j);
        abstractC39923l.setProducer(windowOverlap.m161727S());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return windowOverlap;
    }
}
