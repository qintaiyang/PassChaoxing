package com.baidu.lbsapi.auth;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.lbsapi.auth.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4642e {

    /* renamed from: a */
    private Context f10317a;

    /* renamed from: b */
    private HashMap f10318b = null;

    /* renamed from: c */
    private a f10319c = null;

    /* renamed from: com.baidu.lbsapi.auth.e$a */
    public interface a {
        /* renamed from: a */
        void mo12728a(Object obj);
    }

    /* renamed from: a */
    private HashMap m12723a(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    public C4642e(Context context) {
        this.f10317a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12725a(String str) {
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
        a aVar = this.f10319c;
        if (aVar != null) {
            aVar.mo12728a(jSONObject.toString());
        }
    }

    /* renamed from: a */
    public void m12727a(HashMap map, String str, int i11, String str2, String str3, a aVar) {
        this.f10318b = m12723a(map);
        this.f10319c = aVar;
        new Thread(new RunnableC4643f(this, str, i11, str2, str3)).start();
    }
}
