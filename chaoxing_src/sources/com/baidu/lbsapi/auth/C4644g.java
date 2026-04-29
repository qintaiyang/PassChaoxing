package com.baidu.lbsapi.auth;

import android.content.Context;
import com.chaoxing.mobile.resource.C21097f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.lbsapi.auth.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4644g {

    /* renamed from: a */
    private Context f10325a;

    /* renamed from: b */
    private List f10326b = null;

    /* renamed from: c */
    private a f10327c = null;

    /* renamed from: com.baidu.lbsapi.auth.g$a */
    public interface a {
        /* renamed from: a */
        void mo12735a(Object obj);
    }

    /* renamed from: a */
    private List m12730a(HashMap map, String[] strArr) {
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
            map3.put(C21097f.f77402m, str);
            arrayList.add(map3);
        }
        return arrayList;
    }

    public C4644g(Context context) {
        this.f10325a = context;
    }

    /* renamed from: a */
    private void m12732a(String str) {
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
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        a aVar = this.f10327c;
        if (aVar != null) {
            aVar.mo12735a(jSONObject.toString());
        }
    }

    /* renamed from: a */
    public void m12734a(HashMap map, String[] strArr, String str, int i11, String str2, String str3, a aVar) {
        this.f10326b = m12730a(map, strArr);
        this.f10327c = aVar;
        new Thread(new RunnableC4645h(this, str, i11, str2, str3)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12733a(List list, String str, int i11, String str2, String str3) throws Throwable {
        int i12;
        C4639b.m12708a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list == null || list.size() == 0) {
            C4639b.m12710c("syncConnect failed,params list is null or size is 0");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        while (i13 < list.size()) {
            C4639b.m12708a("syncConnect resuest " + i13 + "  start!!!");
            HashMap map = (HashMap) list.get(i13);
            C4646i c4646i = new C4646i(this.f10325a);
            if (c4646i.m12744a()) {
                String strM12743a = c4646i.m12743a(map, str, i11, str2, str3);
                if (strM12743a == null) {
                    strM12743a = "";
                }
                C4639b.m12708a("syncConnect resuest " + i13 + "  result:" + strM12743a);
                arrayList.add(strM12743a);
                try {
                    JSONObject jSONObject = new JSONObject(strM12743a);
                    if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                        C4639b.m12708a("auth end and break");
                        m12732a(strM12743a);
                        return;
                    }
                } catch (JSONException unused) {
                    C4639b.m12708a("continue-------------------------------");
                }
            } else {
                C4639b.m12708a("Current network is not available.");
                arrayList.add(ErrorMessage.m12677a("Current network is not available."));
            }
            C4639b.m12708a("syncConnect end");
            i13++;
        }
        C4639b.m12708a("--iiiiii:" + i13 + "<><>paramList.size():" + list.size() + "<><>authResults.size():" + arrayList.size());
        if (list.size() <= 0 || i13 != list.size() || arrayList.size() <= 0 || i13 != arrayList.size() || i13 - 1 <= 0) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i12));
            if (!jSONObject2.has("status") || jSONObject2.getInt("status") == 0) {
                return;
            }
            C4639b.m12708a("i-1 result is not 0,return first result");
            m12732a((String) arrayList.get(0));
        } catch (JSONException e11) {
            m12732a(ErrorMessage.m12677a("JSONException:" + e11.getMessage()));
        }
    }
}
