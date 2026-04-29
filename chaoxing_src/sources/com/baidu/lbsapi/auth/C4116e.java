package com.baidu.lbsapi.auth;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.lbsapi.auth.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4116e {

    /* renamed from: a */
    private Context f8590a;

    /* renamed from: b */
    private HashMap f8591b = null;

    /* renamed from: c */
    private a f8592c = null;

    /* renamed from: com.baidu.lbsapi.auth.e$a */
    public interface a {
        /* renamed from: a */
        void mo9447a(Object obj);
    }

    /* renamed from: a */
    private HashMap m9442a(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    public C4116e(Context context) {
        this.f8590a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9444a(String str) throws JSONException {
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
        a aVar = this.f8592c;
        if (aVar != null) {
            aVar.mo9447a(jSONObject.toString());
        }
    }

    /* renamed from: a */
    public void m9446a(HashMap map, String str, int i9, String str2, String str3, a aVar) {
        this.f8591b = m9442a(map);
        this.f8592c = aVar;
        new Thread(new RunnableC4117f(this, str, i9, str2, str3)).start();
    }
}
