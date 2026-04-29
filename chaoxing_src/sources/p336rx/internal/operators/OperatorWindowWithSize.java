package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.atomic.C7123e;
import p336rx.subjects.AbstractC7160d;
import p336rx.subjects.UnicastSubject;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorWindowWithSize<T> implements C6842e.b<C6842e<T>, T> {

    /* renamed from: a */
    public final int f21127a;

    /* renamed from: b */
    public final int f21128b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowOverlap<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f21129f;

        /* renamed from: g */
        public final int f21130g;

        /* renamed from: h */
        public final int f21131h;

        /* renamed from: j */
        public final InterfaceC7141m f21133j;

        /* renamed from: n */
        public final Queue<AbstractC7160d<T, T>> f21137n;

        /* renamed from: o */
        public Throwable f21138o;

        /* renamed from: p */
        public volatile boolean f21139p;

        /* renamed from: q */
        public int f21140q;

        /* renamed from: r */
        public int f21141r;

        /* renamed from: i */
        public final AtomicInteger f21132i = new AtomicInteger(1);

        /* renamed from: k */
        public final ArrayDeque<AbstractC7160d<T, T>> f21134k = new ArrayDeque<>();

        /* renamed from: m */
        public final AtomicInteger f21136m = new AtomicInteger();

        /* renamed from: l */
        public final AtomicLong f21135l = new AtomicLong();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class WindowOverlapProducer extends AtomicBoolean implements InterfaceC6888g {
            private static final long serialVersionUID = 4625807964358024108L;

            public WindowOverlapProducer() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j9);
                }
                if (j9 != 0) {
                    WindowOverlap windowOverlap = WindowOverlap.this;
                    if (get() || !compareAndSet(false, true)) {
                        WindowOverlap.this.m23798E(C6946a.m23294c(windowOverlap.f21131h, j9));
                    } else {
                        windowOverlap.m23798E(C6946a.m23292a(C6946a.m23294c(windowOverlap.f21131h, j9 - 1), windowOverlap.f21130g));
                    }
                    C6946a.m23293b(windowOverlap.f21135l, j9);
                    windowOverlap.m23282T();
                }
            }
        }

        /* renamed from: S */
        public InterfaceC6888g m23281S() {
            return new WindowOverlapProducer();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: T */
        public void m23282T() {
            AtomicInteger atomicInteger = this.f21136m;
            if (atomicInteger.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super C6842e<T>> abstractC7140l = this.f21129f;
            Queue<AbstractC7160d<T, T>> queue = this.f21137n;
            int iAddAndGet = 1;
            do {
                long j9 = this.f21135l.get();
                long j10 = 0;
                while (j10 != j9) {
                    boolean z9 = this.f21139p;
                    AbstractC7160d<T, T> abstractC7160dPoll = queue.poll();
                    boolean z10 = abstractC7160dPoll == null;
                    if (m23280Q(z9, z10, abstractC7140l, queue)) {
                        return;
                    }
                    if (z10) {
                        break;
                    }
                    abstractC7140l.onNext(abstractC7160dPoll);
                    j10++;
                }
                if (j10 == j9 && m23280Q(this.f21139p, queue.isEmpty(), abstractC7140l, queue)) {
                    return;
                }
                if (j10 != 0 && j9 != Long.MAX_VALUE) {
                    this.f21135l.addAndGet(-j10);
                }
                iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            Iterator<AbstractC7160d<T, T>> it = this.f21134k.iterator();
            while (it.hasNext()) {
                it.next().onCompleted();
            }
            this.f21134k.clear();
            this.f21139p = true;
            m23282T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            Iterator<AbstractC7160d<T, T>> it = this.f21134k.iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.f21134k.clear();
            this.f21138o = th;
            this.f21139p = true;
            m23282T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f21140q;
            ArrayDeque<AbstractC7160d<T, T>> arrayDeque = this.f21134k;
            if (i9 == 0 && !this.f21129f.isUnsubscribed()) {
                this.f21132i.getAndIncrement();
                UnicastSubject unicastSubjectM23915y7 = UnicastSubject.m23915y7(16, this);
                arrayDeque.offer(unicastSubjectM23915y7);
                this.f21137n.offer(unicastSubjectM23915y7);
                m23282T();
            }
            Iterator<AbstractC7160d<T, T>> it = this.f21134k.iterator();
            while (it.hasNext()) {
                it.next().onNext(t9);
            }
            int i10 = this.f21141r + 1;
            if (i10 == this.f21130g) {
                this.f21141r = i10 - this.f21131h;
                AbstractC7160d<T, T> abstractC7160dPoll = arrayDeque.poll();
                if (abstractC7160dPoll != null) {
                    abstractC7160dPoll.onCompleted();
                }
            } else {
                this.f21141r = i10;
            }
            int i11 = i9 + 1;
            if (i11 == this.f21131h) {
                this.f21140q = 0;
            } else {
                this.f21140q = i11;
            }
        }

        public WindowOverlap(AbstractC7140l<? super C6842e<T>> abstractC7140l, int i9, int i10) {
            this.f21129f = abstractC7140l;
            this.f21130g = i9;
            this.f21131h = i10;
            InterfaceC7141m interfaceC7141mM23964a = C7167e.m23964a(this);
            this.f21133j = interfaceC7141mM23964a;
            m23799l(interfaceC7141mM23964a);
            m23798E(0L);
            this.f21137n = new C7123e((i9 + (i10 - 1)) / i10);
        }

        /* renamed from: Q */
        public boolean m23280Q(boolean z9, boolean z10, AbstractC7140l<? super AbstractC7160d<T, T>> abstractC7140l, Queue<AbstractC7160d<T, T>> queue) {
            if (abstractC7140l.isUnsubscribed()) {
                queue.clear();
                return true;
            }
            if (z9) {
                Throwable th = this.f21138o;
                if (th != null) {
                    queue.clear();
                    abstractC7140l.onError(th);
                    return true;
                }
                if (z10) {
                    abstractC7140l.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21132i.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class WindowSkip<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f21142f;

        /* renamed from: g */
        public final int f21143g;

        /* renamed from: h */
        public final int f21144h;

        /* renamed from: i */
        public final AtomicInteger f21145i = new AtomicInteger(1);

        /* renamed from: j */
        public final InterfaceC7141m f21146j;

        /* renamed from: k */
        public int f21147k;

        /* renamed from: l */
        public AbstractC7160d<T, T> f21148l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class WindowSkipProducer extends AtomicBoolean implements InterfaceC6888g {
            private static final long serialVersionUID = 4625807964358024108L;

            public WindowSkipProducer() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j9);
                }
                if (j9 != 0) {
                    WindowSkip windowSkip = WindowSkip.this;
                    if (get() || !compareAndSet(false, true)) {
                        windowSkip.m23798E(C6946a.m23294c(j9, windowSkip.f21144h));
                    } else {
                        windowSkip.m23798E(C6946a.m23292a(C6946a.m23294c(j9, windowSkip.f21143g), C6946a.m23294c(windowSkip.f21144h - windowSkip.f21143g, j9 - 1)));
                    }
                }
            }
        }

        /* renamed from: Q */
        public InterfaceC6888g m23285Q() {
            return new WindowSkipProducer();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            AbstractC7160d<T, T> abstractC7160d = this.f21148l;
            if (abstractC7160d != null) {
                this.f21148l = null;
                abstractC7160d.onCompleted();
            }
            this.f21142f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            AbstractC7160d<T, T> abstractC7160d = this.f21148l;
            if (abstractC7160d != null) {
                this.f21148l = null;
                abstractC7160d.onError(th);
            }
            this.f21142f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f21147k;
            UnicastSubject unicastSubjectM23915y7 = this.f21148l;
            if (i9 == 0) {
                this.f21145i.getAndIncrement();
                unicastSubjectM23915y7 = UnicastSubject.m23915y7(this.f21143g, this);
                this.f21148l = unicastSubjectM23915y7;
                this.f21142f.onNext(unicastSubjectM23915y7);
            }
            int i10 = i9 + 1;
            if (unicastSubjectM23915y7 != null) {
                unicastSubjectM23915y7.onNext(t9);
            }
            if (i10 == this.f21143g) {
                this.f21147k = i10;
                this.f21148l = null;
                unicastSubjectM23915y7.onCompleted();
            } else if (i10 == this.f21144h) {
                this.f21147k = 0;
            } else {
                this.f21147k = i10;
            }
        }

        public WindowSkip(AbstractC7140l<? super C6842e<T>> abstractC7140l, int i9, int i10) {
            this.f21142f = abstractC7140l;
            this.f21143g = i9;
            this.f21144h = i10;
            InterfaceC7141m interfaceC7141mM23964a = C7167e.m23964a(this);
            this.f21146j = interfaceC7141mM23964a;
            m23799l(interfaceC7141mM23964a);
            m23798E(0L);
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21145i.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorWindowWithSize$a */
    public static final class C6943a<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f21149f;

        /* renamed from: g */
        public final int f21150g;

        /* renamed from: h */
        public final AtomicInteger f21151h = new AtomicInteger(1);

        /* renamed from: i */
        public final InterfaceC7141m f21152i;

        /* renamed from: j */
        public int f21153j;

        /* renamed from: k */
        public AbstractC7160d<T, T> f21154k;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorWindowWithSize$a$a */
        public class a implements InterfaceC6888g {
            public a() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j9);
                }
                if (j9 != 0) {
                    C6943a.this.m23798E(C6946a.m23294c(C6943a.this.f21150g, j9));
                }
            }
        }

        /* renamed from: K */
        public InterfaceC6888g m23287K() {
            return new a();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            AbstractC7160d<T, T> abstractC7160d = this.f21154k;
            if (abstractC7160d != null) {
                this.f21154k = null;
                abstractC7160d.onCompleted();
            }
            this.f21149f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            AbstractC7160d<T, T> abstractC7160d = this.f21154k;
            if (abstractC7160d != null) {
                this.f21154k = null;
                abstractC7160d.onError(th);
            }
            this.f21149f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f21153j;
            UnicastSubject unicastSubjectM23915y7 = this.f21154k;
            if (i9 == 0) {
                this.f21151h.getAndIncrement();
                unicastSubjectM23915y7 = UnicastSubject.m23915y7(this.f21150g, this);
                this.f21154k = unicastSubjectM23915y7;
                this.f21149f.onNext(unicastSubjectM23915y7);
            }
            int i10 = i9 + 1;
            unicastSubjectM23915y7.onNext(t9);
            if (i10 != this.f21150g) {
                this.f21153j = i10;
                return;
            }
            this.f21153j = 0;
            this.f21154k = null;
            unicastSubjectM23915y7.onCompleted();
        }

        public C6943a(AbstractC7140l<? super C6842e<T>> abstractC7140l, int i9) {
            this.f21149f = abstractC7140l;
            this.f21150g = i9;
            InterfaceC7141m interfaceC7141mM23964a = C7167e.m23964a(this);
            this.f21152i = interfaceC7141mM23964a;
            m23799l(interfaceC7141mM23964a);
            m23798E(0L);
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21151h.decrementAndGet() == 0) {
                unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OperatorWindowWithSize(int i9, int i10) {
        this.f21127a = i9;
        this.f21128b = i10;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23277f = m23277f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23277f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23277f(AbstractC7140l<? super C6842e<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i9 = this.f21128b;
        int i10 = this.f21127a;
        if (i9 == i10) {
            C6943a c6943a = new C6943a(abstractC7140l, i10);
            abstractC7140l.m23799l(c6943a.f21152i);
            abstractC7140l.setProducer(c6943a.m23287K());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6943a;
        }
        if (i9 > i10) {
            WindowSkip windowSkip = new WindowSkip(abstractC7140l, i10, i9);
            abstractC7140l.m23799l(windowSkip.f21146j);
            abstractC7140l.setProducer(windowSkip.m23285Q());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return windowSkip;
        }
        WindowOverlap windowOverlap = new WindowOverlap(abstractC7140l, i10, i9);
        abstractC7140l.m23799l(windowOverlap.f21133j);
        abstractC7140l.setProducer(windowOverlap.m23281S());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return windowOverlap;
    }
}
