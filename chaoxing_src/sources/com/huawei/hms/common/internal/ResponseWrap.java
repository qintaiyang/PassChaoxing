package com.huawei.hms.common.internal;

import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.tencent.connect.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResponseWrap {

    /* renamed from: a */
    private String f102843a;

    /* renamed from: b */
    private ResponseHeader f102844b;

    public boolean fromJson(String str) {
        if (this.f102844b == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f102844b.setStatusCode(JsonUtil.getIntValue(jSONObject, "status_code"));
            this.f102844b.setErrorCode(JsonUtil.getIntValue(jSONObject, "error_code"));
            this.f102844b.setErrorReason(JsonUtil.getStringValue(jSONObject, "error_reason"));
            this.f102844b.setSrvName(JsonUtil.getStringValue(jSONObject, "srv_name"));
            this.f102844b.setApiName(JsonUtil.getStringValue(jSONObject, "api_name"));
            this.f102844b.setAppID(JsonUtil.getStringValue(jSONObject, "app_id"));
            this.f102844b.setPkgName(JsonUtil.getStringValue(jSONObject, Constants.PARAM_PKG_NAME));
            this.f102844b.setSessionId(JsonUtil.getStringValue(jSONObject, "session_id"));
            this.f102844b.setTransactionId(JsonUtil.getStringValue(jSONObject, CommonCode.MapKey.TRANSACTION_ID));
            this.f102844b.setResolution(JsonUtil.getStringValue(jSONObject, "resolution"));
            this.f102843a = JsonUtil.getStringValue(jSONObject, "body");
            return true;
        } catch (JSONException e11) {
            HMSLog.m112534e("ResponseWrap", "fromJson failed: " + e11.getMessage());
            return false;
        }
    }

    public String getBody() {
        if (TextUtils.isEmpty(this.f102843a)) {
            this.f102843a = new JSONObject().toString();
        }
        return this.f102843a;
    }

    public ResponseHeader getResponseHeader() {
        return this.f102844b;
    }

    public void setBody(String str) {
        this.f102843a = str;
    }

    public void setResponseHeader(ResponseHeader responseHeader) {
        this.f102844b = responseHeader;
    }

    public String toJson() {
        if (this.f102844b == null) {
            return "{}";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", this.f102844b.getStatusCode());
            jSONObject.put("error_code", this.f102844b.getErrorCode());
            jSONObject.put("error_reason", this.f102844b.getErrorReason());
            jSONObject.put("srv_name", this.f102844b.getSrvName());
            jSONObject.put("api_name", this.f102844b.getApiName());
            jSONObject.put("app_id", this.f102844b.getAppID());
            jSONObject.put(Constants.PARAM_PKG_NAME, this.f102844b.getPkgName());
            jSONObject.put(CommonCode.MapKey.TRANSACTION_ID, this.f102844b.getTransactionId());
            jSONObject.put("resolution", this.f102844b.getResolution());
            String sessionId = this.f102844b.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                jSONObject.put("session_id", sessionId);
            }
            if (!TextUtils.isEmpty(this.f102843a)) {
                jSONObject.put("body", this.f102843a);
            }
        } catch (JSONException e11) {
            HMSLog.m112534e("ResponseWrap", "toJson failed: " + e11.getMessage());
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "ResponseWrap{body='" + this.f102843a + "', responseHeader=" + this.f102844b + '}';
    }

    public ResponseWrap(ResponseHeader responseHeader) {
        this.f102844b = responseHeader;
    }
}
