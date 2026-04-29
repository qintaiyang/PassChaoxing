package com.chaoxing.mobile.resource;

import android.util.SparseArray;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.resource.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21096e0 extends MyAsyncTask<String, Void, SparseArray<String>> {

    /* renamed from: h */
    public InterfaceC26057a f77399h;

    /* renamed from: i */
    public boolean f77400i;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f77399h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f77399h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(SparseArray<String> stringSparseArray) {
        InterfaceC26057a interfaceC26057a = this.f77399h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(stringSparseArray);
        }
        this.f77399h = null;
    }

    /* renamed from: w */
    public void m83250w(boolean isSetCookies) {
        this.f77400i = isSetCookies;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ SparseArray<String> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SparseArray<String> sparseArrayM83248u = m83248u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return sparseArrayM83248u;
    }

    /* renamed from: u */
    public SparseArray<String> m83248u(String... params) {
        SparseArray<String> sparseArray;
        String strOptString;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null) {
            String strM106675h = C26107m.m106675h(params[0]);
            if (strM106675h != null) {
                sparseArray = new SparseArray<>();
                try {
                    JSONObject jSONObject = new JSONObject(strM106675h);
                    int iOptInt = jSONObject.optInt("result", 0);
                    if (iOptInt == 1) {
                        strOptString = jSONObject.optString("msg");
                    } else {
                        strOptString = jSONObject.optString("errorMsg");
                    }
                    sparseArray.put(iOptInt, strOptString);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } else {
                sparseArray = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sparseArray;
        }
        NullPointerException nullPointerException = new NullPointerException("params must not be null ... ");
        NBSRunnableInstrumentation.sufRunMethod(this);
        throw nullPointerException;
    }
}
