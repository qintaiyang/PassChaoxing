package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39778j3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final Future<? extends T> f144746a;

    /* renamed from: b */
    public final long f144747b;

    /* renamed from: c */
    public final TimeUnit f144748c;

    public C39778j3(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        this.f144746a = future;
        this.f144747b = j11;
        this.f144748c = timeUnit;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161876f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161876f(AbstractC39922k<? super T> abstractC39922k) {
        T t11;
        NBSRunnableInstrumentation.preRunMethod(this);
        Future<? extends T> future = this.f144746a;
        abstractC39922k.m162242f(C39950e.m162412c(future));
        try {
            long j11 = this.f144747b;
            if (j11 == 0) {
                t11 = future.get();
            } else {
                t11 = future.get(j11, this.f144748c);
            }
            abstractC39922k.mo135905g(t11);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            abstractC39922k.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
