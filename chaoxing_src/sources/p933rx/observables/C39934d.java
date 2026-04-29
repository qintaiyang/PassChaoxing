package p933rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39934d<K, T> extends C39625e<T> {

    /* renamed from: b */
    public final K f145655b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.d$a */
    public static class a implements C39625e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f145656a;

        public a(C39625e c39625e) {
            this.f145656a = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162324f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162324f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145656a.m161157H6(abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: u7 */
    public static <K, T> C39934d<K, T> m162321u7(K k11, C39625e.a<T> aVar) {
        return new C39934d<>(k11, aVar);
    }

    /* renamed from: v7 */
    public static <K, T> C39934d<K, T> m162322v7(K k11, C39625e<T> c39625e) {
        return new C39934d<>(k11, new a(c39625e));
    }

    /* renamed from: w7 */
    public K m162323w7() {
        return this.f145655b;
    }

    public C39934d(K k11, C39625e.a<T> aVar) {
        super(aVar);
        this.f145655b = k11;
    }
}
