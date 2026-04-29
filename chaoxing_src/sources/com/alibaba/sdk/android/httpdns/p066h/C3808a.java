package com.alibaba.sdk.android.httpdns.p066h;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3808a implements InterfaceC3790d {

    /* renamed from: a */
    public boolean f7448a = false;

    /* renamed from: a */
    public double f7444a = 1.0d;

    /* renamed from: a */
    public String f7446a = "";

    /* renamed from: a */
    public int f7445a = 50;

    /* renamed from: b */
    public int f7449b = 60;

    /* renamed from: c */
    public int f7450c = 4;

    /* renamed from: a */
    public JSONObject f7447a = null;

    /* renamed from: a */
    public static C3808a m8191a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C3808a c3808a = new C3808a();
        if (jSONObject.has("enable")) {
            c3808a.f7448a = jSONObject.optBoolean("enable");
        }
        if (jSONObject.has("sample_ratio")) {
            c3808a.f7444a = jSONObject.optDouble("sample_ratio");
        }
        String strOptString = jSONObject.optString("endpoint");
        if (!TextUtils.isEmpty(strOptString)) {
            c3808a.f7446a = strOptString;
        }
        int iOptInt = jSONObject.optInt("batch_report_max_size", 50);
        c3808a.f7445a = iOptInt;
        if (iOptInt <= 0) {
            c3808a.f7445a = 50;
        }
        int iOptInt2 = jSONObject.optInt("batch_report_interval_time", 60);
        c3808a.f7449b = iOptInt2;
        if (iOptInt2 <= 0) {
            c3808a.f7449b = 60;
        }
        int iOptInt3 = jSONObject.optInt("max_reports_per_minute", 4);
        c3808a.f7450c = iOptInt3;
        if (iOptInt3 <= 0) {
            c3808a.f7450c = 4;
        }
        c3808a.f7447a = jSONObject;
        return c3808a;
    }

    /* renamed from: b */
    public boolean m8193b(C3808a c3808a) {
        JSONObject jSONObject;
        if (c3808a == null) {
            if (!this.f7448a) {
                return false;
            }
            this.f7448a = false;
            jSONObject = null;
        } else {
            if (m8192a(c3808a)) {
                return false;
            }
            this.f7448a = c3808a.f7448a;
            this.f7444a = c3808a.f7444a;
            this.f7446a = c3808a.f7446a;
            this.f7445a = c3808a.f7445a;
            this.f7449b = c3808a.f7449b;
            this.f7450c = c3808a.f7450c;
            jSONObject = c3808a.f7447a;
        }
        this.f7447a = jSONObject;
        return true;
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8089a(SharedPreferences.Editor editor) {
        JSONObject jSONObject = this.f7447a;
        if (jSONObject != null) {
            editor.putString("observable_config", jSONObject.toString());
        } else {
            editor.remove("observable_config");
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8090a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("observable_config", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C3808a c3808aM8191a = m8191a(new JSONObject(string));
            this.f7448a = c3808aM8191a.f7448a;
            this.f7444a = c3808aM8191a.f7444a;
            this.f7446a = c3808aM8191a.f7446a;
            this.f7445a = c3808aM8191a.f7445a;
            this.f7449b = c3808aM8191a.f7449b;
            this.f7450c = c3808aM8191a.f7450c;
            this.f7447a = c3808aM8191a.f7447a;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    private boolean m8192a(C3808a c3808a) {
        return this.f7448a == c3808a.f7448a && this.f7444a == c3808a.f7444a && TextUtils.equals(this.f7446a, c3808a.f7446a) && this.f7445a == c3808a.f7445a && this.f7449b == c3808a.f7449b && this.f7450c == c3808a.f7450c;
    }
}
