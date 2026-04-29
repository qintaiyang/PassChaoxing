package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27413d1 implements InterfaceRunnableC27420g {

    /* renamed from: a */
    private String f103208a;

    /* renamed from: b */
    private String f103209b;

    /* renamed from: c */
    private String f103210c;

    /* renamed from: d */
    private List<C27407b1> f103211d;

    /* renamed from: a */
    private void m110165a() {
        C27411d.m110160a(AbstractC27451q0.m110400i(), "backup_event", AbstractC27443n1.m110343a(this.f103208a, this.f103210c, this.f103209b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<C27407b1> list = this.f103211d;
        if (list == null || list.size() == 0) {
            C27460v.m110476d("hmsSdk", "failed events is empty");
            return;
        }
        if (C27409c0.m110148a(AbstractC27451q0.m110400i(), "cached_v2_1", AbstractC27451q0.m110402k() * 1048576)) {
            C27460v.m110478e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.f103209b);
            return;
        }
        String strM110342a = AbstractC27443n1.m110342a(this.f103208a, this.f103210c);
        List<C27407b1> list2 = C27410c1.m110155b(AbstractC27451q0.m110400i(), "cached_v2_1", strM110342a).get(strM110342a);
        if (list2 != null && list2.size() != 0) {
            this.f103211d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C27407b1> it = this.f103211d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().m110140d());
            } catch (JSONException unused) {
                C27460v.m110478e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > AbstractC27451q0.m110398h() * 1048576) {
            C27460v.m110478e("hmsSdk", "this failed data is too long,can not writing it");
            this.f103211d = null;
            return;
        }
        C27460v.m110476d("hmsSdk", "data send failed, write to cache file...reqID:" + this.f103209b);
        C27411d.m110163b(AbstractC27451q0.m110400i(), "cached_v2_1", strM110342a, string);
        m110165a();
    }

    public C27413d1(List<C27407b1> list, String str, String str2, String str3) {
        this.f103208a = str;
        this.f103209b = str2;
        this.f103210c = str3;
        this.f103211d = list;
    }
}
