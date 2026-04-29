package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32482g0;
import d90.C32496n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p001a0.AbstractC0000a;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.util.atomic.C39907f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39851y1<R, T> implements C39625e.b<R, T> {

    /* renamed from: c */
    public static final Object f145261c = new Object();

    /* renamed from: a */
    public final InterfaceCallableC39658n<R> f145262a;

    /* renamed from: b */
    public final InterfaceC39660p<R, ? super T, R> f145263b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.y1$a */
    public class a implements InterfaceCallableC39658n<R> {
        final /* synthetic */ Object val$initialValue;

        public a(Object obj) {
            this.val$initialValue = obj;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public R call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.val$initialValue;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f145264f;

        /* renamed from: g */
        public R f145265g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f145266h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f145266h = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145266h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145266h.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145264f) {
                try {
                    t11 = C39851y1.this.f145263b.mo134209j(this.f145265g, t11);
                } catch (Throwable th2) {
                    C39630a.m161404g(th2, this.f145266h, t11);
                    return;
                }
            } else {
                this.f145264f = true;
            }
            this.f145265g = (R) t11;
            this.f145266h.onNext(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$c */
    public class c extends AbstractC39923l<T> {

        /* renamed from: f */
        public R f145268f;

        /* renamed from: g */
        public final /* synthetic */ Object f145269g;

        /* renamed from: h */
        public final /* synthetic */ d f145270h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Object obj, d dVar) {
            this.f145269g = obj;
            this.f145270h = dVar;
            this.f145268f = obj;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145270h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145270h.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                R rMo134209j = C39851y1.this.f145263b.mo134209j(this.f145268f, t11);
                this.f145268f = rMo134209j;
                this.f145270h.onNext(rMo134209j);
            } catch (Throwable th2) {
                C39630a.m161404g(th2, this, t11);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f145270h.setProducer(interfaceC39671g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$d */
    public static final class d<R> implements InterfaceC39671g, InterfaceC39631f<R> {

        /* renamed from: a */
        public final AbstractC39923l<? super R> f145272a;

        /* renamed from: b */
        public final Queue<Object> f145273b;

        /* renamed from: c */
        public boolean f145274c;

        /* renamed from: d */
        public boolean f145275d;

        /* renamed from: e */
        public long f145276e;

        /* renamed from: f */
        public final AtomicLong f145277f;

        /* renamed from: g */
        public volatile InterfaceC39671g f145278g;

        /* renamed from: h */
        public volatile boolean f145279h;

        /* renamed from: i */
        public Throwable f145280i;

        /* renamed from: b */
        public void m162032b() {
            synchronized (this) {
                try {
                    if (this.f145274c) {
                        this.f145275d = true;
                    } else {
                        this.f145274c = true;
                        m162033c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145279h = true;
            m162032b();
        }

        /* renamed from: c */
        public void m162033c() {
            AbstractC39923l<? super R> abstractC39923l = this.f145272a;
            Queue<Object> queue = this.f145273b;
            AtomicLong atomicLong = this.f145277f;
            long jM161746i = atomicLong.get();
            while (!m162031a(this.f145279h, queue.isEmpty(), abstractC39923l)) {
                long j11 = 0;
                while (j11 != jM161746i) {
                    boolean z11 = this.f145279h;
                    Object objPoll = queue.poll();
                    boolean z12 = objPoll == null;
                    if (m162031a(z11, z12, abstractC39923l)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    AbstractC0000a.a aVar = (Object) NotificationLite.m161591e(objPoll);
                    try {
                        abstractC39923l.onNext(aVar);
                        j11++;
                    } catch (Throwable th2) {
                        C39630a.m161404g(th2, abstractC39923l, aVar);
                        return;
                    }
                }
                if (j11 != 0 && jM161746i != Long.MAX_VALUE) {
                    jM161746i = C39729a.m161746i(atomicLong, j11);
                }
                synchronized (this) {
                    try {
                        if (!this.f145275d) {
                            this.f145274c = false;
                            return;
                        }
                        this.f145275d = false;
                    } finally {
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145280i = th2;
            this.f145279h = true;
            m162032b();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(R r11) {
            this.f145273b.offer(NotificationLite.m161596j(r11));
            m162032b();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j11);
            }
            if (j11 != 0) {
                C39729a.m161739b(this.f145277f, j11);
                InterfaceC39671g interfaceC39671g = this.f145278g;
                if (interfaceC39671g == null) {
                    synchronized (this.f145277f) {
                        try {
                            interfaceC39671g = this.f145278g;
                            if (interfaceC39671g == null) {
                                this.f145276e = C39729a.m161738a(this.f145276e, j11);
                            }
                        } finally {
                        }
                    }
                }
                if (interfaceC39671g != null) {
                    interfaceC39671g.request(j11);
                }
                m162032b();
            }
        }

        public d(R r11, AbstractC39923l<? super R> abstractC39923l) {
            Queue<Object> c39907f;
            this.f145272a = abstractC39923l;
            if (C32496n0.m132333f()) {
                c39907f = new C32482g0<>();
            } else {
                c39907f = new C39907f<>();
            }
            this.f145273b = c39907f;
            c39907f.offer(NotificationLite.m161596j(r11));
            this.f145277f = new AtomicLong();
        }

        /* renamed from: a */
        public boolean m162031a(boolean z11, boolean z12, AbstractC39923l<? super R> abstractC39923l) {
            if (abstractC39923l.isUnsubscribed()) {
                return true;
            }
            if (z11) {
                Throwable th2 = this.f145280i;
                if (th2 != null) {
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

        public void setProducer(InterfaceC39671g interfaceC39671g) {
            long j11;
            interfaceC39671g.getClass();
            synchronized (this.f145277f) {
                if (this.f145278g == null) {
                    j11 = this.f145276e;
                    if (j11 != Long.MAX_VALUE) {
                        j11--;
                    }
                    this.f145276e = 0L;
                    this.f145278g = interfaceC39671g;
                } else {
                    throw new IllegalStateException("Can't set more than one Producer!");
                }
            }
            if (j11 > 0) {
                interfaceC39671g.request(j11);
            }
            m162032b();
        }
    }

    public C39851y1(R r11, InterfaceC39660p<R, ? super T, R> interfaceC39660p) {
        this((InterfaceCallableC39658n) new a(r11), (InterfaceC39660p) interfaceC39660p);
    }

    public C39851y1(InterfaceCallableC39658n<R> interfaceCallableC39658n, InterfaceC39660p<R, ? super T, R> interfaceC39660p) {
        this.f145262a = interfaceCallableC39658n;
        this.f145263b = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162030f = m162030f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162030f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162030f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        R rCall = this.f145262a.call();
        if (rCall == f145261c) {
            b bVar = new b(abstractC39923l, abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
        d dVar = new d(rCall, abstractC39923l);
        c cVar = new c(rCall, dVar);
        abstractC39923l.m162245l(cVar);
        abstractC39923l.setProducer(dVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }

    public C39851y1(InterfaceC39660p<R, ? super T, R> interfaceC39660p) {
        this(f145261c, interfaceC39660p);
    }
}
