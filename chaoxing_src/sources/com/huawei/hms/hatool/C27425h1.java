package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.umeng.analytics.pro.C30836f;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import me.C37737b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27425h1 implements InterfaceC27446o1 {

    /* renamed from: a */
    private List<C27407b1> f103244a;

    /* renamed from: b */
    private AbstractC27433k0 f103245b;

    /* renamed from: c */
    private AbstractC27457t0 f103246c;

    /* renamed from: d */
    private InterfaceC27446o1 f103247d;

    /* renamed from: e */
    private String f103248e = "";

    /* renamed from: f */
    private String f103249f;

    @Override // com.huawei.hms.hatool.InterfaceC27446o1
    /* renamed from: a */
    public JSONObject mo110133a() throws JSONException {
        String str;
        List<C27407b1> list = this.f103244a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f103245b == null || this.f103246c == null || this.f103247d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f103245b.mo110133a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectMo110133a = this.f103247d.mo110133a();
            jSONObjectMo110133a.put(C37737b.f139187u, this.f103246c.mo110133a());
            try {
                jSONObjectMo110133a.put("events_global_properties", new JSONObject(this.f103248e));
            } catch (JSONException unused) {
                jSONObjectMo110133a.put("events_global_properties", this.f103248e);
            }
            jSONObject2.put("events_common", jSONObjectMo110133a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C27407b1> it = this.f103244a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectMo110133a2 = it.next().mo110133a();
                if (jSONObjectMo110133a2 != null) {
                    jSONArray.put(jSONObjectMo110133a2);
                } else {
                    C27460v.m110478e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put(C30836f.f118372ax, jSONArray);
            try {
                String strM110335a = C27441n.m110335a(C27434k1.m110295a(jSONObject2.toString().getBytes("UTF-8")), this.f103249f);
                if (TextUtils.isEmpty(strM110335a)) {
                    C27460v.m110478e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put("event", strM110335a);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        C27460v.m110478e("hmsSdk", str);
        return null;
    }

    /* renamed from: a */
    public void m110246a(AbstractC27433k0 abstractC27433k0) {
        this.f103245b = abstractC27433k0;
    }

    public C27425h1(String str) {
        this.f103249f = str;
    }

    /* renamed from: a */
    public void m110247a(C27435l c27435l) {
        this.f103247d = c27435l;
    }

    /* renamed from: a */
    public void m110248a(AbstractC27457t0 abstractC27457t0) {
        this.f103246c = abstractC27457t0;
    }

    /* renamed from: a */
    public void m110249a(String str) {
        if (str != null) {
            this.f103248e = str;
        }
    }

    /* renamed from: a */
    public void m110250a(List<C27407b1> list) {
        this.f103244a = list;
    }
}
