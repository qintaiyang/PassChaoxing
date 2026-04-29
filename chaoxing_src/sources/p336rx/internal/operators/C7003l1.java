package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7003l1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6862a f21565a;

    public C7003l1(InterfaceC6862a interfaceC6862a) {
        this.f21565a = interfaceC6862a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23441f = m23441f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23441f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23441f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC7140l.m23799l(C7167e.m23964a(this.f21565a));
        AbstractC7140l<? super T> abstractC7140lM19604f = C5821h.m19604f(abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM19604f;
    }
}
