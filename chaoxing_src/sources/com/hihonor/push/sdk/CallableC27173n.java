package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.UpMsgType;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27173n implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ C27183s f102292a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27173n(C27183s c27183s) {
        this.f102292a = c27183s;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27183s c27183s = this.f102292a;
        C27139a0 c27139a0 = c27183s.f102308b;
        Context context = c27183s.f102307a;
        c27139a0.getClass();
        try {
            C27150d1 c27150d1 = new C27150d1(UpMsgType.UNREGISTER_PUSH_TOKEN, null);
            c27150d1.f102263e = C27141b.m109265a();
            C27141b.m109269a(C27197z.f102340c.m109309a(c27150d1));
            C27148d.f102243b.m109286a(context, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        } catch (Exception e11) {
            ApiException apiExceptionM109268a = C27141b.m109268a(e11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw apiExceptionM109268a;
        }
    }
}
