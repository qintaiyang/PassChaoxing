package com.umeng.analytics.pro;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.ccg.C30871c;
import com.umeng.ccg.C30872d;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.ar */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30748ar implements Runnable {

    /* renamed from: a */
    public static final String f117781a = "https://ucc.umeng.com/v2/inn/fetch";

    /* renamed from: b */
    private String f117782b;

    /* renamed from: c */
    private String f117783c;

    /* renamed from: d */
    private String f117784d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30748ar(String str, JSONObject jSONObject, String str2) {
        this.f117782b = str;
        this.f117783c = jSONObject.toString();
        this.f117784d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        JSONObject jSONObject = null;
        try {
            byte[] bArrM125175a = C30746ap.m125175a(this.f117782b, this.f117783c);
            if (bArrM125175a != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrM125175a));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.f117784d);
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        C30871c.m125854a(UMGlobalContext.getAppContext(), 102, C30872d.m125860a(), jSONObject);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
