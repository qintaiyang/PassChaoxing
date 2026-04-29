package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6995j3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final Future<? extends T> f21522a;

    /* renamed from: b */
    public final long f21523b;

    /* renamed from: c */
    public final TimeUnit f21524c;

    public C6995j3(Future<? extends T> future, long j9, TimeUnit timeUnit) {
        this.f21522a = future;
        this.f21523b = j9;
        this.f21524c = timeUnit;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23430f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23430f(AbstractC7139k<? super T> abstractC7139k) {
        T t9;
        NBSRunnableInstrumentation.preRunMethod(this);
        Future<? extends T> future = this.f21522a;
        abstractC7139k.m23796f(C7167e.m23966c(future));
        try {
            long j9 = this.f21523b;
            if (j9 == 0) {
                t9 = future.get();
            } else {
                t9 = future.get(j9, this.f21524c);
            }
            abstractC7139k.mo20180g(t9);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            abstractC7139k.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
