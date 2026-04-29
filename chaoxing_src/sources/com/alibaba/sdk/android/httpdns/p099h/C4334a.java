package com.alibaba.sdk.android.httpdns.p099h;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4334a implements InterfaceC4316d {

    /* renamed from: a */
    public boolean f9175a = false;

    /* renamed from: a */
    public double f9171a = 1.0d;

    /* renamed from: a */
    public String f9173a = "";

    /* renamed from: a */
    public int f9172a = 50;

    /* renamed from: b */
    public int f9176b = 60;

    /* renamed from: c */
    public int f9177c = 4;

    /* renamed from: a */
    public JSONObject f9174a = null;

    /* renamed from: a */
    public static C4334a m11473a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4334a c4334a = new C4334a();
        if (jSONObject.has("enable")) {
            c4334a.f9175a = jSONObject.optBoolean("enable");
        }
        if (jSONObject.has("sample_ratio")) {
            c4334a.f9171a = jSONObject.optDouble("sample_ratio");
        }
        String strOptString = jSONObject.optString("endpoint");
        if (!TextUtils.isEmpty(strOptString)) {
            c4334a.f9173a = strOptString;
        }
        int iOptInt = jSONObject.optInt("batch_report_max_size", 50);
        c4334a.f9172a = iOptInt;
        if (iOptInt <= 0) {
            c4334a.f9172a = 50;
        }
        int iOptInt2 = jSONObject.optInt("batch_report_interval_time", 60);
        c4334a.f9176b = iOptInt2;
        if (iOptInt2 <= 0) {
            c4334a.f9176b = 60;
        }
        int iOptInt3 = jSONObject.optInt("max_reports_per_minute", 4);
        c4334a.f9177c = iOptInt3;
        if (iOptInt3 <= 0) {
            c4334a.f9177c = 4;
        }
        c4334a.f9174a = jSONObject;
        return c4334a;
    }

    /* renamed from: b */
    public boolean m11475b(C4334a c4334a) {
        JSONObject jSONObject;
        if (c4334a == null) {
            if (!this.f9175a) {
                return false;
            }
            this.f9175a = false;
            jSONObject = null;
        } else {
            if (m11474a(c4334a)) {
                return false;
            }
            this.f9175a = c4334a.f9175a;
            this.f9171a = c4334a.f9171a;
            this.f9173a = c4334a.f9173a;
            this.f9172a = c4334a.f9172a;
            this.f9176b = c4334a.f9176b;
            this.f9177c = c4334a.f9177c;
            jSONObject = c4334a.f9174a;
        }
        this.f9174a = jSONObject;
        return true;
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11371a(SharedPreferences.Editor editor) {
        JSONObject jSONObject = this.f9174a;
        if (jSONObject != null) {
            editor.putString("observable_config", jSONObject.toString());
        } else {
            editor.remove("observable_config");
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11372a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("observable_config", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4334a c4334aM11473a = m11473a(new JSONObject(string));
            this.f9175a = c4334aM11473a.f9175a;
            this.f9171a = c4334aM11473a.f9171a;
            this.f9173a = c4334aM11473a.f9173a;
            this.f9172a = c4334aM11473a.f9172a;
            this.f9176b = c4334aM11473a.f9176b;
            this.f9177c = c4334aM11473a.f9177c;
            this.f9174a = c4334aM11473a.f9174a;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    private boolean m11474a(C4334a c4334a) {
        return this.f9175a == c4334a.f9175a && this.f9171a == c4334a.f9171a && TextUtils.equals(this.f9173a, c4334a.f9173a) && this.f9172a == c4334a.f9172a && this.f9176b == c4334a.f9176b && this.f9177c == c4334a.f9177c;
    }
}
