package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import f90.C33015c;
import g90.C33322c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.schedulers.C39869e;
import p933rx.internal.schedulers.C39875k;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.atomic.C39905d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39816r1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final AbstractC39672h f145014a;

    /* renamed from: b */
    public final boolean f145015b;

    /* renamed from: c */
    public final int f145016c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.r1$a */
    public static class a implements C39625e.b<T, T> {

        /* renamed from: a */
        public final /* synthetic */ int f145017a;

        public a(int i11) {
            this.f145017a = i11;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39923l<? super T> abstractC39923lM161949f = m161949f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923lM161949f;
        }

        /* renamed from: f */
        public AbstractC39923l<? super T> m161949f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            b bVar = new b(C33322c.m135078d(), abstractC39923l, false, this.f145017a);
            bVar.m161951K();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.r1$b */
    public static final class b<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f145018f;

        /* renamed from: g */
        public final AbstractC39672h.a f145019g;

        /* renamed from: h */
        public final boolean f145020h;

        /* renamed from: i */
        public final Queue<Object> f145021i;

        /* renamed from: j */
        public final int f145022j;

        /* renamed from: k */
        public volatile boolean f145023k;

        /* renamed from: l */
        public final AtomicLong f145024l = new AtomicLong();

        /* renamed from: m */
        public final AtomicLong f145025m = new AtomicLong();

        /* renamed from: n */
        public Throwable f145026n;

        /* renamed from: o */
        public long f145027o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.r1$b$a */
        public class a implements InterfaceC39671g {
            public a() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 > 0) {
                    C39729a.m161739b(b.this.f145024l, j11);
                    b.this.m161952Q();
                }
            }
        }

        /* renamed from: K */
        public void m161951K() {
            AbstractC39923l<? super T> abstractC39923l = this.f145018f;
            abstractC39923l.setProducer(new a());
            abstractC39923l.m162245l(this.f145019g);
            abstractC39923l.m162245l(this);
        }

        /* renamed from: Q */
        public void m161952Q() {
            if (this.f145025m.getAndIncrement() == 0) {
                this.f145019g.schedule(this);
            }
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long j11 = this.f145027o;
            Queue<Object> queue = this.f145021i;
            AbstractC39923l<? super T> abstractC39923l = this.f145018f;
            long jAddAndGet = 1;
            do {
                long j12 = this.f145024l.get();
                while (j12 != j11) {
                    boolean z11 = this.f145023k;
                    Object objPoll = queue.poll();
                    boolean z12 = objPoll == null;
                    if (m161950J(z11, z12, abstractC39923l, queue)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                    j11++;
                    if (j11 == this.f145022j) {
                        long jM161746i = C39729a.m161746i(this.f145024l, j11);
                        m162244E(j11);
                        j12 = jM161746i;
                        j11 = 0;
                    }
                }
                if (j12 == j11 && m161950J(this.f145023k, queue.isEmpty(), abstractC39923l, queue)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    this.f145027o = j11;
                    jAddAndGet = this.f145025m.addAndGet(-jAddAndGet);
                }
            } while (jAddAndGet != 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public b(AbstractC39672h abstractC39672h, AbstractC39923l<? super T> abstractC39923l, boolean z11, int i11) {
            this.f145018f = abstractC39923l;
            this.f145019g = abstractC39672h.mo135074a();
            this.f145020h = z11;
            i11 = i11 <= 0 ? C39917j.f145561d : i11;
            this.f145022j = i11 - (i11 >> 2);
            if (C32496n0.m132333f()) {
                this.f145021i = new C32508z(i11);
            } else {
                this.f145021i = new C39905d(i11);
            }
            m162244E(i11);
        }

        /* renamed from: J */
        public boolean m161950J(boolean z11, boolean z12, AbstractC39923l<? super T> abstractC39923l, Queue<Object> queue) {
            if (abstractC39923l.isUnsubscribed()) {
                queue.clear();
                return true;
            }
            if (z11) {
                if (this.f145020h) {
                    if (z12) {
                        Throwable th2 = this.f145026n;
                        try {
                            if (th2 != null) {
                                abstractC39923l.onError(th2);
                            } else {
                                abstractC39923l.onCompleted();
                            }
                            return false;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return false;
                }
                Throwable th4 = this.f145026n;
                if (th4 != null) {
                    queue.clear();
                    try {
                        abstractC39923l.onError(th4);
                        return true;
                    } finally {
                    }
                }
                if (z12) {
                    try {
                        abstractC39923l.onCompleted();
                        return true;
                    } finally {
                    }
                }
                return false;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (!isUnsubscribed() && !this.f145023k) {
                this.f145023k = true;
                m161952Q();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (!isUnsubscribed() && !this.f145023k) {
                this.f145026n = th2;
                this.f145023k = true;
                m161952Q();
                return;
            }
            C33015c.m134136I(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (!isUnsubscribed() && !this.f145023k) {
                if (!this.f145021i.offer(NotificationLite.m161596j(t11))) {
                    onError(new MissingBackpressureException());
                } else {
                    m161952Q();
                }
            }
        }
    }

    public C39816r1(AbstractC39672h abstractC39672h, boolean z11) {
        this(abstractC39672h, z11, C39917j.f145561d);
    }

    public C39816r1(AbstractC39672h abstractC39672h, boolean z11, int i11) {
        this.f145014a = abstractC39672h;
        this.f145015b = z11;
        this.f145016c = i11 <= 0 ? C39917j.f145561d : i11;
    }

    /* renamed from: g */
    public static <T> C39625e.b<T, T> m161947g(int i11) {
        return new a(i11);
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161948f = m161948f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161948f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161948f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h abstractC39672h = this.f145014a;
        if (abstractC39672h instanceof C39869e) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923l;
        }
        if (abstractC39672h instanceof C39875k) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923l;
        }
        b bVar = new b(abstractC39672h, abstractC39923l, this.f145015b, this.f145016c);
        bVar.m161951K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
