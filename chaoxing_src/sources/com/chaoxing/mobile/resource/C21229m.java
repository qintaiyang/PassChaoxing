package com.chaoxing.mobile.resource;

import com.fanzhou.p294to.ResDataList;
import com.fanzhou.p294to.ResList;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.resource.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21229m extends MyAsyncTask<String, Void, Object> {

    /* renamed from: h */
    public InterfaceC26057a f78033h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f78033h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Object mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Object objM83815u = m83815u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return objM83815u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: o */
    public void mo887o(Object o11) {
        super.mo887o(o11);
        InterfaceC26057a interfaceC26057a = this.f78033h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(o11);
        }
        this.f78033h = null;
    }

    /* renamed from: u */
    public Object m83815u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length > 0) {
            String strM106675h = C26107m.m106675h(params[0]);
            ResDataList resDataList = new ResDataList();
            ResList resList = new ResList();
            ArrayList arrayList = new ArrayList();
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                int iOptInt = jSONObject.optInt("cpage");
                int iOptInt2 = jSONObject.optInt("totalPage");
                int iOptInt3 = jSONObject.optInt("result");
                long jOptLong = jSONObject.optLong("lastRequestTime");
                int iOptInt4 = jSONObject.optInt("cpid");
                if (iOptInt3 == 0) {
                    resDataList.setResult(iOptInt3);
                    resDataList.setErrorMsg(jSONObject.optString("errorMsg"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return resDataList;
                }
                int iM83999f = C21267t.m83999f(strM106675h, arrayList);
                if (iM83999f == 1 && !arrayList.isEmpty()) {
                    resList.setPage(iOptInt);
                    resList.setList(arrayList);
                    resList.setPageCount(iOptInt2);
                    resList.setPid(iOptInt4);
                    resList.setLastRequestTime(jOptLong);
                    resDataList.setData(resList);
                    resDataList.setResult(iM83999f);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return resDataList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
