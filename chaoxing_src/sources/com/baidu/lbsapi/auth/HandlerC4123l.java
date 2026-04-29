package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class HandlerC4123l extends Handler {

    /* renamed from: a */
    final /* synthetic */ LBSAuthManager f8616a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4123l(LBSAuthManager lBSAuthManager, Looper looper) {
        super(looper);
        this.f8616a = lBSAuthManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws JSONException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4113b.m9427a("handleMessage !!");
        if (message.what == 0) {
            this.f8616a.m9408a((JSONObject) message.obj);
        }
        LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.f8575j.get(message.getData().getString("listenerKey"));
        C4113b.m9427a("handleMessage listener = " + lBSAuthManagerListener);
        if (lBSAuthManagerListener != null) {
            lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
