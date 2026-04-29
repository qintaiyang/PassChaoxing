package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39823s3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i<? extends T> f145058a;

    /* renamed from: b */
    public final InterfaceC39659o<Throwable, ? extends C39673i<? extends T>> f145059b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s3$a */
    public static class a implements InterfaceC39659o<Throwable, C39673i<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C39673i f145060a;

        public a(C39673i c39673i) {
            this.f145060a = c39673i;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39673i<? extends T> c39673iM161966f = m161966f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39673iM161966f;
        }

        /* renamed from: f */
        public C39673i<? extends T> m161966f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39673i<? extends T> c39673i = this.f145060a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39673i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s3$b */
    public class b extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC39922k f145061b;

        public b(AbstractC39922k abstractC39922k) {
            this.f145061b = abstractC39922k;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f145061b.mo135905g(t11);
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            try {
                C39823s3.this.f145059b.call(th2).m161531j0(this.f145061b);
            } catch (Throwable th3) {
                C39630a.m161405h(th3, this.f145061b);
            }
        }
    }

    /* renamed from: g */
    public static <T> C39823s3<T> m161963g(C39673i<? extends T> c39673i, InterfaceC39659o<Throwable, ? extends C39673i<? extends T>> interfaceC39659o) {
        return new C39823s3<>(c39673i, interfaceC39659o);
    }

    /* renamed from: k */
    public static <T> C39823s3<T> m161964k(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2) {
        if (c39673i2 != null) {
            return new C39823s3<>(c39673i, new a(c39673i2));
        }
        throw new NullPointerException("resumeSingleInCaseOfError must not be null");
    }

    public C39823s3(C39673i<? extends T> c39673i, InterfaceC39659o<Throwable, ? extends C39673i<? extends T>> interfaceC39659o) {
        if (c39673i != null) {
            if (interfaceC39659o != null) {
                this.f145058a = c39673i;
                this.f145059b = interfaceC39659o;
                return;
            }
            throw new NullPointerException("resumeFunctionInCaseOfError must not be null");
        }
        throw new NullPointerException("originalSingle must not be null");
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161965f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161965f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39922k);
        abstractC39922k.m162242f(bVar);
        this.f145058a.m161531j0(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
