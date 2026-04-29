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
/* renamed from: com.umeng.message.proguard.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31007af implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UPushAliasCallback f119727a;

    /* renamed from: b */
    public final /* synthetic */ String f119728b;

    /* renamed from: c */
    public final /* synthetic */ String f119729c;

    /* renamed from: d */
    public final /* synthetic */ C31008ag f119730d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31007af(C31008ag c31008ag, UPushAliasCallback uPushAliasCallback, String str, String str2) {
        this.f119730d = c31008ag;
        this.f119727a = uPushAliasCallback;
        this.f119728b = str;
        this.f119729c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat;
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        try {
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
        if (!messageSharedPrefs.m126618b("alias_del_")) {
            this.f119727a.onMessage(false, "interval limit.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strM126649a = C31008ag.m126649a(this.f119730d, this.f119728b, this.f119729c);
        if (strM126649a != null && strM126649a.length() > 0) {
            this.f119727a.onMessage(false, strM126649a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (TextUtils.isEmpty(this.f119729c)) {
            UPLog.m126626e("Track", "removeAlias: type empty.");
            strConcat = "removeAlias: type empty. ";
            z11 = false;
        } else {
            strConcat = "";
            z11 = true;
        }
        if (TextUtils.isEmpty(AbstractC31268v4.m126857g(AbstractC31313z5.m126914a()))) {
            UPLog.m126626e("Track", "removeAlias: utdid empty.");
            strConcat = strConcat.concat("utdid empty. ");
            z11 = false;
        }
        if (TextUtils.isEmpty(messageSharedPrefs.m126609a())) {
            UPLog.m126626e("Track", "removeAlias: deviceToken empty.");
            strConcat = strConcat + "deviceToken empty.";
            z11 = false;
        }
        try {
            String strM126609a = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126609a();
            String strM126857g = AbstractC31268v4.m126857g(AbstractC31313z5.m126914a());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", AbstractC31269v5.m126859a());
            jSONObject.put("utdid", strM126857g);
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, strM126609a);
            if (z11) {
                jSONObject.put("alias", this.f119728b);
                jSONObject.put("type", this.f119729c);
                jSONObject.put("ts", System.currentTimeMillis());
            } else {
                jSONObject.put("fail", strConcat);
            }
            this.f119730d.f119734a.m126661b(this.f119728b, this.f119729c, jSONObject, this.f119727a);
        } catch (Throwable th3) {
            UPLog.m126625e("Track", th3);
            if (th3.getMessage() != null) {
                this.f119727a.onMessage(false, "alias:" + this.f119728b + "remove failed:" + th3.getMessage());
            } else {
                this.f119727a.onMessage(false, "alias:" + this.f119728b + "remove failed.");
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
