package com.huawei.hms.hatool;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27467y0 extends AbstractC27457t0 {

    /* renamed from: f */
    String f103365f;

    /* renamed from: g */
    String f103366g;

    /* renamed from: h */
    private String f103367h;

    @Override // com.huawei.hms.hatool.InterfaceC27446o1
    /* renamed from: a */
    public JSONObject mo110133a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_rom_ver", this.f103367h);
        jSONObject.put("_emui_ver", this.f103348a);
        jSONObject.put("_model", Build.MODEL);
        jSONObject.put("_mcc", this.f103365f);
        jSONObject.put("_mnc", this.f103366g);
        jSONObject.put("_package_name", this.f103349b);
        jSONObject.put("_app_ver", this.f103350c);
        jSONObject.put("_lib_ver", "2.2.0.314");
        jSONObject.put("_channel", this.f103351d);
        jSONObject.put("_lib_name", "hianalytics");
        jSONObject.put("_oaid_tracking_flag", this.f103352e);
        return jSONObject;
    }

    /* renamed from: f */
    public void m110507f(String str) {
        this.f103365f = str;
    }

    /* renamed from: g */
    public void m110508g(String str) {
        this.f103366g = str;
    }

    /* renamed from: h */
    public void m110509h(String str) {
        this.f103367h = str;
    }
}
