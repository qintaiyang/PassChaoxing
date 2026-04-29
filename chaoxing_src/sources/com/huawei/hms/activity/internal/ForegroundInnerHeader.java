package com.huawei.hms.activity.internal;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ForegroundInnerHeader {

    /* renamed from: a */
    private int f102556a;

    /* renamed from: b */
    private String f102557b;

    /* renamed from: c */
    private String f102558c;

    public void fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f102556a = JsonUtil.getIntValue(jSONObject, "apkVersion");
            this.f102557b = JsonUtil.getStringValue(jSONObject, "action");
            this.f102558c = JsonUtil.getStringValue(jSONObject, "responseCallbackKey");
        } catch (JSONException e11) {
            HMSLog.m112534e("ForegroundInnerHeader", "fromJson failed: " + e11.getMessage());
        }
    }

    public String getAction() {
        return this.f102557b;
    }

    public int getApkVersion() {
        return this.f102556a;
    }

    public String getResponseCallbackKey() {
        return this.f102558c;
    }

    public void setAction(String str) {
        this.f102557b = str;
    }

    public void setApkVersion(int i11) {
        this.f102556a = i11;
    }

    public void setResponseCallbackKey(String str) {
        this.f102558c = str;
    }

    public String toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("apkVersion", this.f102556a);
            jSONObject.put("action", this.f102557b);
            jSONObject.put("responseCallbackKey", this.f102558c);
        } catch (JSONException e11) {
            HMSLog.m112534e("ForegroundInnerHeader", "ForegroundInnerHeader toJson failed: " + e11.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "apkVersion:" + this.f102556a + ", action:" + this.f102557b + ", responseCallbackKey:" + this.f102558c;
    }
}
