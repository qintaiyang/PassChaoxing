package com.rongkecloud.android.http;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Result {
    private static final String ERROR_CODE = "errcode";
    private static final String ERROR_MSG = "errmsg";
    private Map<String, Object> extraData;
    private int httpCode;
    private JSONObject innerObj;
    private String jsonResult;
    private String requesterId;
    private int resultCode;
    private int type;

    public String getErrMsg() {
        if (this.innerObj == null && TextUtils.isEmpty(this.jsonResult)) {
            return "无法连接网络，请检查您的数据网络连接";
        }
        try {
            if (this.innerObj == null) {
                this.innerObj = new JSONObject(this.jsonResult);
            }
            return this.innerObj.optString(ERROR_MSG, "");
        } catch (Exception e11) {
            e11.printStackTrace();
            this.resultCode = 1;
            return "";
        }
    }

    public Map<String, Object> getExtraData() {
        return this.extraData;
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    public JSONObject getJsonResult() {
        if (this.innerObj == null) {
            try {
                this.innerObj = new JSONObject(this.jsonResult);
            } catch (JSONException e11) {
                e11.printStackTrace();
                this.innerObj = null;
            }
        }
        return this.innerObj;
    }

    public String getRequesterId() {
        return this.requesterId;
    }

    public int getResultCode() {
        if (this.resultCode < 0) {
            try {
                if (this.innerObj == null) {
                    this.innerObj = new JSONObject(this.jsonResult);
                }
                this.resultCode = this.innerObj.getInt("errcode");
            } catch (Exception e11) {
                e11.printStackTrace();
                this.resultCode = 1;
            }
        }
        return this.resultCode;
    }

    public int getType() {
        return this.type;
    }

    public void setHttpCode(int i11) {
        this.httpCode = i11;
    }

    public void setJsonResult(String str) {
        this.jsonResult = str;
    }

    public void setResultCode(int i11) {
        this.resultCode = i11;
    }

    public Result(Map<String, Object> map, int i11, String str) {
        new HashMap();
        this.resultCode = -1;
        this.httpCode = -1;
        this.extraData = map;
        this.type = i11;
        this.requesterId = str;
    }
}
