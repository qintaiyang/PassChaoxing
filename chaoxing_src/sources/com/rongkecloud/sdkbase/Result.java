package com.rongkecloud.sdkbase;

import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Result {
    private static final String ERROR_CODE = "errcode";
    public String arg0;
    public String arg1;
    public File file;
    private String jsonResult;
    public Object obj;
    public String requesterId;
    private int resultCode = -1;
    public int type;
    public HashMap<String, String> values;

    public String getJsonResult() {
        return this.jsonResult;
    }

    public int getResultCode() {
        if (this.resultCode < 0) {
            try {
                this.resultCode = new JSONObject(this.jsonResult).getInt("errcode");
            } catch (JSONException e11) {
                e11.printStackTrace();
                this.resultCode = RKCloudBaseApiResponseCode.SERVER_ERROR;
            }
        }
        return this.resultCode;
    }

    public int getType() {
        return this.type;
    }

    public void setJsonResult(String str) {
        this.jsonResult = str;
    }

    public void setResultCode(int i11) {
        this.resultCode = i11;
    }

    public Result(int i11) {
        this.type = i11;
    }
}
