package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.producers.SingleProducer;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39825t0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.t0$a */
    public static class a<T> implements C39625e.a<T> {

        /* renamed from: a */
        public final Future<? extends T> f145069a;

        /* renamed from: b */
        public final long f145070b;

        /* renamed from: c */
        public final TimeUnit f145071c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.t0$a$a, reason: collision with other inner class name */
        public class C42303a implements InterfaceC39645a {
            public C42303a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f145069a.cancel(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(Future<? extends T> future) {
            this.f145069a = future;
            this.f145070b = 0L;
            this.f145071c = null;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161970f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161970f(AbstractC39923l<? super T> abstractC39923l) {
            T t11;
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39923l.m162245l(C39950e.m162410a(new C42303a()));
            try {
            } catch (Throwable th2) {
                if (abstractC39923l.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C39630a.m161403f(th2, abstractC39923l);
            }
            if (abstractC39923l.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            TimeUnit timeUnit = this.f145071c;
            if (timeUnit == null) {
                t11 = this.f145069a.get();
            } else {
                t11 = this.f145069a.get(this.f145070b, timeUnit);
            }
            abstractC39923l.setProducer(new SingleProducer(abstractC39923l, t11));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public a(Future<? extends T> future, long j11, TimeUnit timeUnit) {
            this.f145069a = future;
            this.f145070b = j11;
            this.f145071c = timeUnit;
        }
    }

    /* renamed from: a */
    public static <T> C39625e.a<T> m161968a(Future<? extends T> future) {
        return new a(future);
    }

    /* renamed from: b */
    public static <T> C39625e.a<T> m161969b(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        return new a(future, j11, timeUnit);
    }

    public C39825t0() {
        throw new IllegalStateException("No instances!");
    }
}
