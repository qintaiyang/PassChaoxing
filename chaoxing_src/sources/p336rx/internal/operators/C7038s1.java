package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6838a;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.BackpressureDrainManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7038s1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final Long f21820a;

    /* renamed from: b */
    public final InterfaceC6862a f21821b;

    /* renamed from: c */
    public final C6838a.d f21822c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s1$a */
    public static final class a<T> extends AbstractC7140l<T> implements BackpressureDrainManager.InterfaceC7093a {

        /* renamed from: g */
        public final AtomicLong f21824g;

        /* renamed from: h */
        public final AbstractC7140l<? super T> f21825h;

        /* renamed from: j */
        public final BackpressureDrainManager f21827j;

        /* renamed from: k */
        public final InterfaceC6862a f21828k;

        /* renamed from: l */
        public final C6838a.d f21829l;

        /* renamed from: f */
        public final ConcurrentLinkedQueue<Object> f21823f = new ConcurrentLinkedQueue<>();

        /* renamed from: i */
        public final AtomicBoolean f21826i = new AtomicBoolean(false);

        /* renamed from: J */
        public final boolean m23513J() throws Throwable {
            long j9;
            if (this.f21824g == null) {
                return true;
            }
            do {
                j9 = this.f21824g.get();
                if (j9 <= 0) {
                    try {
                    } catch (MissingBackpressureException e10) {
                        if (this.f21826i.compareAndSet(false, true)) {
                            unsubscribe();
                            this.f21825h.onError(e10);
                        }
                    }
                    boolean z9 = this.f21829l.mo22423a() && poll() != null;
                    InterfaceC6862a interfaceC6862a = this.f21828k;
                    if (interfaceC6862a != null) {
                        try {
                            interfaceC6862a.call();
                        } catch (Throwable th) {
                            C6847a.m22956e(th);
                            this.f21827j.terminateAndDrain(th);
                            return false;
                        }
                    }
                    if (!z9) {
                        return false;
                    }
                }
            } while (!this.f21824g.compareAndSet(j9, j9 - 1));
            return true;
        }

        /* renamed from: K */
        public InterfaceC6888g m23514K() {
            return this.f21827j;
        }

        @Override // p336rx.internal.util.BackpressureDrainManager.InterfaceC7093a
        public boolean accept(Object obj) {
            return NotificationLite.m23141a(this.f21825h, obj);
        }

        @Override // p336rx.internal.util.BackpressureDrainManager.InterfaceC7093a
        /* renamed from: f */
        public void mo23515f(Throwable th) {
            if (th != null) {
                this.f21825h.onError(th);
            } else {
                this.f21825h.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            if (this.f21826i.get()) {
                return;
            }
            this.f21827j.terminateAndDrain();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            if (this.f21826i.get()) {
                return;
            }
            this.f21827j.terminateAndDrain(th);
        }

        @Override // p336rx.internal.util.BackpressureDrainManager.InterfaceC7093a
        public Object peek() {
            return this.f21823f.peek();
        }

        @Override // p336rx.internal.util.BackpressureDrainManager.InterfaceC7093a
        public Object poll() {
            Object objPoll = this.f21823f.poll();
            AtomicLong atomicLong = this.f21824g;
            if (atomicLong != null && objPoll != null) {
                atomicLong.incrementAndGet();
            }
            return objPoll;
        }

        public a(AbstractC7140l<? super T> abstractC7140l, Long l9, InterfaceC6862a interfaceC6862a, C6838a.d dVar) {
            AtomicLong atomicLong;
            this.f21825h = abstractC7140l;
            if (l9 != null) {
                atomicLong = new AtomicLong(l9.longValue());
            } else {
                atomicLong = null;
            }
            this.f21824g = atomicLong;
            this.f21828k = interfaceC6862a;
            this.f21827j = new BackpressureDrainManager(this);
            this.f21829l = dVar;
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            if (!m23513J()) {
                return;
            }
            this.f21823f.offer(NotificationLite.m23150j(t9));
            this.f21827j.drain();
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s1$b */
    public static final class b {

        /* renamed from: a */
        public static final C7038s1<?> f21830a = new C7038s1<>();
    }

    public C7038s1() {
        this.f21820a = null;
        this.f21821b = null;
        this.f21822c = C6838a.f20608b;
    }

    /* renamed from: g */
    public static <T> C7038s1<T> m23511g() {
        return (C7038s1<T>) b.f21830a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23512f = m23512f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23512f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23512f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, this.f21820a, this.f21821b, this.f21822c);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.setProducer(aVar.m23514K());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }

    public C7038s1(long j9) {
        this(j9, null, C6838a.f20608b);
    }

    public C7038s1(long j9, InterfaceC6862a interfaceC6862a) {
        this(j9, interfaceC6862a, C6838a.f20608b);
    }

    public C7038s1(long j9, InterfaceC6862a interfaceC6862a, C6838a.d dVar) {
        if (j9 <= 0) {
            throw new IllegalArgumentException("Buffer capacity must be > 0");
        }
        if (dVar != null) {
            this.f21820a = Long.valueOf(j9);
            this.f21821b = interfaceC6862a;
            this.f21822c = dVar;
            return;
        }
        throw new NullPointerException("The BackpressureOverflow strategy must not be null");
    }
}
