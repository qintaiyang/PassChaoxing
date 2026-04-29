package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39621a;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.BackpressureDrainManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39821s1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final Long f145044a;

    /* renamed from: b */
    public final InterfaceC39645a f145045b;

    /* renamed from: c */
    public final C39621a.d f145046c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s1$a */
    public static final class a<T> extends AbstractC39923l<T> implements BackpressureDrainManager.InterfaceC39876a {

        /* renamed from: g */
        public final AtomicLong f145048g;

        /* renamed from: h */
        public final AbstractC39923l<? super T> f145049h;

        /* renamed from: j */
        public final BackpressureDrainManager f145051j;

        /* renamed from: k */
        public final InterfaceC39645a f145052k;

        /* renamed from: l */
        public final C39621a.d f145053l;

        /* renamed from: f */
        public final ConcurrentLinkedQueue<Object> f145047f = new ConcurrentLinkedQueue<>();

        /* renamed from: i */
        public final AtomicBoolean f145050i = new AtomicBoolean(false);

        /* renamed from: J */
        public final boolean m161959J() throws Throwable {
            long j11;
            if (this.f145048g == null) {
                return true;
            }
            do {
                j11 = this.f145048g.get();
                if (j11 <= 0) {
                    try {
                    } catch (MissingBackpressureException e11) {
                        if (this.f145050i.compareAndSet(false, true)) {
                            unsubscribe();
                            this.f145049h.onError(e11);
                        }
                    }
                    boolean z11 = this.f145053l.mo160869a() && poll() != null;
                    InterfaceC39645a interfaceC39645a = this.f145052k;
                    if (interfaceC39645a != null) {
                        try {
                            interfaceC39645a.call();
                        } catch (Throwable th2) {
                            C39630a.m161402e(th2);
                            this.f145051j.terminateAndDrain(th2);
                            return false;
                        }
                    }
                    if (!z11) {
                        return false;
                    }
                }
            } while (!this.f145048g.compareAndSet(j11, j11 - 1));
            return true;
        }

        /* renamed from: K */
        public InterfaceC39671g m161960K() {
            return this.f145051j;
        }

        @Override // p933rx.internal.util.BackpressureDrainManager.InterfaceC39876a
        public boolean accept(Object obj) {
            return NotificationLite.m161587a(this.f145049h, obj);
        }

        @Override // p933rx.internal.util.BackpressureDrainManager.InterfaceC39876a
        /* renamed from: f */
        public void mo161961f(Throwable th2) {
            if (th2 != null) {
                this.f145049h.onError(th2);
            } else {
                this.f145049h.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            if (this.f145050i.get()) {
                return;
            }
            this.f145051j.terminateAndDrain();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            if (this.f145050i.get()) {
                return;
            }
            this.f145051j.terminateAndDrain(th2);
        }

        @Override // p933rx.internal.util.BackpressureDrainManager.InterfaceC39876a
        public Object peek() {
            return this.f145047f.peek();
        }

        @Override // p933rx.internal.util.BackpressureDrainManager.InterfaceC39876a
        public Object poll() {
            Object objPoll = this.f145047f.poll();
            AtomicLong atomicLong = this.f145048g;
            if (atomicLong != null && objPoll != null) {
                atomicLong.incrementAndGet();
            }
            return objPoll;
        }

        public a(AbstractC39923l<? super T> abstractC39923l, Long l11, InterfaceC39645a interfaceC39645a, C39621a.d dVar) {
            AtomicLong atomicLong;
            this.f145049h = abstractC39923l;
            if (l11 != null) {
                atomicLong = new AtomicLong(l11.longValue());
            } else {
                atomicLong = null;
            }
            this.f145048g = atomicLong;
            this.f145052k = interfaceC39645a;
            this.f145051j = new BackpressureDrainManager(this);
            this.f145053l = dVar;
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            if (!m161959J()) {
                return;
            }
            this.f145047f.offer(NotificationLite.m161596j(t11));
            this.f145051j.drain();
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s1$b */
    public static final class b {

        /* renamed from: a */
        public static final C39821s1<?> f145054a = new C39821s1<>();
    }

    public C39821s1() {
        this.f145044a = null;
        this.f145045b = null;
        this.f145046c = C39621a.f143832b;
    }

    /* renamed from: g */
    public static <T> C39821s1<T> m161957g() {
        return (C39821s1<T>) b.f145054a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161958f = m161958f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161958f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161958f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, this.f145044a, this.f145045b, this.f145046c);
        abstractC39923l.m162245l(aVar);
        abstractC39923l.setProducer(aVar.m161960K());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }

    public C39821s1(long j11) {
        this(j11, null, C39621a.f143832b);
    }

    public C39821s1(long j11, InterfaceC39645a interfaceC39645a) {
        this(j11, interfaceC39645a, C39621a.f143832b);
    }

    public C39821s1(long j11, InterfaceC39645a interfaceC39645a, C39621a.d dVar) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("Buffer capacity must be > 0");
        }
        if (dVar != null) {
            this.f145044a = Long.valueOf(j11);
            this.f145045b = interfaceC39645a;
            this.f145046c = dVar;
            return;
        }
        throw new NullPointerException("The BackpressureOverflow strategy must not be null");
    }
}
