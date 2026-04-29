package com.umeng.message.proguard;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;
import p1096xr.C41468i;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31133j1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119989a;

    /* renamed from: b */
    public final /* synthetic */ int f119990b;

    /* renamed from: c */
    public final /* synthetic */ int f119991c;

    /* renamed from: d */
    public final /* synthetic */ String f119992d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f119993e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31133j1(C31119h9 c31119h9, int i11, int i12, String str, JSONObject jSONObject) {
        this.f119989a = c31119h9;
        this.f119990b = i11;
        this.f119991c = i12;
        this.f119992d = str;
        this.f119993e = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strMD5;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Application applicationM126817a = AbstractC31236s5.m126817a();
            String appkey = UMUtils.getAppkey(applicationM126817a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sid", this.f119989a.f119945b.optString("sid"));
            jSONObject.put(C30777bt.f117988al, UMUtils.getZid(applicationM126817a));
            jSONObject.put(C32377b.f125354h, appkey);
            jSONObject.put("slot_type", AbstractC31135j3.m126757a(this.f119989a.f119944a));
            jSONObject.put("slot_id", this.f119989a.f119945b.optString("slot_id"));
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("e", this.f119990b);
            jSONObject.put("code", this.f119991c);
            jSONObject.put("msg", this.f119992d);
            String imeiNew = DeviceConfig.getImeiNew(applicationM126817a);
            if (TextUtils.isEmpty(imeiNew)) {
                strMD5 = null;
            } else {
                strMD5 = UMUtils.MD5(imeiNew);
            }
            jSONObject.put(Constants.EXTRA_KEY_IMEI_MD5, strMD5);
            try {
                jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(applicationM126817a));
                jSONObject.put("idfa", DeviceConfig.getIdfa(applicationM126817a));
            } catch (Throwable unused) {
            }
            if (this.f119990b == 2) {
                jSONObject.put("imp_dura", this.f119989a.f119945b.optLong("exposed_duration", -1L));
            }
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(applicationM126817a));
            jSONObject.put("v", "2.0");
            jSONObject.put("sdk_version", AbstractC31235s4.f120230a);
            jSONObject.put("os", "android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("brand", AbstractC31160l6.m126771a());
            if (TextUtils.isEmpty(AbstractC31160l6.f120066b)) {
                AbstractC31160l6.f120066b = Build.MODEL;
            }
            jSONObject.put(com.taobao.accs.common.Constants.KEY_MODEL, AbstractC31160l6.f120066b);
            jSONObject.put("data", this.f119993e);
            AbstractC31216q7.m126799a(jSONObject, AbstractC31235s4.f120232c, appkey);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Track"), AbstractC31242t0.m126822a("report event:", Integer.valueOf(this.f119990b), " error:", Log.getStackTraceString(th2)));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
