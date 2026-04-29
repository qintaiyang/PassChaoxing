package p336rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7151d<K, T> extends C6842e<T> {

    /* renamed from: b */
    public final K f22431b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.d$a */
    public static class a implements C6842e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f22432a;

        public a(C6842e c6842e) {
            this.f22432a = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23878f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23878f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22432a.m22711H6(abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: u7 */
    public static <K, T> C7151d<K, T> m23875u7(K k9, C6842e.a<T> aVar) {
        return new C7151d<>(k9, aVar);
    }

    /* renamed from: v7 */
    public static <K, T> C7151d<K, T> m23876v7(K k9, C6842e<T> c6842e) {
        return new C7151d<>(k9, new a(c6842e));
    }

    /* renamed from: w7 */
    public K m23877w7() {
        return this.f22431b;
    }

    public C7151d(K k9, C6842e.a<T> aVar) {
        super(aVar);
        this.f22431b = k9;
    }
}
