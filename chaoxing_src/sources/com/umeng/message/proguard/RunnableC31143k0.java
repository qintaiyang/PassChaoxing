package com.umeng.message.proguard;

import android.app.Application;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31143k0 implements Runnable {

    /* renamed from: a */
    public final JSONObject f120020a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31143k0(JSONObject jSONObject) {
        this.f120020a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (AbstractC31273v9.f120310e && this.f120020a != null) {
            try {
                Application applicationM126914a = AbstractC31313z5.m126914a();
                String appkey = UMUtils.getAppkey(applicationM126914a);
                int iMax = Math.max(this.f120020a.optInt(C30869a.f118771v, 300), 100);
                int iOptInt = this.f120020a.optInt("action", 1);
                if (iOptInt == 1 || iOptInt == 2) {
                    AbstractC31173m8.m126779a(new RunnableC31141j9(this, applicationM126914a, iOptInt, iMax, appkey));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
