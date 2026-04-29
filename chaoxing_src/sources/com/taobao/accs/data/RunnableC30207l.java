package com.taobao.accs.data;

import android.content.Intent;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.data.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30207l implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Intent f114917a;

    /* renamed from: b */
    final /* synthetic */ MsgDistributeService f114918b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30207l(MsgDistributeService msgDistributeService, Intent intent) {
        this.f114918b = msgDistributeService;
        this.f114917a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ALog.m122468i("MsgDistributeService", "onStartCommand send message", new Object[0]);
        ACCSManager.AccsRequest accsRequest = (ACCSManager.AccsRequest) this.f114917a.getSerializableExtra(Constants.KEY_SEND_REQDATA);
        String stringExtra = this.f114917a.getStringExtra("packageName");
        String stringExtra2 = this.f114917a.getStringExtra("appKey");
        String stringExtra3 = this.f114917a.getStringExtra(Constants.KEY_CONFIG_TAG);
        if (TextUtils.isEmpty(stringExtra3)) {
            stringExtra3 = stringExtra2;
        }
        ACCSManager.getAccsInstance(this.f114918b.getApplicationContext(), stringExtra2, stringExtra3).mo122201a(this.f114918b.getApplicationContext(), accsRequest, stringExtra, false);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
