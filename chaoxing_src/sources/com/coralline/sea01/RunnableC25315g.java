package com.coralline.sea01;

import com.bangcle.everisk.core.ActivityC5393c;
import com.bangcle.everisk.core.Type;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25315g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Type f96360a;

    /* renamed from: b */
    public final /* synthetic */ ActivityC5393c f96361b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25315g(ActivityC5393c activityC5393c, Type type) {
        this.f96361b = activityC5393c;
        this.f96360a = type;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C25369y.m103699a().m103700a(new JSONObject(this.f96361b.f15529e), this.f96360a);
        } catch (JSONException e11) {
            e11.toString();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
