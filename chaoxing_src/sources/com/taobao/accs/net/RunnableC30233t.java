package com.taobao.accs.net;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30233t implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C30224k f115011a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30233t(C30224k c30224k) {
        this.f115011a = c30224k;
    }

    @Override // java.lang.Runnable
    public void run() {
        C30224k c30224k;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            c30224k = this.f115011a;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c30224k.f114945d == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            if (TextUtils.isEmpty(c30224k.m122390i())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ALog.m122468i(this.f115011a.mo122385d(), "mTryStartServiceRunable bindapp", new Object[0]);
            this.f115011a.m122392k();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
