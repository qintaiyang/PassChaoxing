package com.umeng.message.proguard;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.p459a.C31334a;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p056c2.C3087b;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31140j8 implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectM126895a;
        JSONObject jSONObjectOptJSONObject;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (AbstractC31273v9.f120310e && !AbstractC31273v9.f120312g) {
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
            if (messageSharedPrefs.f119614c == null) {
                try {
                    if (!AbstractC31273v9.m126869c(messageSharedPrefs.f119612a)) {
                        messageSharedPrefs.f119614c = Boolean.TRUE;
                    } else {
                        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a(C31334a.f120532e), String.valueOf(messageSharedPrefs.f119613b.m126874a(C31334a.f120532e, 0L) + 1));
                        messageSharedPrefs.f119614c = Boolean.TRUE;
                    }
                } catch (Throwable th2) {
                    messageSharedPrefs.f119614c = Boolean.TRUE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            if (messageSharedPrefs.f119613b.m126874a(C31334a.f120532e, 0L) >= messageSharedPrefs.f119613b.m126873a(0, C31334a.f120534g) && messageSharedPrefs.m126618b(C31334a.f120533f)) {
                try {
                    Application applicationM126914a = AbstractC31313z5.m126914a();
                    String appkey = UMUtils.getAppkey(applicationM126914a);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C30777bt.f117988al, UMUtils.getZid(applicationM126914a));
                    try {
                        jSONObject.put("imei", DeviceConfig.getImeiNew(applicationM126914a));
                        jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(applicationM126914a));
                    } catch (Throwable unused) {
                    }
                    try {
                        jSONObject.put("idfa", DeviceConfig.getIdfa(applicationM126914a));
                    } catch (Throwable unused2) {
                    }
                    String uMId = UMUtils.getUMId(applicationM126914a);
                    if (uMId == null) {
                        uMId = "";
                    }
                    jSONObject.put("umid", uMId);
                    jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(applicationM126914a));
                    jSONObject.put("sdk_v", "6.7.5");
                    jSONObject.put("os_v", Build.VERSION.RELEASE);
                    jSONObject.put("lvl", Build.VERSION.SDK_INT);
                    String[] networkAccessMode = UMUtils.getNetworkAccessMode(applicationM126914a);
                    if (TextUtils.isEmpty(networkAccessMode[0])) {
                        networkAccessMode[0] = "Unknown";
                    }
                    jSONObject.put(C3087b.f3580k, networkAccessMode[0]);
                    jSONObject.put("brand", AbstractC31268v4.m126847a());
                    long jM126874a = messageSharedPrefs.f119613b.m126874a("smart_ts", 0L);
                    if (jM126874a > 0) {
                        jSONObject.put("last", jM126874a);
                    }
                    try {
                        jSONObjectM126895a = AbstractC31298y1.m126895a(jSONObject, "https://ccs.umeng.com/aa", appkey, false);
                    } catch (Exception unused3) {
                        jSONObjectM126895a = null;
                    }
                    if (jSONObjectM126895a == null || (jSONObjectOptJSONObject = jSONObjectM126895a.optJSONObject("data")) == null) {
                        messageSharedPrefs.m126614a(C31334a.f120533f, 7200L);
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("aa");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        int iOptInt = jSONObjectOptJSONObject2.optInt("launch", 5);
                        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a(C31334a.f120534g), String.valueOf(iOptInt));
                        if (messageSharedPrefs.f119613b.m126874a(C31334a.f120532e, 0L) >= iOptInt) {
                            messageSharedPrefs.m126614a(C31334a.f120533f, jSONObjectOptJSONObject.optLong(RemoteMessageConst.TTL, 86400L));
                            long jOptLong = jSONObjectOptJSONObject.optLong("id", -1L);
                            if (jOptLong > 0) {
                                int iMax = Math.max(jSONObjectOptJSONObject2.optInt(C30869a.f118771v, 300), 100);
                                int iOptInt2 = jSONObjectOptJSONObject2.optInt("action", 1);
                                int iOptInt3 = jSONObjectOptJSONObject2.optInt("delay");
                                if (iOptInt2 == 1 || iOptInt2 == 2) {
                                    AbstractC31173m8.m126780a(new RunnableC31139j7(applicationM126914a, iOptInt2, iMax, appkey, jOptLong), iOptInt3, TimeUnit.SECONDS);
                                }
                            }
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
