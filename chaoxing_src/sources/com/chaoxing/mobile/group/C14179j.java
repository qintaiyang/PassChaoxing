package com.chaoxing.mobile.group;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1083xe.C41381a;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14179j {

    /* renamed from: a */
    public Context f48882a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j$a */
    public class a implements InterfaceC40498c<TData<TList<GroupCategory>>> {

        /* renamed from: a */
        public final /* synthetic */ String f48883a;

        public a(final String val$url) {
            this.f48883a = val$url;
        }

        /* renamed from: a */
        public TData<TList<GroupCategory>> m54740a() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(this.f48883a);
            } catch (Exception e11) {
                e11.printStackTrace();
                strM135959g = null;
            }
            TData<TList<GroupCategory>> tData = new TData<>();
            if (C26117w.m106865q(strM135959g)) {
                if (!C33960f.m137136l(C14179j.this.f48882a)) {
                    tData.setResult(0);
                    tData.setErrorMsg(C14179j.this.f48882a.getString(C8207R.string.validate_error_tip));
                } else {
                    tData.setResult(0);
                    tData.setErrorMsg("网络出错了，请稍后重试吧");
                }
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(strM135959g);
                    int iOptInt = jSONObject.optInt("result");
                    tData.setResult(iOptInt);
                    if (iOptInt == 0) {
                        tData.setErrorMsg(jSONObject.optString("errorMsg"));
                    } else {
                        tData.setData(C14179j.this.m54739d(jSONObject));
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    tData.setResult(0);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<TList<GroupCategory>> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<TList<GroupCategory>> tDataM54740a = m54740a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54740a;
        }
    }

    /* renamed from: d */
    public final TList<GroupCategory> m54739d(JSONObject jsonObject) {
        TList<GroupCategory> tList = new TList<>();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("data");
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
            GroupCategory groupCategory = new GroupCategory();
            groupCategory.setCount(jSONObjectOptJSONObject.optInt("count"));
            groupCategory.setCreateTime(jSONObjectOptJSONObject.optString(C41381a.f150575i));
            groupCategory.setId(jSONObjectOptJSONObject.optInt("id"));
            groupCategory.setLogo(jSONObjectOptJSONObject.optString("logo"));
            groupCategory.setName(jSONObjectOptJSONObject.optString("name"));
            groupCategory.setPid(jSONObjectOptJSONObject.optInt("pid"));
            groupCategory.setXpath(jSONObjectOptJSONObject.optString("xpath"));
            arrayList.add(groupCategory);
        }
        tList.setList(arrayList);
        return tList;
    }

    public C14179j(Context context) {
        this.f48882a = context;
    }

    /* renamed from: c */
    public void m54738c(LifecycleOwner owner, String url, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new a(url)).mo31204a(owner, callback);
    }
}
