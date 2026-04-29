package g90;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.schedulers.C7089h;
import p336rx.subscriptions.C7163a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5931d extends AbstractC6889h {

    /* renamed from: c */
    public static long f18568c;

    /* renamed from: a */
    public final Queue<c> f18569a = new PriorityQueue(11, new a());

    /* renamed from: b */
    public long f18570b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$a */
    public static final class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            long j9 = cVar.f18577a;
            long j10 = cVar2.f18577a;
            if (j9 == j10) {
                if (cVar.f18580d < cVar2.f18580d) {
                    return -1;
                }
                return cVar.f18580d > cVar2.f18580d ? 1 : 0;
            }
            if (j9 < j10) {
                return -1;
            }
            return j9 > j10 ? 1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$b */
    public final class b extends AbstractC6889h.a implements C7089h.b {

        /* renamed from: a */
        public final C7163a f18571a = new C7163a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: g90.d$b$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ c f18573a;

            public a(c cVar) {
                this.f18573a = cVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C5931d.this.f18569a.remove(this.f18573a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: g90.d$b$b, reason: collision with other inner class name */
        public class C7987b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ c f18575a;

            public C7987b(c cVar) {
                this.f18575a = cVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C5931d.this.f18569a.remove(this.f18575a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            c cVar = new c(this, C5931d.this.f18570b + timeUnit.toNanos(j9), interfaceC6862a);
            C5931d.this.f18569a.add(cVar);
            return C7167e.m23964a(new a(cVar));
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedulePeriodically(InterfaceC6862a interfaceC6862a, long j9, long j10, TimeUnit timeUnit) {
            return C7089h.m23644a(this, interfaceC6862a, j9, j10, timeUnit, this);
        }

        public b() {
        }

        @Override // p336rx.internal.schedulers.C7089h.b
        /* renamed from: f */
        public long mo19999f() {
            return C5931d.this.f18570b;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f18571a.isUnsubscribed();
        }

        @Override // p336rx.AbstractC6889h.a
        public long now() {
            return C5931d.this.mo19993b();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f18571a.unsubscribe();
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            c cVar = new c(this, 0L, interfaceC6862a);
            C5931d.this.f18569a.add(cVar);
            return C7167e.m23964a(new C7987b(cVar));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g90.d$c */
    public static final class c {

        /* renamed from: a */
        public final long f18577a;

        /* renamed from: b */
        public final InterfaceC6862a f18578b;

        /* renamed from: c */
        public final AbstractC6889h.a f18579c;

        /* renamed from: d */
        public final long f18580d;

        public String toString() {
            return String.format("TimedAction(time = %d, action = %s)", Long.valueOf(this.f18577a), this.f18578b.toString());
        }

        public c(AbstractC6889h.a aVar, long j9, InterfaceC6862a interfaceC6862a) {
            long j10 = C5931d.f18568c;
            C5931d.f18568c = 1 + j10;
            this.f18580d = j10;
            this.f18577a = j9;
            this.f18578b = interfaceC6862a;
            this.f18579c = aVar;
        }
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new b();
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: b */
    public long mo19993b() {
        return TimeUnit.NANOSECONDS.toMillis(this.f18570b);
    }

    /* renamed from: d */
    public void m19994d(long j9, TimeUnit timeUnit) {
        m19995e(this.f18570b + timeUnit.toNanos(j9), TimeUnit.NANOSECONDS);
    }

    /* renamed from: f */
    public void m19996f() {
        m19997g(this.f18570b);
    }

    /* renamed from: g */
    public final void m19997g(long j9) {
        while (!this.f18569a.isEmpty()) {
            c cVarPeek = this.f18569a.peek();
            long j10 = cVarPeek.f18577a;
            if (j10 > j9) {
                break;
            }
            if (j10 == 0) {
                j10 = this.f18570b;
            }
            this.f18570b = j10;
            this.f18569a.remove();
            if (!cVarPeek.f18579c.isUnsubscribed()) {
                cVarPeek.f18578b.call();
            }
        }
        this.f18570b = j9;
    }

    /* renamed from: e */
    public void m19995e(long j9, TimeUnit timeUnit) {
        m19997g(timeUnit.toNanos(j9));
    }
}
