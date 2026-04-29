package com.meizu.cloud.pushsdk.platform.message;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class BasicPushStatus implements Serializable {
    public static final String SUCCESS_CODE = "200";
    public static final String TAG = "BasicPushStatus";
    public String code;
    public String message;

    public BasicPushStatus() {
    }

    public abstract void parseValueData(JSONObject jSONObject) throws JSONException;

    public BasicPushStatus(String str) {
        JSONObject jSONObject = parse(str);
        if (jSONObject == null || !SUCCESS_CODE.equals(this.code) || jSONObject.isNull("value")) {
            return;
        }
        try {
            parseValueData(jSONObject.getJSONObject("value"));
        } catch (JSONException e11) {
            DebugLogger.m115483e(TAG, "parse value data error " + e11.getMessage() + " json " + str);
        }
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public JSONObject parse(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e11) {
                e = e11;
            }
            try {
                if (!jSONObject.isNull("code")) {
                    setCode(jSONObject.getString("code"));
                }
                if (!jSONObject.isNull("message")) {
                    setMessage(jSONObject.getString("message"));
                }
                return jSONObject;
            } catch (JSONException e12) {
                e = e12;
                jSONObject2 = jSONObject;
                DebugLogger.m115483e(TAG, "covert json error " + e.getMessage());
                return jSONObject2;
            }
        }
        return jSONObject2;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        return "BasicPushStatus{code='" + this.code + "', message='" + this.message + "'}";
    }
}
