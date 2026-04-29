package g90;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.schedulers.C39872h;
import p933rx.subscriptions.C39946a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C33323d extends AbstractC39672h {

    /* renamed from: c */
    public static long f127800c;

    /* renamed from: a */
    public final Queue<c> f127801a = new PriorityQueue(11, new a());

    /* renamed from: b */
    public long f127802b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$a */
    public static final class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            long j11 = cVar.f127809a;
            long j12 = cVar2.f127809a;
            if (j11 == j12) {
                if (cVar.f127812d < cVar2.f127812d) {
                    return -1;
                }
                return cVar.f127812d > cVar2.f127812d ? 1 : 0;
            }
            if (j11 < j12) {
                return -1;
            }
            return j11 > j12 ? 1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$b */
    public final class b extends AbstractC39672h.a implements C39872h.b {

        /* renamed from: a */
        public final C39946a f127803a = new C39946a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: g90.d$b$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ c f127805a;

            public a(c cVar) {
                this.f127805a = cVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C33323d.this.f127801a.remove(this.f127805a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: g90.d$b$b, reason: collision with other inner class name */
        public class C42229b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ c f127807a;

            public C42229b(c cVar) {
                this.f127807a = cVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C33323d.this.f127801a.remove(this.f127807a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            c cVar = new c(this, C33323d.this.f127802b + timeUnit.toNanos(j11), interfaceC39645a);
            C33323d.this.f127801a.add(cVar);
            return C39950e.m162410a(new a(cVar));
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedulePeriodically(InterfaceC39645a interfaceC39645a, long j11, long j12, TimeUnit timeUnit) {
            return C39872h.m162090a(this, interfaceC39645a, j11, j12, timeUnit, this);
        }

        public b() {
        }

        @Override // p933rx.internal.schedulers.C39872h.b
        /* renamed from: f */
        public long mo135094f() {
            return C33323d.this.f127802b;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f127803a.isUnsubscribed();
        }

        @Override // p933rx.AbstractC39672h.a
        public long now() {
            return C33323d.this.mo135088b();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f127803a.unsubscribe();
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            c cVar = new c(this, 0L, interfaceC39645a);
            C33323d.this.f127801a.add(cVar);
            return C39950e.m162410a(new C42229b(cVar));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$c */
    public static final class c {

        /* renamed from: a */
        public final long f127809a;

        /* renamed from: b */
        public final InterfaceC39645a f127810b;

        /* renamed from: c */
        public final AbstractC39672h.a f127811c;

        /* renamed from: d */
        public final long f127812d;

        public String toString() {
            return String.format("TimedAction(time = %d, action = %s)", Long.valueOf(this.f127809a), this.f127810b.toString());
        }

        public c(AbstractC39672h.a aVar, long j11, InterfaceC39645a interfaceC39645a) {
            long j12 = C33323d.f127800c;
            C33323d.f127800c = 1 + j12;
            this.f127812d = j12;
            this.f127809a = j11;
            this.f127810b = interfaceC39645a;
            this.f127811c = aVar;
        }
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new b();
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: b */
    public long mo135088b() {
        return TimeUnit.NANOSECONDS.toMillis(this.f127802b);
    }

    /* renamed from: d */
    public void m135089d(long j11, TimeUnit timeUnit) {
        m135090e(this.f127802b + timeUnit.toNanos(j11), TimeUnit.NANOSECONDS);
    }

    /* renamed from: f */
    public void m135091f() {
        m135092g(this.f127802b);
    }

    /* renamed from: g */
    public final void m135092g(long j11) {
        while (!this.f127801a.isEmpty()) {
            c cVarPeek = this.f127801a.peek();
            long j12 = cVarPeek.f127809a;
            if (j12 > j11) {
                break;
            }
            if (j12 == 0) {
                j12 = this.f127802b;
            }
            this.f127802b = j12;
            this.f127801a.remove();
            if (!cVarPeek.f127811c.isUnsubscribed()) {
                cVarPeek.f127810b.call();
            }
        }
        this.f127802b = j11;
    }

    /* renamed from: e */
    public void m135090e(long j11, TimeUnit timeUnit) {
        m135092g(timeUnit.toNanos(j11));
    }
}
