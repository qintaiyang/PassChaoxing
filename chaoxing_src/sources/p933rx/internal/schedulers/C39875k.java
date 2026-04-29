package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39946a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39875k extends AbstractC39672h {

    /* renamed from: a */
    public static final C39875k f145467a = new C39875k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.k$a */
    public static final class a extends AbstractC39672h.a implements InterfaceC39924m {

        /* renamed from: a */
        public final AtomicInteger f145468a = new AtomicInteger();

        /* renamed from: b */
        public final PriorityBlockingQueue<b> f145469b = new PriorityBlockingQueue<>();

        /* renamed from: c */
        public final C39946a f145470c = new C39946a();

        /* renamed from: d */
        public final AtomicInteger f145471d = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.k$a$a, reason: collision with other inner class name */
        public class C42316a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ b f145472a;

            public C42316a(b bVar) {
                this.f145472a = bVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f145469b.remove(this.f145472a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            return m162092g(interfaceC39645a, now());
        }

        /* renamed from: g */
        public final InterfaceC39924m m162092g(InterfaceC39645a interfaceC39645a, long j11) {
            if (this.f145470c.isUnsubscribed()) {
                return C39950e.m162414e();
            }
            b bVar = new b(interfaceC39645a, Long.valueOf(j11), this.f145468a.incrementAndGet());
            this.f145469b.add(bVar);
            if (this.f145471d.getAndIncrement() != 0) {
                return C39950e.m162410a(new C42316a(bVar));
            }
            do {
                b bVarPoll = this.f145469b.poll();
                if (bVarPoll != null) {
                    bVarPoll.f145474a.call();
                }
            } while (this.f145471d.decrementAndGet() > 0);
            return C39950e.m162414e();
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145470c.isUnsubscribed();
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            long jNow = now() + timeUnit.toMillis(j11);
            return m162092g(new C39874j(interfaceC39645a, this, jNow), jNow);
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f145470c.unsubscribe();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.k$b */
    public static final class b implements Comparable<b> {

        /* renamed from: a */
        public final InterfaceC39645a f145474a;

        /* renamed from: b */
        public final Long f145475b;

        /* renamed from: c */
        public final int f145476c;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompareTo = this.f145475b.compareTo(bVar.f145475b);
            return iCompareTo == 0 ? C39875k.m162091d(this.f145476c, bVar.f145476c) : iCompareTo;
        }

        public b(InterfaceC39645a interfaceC39645a, Long l11, int i11) {
            this.f145474a = interfaceC39645a;
            this.f145475b = l11;
            this.f145476c = i11;
        }
    }

    /* renamed from: d */
    public static int m162091d(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 == i12 ? 0 : 1;
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new a();
    }
}
