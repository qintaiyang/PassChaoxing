package com.umeng.message.proguard;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.InAppMessageManager;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.ax */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31025ax implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC30998a6 f119754a;

    /* renamed from: b */
    public final /* synthetic */ C31040bb f119755b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31025ax(C31040bb c31040bb, InterfaceC30998a6 interfaceC30998a6) {
        this.f119755b = c31040bb;
        this.f119754a = interfaceC30998a6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UInAppMessage uInAppMessage;
        NBSRunnableInstrumentation.preRunMethod(this);
        UMLog.mutlInfo("UmengInAppMessageTracker", 2, "get splash message begin");
        try {
            this.f119755b.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", AbstractC31269v5.m126859a());
            jSONObject.put("pmode", InAppMessageManager.f119621e ? "0" : "1");
            JSONObject jSONObjectM126895a = AbstractC31298y1.m126895a(jSONObject, "https://msg.umengcloud.com/admsg/v3/launch", UMUtils.getAppkey(AbstractC31313z5.m126914a()), true);
            if (TextUtils.equals(jSONObjectM126895a.getString("success"), "ok")) {
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "get splash message success" + jSONObjectM126895a);
                JSONObject jSONObject2 = jSONObjectM126895a.getJSONObject("data");
                InAppMessageManager.f119623g = jSONObject2.getInt("pduration") * 1000;
                jSONObject2.getInt("sduration");
                this.f119754a.mo126648a(new UInAppMessage(jSONObject2.getJSONObject("launch")));
                InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119755b.f119803a);
                inAppMessageManager.getClass();
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager, "KEY_SPLASH_TS", System.currentTimeMillis() + ""));
            } else if (TextUtils.equals(jSONObjectM126895a.getString("success"), "fail") && TextUtils.equals(jSONObjectM126895a.getString("error"), "no message")) {
                String strM126871a = C31286x0.m126871a(InAppMessageManager.getInstance(this.f119755b.f119803a).f119627d.m126875a("KEY_LAST_SPLASH_ID"), "");
                if (!TextUtils.isEmpty(strM126871a)) {
                    try {
                        uInAppMessage = new UInAppMessage(new JSONObject(strM126871a));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        uInAppMessage = null;
                    }
                    if (uInAppMessage != null) {
                        File file = new File(AbstractC31273v9.m126863a(this.f119755b.f119803a, uInAppMessage.msg_id));
                        InAppMessageManager.getInstance(this.f119755b.f119803a).getClass();
                        AbstractC31173m8.m126779a(new RunnableC31001a9(file));
                        InAppMessageManager inAppMessageManager2 = InAppMessageManager.getInstance(this.f119755b.f119803a);
                        inAppMessageManager2.getClass();
                        AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager2, "KEY_LAST_SPLASH_ID", ""));
                    }
                }
            } else {
                this.f119754a.mo126648a(null);
            }
        } catch (Exception e12) {
            UPLog.m126629w("UmengInAppMessageTracker", "getSplashMsg error: ", e12.getMessage());
            this.f119754a.mo126648a(null);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
