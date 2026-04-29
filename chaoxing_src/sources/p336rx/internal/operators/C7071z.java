package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7071z<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e.a<T> f22073a;

    /* renamed from: b */
    public final C6842e.b<? extends R, ? super T> f22074b;

    public C7071z(C6842e.a<T> aVar, C6842e.b<? extends R, ? super T> bVar) {
        this.f22073a = aVar;
        this.f22074b = bVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23593f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23593f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            AbstractC7140l<? super T> abstractC7140lCall = C5874c.m19759M(this.f22074b).call(abstractC7140l);
            try {
                abstractC7140lCall.onStart();
                this.f22073a.call(abstractC7140lCall);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                abstractC7140lCall.onError(th);
            }
        } catch (Throwable th2) {
            C6847a.m22956e(th2);
            abstractC7140l.onError(th2);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
