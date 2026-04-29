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
/* renamed from: com.umeng.message.proguard.ay */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31026ay implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119756a;

    /* renamed from: b */
    public final /* synthetic */ C31023av f119757b;

    /* renamed from: c */
    public final /* synthetic */ C31040bb f119758c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31026ay(C31040bb c31040bb, String str, C31023av c31023av) {
        this.f119758c = c31040bb;
        this.f119756a = str;
        this.f119757b = c31023av;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        UInAppMessage uInAppMessage;
        NBSRunnableInstrumentation.preRunMethod(this);
        UMLog.mutlInfo("UmengInAppMessageTracker", 2, "get card message begin");
        try {
            this.f119758c.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", AbstractC31269v5.m126859a());
            if (InAppMessageManager.f119621e) {
                str = "0";
            } else {
                str = "1";
            }
            jSONObject.put("pmode", str);
            jSONObject.put("label", this.f119756a);
            JSONObject jSONObjectM126895a = AbstractC31298y1.m126895a(jSONObject, "https://msg.umengcloud.com/admsg/v3/getmsg", UMUtils.getAppkey(AbstractC31313z5.m126914a()), true);
            if (TextUtils.equals(jSONObjectM126895a.getString("success"), "ok")) {
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "get card message success" + jSONObjectM126895a);
                JSONObject jSONObject2 = jSONObjectM126895a.getJSONObject("data");
                InAppMessageManager.f119623g = jSONObject2.getInt("pduration") * 1000;
                jSONObject2.getInt("sduration");
                this.f119757b.m126664b(new UInAppMessage(jSONObject2.getJSONObject("card")));
                InAppMessageManager.getInstance(this.f119758c.f119803a).m126638a(jSONObject.optString("label", ""));
            } else if (TextUtils.equals(jSONObjectM126895a.getString("success"), "fail") && TextUtils.equals(jSONObjectM126895a.getString("error"), "no message")) {
                InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119758c.f119803a);
                String str2 = this.f119756a;
                inAppMessageManager.getClass();
                String strM126871a = C31286x0.m126871a(inAppMessageManager.f119627d.m126875a("KEY_LAST_CARD_ID_" + str2), "");
                if (!TextUtils.isEmpty(strM126871a)) {
                    try {
                        uInAppMessage = new UInAppMessage(new JSONObject(strM126871a));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        uInAppMessage = null;
                    }
                    if (uInAppMessage != null) {
                        File file = new File(AbstractC31273v9.m126863a(this.f119758c.f119803a, uInAppMessage.msg_id));
                        InAppMessageManager.getInstance(this.f119758c.f119803a).getClass();
                        AbstractC31173m8.m126779a(new RunnableC31001a9(file));
                        InAppMessageManager.getInstance(this.f119758c.f119803a).m126637a((UInAppMessage) null, this.f119756a);
                    }
                }
            } else {
                this.f119757b.m126664b(null);
            }
        } catch (Exception e12) {
            UPLog.m126629w("UmengInAppMessageTracker", "getCardMsg error: ", e12.getMessage());
            this.f119757b.m126664b(null);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
