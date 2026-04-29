package com.chaoxing.mobile.upload;

import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.upload.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22720b extends MyAsyncTask<String, UploadFileInfo, C35200b> {

    /* renamed from: h */
    public InterfaceC26057a f83989h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f83989h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f83989h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(C35200b result) {
        InterfaceC26057a interfaceC26057a = this.f83989h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    public C22720b(InterfaceC26057a asyncTaskListener) {
        this.f83989h = asyncTaskListener;
    }

    /* renamed from: v */
    public static C35200b m91056v(String url, List<UploadFileInfo> upFileInfos) {
        JSONObject jSONObject;
        int iOptInt;
        C35200b c35200b;
        int i11;
        String strM106675h = C26107m.m106675h(url);
        C35200b c35200b2 = null;
        if (strM106675h == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result");
            c35200b = new C35200b();
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            if (iOptInt == 0) {
                c35200b.m139996h(0);
                return c35200b;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("results");
            for (i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                UploadFileInfo uploadFileInfo = new UploadFileInfo();
                uploadFileInfo.setTitle(jSONObject2.optString("showname"));
                uploadFileInfo.setAutor(jSONObject2.optString("author"));
                uploadFileInfo.setUploadTime(jSONObject2.optLong("inserttime"));
                upFileInfos.add(uploadFileInfo);
            }
            c35200b.m139993e(jSONObjectOptJSONObject.optInt("totalCount"));
            c35200b.m139996h(jSONObjectOptJSONObject.optInt("pageCount"));
            c35200b.m139994f(jSONObjectOptJSONObject.optInt("cpage"));
            c35200b.m139995g(jSONObjectOptJSONObject.optInt("pageSize"));
            return c35200b;
        } catch (JSONException e12) {
            e = e12;
            c35200b2 = c35200b;
            e.printStackTrace();
            return c35200b2;
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C35200b mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35200b c35200bM91057u = m91057u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM91057u;
    }

    /* renamed from: u */
    public C35200b m91057u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        C35200b c35200bM91056v = m91056v(params[0], arrayList);
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m106464s((UploadFileInfo) it.next());
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM91056v;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(UploadFileInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f83989h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
