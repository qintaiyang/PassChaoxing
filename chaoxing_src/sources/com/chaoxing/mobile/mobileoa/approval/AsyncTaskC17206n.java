package com.chaoxing.mobile.mobileoa.approval;

import android.os.AsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.approval.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AsyncTaskC17206n extends AsyncTask<String, Integer, Boolean> {
    private int aprvId;
    private int aprvTypeId;
    private String aprvUserId;
    private InterfaceC17205m callback;
    private String deptId;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolDoInBackground2;
    }

    public AsyncTaskC17206n(InterfaceC17205m callback, String deptId, String aprvUserId, int aprvTypeId, int aprvId) {
        this.callback = callback;
        this.deptId = deptId;
        this.aprvUserId = aprvUserId;
        this.aprvTypeId = aprvTypeId;
        this.aprvId = aprvId;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Boolean doInBackground2(String... params) {
        JSONObject jSONObject;
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM106675h = C26107m.m106675h(C17198f.m66706c(this.deptId, this.aprvUserId, this.aprvTypeId, this.aprvId));
        boolean z11 = true;
        if (!C26117w.m106865q(strM106675h)) {
            try {
                jSONObject = new JSONObject(strM106675h);
            } catch (Exception unused) {
            }
            if ((!jSONObject.has("success") || !jSONObject.getBoolean("success")) && jSONObject.has("success")) {
                if (!jSONObject.getBoolean("success")) {
                    z11 = false;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean result) {
        InterfaceC17205m interfaceC17205m;
        if (result.booleanValue() && (interfaceC17205m = this.callback) != null) {
            interfaceC17205m.mo66685b();
        } else {
            if (this.callback == null || result.booleanValue()) {
                return;
            }
            this.callback.mo66684a("更新失败");
        }
    }

    public void setAprvId(int aprvId) {
        this.aprvId = aprvId;
    }

    public void setAprvTypeId(int aprvTypeId) {
        this.aprvTypeId = aprvTypeId;
    }

    public void setAprvUserId(String aprvUserId) {
        this.aprvUserId = aprvUserId;
    }

    public void setCallback(InterfaceC17205m callback) {
        this.callback = callback;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
    }
}
