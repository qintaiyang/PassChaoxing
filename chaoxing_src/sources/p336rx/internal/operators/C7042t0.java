package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.producers.SingleProducer;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7042t0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.t0$a */
    public static class a<T> implements C6842e.a<T> {

        /* renamed from: a */
        public final Future<? extends T> f21845a;

        /* renamed from: b */
        public final long f21846b;

        /* renamed from: c */
        public final TimeUnit f21847c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.t0$a$a, reason: collision with other inner class name */
        public class C8015a implements InterfaceC6862a {
            public C8015a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f21845a.cancel(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(Future<? extends T> future) {
            this.f21845a = future;
            this.f21846b = 0L;
            this.f21847c = null;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23524f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23524f(AbstractC7140l<? super T> abstractC7140l) {
            T t9;
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7140l.m23799l(C7167e.m23964a(new C8015a()));
            try {
            } catch (Throwable th) {
                if (abstractC7140l.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C6847a.m22957f(th, abstractC7140l);
            }
            if (abstractC7140l.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            TimeUnit timeUnit = this.f21847c;
            if (timeUnit == null) {
                t9 = this.f21845a.get();
            } else {
                t9 = this.f21845a.get(this.f21846b, timeUnit);
            }
            abstractC7140l.setProducer(new SingleProducer(abstractC7140l, t9));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public a(Future<? extends T> future, long j9, TimeUnit timeUnit) {
            this.f21845a = future;
            this.f21846b = j9;
            this.f21847c = timeUnit;
        }
    }

    /* renamed from: a */
    public static <T> C6842e.a<T> m23522a(Future<? extends T> future) {
        return new a(future);
    }

    /* renamed from: b */
    public static <T> C6842e.a<T> m23523b(Future<? extends T> future, long j9, TimeUnit timeUnit) {
        return new a(future, j9, timeUnit);
    }

    public C7042t0() {
        throw new IllegalStateException("No instances!");
    }
}
