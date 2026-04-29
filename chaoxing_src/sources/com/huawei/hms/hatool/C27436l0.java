package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27436l0 {

    /* renamed from: a */
    private String f103284a;

    /* renamed from: b */
    private String f103285b;

    /* renamed from: c */
    private String f103286c;

    /* renamed from: d */
    private List<C27407b1> f103287d;

    /* renamed from: e */
    private String f103288e;

    /* renamed from: a */
    private String m110302a(String str, String str2) {
        String str3;
        String strM110113f = AbstractC27404a1.m110113f(str, str2);
        if (TextUtils.isEmpty(strM110113f)) {
            C27460v.m110469a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", strM110113f);
    }

    /* renamed from: c */
    private JSONArray m110305c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C27407b1> it = this.f103287d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().m110140d());
            } catch (JSONException unused) {
                C27460v.m110474c("hmsSdk", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    /* renamed from: d */
    private C27425h1 m110306d() {
        return C27432k.m110279a(this.f103287d, this.f103284a, this.f103285b, this.f103288e, this.f103286c);
    }

    /* renamed from: a */
    public void m110307a() {
        String strM110302a = m110302a(this.f103284a, this.f103285b);
        if (TextUtils.isEmpty(strM110302a) && !"preins".equals(this.f103285b)) {
            C27460v.m110478e("hmsSdk", "collectUrl is empty");
            return;
        }
        if (!"_hms_config_tag".equals(this.f103284a) && !"_openness_config_tag".equals(this.f103284a)) {
            m110304b();
        }
        C27425h1 c27425h1M110306d = m110306d();
        if (c27425h1M110306d == null) {
            C27406b0.m110131c().m110132a(new C27413d1(this.f103287d, this.f103284a, this.f103288e, this.f103285b));
            return;
        }
        byte[] bArrM110303a = m110303a(c27425h1M110306d);
        if (bArrM110303a.length == 0) {
            C27460v.m110478e("hmsSdk", "request body is empty");
        } else {
            C27406b0.m110130b().m110132a(new C27417f(bArrM110303a, strM110302a, this.f103284a, this.f103285b, this.f103288e, this.f103287d));
        }
    }

    public C27436l0(String str, String str2, String str3, List<C27407b1> list, String str4) {
        this.f103284a = str;
        this.f103285b = str2;
        this.f103286c = str3;
        this.f103287d = list;
        this.f103288e = str4;
    }

    /* renamed from: a */
    private byte[] m110303a(C27425h1 c27425h1) {
        String str;
        try {
            JSONObject jSONObjectMo110133a = c27425h1.mo110133a();
            if (jSONObjectMo110133a != null) {
                return C27434k1.m110295a(jSONObjectMo110133a.toString().getBytes("UTF-8"));
            }
            C27460v.m110478e("hmsSdk", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            C27460v.m110478e("hmsSdk", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            C27460v.m110478e("hmsSdk", str);
            return new byte[0];
        }
    }

    /* renamed from: b */
    private void m110304b() {
        if (C27409c0.m110148a(AbstractC27451q0.m110400i(), "backup_event", 5242880)) {
            C27460v.m110476d("hmsSdk", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray jSONArrayM110305c = m110305c();
        String strM110343a = AbstractC27443n1.m110343a(this.f103284a, this.f103285b, this.f103288e);
        C27460v.m110474c("hmsSdk", "Update data cached into backup,spKey: " + strM110343a);
        C27411d.m110163b(AbstractC27451q0.m110400i(), "backup_event", strM110343a, jSONArrayM110305c.toString());
    }
}
