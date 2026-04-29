package p933rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39647c;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.operators.C39729a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class SyncOnSubscribe<S, T> implements C39625e.a<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SubscriptionProducer<S, T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m, InterfaceC39631f<T> {
        private static final long serialVersionUID = -3736864024352728072L;
        private final AbstractC39923l<? super T> actualSubscriber;
        private boolean hasTerminated;
        private boolean onNextCalled;
        private final SyncOnSubscribe<S, T> parent;
        private S state;

        private void doUnsubscribe() {
            try {
                this.parent.mo162255r(this.state);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                C33015c.m134136I(th2);
            }
        }

        private void fastPath() {
            SyncOnSubscribe<S, T> syncOnSubscribe = this.parent;
            AbstractC39923l<? super T> abstractC39923l = this.actualSubscriber;
            do {
                try {
                    this.onNextCalled = false;
                    nextIteration(syncOnSubscribe);
                } catch (Throwable th2) {
                    handleThrownError(abstractC39923l, th2);
                    return;
                }
            } while (!tryUnsubscribe());
        }

        private void handleThrownError(AbstractC39923l<? super T> abstractC39923l, Throwable th2) {
            if (this.hasTerminated) {
                C33015c.m134136I(th2);
                return;
            }
            this.hasTerminated = true;
            abstractC39923l.onError(th2);
            unsubscribe();
        }

        private void nextIteration(SyncOnSubscribe<S, T> syncOnSubscribe) {
            this.state = syncOnSubscribe.mo162254q(this.state, this);
        }

        private void slowPath(long j11) {
            SyncOnSubscribe<S, T> syncOnSubscribe = this.parent;
            AbstractC39923l<? super T> abstractC39923l = this.actualSubscriber;
            do {
                long j12 = j11;
                do {
                    try {
                        this.onNextCalled = false;
                        nextIteration(syncOnSubscribe);
                        if (tryUnsubscribe()) {
                            return;
                        }
                        if (this.onNextCalled) {
                            j12--;
                        }
                    } catch (Throwable th2) {
                        handleThrownError(abstractC39923l, th2);
                        return;
                    }
                } while (j12 != 0);
                j11 = addAndGet(-j11);
            } while (j11 > 0);
            tryUnsubscribe();
        }

        private boolean tryUnsubscribe() {
            if (!this.hasTerminated && get() >= -1) {
                return false;
            }
            set(-1L);
            doUnsubscribe();
            return true;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.hasTerminated) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.hasTerminated = true;
            if (this.actualSubscriber.isUnsubscribed()) {
                return;
            }
            this.actualSubscriber.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.hasTerminated) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.hasTerminated = true;
            if (this.actualSubscriber.isUnsubscribed()) {
                return;
            }
            this.actualSubscriber.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.onNextCalled) {
                throw new IllegalStateException("onNext called multiple times!");
            }
            this.onNextCalled = true;
            this.actualSubscriber.onNext(t11);
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 <= 0 || C39729a.m161739b(this, j11) != 0) {
                return;
            }
            if (j11 == Long.MAX_VALUE) {
                fastPath();
            } else {
                slowPath(j11);
            }
        }

        public SubscriptionProducer(AbstractC39923l<? super T> abstractC39923l, SyncOnSubscribe<S, T> syncOnSubscribe, S s11) {
            this.actualSubscriber = abstractC39923l;
            this.parent = syncOnSubscribe;
            this.state = s11;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            long j11;
            do {
                j11 = get();
                if (compareAndSet(0L, -1L)) {
                    doUnsubscribe();
                    return;
                }
            } while (!compareAndSet(j11, -2L));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$a */
    public static class C39925a implements InterfaceC39660p<S, InterfaceC39631f<? super T>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f145585a;

        public C39925a(InterfaceC39647c interfaceC39647c) {
            this.f145585a = interfaceC39647c;
        }

        /* renamed from: f */
        public S m162256f(S s11, InterfaceC39631f<? super T> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145585a.mo161446j(s11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s11;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Object mo134209j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM162256f = m162256f(obj, (InterfaceC39631f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM162256f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$b */
    public static class C39926b implements InterfaceC39660p<S, InterfaceC39631f<? super T>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f145586a;

        public C39926b(InterfaceC39647c interfaceC39647c) {
            this.f145586a = interfaceC39647c;
        }

        /* renamed from: f */
        public S m162257f(S s11, InterfaceC39631f<? super T> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145586a.mo161446j(s11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s11;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Object mo134209j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM162257f = m162257f(obj, (InterfaceC39631f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM162257f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$c */
    public static class C39927c implements InterfaceC39660p<Void, InterfaceC39631f<? super T>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f145587a;

        public C39927c(InterfaceC39646b interfaceC39646b) {
            this.f145587a = interfaceC39646b;
        }

        /* renamed from: f */
        public Void m162258f(Void r22, InterfaceC39631f<? super T> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145587a.call(interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r22;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Void mo134209j(Void r12, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM162258f = m162258f(r12, (InterfaceC39631f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM162258f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$d */
    public static class C39928d implements InterfaceC39660p<Void, InterfaceC39631f<? super T>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f145588a;

        public C39928d(InterfaceC39646b interfaceC39646b) {
            this.f145588a = interfaceC39646b;
        }

        /* renamed from: f */
        public Void m162259f(Void r12, InterfaceC39631f<? super T> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145588a.call(interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Void mo134209j(Void r12, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM162259f = m162259f(r12, (InterfaceC39631f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM162259f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$e */
    public static class C39929e implements InterfaceC39646b<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f145589a;

        public C39929e(InterfaceC39645a interfaceC39645a) {
            this.f145589a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162260f(r12);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162260f(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145589a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$f */
    public static final class C39930f<S, T> extends SyncOnSubscribe<S, T> {

        /* renamed from: a */
        public final InterfaceCallableC39658n<? extends S> f145590a;

        /* renamed from: b */
        public final InterfaceC39660p<? super S, ? super InterfaceC39631f<? super T>, ? extends S> f145591b;

        /* renamed from: c */
        public final InterfaceC39646b<? super S> f145592c;

        public C39930f(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39660p<? super S, ? super InterfaceC39631f<? super T>, ? extends S> interfaceC39660p, InterfaceC39646b<? super S> interfaceC39646b) {
            this.f145590a = interfaceCallableC39658n;
            this.f145591b = interfaceC39660p;
            this.f145592c = interfaceC39646b;
        }

        @Override // p933rx.observables.SyncOnSubscribe
        /* renamed from: p */
        public S mo162253p() {
            InterfaceCallableC39658n<? extends S> interfaceCallableC39658n = this.f145590a;
            if (interfaceCallableC39658n == null) {
                return null;
            }
            return interfaceCallableC39658n.call();
        }

        @Override // p933rx.observables.SyncOnSubscribe
        /* renamed from: q */
        public S mo162254q(S s11, InterfaceC39631f<? super T> interfaceC39631f) {
            return this.f145591b.mo134209j(s11, interfaceC39631f);
        }

        @Override // p933rx.observables.SyncOnSubscribe
        /* renamed from: r */
        public void mo162255r(S s11) {
            InterfaceC39646b<? super S> interfaceC39646b = this.f145592c;
            if (interfaceC39646b != null) {
                interfaceC39646b.call(s11);
            }
        }

        @Override // p933rx.observables.SyncOnSubscribe, p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.m162252f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public C39930f(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39660p<? super S, ? super InterfaceC39631f<? super T>, ? extends S> interfaceC39660p) {
            this(interfaceCallableC39658n, interfaceC39660p, null);
        }

        public C39930f(InterfaceC39660p<S, InterfaceC39631f<? super T>, S> interfaceC39660p, InterfaceC39646b<? super S> interfaceC39646b) {
            this(null, interfaceC39660p, interfaceC39646b);
        }

        public C39930f(InterfaceC39660p<S, InterfaceC39631f<? super T>, S> interfaceC39660p) {
            this(null, interfaceC39660p, null);
        }
    }

    /* renamed from: p */
    public abstract S mo162253p();

    /* renamed from: q */
    public abstract S mo162254q(S s11, InterfaceC39631f<? super T> interfaceC39631f);

    /* renamed from: g */
    public static <S, T> SyncOnSubscribe<S, T> m162246g(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39647c<? super S, ? super InterfaceC39631f<? super T>> interfaceC39647c) {
        return new C39930f(interfaceCallableC39658n, new C39925a(interfaceC39647c));
    }

    /* renamed from: k */
    public static <S, T> SyncOnSubscribe<S, T> m162247k(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39647c<? super S, ? super InterfaceC39631f<? super T>> interfaceC39647c, InterfaceC39646b<? super S> interfaceC39646b) {
        return new C39930f(interfaceCallableC39658n, new C39926b(interfaceC39647c), interfaceC39646b);
    }

    /* renamed from: l */
    public static <S, T> SyncOnSubscribe<S, T> m162248l(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39660p<? super S, ? super InterfaceC39631f<? super T>, ? extends S> interfaceC39660p) {
        return new C39930f(interfaceCallableC39658n, interfaceC39660p);
    }

    /* renamed from: m */
    public static <S, T> SyncOnSubscribe<S, T> m162249m(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39660p<? super S, ? super InterfaceC39631f<? super T>, ? extends S> interfaceC39660p, InterfaceC39646b<? super S> interfaceC39646b) {
        return new C39930f(interfaceCallableC39658n, interfaceC39660p, interfaceC39646b);
    }

    /* renamed from: n */
    public static <T> SyncOnSubscribe<Void, T> m162250n(InterfaceC39646b<? super InterfaceC39631f<? super T>> interfaceC39646b) {
        return new C39930f(new C39927c(interfaceC39646b));
    }

    /* renamed from: o */
    public static <T> SyncOnSubscribe<Void, T> m162251o(InterfaceC39646b<? super InterfaceC39631f<? super T>> interfaceC39646b, InterfaceC39645a interfaceC39645a) {
        return new C39930f(new C39928d(interfaceC39646b), new C39929e(interfaceC39645a));
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162252f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public final void m162252f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            SubscriptionProducer subscriptionProducer = new SubscriptionProducer(abstractC39923l, this, mo162253p());
            abstractC39923l.m162245l(subscriptionProducer);
            abstractC39923l.setProducer(subscriptionProducer);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            abstractC39923l.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: r */
    public void mo162255r(S s11) {
    }
}
