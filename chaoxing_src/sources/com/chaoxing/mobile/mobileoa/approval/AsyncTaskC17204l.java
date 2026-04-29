package com.chaoxing.mobile.mobileoa.approval;

import android.os.AsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.approval.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AsyncTaskC17204l extends AsyncTask<String, Integer, LastedApprovalTips> {
    private InterfaceC17203k callback;
    private String deptId;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private String puid;

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ LastedApprovalTips doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        LastedApprovalTips lastedApprovalTipsDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lastedApprovalTipsDoInBackground2;
    }

    public AsyncTaskC17204l(String deptId, String puid, InterfaceC17203k callback) {
        this.callback = callback;
        this.deptId = deptId;
        this.puid = puid;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public LastedApprovalTips doInBackground2(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        LastedApprovalTips lastedApprovalTipsM66709g = C17198f.m66709g(C26107m.m106675h(C17198f.m66705b(this.deptId, this.puid)));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lastedApprovalTipsM66709g;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(LastedApprovalTips result) {
        InterfaceC17203k interfaceC17203k;
        if (result != null && (interfaceC17203k = this.callback) != null) {
            interfaceC17203k.m66717b(result);
            return;
        }
        InterfaceC17203k interfaceC17203k2 = this.callback;
        if (interfaceC17203k2 == null || result != null) {
            return;
        }
        interfaceC17203k2.m66716a("请求失败");
    }

    public void setCallback(InterfaceC17203k callback) {
        this.callback = callback;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
    }
}
