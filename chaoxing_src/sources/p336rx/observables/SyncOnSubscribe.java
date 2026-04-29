package p336rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6864c;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.operators.C6946a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class SyncOnSubscribe<S, T> implements C6842e.a<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SubscriptionProducer<S, T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m, InterfaceC6848f<T> {
        private static final long serialVersionUID = -3736864024352728072L;
        private final AbstractC7140l<? super T> actualSubscriber;
        private boolean hasTerminated;
        private boolean onNextCalled;
        private final SyncOnSubscribe<S, T> parent;
        private S state;

        private void doUnsubscribe() {
            try {
                this.parent.mo23809r(this.state);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                C5874c.m19755I(th);
            }
        }

        private void fastPath() {
            SyncOnSubscribe<S, T> syncOnSubscribe = this.parent;
            AbstractC7140l<? super T> abstractC7140l = this.actualSubscriber;
            do {
                try {
                    this.onNextCalled = false;
                    nextIteration(syncOnSubscribe);
                } catch (Throwable th) {
                    handleThrownError(abstractC7140l, th);
                    return;
                }
            } while (!tryUnsubscribe());
        }

        private void handleThrownError(AbstractC7140l<? super T> abstractC7140l, Throwable th) {
            if (this.hasTerminated) {
                C5874c.m19755I(th);
                return;
            }
            this.hasTerminated = true;
            abstractC7140l.onError(th);
            unsubscribe();
        }

        private void nextIteration(SyncOnSubscribe<S, T> syncOnSubscribe) {
            this.state = syncOnSubscribe.mo23808q(this.state, this);
        }

        private void slowPath(long j9) {
            SyncOnSubscribe<S, T> syncOnSubscribe = this.parent;
            AbstractC7140l<? super T> abstractC7140l = this.actualSubscriber;
            do {
                long j10 = j9;
                do {
                    try {
                        this.onNextCalled = false;
                        nextIteration(syncOnSubscribe);
                        if (tryUnsubscribe()) {
                            return;
                        }
                        if (this.onNextCalled) {
                            j10--;
                        }
                    } catch (Throwable th) {
                        handleThrownError(abstractC7140l, th);
                        return;
                    }
                } while (j10 != 0);
                j9 = addAndGet(-j9);
            } while (j9 > 0);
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

        @Override // p336rx.InterfaceC6848f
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

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.hasTerminated) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.hasTerminated = true;
            if (this.actualSubscriber.isUnsubscribed()) {
                return;
            }
            this.actualSubscriber.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.onNextCalled) {
                throw new IllegalStateException("onNext called multiple times!");
            }
            this.onNextCalled = true;
            this.actualSubscriber.onNext(t9);
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 <= 0 || C6946a.m23293b(this, j9) != 0) {
                return;
            }
            if (j9 == Long.MAX_VALUE) {
                fastPath();
            } else {
                slowPath(j9);
            }
        }

        public SubscriptionProducer(AbstractC7140l<? super T> abstractC7140l, SyncOnSubscribe<S, T> syncOnSubscribe, S s9) {
            this.actualSubscriber = abstractC7140l;
            this.parent = syncOnSubscribe;
            this.state = s9;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            long j9;
            do {
                j9 = get();
                if (compareAndSet(0L, -1L)) {
                    doUnsubscribe();
                    return;
                }
            } while (!compareAndSet(j9, -2L));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$a */
    public static class C7142a implements InterfaceC6877p<S, InterfaceC6848f<? super T>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f22361a;

        public C7142a(InterfaceC6864c interfaceC6864c) {
            this.f22361a = interfaceC6864c;
        }

        /* renamed from: f */
        public S m23810f(S s9, InterfaceC6848f<? super T> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22361a.mo23000j(s9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s9;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Object mo19828j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM23810f = m23810f(obj, (InterfaceC6848f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM23810f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$b */
    public static class C7143b implements InterfaceC6877p<S, InterfaceC6848f<? super T>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f22362a;

        public C7143b(InterfaceC6864c interfaceC6864c) {
            this.f22362a = interfaceC6864c;
        }

        /* renamed from: f */
        public S m23811f(S s9, InterfaceC6848f<? super T> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22362a.mo23000j(s9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s9;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Object mo19828j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM23811f = m23811f(obj, (InterfaceC6848f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM23811f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$c */
    public static class C7144c implements InterfaceC6877p<Void, InterfaceC6848f<? super T>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f22363a;

        public C7144c(InterfaceC6863b interfaceC6863b) {
            this.f22363a = interfaceC6863b;
        }

        /* renamed from: f */
        public Void m23812f(Void r22, InterfaceC6848f<? super T> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22363a.call(interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r22;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Void mo19828j(Void r12, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23812f = m23812f(r12, (InterfaceC6848f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23812f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$d */
    public static class C7145d implements InterfaceC6877p<Void, InterfaceC6848f<? super T>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f22364a;

        public C7145d(InterfaceC6863b interfaceC6863b) {
            this.f22364a = interfaceC6863b;
        }

        /* renamed from: f */
        public Void m23813f(Void r12, InterfaceC6848f<? super T> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22364a.call(interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Void mo19828j(Void r12, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23813f = m23813f(r12, (InterfaceC6848f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23813f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$e */
    public static class C7146e implements InterfaceC6863b<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f22365a;

        public C7146e(InterfaceC6862a interfaceC6862a) {
            this.f22365a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23814f(r12);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23814f(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22365a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.SyncOnSubscribe$f */
    public static final class C7147f<S, T> extends SyncOnSubscribe<S, T> {

        /* renamed from: a */
        public final InterfaceCallableC6875n<? extends S> f22366a;

        /* renamed from: b */
        public final InterfaceC6877p<? super S, ? super InterfaceC6848f<? super T>, ? extends S> f22367b;

        /* renamed from: c */
        public final InterfaceC6863b<? super S> f22368c;

        public C7147f(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6877p<? super S, ? super InterfaceC6848f<? super T>, ? extends S> interfaceC6877p, InterfaceC6863b<? super S> interfaceC6863b) {
            this.f22366a = interfaceCallableC6875n;
            this.f22367b = interfaceC6877p;
            this.f22368c = interfaceC6863b;
        }

        @Override // p336rx.observables.SyncOnSubscribe
        /* renamed from: p */
        public S mo23807p() {
            InterfaceCallableC6875n<? extends S> interfaceCallableC6875n = this.f22366a;
            if (interfaceCallableC6875n == null) {
                return null;
            }
            return interfaceCallableC6875n.call();
        }

        @Override // p336rx.observables.SyncOnSubscribe
        /* renamed from: q */
        public S mo23808q(S s9, InterfaceC6848f<? super T> interfaceC6848f) {
            return this.f22367b.mo19828j(s9, interfaceC6848f);
        }

        @Override // p336rx.observables.SyncOnSubscribe
        /* renamed from: r */
        public void mo23809r(S s9) {
            InterfaceC6863b<? super S> interfaceC6863b = this.f22368c;
            if (interfaceC6863b != null) {
                interfaceC6863b.call(s9);
            }
        }

        @Override // p336rx.observables.SyncOnSubscribe, p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.m23806f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public C7147f(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6877p<? super S, ? super InterfaceC6848f<? super T>, ? extends S> interfaceC6877p) {
            this(interfaceCallableC6875n, interfaceC6877p, null);
        }

        public C7147f(InterfaceC6877p<S, InterfaceC6848f<? super T>, S> interfaceC6877p, InterfaceC6863b<? super S> interfaceC6863b) {
            this(null, interfaceC6877p, interfaceC6863b);
        }

        public C7147f(InterfaceC6877p<S, InterfaceC6848f<? super T>, S> interfaceC6877p) {
            this(null, interfaceC6877p, null);
        }
    }

    /* renamed from: p */
    public abstract S mo23807p();

    /* renamed from: q */
    public abstract S mo23808q(S s9, InterfaceC6848f<? super T> interfaceC6848f);

    /* renamed from: g */
    public static <S, T> SyncOnSubscribe<S, T> m23800g(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6864c<? super S, ? super InterfaceC6848f<? super T>> interfaceC6864c) {
        return new C7147f(interfaceCallableC6875n, new C7142a(interfaceC6864c));
    }

    /* renamed from: k */
    public static <S, T> SyncOnSubscribe<S, T> m23801k(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6864c<? super S, ? super InterfaceC6848f<? super T>> interfaceC6864c, InterfaceC6863b<? super S> interfaceC6863b) {
        return new C7147f(interfaceCallableC6875n, new C7143b(interfaceC6864c), interfaceC6863b);
    }

    /* renamed from: l */
    public static <S, T> SyncOnSubscribe<S, T> m23802l(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6877p<? super S, ? super InterfaceC6848f<? super T>, ? extends S> interfaceC6877p) {
        return new C7147f(interfaceCallableC6875n, interfaceC6877p);
    }

    /* renamed from: m */
    public static <S, T> SyncOnSubscribe<S, T> m23803m(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6877p<? super S, ? super InterfaceC6848f<? super T>, ? extends S> interfaceC6877p, InterfaceC6863b<? super S> interfaceC6863b) {
        return new C7147f(interfaceCallableC6875n, interfaceC6877p, interfaceC6863b);
    }

    /* renamed from: n */
    public static <T> SyncOnSubscribe<Void, T> m23804n(InterfaceC6863b<? super InterfaceC6848f<? super T>> interfaceC6863b) {
        return new C7147f(new C7144c(interfaceC6863b));
    }

    /* renamed from: o */
    public static <T> SyncOnSubscribe<Void, T> m23805o(InterfaceC6863b<? super InterfaceC6848f<? super T>> interfaceC6863b, InterfaceC6862a interfaceC6862a) {
        return new C7147f(new C7145d(interfaceC6863b), new C7146e(interfaceC6862a));
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23806f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public final void m23806f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            SubscriptionProducer subscriptionProducer = new SubscriptionProducer(abstractC7140l, this, mo23807p());
            abstractC7140l.m23799l(subscriptionProducer);
            abstractC7140l.setProducer(subscriptionProducer);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            abstractC7140l.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: r */
    public void mo23809r(S s9) {
    }
}
