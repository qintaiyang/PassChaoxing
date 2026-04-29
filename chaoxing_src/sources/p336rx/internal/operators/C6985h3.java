package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6985h3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21460a;

    /* renamed from: b */
    public final InterfaceC6862a f21461b;

    public C6985h3(C6890i.t<T> tVar, InterfaceC6862a interfaceC6862a) {
        this.f21460a = tVar;
        this.f21461b = interfaceC6862a;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23401f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23401f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC7139k.m23796f(C7167e.m23964a(this.f21461b));
        this.f21460a.call(abstractC7139k);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
