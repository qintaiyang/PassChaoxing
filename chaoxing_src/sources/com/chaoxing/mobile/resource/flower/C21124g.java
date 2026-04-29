package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.FlowerDataList;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ml.C37773j;
import org.json.JSONObject;
import p1100xv.C41488a;
import p678j9.C35095f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21124g {

    /* renamed from: a */
    public List<Resource> f77602a;

    /* renamed from: b */
    public boolean f77603b = false;

    /* renamed from: c */
    public Context f77604c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.g$a */
    public class a implements InterfaceC40498c<FlowerDataList<SubFlowerData>> {

        /* renamed from: a */
        public final /* synthetic */ String f77605a;

        public a(final String val$cataid) {
            this.f77605a = val$cataid;
        }

        /* renamed from: a */
        public FlowerDataList<SubFlowerData> m83477a() {
            List<String> listM83473i;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f77605a != null) {
                if (C21124g.this.f77603b) {
                    listM83473i = C37773j.m155402w(C21124g.this.f77604c).m155419s(AccountManager.m97946E().m97969F().getUid(), this.f77605a);
                } else {
                    C21124g c21124g = C21124g.this;
                    listM83473i = c21124g.m83473i(c21124g.f77602a);
                }
                if (listM83473i != null && !listM83473i.isEmpty()) {
                    String strM83471g = C21124g.this.m83471g(listM83473i);
                    String strM87215q4 = C21883s.m87215q4(this.f77605a);
                    FlowerDataList<SubFlowerData> flowerDataList = new FlowerDataList<>();
                    try {
                        String strM139179k = C35095f.m139230l(strM87215q4).m139280q(C41488a.m167904d(C21124g.this.m83472h(strM83471g))).m139277n().m139179k();
                        ArrayList arrayList = new ArrayList();
                        if (!C26117w.m106865q(strM139179k)) {
                            JSONObject jSONObject = new JSONObject(strM139179k);
                            int iOptInt = jSONObject.optInt("result");
                            flowerDataList.setResult(iOptInt);
                            if (iOptInt == 1) {
                                C21267t.m83994a(listM83473i, jSONObject.optString("data"), arrayList);
                                flowerDataList.setData(arrayList);
                            } else {
                                flowerDataList.setErrorMsg(jSONObject.optString("errorMsg"));
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        flowerDataList.setResult(0);
                        flowerDataList.setErrorMsg("获取数据出错");
                    }
                    if (!listM83473i.isEmpty()) {
                        listM83473i.clear();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return flowerDataList;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ FlowerDataList<SubFlowerData> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FlowerDataList<SubFlowerData> flowerDataListM83477a = m83477a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return flowerDataListM83477a;
        }
    }

    /* renamed from: g */
    public final String m83471g(List<String> resourceKeys) {
        if (resourceKeys == null || resourceKeys.isEmpty()) {
            return null;
        }
        String str = "";
        for (int i11 = 0; i11 < resourceKeys.size(); i11++) {
            str = i11 == resourceKeys.size() - 1 ? str + resourceKeys.get(i11) : str + resourceKeys.get(i11) + ",";
        }
        return str;
    }

    /* renamed from: h */
    public final Map<String, String> m83472h(String ids) {
        HashMap map = new HashMap();
        map.put("ids", ids);
        return map;
    }

    /* renamed from: i */
    public final List<String> m83473i(List<Resource> resources) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < resources.size(); i11++) {
            if (C26117w.m106852d(resources.get(i11).getCataid(), "100000001")) {
                arrayList.add(resources.get(i11).getKey());
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public void m83475k(boolean isLoadMySubFlowerData) {
        this.f77603b = isLoadMySubFlowerData;
    }

    /* renamed from: l */
    public void m83476l(List<Resource> resource) {
        this.f77602a = resource;
    }

    public C21124g(Context mContext) {
        this.f77604c = mContext;
    }

    /* renamed from: j */
    public void m83474j(LifecycleOwner owner, String cataid, InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new a(cataid)).mo31204a(owner, callback);
    }
}
