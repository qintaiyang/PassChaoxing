package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27403a0 implements InterfaceRunnableC27420g {

    /* renamed from: a */
    private Context f103176a = AbstractC27451q0.m110400i();

    /* renamed from: b */
    private String f103177b;

    /* renamed from: c */
    private JSONObject f103178c;

    /* renamed from: d */
    private String f103179d;

    /* renamed from: e */
    private String f103180e;

    /* renamed from: f */
    private String f103181f;

    /* renamed from: g */
    private String f103182g;

    /* renamed from: h */
    private Boolean f103183h;

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        C27460v.m110474c("hmsSdk", "Begin to run EventRecordTask...");
        int iM110398h = AbstractC27451q0.m110398h();
        int iM110118k = AbstractC27404a1.m110118k(this.f103179d, this.f103180e);
        if (C27409c0.m110148a(this.f103176a, "stat_v2_1", iM110398h * 1048576)) {
            C27460v.m110474c("hmsSdk", "stat sp file reach max limited size, discard new event");
            C27414e.m110166a().m110173a("", "alltype");
            return;
        }
        C27407b1 c27407b1 = new C27407b1();
        c27407b1.m110137b(this.f103177b);
        c27407b1.m110134a(this.f103178c.toString());
        c27407b1.m110141d(this.f103180e);
        c27407b1.m110139c(this.f103181f);
        c27407b1.m110143f(this.f103182g);
        Boolean bool = this.f103183h;
        c27407b1.m110142e(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject jSONObjectM110140d = c27407b1.m110140d();
            String strM110342a = AbstractC27443n1.m110342a(this.f103179d, this.f103180e);
            String strM110158a = C27411d.m110158a(this.f103176a, "stat_v2_1", strM110342a, "");
            try {
                jSONArray = !TextUtils.isEmpty(strM110158a) ? new JSONArray(strM110158a) : new JSONArray();
            } catch (JSONException unused) {
                C27460v.m110476d("hmsSdk", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectM110140d);
            C27411d.m110163b(this.f103176a, "stat_v2_1", strM110342a, jSONArray.toString());
            if (jSONArray.toString().length() > iM110118k * 1024) {
                C27414e.m110166a().m110173a(this.f103179d, this.f103180e);
            }
        } catch (JSONException unused2) {
            C27460v.m110478e("hmsSdk", "eventRecord toJson error! The record failed.");
        }
    }

    public C27403a0(String str, JSONObject jSONObject, String str2, String str3, long j11) {
        this.f103177b = str;
        this.f103178c = jSONObject;
        this.f103179d = str2;
        this.f103180e = str3;
        this.f103181f = String.valueOf(j11);
        if (AbstractC27468z.m110518i(str2, "oper")) {
            C27448p0 c27448p0M110506a = C27466y.m110504a().m110506a(str2, j11);
            this.f103182g = c27448p0M110506a.m110369a();
            this.f103183h = Boolean.valueOf(c27448p0M110506a.m110371b());
        }
    }
}
