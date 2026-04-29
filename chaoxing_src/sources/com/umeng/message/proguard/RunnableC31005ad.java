package com.umeng.message.proguard;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.api.UPushAliasCallback;
import com.umeng.message.common.UPLog;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31005ad implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UPushAliasCallback f119719a;

    /* renamed from: b */
    public final /* synthetic */ String f119720b;

    /* renamed from: c */
    public final /* synthetic */ String f119721c;

    /* renamed from: d */
    public final /* synthetic */ C31008ag f119722d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31005ad(C31008ag c31008ag, UPushAliasCallback uPushAliasCallback, String str, String str2) {
        this.f119722d = c31008ag;
        this.f119719a = uPushAliasCallback;
        this.f119720b = str;
        this.f119721c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z11;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        try {
        } catch (Exception e11) {
            UPLog.m126625e("Track", e11);
        }
        if (!messageSharedPrefs.m126618b("alias_add_")) {
            this.f119719a.onMessage(false, "interval limit.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strM126649a = C31008ag.m126649a(this.f119722d, this.f119720b, this.f119721c);
        if (strM126649a != null && strM126649a.length() > 0) {
            this.f119719a.onMessage(false, strM126649a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strM126857g = AbstractC31268v4.m126857g(AbstractC31313z5.m126914a());
        String strM126609a = messageSharedPrefs.m126609a();
        String str2 = "utdid:" + strM126857g + ", deviceToken:" + strM126609a + ";";
        boolean z12 = true;
        if (TextUtils.isEmpty(this.f119721c) || TextUtils.isEmpty(this.f119720b)) {
            UPLog.m126626e("Track", "addAlias: type or alias empty.");
            str2 = str2 + "addAlias: empty type or alias. ";
            z11 = false;
        } else {
            z11 = true;
        }
        if (TextUtils.isEmpty(strM126857g)) {
            UPLog.m126626e("Track", "utdid empty. ");
            str2 = str2 + "utdid empty;";
            z11 = false;
        }
        if (TextUtils.isEmpty(strM126609a)) {
            UPLog.m126626e("Track", "deviceToken empty.");
            str2 = str2 + "deviceToken empty;";
            z11 = false;
        }
        if (messageSharedPrefs.m126616a(0, this.f119720b, this.f119721c)) {
            str = "addAlias: <" + this.f119720b + ", " + this.f119721c + "> has been synced to the server before. Ignore this request.";
            UPLog.m126627i("Track", str);
            z11 = false;
        } else {
            str = "";
            z12 = false;
        }
        try {
            String strM126609a2 = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126609a();
            String strM126857g2 = AbstractC31268v4.m126857g(AbstractC31313z5.m126914a());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", AbstractC31269v5.m126859a());
            jSONObject.put("utdid", strM126857g2);
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, strM126609a2);
            if (z11) {
                jSONObject.put("alias", this.f119720b);
                jSONObject.put("type", this.f119721c);
                jSONObject.put("last_alias", messageSharedPrefs.m126610a(0, this.f119721c));
                jSONObject.put("ts", System.currentTimeMillis());
            } else if (z12) {
                jSONObject.put("success", str);
            } else {
                jSONObject.put("fail", str2);
            }
            this.f119722d.f119734a.m126658a(this.f119720b, this.f119721c, jSONObject, this.f119719a);
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
            if (th2.getMessage() != null) {
                UPushAliasCallback uPushAliasCallback = this.f119719a;
                if (uPushAliasCallback != null) {
                    uPushAliasCallback.onMessage(false, "alias:" + this.f119720b + " add failed:" + th2.getMessage());
                }
            } else {
                UPushAliasCallback uPushAliasCallback2 = this.f119719a;
                if (uPushAliasCallback2 != null) {
                    uPushAliasCallback2.onMessage(false, "alias:" + this.f119720b + " add failed");
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
