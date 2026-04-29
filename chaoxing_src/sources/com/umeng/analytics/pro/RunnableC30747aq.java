package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.aq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30747aq implements Runnable {

    /* renamed from: a */
    public static final String f117775a = "https://aspect-upush.umeng.com/occa/v1/event/report";

    /* renamed from: b */
    public static final String f117776b = "https://cnlogs.umeng.com/ext_event";

    /* renamed from: c */
    public static final String f117777c = "https://cnlogs.umeng.com/uapp_ekverr_logs";

    /* renamed from: d */
    private String f117778d;

    /* renamed from: e */
    private String f117779e;

    /* renamed from: f */
    private String f117780f;
    public transient NBSRunnableInspect nbsHandler;

    public RunnableC30747aq(String str, JSONObject jSONObject) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f117780f = null;
        this.f117778d = str;
        this.f117779e = jSONObject.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!TextUtils.isEmpty(this.f117779e)) {
                C30746ap.m125174a(this.f117778d, this.f117779e.getBytes(), this.f117780f);
            }
        } catch (Throwable unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public RunnableC30747aq(String str, JSONObject jSONObject, String str2) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f117780f = null;
        this.f117778d = str;
        this.f117779e = jSONObject.toString();
        this.f117780f = str2;
    }
}
