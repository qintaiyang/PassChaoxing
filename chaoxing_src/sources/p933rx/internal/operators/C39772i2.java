package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import p001a0.AbstractC0000a;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.CompositeException;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.atomic.C39906e;
import p933rx.subscriptions.C39949d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39772i2<T> implements C39625e.b<T, C39625e<? extends T>> {

    /* renamed from: a */
    public final boolean f144701a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$a */
    public static final class a {

        /* renamed from: a */
        public static final C39772i2<Object> f144702a = new C39772i2<>(false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$b */
    public static final class b {

        /* renamed from: a */
        public static final C39772i2<Object> f144703a = new C39772i2<>(true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$c */
    public static final class c<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final long f144704f;

        /* renamed from: g */
        public final d<T> f144705g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144705g.m161859S(this.f144704f);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144705g.m161862V(th2, this.f144704f);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144705g.m161861U(t11, this);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144705g.m161864X(interfaceC39671g, this.f144704f);
        }

        public c(long j11, d<T> dVar) {
            this.f144704f = j11;
            this.f144705g = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$d */
    public static final class d<T> extends AbstractC39923l<C39625e<? extends T>> {

        /* renamed from: r */
        public static final Throwable f144706r = new Throwable("Terminal error");

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144707f;

        /* renamed from: h */
        public final boolean f144709h;

        /* renamed from: k */
        public boolean f144712k;

        /* renamed from: l */
        public boolean f144713l;

        /* renamed from: m */
        public long f144714m;

        /* renamed from: n */
        public InterfaceC39671g f144715n;

        /* renamed from: o */
        public volatile boolean f144716o;

        /* renamed from: p */
        public Throwable f144717p;

        /* renamed from: q */
        public boolean f144718q;

        /* renamed from: g */
        public final C39949d f144708g = new C39949d();

        /* renamed from: i */
        public final AtomicLong f144710i = new AtomicLong();

        /* renamed from: j */
        public final C39906e<Object> f144711j = new C39906e<>(C39917j.f145561d);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.i2$d$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d.this.m161858Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.i2$d$b */
        public class b implements InterfaceC39671g {
            public b() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 > 0) {
                    d.this.m161857K(j11);
                } else {
                    if (j11 >= 0) {
                        return;
                    }
                    throw new IllegalArgumentException("n >= 0 expected but it was " + j11);
                }
            }
        }

        /* renamed from: K */
        public void m161857K(long j11) {
            InterfaceC39671g interfaceC39671g;
            synchronized (this) {
                interfaceC39671g = this.f144715n;
                this.f144714m = C39729a.m161738a(this.f144714m, j11);
            }
            if (interfaceC39671g != null) {
                interfaceC39671g.request(j11);
            }
            m161860T();
        }

        /* renamed from: Q */
        public void m161858Q() {
            synchronized (this) {
                this.f144715n = null;
            }
        }

        /* renamed from: S */
        public void m161859S(long j11) {
            synchronized (this) {
                try {
                    if (this.f144710i.get() != j11) {
                        return;
                    }
                    this.f144718q = false;
                    this.f144715n = null;
                    m161860T();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: U */
        public void m161861U(T t11, c<T> cVar) {
            synchronized (this) {
                try {
                    if (this.f144710i.get() != cVar.f144704f) {
                        return;
                    }
                    this.f144711j.m162153o(cVar, NotificationLite.m161596j(t11));
                    m161860T();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: V */
        public void m161862V(Throwable th2, long j11) {
            boolean zM161867a0;
            synchronized (this) {
                try {
                    if (this.f144710i.get() == j11) {
                        zM161867a0 = m161867a0(th2);
                        this.f144718q = false;
                        this.f144715n = null;
                    } else {
                        zM161867a0 = true;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (zM161867a0) {
                m161860T();
            } else {
                m161866Z(th2);
            }
        }

        /* renamed from: X */
        public void m161864X(InterfaceC39671g interfaceC39671g, long j11) {
            synchronized (this) {
                try {
                    if (this.f144710i.get() != j11) {
                        return;
                    }
                    long j12 = this.f144714m;
                    this.f144715n = interfaceC39671g;
                    interfaceC39671g.request(j12);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144716o = true;
            m161860T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            boolean zM161867a0;
            synchronized (this) {
                zM161867a0 = m161867a0(th2);
            }
            if (!zM161867a0) {
                m161866Z(th2);
            } else {
                this.f144716o = true;
                m161860T();
            }
        }

        /* renamed from: J */
        public boolean m161856J(boolean z11, boolean z12, Throwable th2, C39906e<Object> c39906e, AbstractC39923l<? super T> abstractC39923l, boolean z13) {
            if (this.f144709h) {
                if (!z11 || z12 || !z13) {
                    return false;
                }
                if (th2 != null) {
                    abstractC39923l.onError(th2);
                } else {
                    abstractC39923l.onCompleted();
                }
                return true;
            }
            if (th2 != null) {
                c39906e.clear();
                abstractC39923l.onError(th2);
                return true;
            }
            if (!z11 || z12 || !z13) {
                return false;
            }
            abstractC39923l.onCompleted();
            return true;
        }

        /* renamed from: T */
        public void m161860T() {
            Throwable th2;
            Throwable th3;
            synchronized (this) {
                try {
                    if (this.f144712k) {
                        this.f144713l = true;
                        return;
                    }
                    this.f144712k = true;
                    boolean z11 = this.f144718q;
                    long j11 = this.f144714m;
                    Throwable th4 = this.f144717p;
                    if (th4 != null && th4 != (th3 = f144706r) && !this.f144709h) {
                        this.f144717p = th3;
                    }
                    C39906e<Object> c39906e = this.f144711j;
                    AtomicLong atomicLong = this.f144710i;
                    AbstractC39923l<? super T> abstractC39923l = this.f144707f;
                    long j12 = j11;
                    boolean z12 = this.f144716o;
                    boolean z13 = z11;
                    while (true) {
                        long j13 = 0;
                        while (j13 != j12) {
                            if (abstractC39923l.isUnsubscribed()) {
                                return;
                            }
                            boolean zIsEmpty = c39906e.isEmpty();
                            if (m161856J(z12, z13, th4, c39906e, abstractC39923l, zIsEmpty)) {
                                return;
                            }
                            if (zIsEmpty) {
                                break;
                            }
                            c cVar = (c) c39906e.poll();
                            AbstractC0000a.b bVar = (Object) NotificationLite.m161591e(c39906e.poll());
                            if (atomicLong.get() == cVar.f144704f) {
                                abstractC39923l.onNext(bVar);
                                j13++;
                            }
                        }
                        if (j13 == j12 && (abstractC39923l.isUnsubscribed() || m161856J(this.f144716o, z13, th4, c39906e, abstractC39923l, c39906e.isEmpty()))) {
                            return;
                        }
                        synchronized (this) {
                            try {
                                long j14 = this.f144714m;
                                if (j14 != Long.MAX_VALUE) {
                                    j14 -= j13;
                                    this.f144714m = j14;
                                }
                                j12 = j14;
                                if (!this.f144713l) {
                                    this.f144712k = false;
                                    return;
                                }
                                this.f144713l = false;
                                z12 = this.f144716o;
                                z13 = this.f144718q;
                                th4 = this.f144717p;
                                if (th4 != null && th4 != (th2 = f144706r) && !this.f144709h) {
                                    this.f144717p = th2;
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: W */
        public void m161863W() {
            this.f144707f.m162245l(this.f144708g);
            this.f144707f.m162245l(C39950e.m162410a(new a()));
            this.f144707f.setProducer(new b());
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void onNext(C39625e<? extends T> c39625e) {
            c cVar;
            long jIncrementAndGet = this.f144710i.incrementAndGet();
            InterfaceC39924m interfaceC39924mM162408a = this.f144708g.m162408a();
            if (interfaceC39924mM162408a != null) {
                interfaceC39924mM162408a.unsubscribe();
            }
            synchronized (this) {
                cVar = new c(jIncrementAndGet, this);
                this.f144718q = true;
                this.f144715n = null;
            }
            this.f144708g.m162409b(cVar);
            c39625e.m161157H6(cVar);
        }

        /* renamed from: a0 */
        public boolean m161867a0(Throwable th2) {
            Throwable th3 = this.f144717p;
            if (th3 == f144706r) {
                return false;
            }
            if (th3 == null) {
                this.f144717p = th2;
            } else if (th3 instanceof CompositeException) {
                ArrayList arrayList = new ArrayList(((CompositeException) th3).getExceptions());
                arrayList.add(th2);
                this.f144717p = new CompositeException(arrayList);
            } else {
                this.f144717p = new CompositeException(th3, th2);
            }
            return true;
        }

        public d(AbstractC39923l<? super T> abstractC39923l, boolean z11) {
            this.f144707f = abstractC39923l;
            this.f144709h = z11;
        }

        /* renamed from: Z */
        public void m161866Z(Throwable th2) {
            C33015c.m134136I(th2);
        }
    }

    /* renamed from: g */
    public static <T> C39772i2<T> m161853g(boolean z11) {
        return z11 ? (C39772i2<T>) b.f144703a : (C39772i2<T>) a.f144702a;
    }

    public C39772i2(boolean z11) {
        this.f144701a = z11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super C39625e<? extends T>> abstractC39923lM161854f = m161854f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161854f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super C39625e<? extends T>> m161854f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        d dVar = new d(abstractC39923l, this.f144701a);
        abstractC39923l.m162245l(dVar);
        dVar.m161863W();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return dVar;
    }
}
