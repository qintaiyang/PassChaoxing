package com.vivo.push;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.p481b.C31633n;
import com.vivo.push.util.C31802u;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractRunnableC31762s implements Runnable {

    /* renamed from: a */
    protected Context f121596a;

    /* renamed from: b */
    private int f121597b;

    /* renamed from: c */
    private AbstractC31808v f121598c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public final int m128001a() {
        return this.f121597b;
    }

    /* renamed from: a */
    public abstract void mo127793a(AbstractC31808v abstractC31808v);

    public AbstractRunnableC31762s(AbstractC31808v abstractC31808v) {
        this.f121597b = -1;
        this.f121598c = abstractC31808v;
        int iM128167b = abstractC31808v.m128167b();
        this.f121597b = iM128167b;
        if (iM128167b < 0) {
            throw new IllegalArgumentException("PushTask need a > 0 task id.");
        }
        this.f121596a = C31715m.m127857a().m127890h();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        AbstractC31808v abstractC31808v = this.f121598c;
        sb2.append(abstractC31808v == null ? "[null]" : abstractC31808v.toString());
        sb2.append(C37850f.f139769d);
        return sb2.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Context context = this.f121596a;
        if (context != null && !(this.f121598c instanceof C31633n)) {
            C31802u.m128139a(context, "[执行指令]" + this.f121598c);
        }
        mo127793a(this.f121598c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
