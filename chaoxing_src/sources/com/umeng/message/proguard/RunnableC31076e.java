package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.ccg.C30869a;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31076e implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Object f119862a;

    /* renamed from: b */
    public final /* synthetic */ String f119863b;

    /* renamed from: c */
    public final /* synthetic */ C31087f f119864c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31076e(C31087f c31087f, JSONObject jSONObject, String str) {
        this.f119864c = c31087f;
        this.f119862a = jSONObject;
        this.f119863b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        NBSRunnableInstrumentation.preRunMethod(this);
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        try {
            Object obj = this.f119862a;
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() != 0 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C30869a.f118750a)) != null) {
                    UPLog.m126627i("Pop", "tag:", this.f119863b);
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("push_inapp");
                    if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(C30869a.f118761l)) != null && jSONArrayOptJSONArray.length() != 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                        UPLog.m126627i("Pop", "config:", jSONObjectOptJSONObject2);
                        String string = jSONObjectOptJSONObject2.toString();
                        messageSharedPrefs.getClass();
                        if (string != null && string.length() > 0) {
                            string = new String(C30997a5.m126643a(string.getBytes()));
                        } else if (string == null) {
                            string = "";
                        }
                        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_cfg"), string);
                        this.f119864c.f119891d.m126767a(jSONObjectOptJSONObject2);
                        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_count"), String.valueOf(this.f119864c.f119891d.f120042b));
                        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_ttl"), String.valueOf(this.f119864c.f119891d.f120044d));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
