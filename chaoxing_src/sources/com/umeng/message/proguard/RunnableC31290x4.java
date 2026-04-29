package com.umeng.message.proguard;

import android.app.Application;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.x4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31290x4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31294x8 f120356a;

    /* renamed from: b */
    public final /* synthetic */ C31292x6 f120357b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31290x4(C31292x6 c31292x6, C31294x8 c31294x8) {
        this.f120357b = c31292x6;
        this.f120356a = c31294x8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectM126895a;
        boolean zOptBoolean;
        String zid;
        NBSRunnableInstrumentation.preRunMethod(this);
        Application applicationM126914a = AbstractC31313z5.m126914a();
        if (!UMUtils.isMainProgress(applicationM126914a)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        String str = "";
        String strM126871a = C31286x0.m126871a(messageSharedPrefs.f119613b.m126875a("appkey"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            UPLog.m126624d("Log", "init skipped.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strM126609a = messageSharedPrefs.m126609a();
        String androidId = DeviceConfig.getAndroidId(applicationM126914a);
        if (TextUtils.isEmpty(strM126609a) && TextUtils.isEmpty(androidId)) {
            UPLog.m126624d("Log", "id skipped.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (!messageSharedPrefs.m126618b("l_u_q")) {
            UPLog.m126627i("Log", "req skipped.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            Application applicationM126914a2 = AbstractC31313z5.m126914a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("appkey", strM126871a);
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, strM126609a);
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, androidId);
            jSONObject.put("utdid", AbstractC31268v4.m126857g(applicationM126914a2));
            String uMId = UMUtils.getUMId(applicationM126914a2);
            if (uMId != null) {
                str = uMId;
            }
            jSONObject.put("umid", str);
            try {
                zid = UMUtils.getZid(applicationM126914a2);
                try {
                    jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(applicationM126914a2));
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                zid = null;
            }
            jSONObject.put(C30777bt.f117988al, zid);
            jSONObject.put("sdk_v", "6.7.5");
            jSONObjectM126895a = AbstractC31298y1.m126895a(jSONObject, "https://offmsg.umeng.com/log/switch", strM126871a, true);
        } catch (Throwable th2) {
            UPLog.m126625e("Log", th2);
            jSONObjectM126895a = null;
        }
        long jMax = 86400;
        if (jSONObjectM126895a != null) {
            zOptBoolean = jSONObjectM126895a.optBoolean("enable");
            jMax = Math.max(60L, jSONObjectM126895a.optLong("interval", 86400L));
        } else {
            zOptBoolean = false;
        }
        boolean zM126878a = messageSharedPrefs.f119613b.m126878a(false, "l_u_e");
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("l_u_e"), String.valueOf(zOptBoolean));
        messageSharedPrefs.m126614a("l_u_q", jMax);
        if (zOptBoolean) {
            AbstractC31173m8.m126780a(new RunnableC31289x3(this), zM126878a ? 0L : 1L, TimeUnit.MINUTES);
        } else {
            UPLog.m126627i("Log", "enable skipped.");
        }
        this.f120356a.f120365a = Boolean.valueOf(zOptBoolean);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
