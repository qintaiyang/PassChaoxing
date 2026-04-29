package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class HandlerC4649l extends Handler {

    /* renamed from: a */
    final /* synthetic */ LBSAuthManager f10343a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4649l(LBSAuthManager lBSAuthManager, Looper looper) {
        super(looper);
        this.f10343a = lBSAuthManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4639b.m12708a("handleMessage !!");
        if (message.what == 0) {
            this.f10343a.m12689a((JSONObject) message.obj);
        }
        LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.f10302j.get(message.getData().getString("listenerKey"));
        C4639b.m12708a("handleMessage listener = " + lBSAuthManagerListener);
        if (lBSAuthManagerListener != null) {
            lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
