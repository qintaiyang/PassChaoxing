package com.chaoxing.mobile.mobileoa.approval;

import ae.C0133a;
import android.os.AsyncTask;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.approval.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AsyncTaskC17195c extends AsyncTask<String, Integer, Boolean> {
    private int aprvId;
    private String aprvUserId;
    private InterfaceC17194b callback;
    private String deptId;
    String errorMsg;
    ApprovalInfo info;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolDoInBackground2;
    }

    public AsyncTaskC17195c(InterfaceC17194b callback, String deptId, String aprvUserId, int aprvId) {
        this.callback = callback;
        this.deptId = deptId;
        this.aprvUserId = aprvUserId;
        this.aprvId = aprvId;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Boolean doInBackground2(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM106675h = C26107m.m106675h(C17198f.m66704a(this.deptId, this.aprvUserId, this.aprvId));
        C6335d.m22919d().mo22909i("aaa", strM106675h);
        if (C26117w.m106865q(strM106675h)) {
            this.errorMsg = "服务器数据有误";
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (!jSONObject.has("success") || !jSONObject.getBoolean("success")) {
                this.errorMsg = "获取失败";
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
            if (!jSONObject2.has("approveNewest") || C26117w.m106865q(jSONObject2.getString("approveNewest"))) {
                this.errorMsg = "内容数据为空";
                Boolean bool3 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool3;
            }
            this.info = (ApprovalInfo) C0133a.m637b(jSONObject2.getString("approveNewest"), ApprovalInfo.class);
            Boolean bool4 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool4;
        } catch (Exception unused) {
            this.errorMsg = "解析错误";
            Boolean bool5 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool5;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean result) {
        InterfaceC17194b interfaceC17194b;
        if (result.booleanValue() && (interfaceC17194b = this.callback) != null) {
            interfaceC17194b.mo66687b(this.info);
        } else {
            if (this.callback == null || result.booleanValue()) {
                return;
            }
            this.callback.mo66686a(this.errorMsg);
        }
    }

    public void setAprvId(int aprvId) {
        this.aprvId = aprvId;
    }

    public void setAprvUserId(String aprvUserId) {
        this.aprvUserId = aprvUserId;
    }

    public void setCallback(InterfaceC17194b callback) {
        this.callback = callback;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
    }
}
