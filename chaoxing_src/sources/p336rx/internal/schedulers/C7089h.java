package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7089h {

    /* renamed from: a */
    public static final long f22229a = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.h$a */
    public static class a implements InterfaceC6862a {

        /* renamed from: a */
        public long f22230a;

        /* renamed from: b */
        public long f22231b;

        /* renamed from: c */
        public long f22232c;

        /* renamed from: d */
        public final /* synthetic */ long f22233d;

        /* renamed from: e */
        public final /* synthetic */ long f22234e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6862a f22235f;

        /* renamed from: g */
        public final /* synthetic */ SequentialSubscription f22236g;

        /* renamed from: h */
        public final /* synthetic */ b f22237h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC6889h.a f22238i;

        /* renamed from: j */
        public final /* synthetic */ long f22239j;

        public a(long j9, long j10, InterfaceC6862a interfaceC6862a, SequentialSubscription sequentialSubscription, b bVar, AbstractC6889h.a aVar, long j11) {
            this.f22233d = j9;
            this.f22234e = j10;
            this.f22235f = interfaceC6862a;
            this.f22236g = sequentialSubscription;
            this.f22237h = bVar;
            this.f22238i = aVar;
            this.f22239j = j11;
            this.f22231b = j9;
            this.f22232c = j10;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
        @Override // p336rx.functions.InterfaceC6862a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void call() {
            long nanos;
            long j9;
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22235f.call();
            if (!this.f22236g.isUnsubscribed()) {
                b bVar = this.f22237h;
                if (bVar != null) {
                    nanos = bVar.mo19999f();
                } else {
                    nanos = TimeUnit.MILLISECONDS.toNanos(this.f22238i.now());
                }
                long j10 = C7089h.f22229a;
                long j11 = nanos + j10;
                long j12 = this.f22231b;
                if (j11 >= j12) {
                    long j13 = this.f22239j;
                    if (nanos < j12 + j13 + j10) {
                        long j14 = this.f22232c;
                        long j15 = this.f22230a + 1;
                        this.f22230a = j15;
                        j9 = j14 + (j15 * j13);
                    } else {
                        long j16 = this.f22239j;
                        long j17 = nanos + j16;
                        long j18 = this.f22230a + 1;
                        this.f22230a = j18;
                        this.f22232c = j17 - (j16 * j18);
                        j9 = j17;
                    }
                    this.f22231b = nanos;
                    this.f22236g.replace(this.f22238i.schedule(this, j9 - nanos, TimeUnit.NANOSECONDS));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.h$b */
    public interface b {
        /* renamed from: f */
        long mo19999f();
    }

    /* renamed from: a */
    public static InterfaceC7141m m23644a(AbstractC6889h.a aVar, InterfaceC6862a interfaceC6862a, long j9, long j10, TimeUnit timeUnit, b bVar) {
        long nanos = timeUnit.toNanos(j10);
        long jMo19999f = bVar != null ? bVar.mo19999f() : TimeUnit.MILLISECONDS.toNanos(aVar.now());
        long nanos2 = timeUnit.toNanos(j9) + jMo19999f;
        SequentialSubscription sequentialSubscription = new SequentialSubscription();
        SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
        sequentialSubscription.replace(aVar.schedule(new a(jMo19999f, nanos2, interfaceC6862a, sequentialSubscription2, bVar, aVar, nanos), j9, timeUnit));
        return sequentialSubscription2;
    }

    public C7089h() {
        throw new IllegalStateException("No instances!");
    }
}
