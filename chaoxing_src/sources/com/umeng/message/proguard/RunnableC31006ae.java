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
/* renamed from: com.umeng.message.proguard.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31006ae implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UPushAliasCallback f119723a;

    /* renamed from: b */
    public final /* synthetic */ String f119724b;

    /* renamed from: c */
    public final /* synthetic */ String f119725c;

    /* renamed from: d */
    public final /* synthetic */ C31008ag f119726d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31006ae(C31008ag c31008ag, UPushAliasCallback uPushAliasCallback, String str, String str2) {
        this.f119726d = c31008ag;
        this.f119723a = uPushAliasCallback;
        this.f119724b = str;
        this.f119725c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat;
        boolean z11;
        boolean z12;
        NBSRunnableInstrumentation.preRunMethod(this);
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        try {
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
        if (!messageSharedPrefs.m126618b("alias_set_")) {
            this.f119723a.onMessage(false, "interval limit.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strM126649a = C31008ag.m126649a(this.f119726d, this.f119724b, this.f119725c);
        if (strM126649a != null && strM126649a.length() > 0) {
            this.f119723a.onMessage(false, strM126649a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String str = "";
        if (TextUtils.isEmpty(this.f119725c)) {
            UPLog.m126626e("Track", "addExclusiveAlias: type empty.");
            strConcat = "addExclusiveAlias: type empty. ";
            z11 = false;
        } else {
            strConcat = "";
            z11 = true;
        }
        if (TextUtils.isEmpty(AbstractC31268v4.m126857g(AbstractC31313z5.m126914a()))) {
            UPLog.m126626e("Track", "addExclusiveAlias: utdid empty.");
            strConcat = strConcat.concat("utdid empty. ");
            z11 = false;
        }
        if (TextUtils.isEmpty(messageSharedPrefs.m126609a())) {
            UPLog.m126626e("Track", "addExclusiveAlias: deviceToken empty.");
            strConcat = strConcat + "deviceToken empty.";
            z11 = false;
        }
        if (messageSharedPrefs.m126616a(1, this.f119724b, this.f119725c)) {
            str = "addExclusiveAlias: <" + this.f119724b + ", " + this.f119725c + "> has been synced to the server before. Ignore this request.";
            UPLog.m126627i("Track", str);
            z11 = false;
            z12 = true;
        } else {
            z12 = false;
        }
        try {
            String strM126609a = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126609a();
            String strM126857g = AbstractC31268v4.m126857g(AbstractC31313z5.m126914a());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", AbstractC31269v5.m126859a());
            jSONObject.put("utdid", strM126857g);
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, strM126609a);
            if (z11) {
                jSONObject.put("alias", this.f119724b);
                jSONObject.put("type", this.f119725c);
                jSONObject.put("last_alias", messageSharedPrefs.m126610a(1, this.f119725c));
                jSONObject.put("ts", System.currentTimeMillis());
            } else if (z12) {
                jSONObject.put("success", str);
            } else {
                jSONObject.put("fail", strConcat);
            }
            this.f119726d.f119734a.m126662c(this.f119724b, this.f119725c, jSONObject, this.f119723a);
        } catch (Throwable th3) {
            UPLog.m126625e("Track", th3);
            if (th3.getMessage() != null) {
                this.f119723a.onMessage(false, "alias:" + this.f119724b + "add failed:" + th3.getMessage());
            } else {
                this.f119723a.onMessage(false, "alias:" + this.f119724b + "add failed.");
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
