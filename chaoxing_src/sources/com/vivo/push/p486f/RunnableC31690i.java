package com.vivo.push.p486f;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31628i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.vivo.push.f.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31690i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f121438a;

    /* renamed from: b */
    final /* synthetic */ C31628i f121439b;

    /* renamed from: c */
    final /* synthetic */ C31689h f121440c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31690i(C31689h c31689h, String str, C31628i c31628i) {
        this.f121440c = c31689h;
        this.f121438a = str;
        this.f121439b = c31628i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!TextUtils.isEmpty(this.f121438a)) {
            C31689h c31689h = this.f121440c;
            ((AbstractC31673aa) c31689h).f121419b.onReceiveRegId(((AbstractRunnableC31762s) c31689h).f121596a, this.f121438a);
        }
        C31689h c31689h2 = this.f121440c;
        ((AbstractC31673aa) c31689h2).f121419b.onBind(((AbstractRunnableC31762s) c31689h2).f121596a, this.f121439b.m127718i(), this.f121439b.m127687d());
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
