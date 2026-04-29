package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6980g3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21414a;

    /* renamed from: b */
    public final InterfaceC6862a f21415b;

    public C6980g3(C6890i.t<T> tVar, InterfaceC6862a interfaceC6862a) {
        this.f21414a = tVar;
        this.f21415b = interfaceC6862a;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23382f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23382f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f21415b.call();
            this.f21414a.call(abstractC7139k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            abstractC7139k.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
