package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39872h {

    /* renamed from: a */
    public static final long f145453a = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.h$a */
    public static class a implements InterfaceC39645a {

        /* renamed from: a */
        public long f145454a;

        /* renamed from: b */
        public long f145455b;

        /* renamed from: c */
        public long f145456c;

        /* renamed from: d */
        public final /* synthetic */ long f145457d;

        /* renamed from: e */
        public final /* synthetic */ long f145458e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC39645a f145459f;

        /* renamed from: g */
        public final /* synthetic */ SequentialSubscription f145460g;

        /* renamed from: h */
        public final /* synthetic */ b f145461h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39672h.a f145462i;

        /* renamed from: j */
        public final /* synthetic */ long f145463j;

        public a(long j11, long j12, InterfaceC39645a interfaceC39645a, SequentialSubscription sequentialSubscription, b bVar, AbstractC39672h.a aVar, long j13) {
            this.f145457d = j11;
            this.f145458e = j12;
            this.f145459f = interfaceC39645a;
            this.f145460g = sequentialSubscription;
            this.f145461h = bVar;
            this.f145462i = aVar;
            this.f145463j = j13;
            this.f145455b = j11;
            this.f145456c = j12;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
        @Override // p933rx.functions.InterfaceC39645a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void call() {
            long nanos;
            long j11;
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145459f.call();
            if (!this.f145460g.isUnsubscribed()) {
                b bVar = this.f145461h;
                if (bVar != null) {
                    nanos = bVar.mo135094f();
                } else {
                    nanos = TimeUnit.MILLISECONDS.toNanos(this.f145462i.now());
                }
                long j12 = C39872h.f145453a;
                long j13 = nanos + j12;
                long j14 = this.f145455b;
                if (j13 >= j14) {
                    long j15 = this.f145463j;
                    if (nanos < j14 + j15 + j12) {
                        long j16 = this.f145456c;
                        long j17 = this.f145454a + 1;
                        this.f145454a = j17;
                        j11 = j16 + (j17 * j15);
                    } else {
                        long j18 = this.f145463j;
                        long j19 = nanos + j18;
                        long j21 = this.f145454a + 1;
                        this.f145454a = j21;
                        this.f145456c = j19 - (j18 * j21);
                        j11 = j19;
                    }
                    this.f145455b = nanos;
                    this.f145460g.replace(this.f145462i.schedule(this, j11 - nanos, TimeUnit.NANOSECONDS));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.h$b */
    public interface b {
        /* renamed from: f */
        long mo135094f();
    }

    /* renamed from: a */
    public static InterfaceC39924m m162090a(AbstractC39672h.a aVar, InterfaceC39645a interfaceC39645a, long j11, long j12, TimeUnit timeUnit, b bVar) {
        long nanos = timeUnit.toNanos(j12);
        long jMo135094f = bVar != null ? bVar.mo135094f() : TimeUnit.MILLISECONDS.toNanos(aVar.now());
        long nanos2 = timeUnit.toNanos(j11) + jMo135094f;
        SequentialSubscription sequentialSubscription = new SequentialSubscription();
        SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
        sequentialSubscription.replace(aVar.schedule(new a(jMo135094f, nanos2, interfaceC39645a, sequentialSubscription2, bVar, aVar, nanos), j11, timeUnit));
        return sequentialSubscription2;
    }

    public C39872h() {
        throw new IllegalStateException("No instances!");
    }
}
