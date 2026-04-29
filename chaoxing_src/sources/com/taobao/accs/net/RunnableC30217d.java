package com.taobao.accs.net;

import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.p438a.C30174a;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30217d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AbstractC30214a f114964a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30217d(AbstractC30214a abstractC30214a) {
        this.f114964a = abstractC30214a;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ALog.m122465d(this.f114964a.mo122385d(), "startChannelService", new Object[0]);
        Intent intent = new Intent(Constants.ACTION_START_SERVICE);
        intent.putExtra("appKey", this.f114964a.m122390i());
        intent.putExtra(Constants.KEY_TTID, this.f114964a.f114942a);
        intent.putExtra("packageName", GlobalClientInfo.getContext().getPackageName());
        intent.putExtra("app_sercet", this.f114964a.f114950i.getAppSecret());
        intent.putExtra("mode", AccsClientConfig.mEnv);
        intent.putExtra(Config.PROPERTY_APP_KEY, Config.m158019a(GlobalClientInfo.getContext()));
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.f114964a.f114954m);
        intent.setClassName(GlobalClientInfo.getContext().getPackageName(), C30255j.channelService);
        C30174a.m122193a(GlobalClientInfo.getContext(), intent);
        Intent intent2 = new Intent();
        intent2.setAction(AgooConstants.INTENT_FROM_AGOO_REPORT);
        intent2.setPackage(GlobalClientInfo.getContext().getPackageName());
        String packageName = GlobalClientInfo.getContext().getPackageName();
        GlobalClientInfo.getContext().getPackageName();
        intent2.setClassName(packageName, C30191a.m122262b());
        C30174a.m122193a(GlobalClientInfo.getContext(), intent2);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
