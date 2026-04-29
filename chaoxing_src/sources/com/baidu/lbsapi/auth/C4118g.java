package com.baidu.lbsapi.auth;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.lbsapi.auth.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4118g {

    /* renamed from: a */
    private Context f8598a;

    /* renamed from: b */
    private List f8599b = null;

    /* renamed from: c */
    private a f8600c = null;

    /* renamed from: com.baidu.lbsapi.auth.g$a */
    public interface a {
        /* renamed from: a */
        void mo9454a(Object obj);
    }

    /* renamed from: a */
    private List m9449a(HashMap map, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            HashMap map2 = new HashMap();
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String string = ((String) it.next()).toString();
                map2.put(string, map.get(string));
            }
            arrayList.add(map2);
            return arrayList;
        }
        for (String str : strArr) {
            HashMap map3 = new HashMap();
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                String string2 = ((String) it2.next()).toString();
                map3.put(string2, map.get(string2));
            }
            map3.put("mcode", str);
            arrayList.add(map3);
        }
        return arrayList;
    }

    public C4118g(Context context) {
        this.f8598a = context;
    }

    /* renamed from: a */
    private void m9451a(String str) throws JSONException {
        JSONObject jSONObject;
        if (str == null) {
            str = "";
        }
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("status", -1);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        a aVar = this.f8600c;
        if (aVar != null) {
            aVar.mo9454a(jSONObject.toString());
        }
    }

    /* renamed from: a */
    public void m9453a(HashMap map, String[] strArr, String str, int i9, String str2, String str3, a aVar) {
        this.f8599b = m9449a(map, strArr);
        this.f8600c = aVar;
        new Thread(new RunnableC4119h(this, str, i9, str2, str3)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9452a(List list, String str, int i9, String str2, String str3) throws Throwable {
        int i10;
        C4113b.m9427a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list == null || list.size() == 0) {
            C4113b.m9429c("syncConnect failed,params list is null or size is 0");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < list.size()) {
            C4113b.m9427a("syncConnect resuest " + i11 + "  start!!!");
            HashMap map = (HashMap) list.get(i11);
            C4120i c4120i = new C4120i(this.f8598a);
            if (c4120i.m9463a()) {
                String strM9462a = c4120i.m9462a(map, str, i9, str2, str3);
                if (strM9462a == null) {
                    strM9462a = "";
                }
                C4113b.m9427a("syncConnect resuest " + i11 + "  result:" + strM9462a);
                arrayList.add(strM9462a);
                try {
                    JSONObject jSONObject = new JSONObject(strM9462a);
                    if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                        C4113b.m9427a("auth end and break");
                        m9451a(strM9462a);
                        return;
                    }
                } catch (JSONException unused) {
                    C4113b.m9427a("continue-------------------------------");
                }
            } else {
                C4113b.m9427a("Current network is not available.");
                arrayList.add(ErrorMessage.m9396a("Current network is not available."));
            }
            C4113b.m9427a("syncConnect end");
            i11++;
        }
        C4113b.m9427a("--iiiiii:" + i11 + "<><>paramList.size():" + list.size() + "<><>authResults.size():" + arrayList.size());
        if (list.size() <= 0 || i11 != list.size() || arrayList.size() <= 0 || i11 != arrayList.size() || i11 - 1 <= 0) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i10));
            if (!jSONObject2.has("status") || jSONObject2.getInt("status") == 0) {
                return;
            }
            C4113b.m9427a("i-1 result is not 0,return first result");
            m9451a((String) arrayList.get(0));
        } catch (JSONException e10) {
            m9451a(ErrorMessage.m9396a("JSONException:" + e10.getMessage()));
        }
    }
}
