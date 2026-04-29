package org.android.agoo.control;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.InterfaceC30178b;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38297l implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f141252a;

    /* renamed from: b */
    final /* synthetic */ String f141253b;

    /* renamed from: c */
    final /* synthetic */ String f141254c;

    /* renamed from: d */
    final /* synthetic */ boolean f141255d;

    /* renamed from: e */
    final /* synthetic */ NotifManager f141256e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38297l(NotifManager notifManager, String str, String str2, String str3, boolean z11) {
        this.f141256e = notifManager;
        this.f141252a = str;
        this.f141253b = str2;
        this.f141254c = str3;
        this.f141255d = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            HashMap map = new HashMap();
            map.put("thirdTokenType", this.f141252a);
            map.put("token", this.f141253b);
            map.put("appkey", Config.m158019a(this.f141256e.mContext));
            map.put("utdid", C30255j.m122534b(this.f141256e.mContext));
            if (!TextUtils.isEmpty(this.f141254c)) {
                map.put("vendorSdkVersion", this.f141254c);
            }
            ALog.m122465d("NotifManager", "report,utdid=" + C30255j.m122534b(this.f141256e.mContext) + ",regId=" + this.f141253b + ",type=" + this.f141252a, new Object[0]);
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, "agooTokenReport", new JSONObject((Map) map).toString().getBytes("UTF-8"), null, null, null, null);
            InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(this.f141256e.mContext, Config.m158019a(this.f141256e.mContext), Config.m158027c(this.f141256e.mContext));
            String strMo122199a = this.f141255d ? accsInstance.mo122199a(this.f141256e.mContext, accsRequest) : accsInstance.mo122200a(this.f141256e.mContext, accsRequest, new TaoBaseService.ExtraInfo());
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122468i("NotifManager", "reportThirdPushToken,dataId=" + strMo122199a + ",regId=" + this.f141253b + ",type=" + this.f141252a, new Object[0]);
            }
        } catch (Throwable th2) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "reportThirdPushToken", C30255j.m122534b(this.f141256e.mContext), th2.toString());
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m122466e("NotifManager", "[report] is error", th2, new Object[0]);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
