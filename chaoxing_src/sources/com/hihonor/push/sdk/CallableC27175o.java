package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.entity.BooleanResult;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.UpMsgType;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27175o implements Callable<Boolean> {

    /* renamed from: a */
    public final /* synthetic */ C27183s f102294a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27175o(C27183s c27183s) {
        this.f102294a = c27183s;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f102294a.f102308b.getClass();
        try {
            C27146c1 c27146c1 = new C27146c1(UpMsgType.QUERY_PUSH_STATUS, null);
            c27146c1.f102263e = C27141b.m109265a();
            Boolean boolValueOf = Boolean.valueOf(((BooleanResult) C27141b.m109269a(C27197z.f102340c.m109309a(c27146c1))).getStatus());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        } catch (Exception e11) {
            ApiException apiExceptionM109268a = C27141b.m109268a(e11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw apiExceptionM109268a;
        }
    }
}
