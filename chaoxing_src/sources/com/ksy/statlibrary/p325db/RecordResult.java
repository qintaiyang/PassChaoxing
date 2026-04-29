package com.ksy.statlibrary.p325db;

import android.util.Log;
import com.ksy.statlibrary.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RecordResult {
    private static final String TAG = "RecordResult";
    public StringBuffer idBuffer = new StringBuffer();
    private JSONArray jsonArray = new JSONArray();
    private JSONObject headerJson = null;
    private String uniqname = null;

    public String getRecordValue() {
        if (this.headerJson == null) {
            Log.e(Constants.LOG_TAG, "RecordResult should put header first");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", this.headerJson);
            jSONObject.putOpt("body", this.jsonArray);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    public String getUniqname() {
        return this.uniqname;
    }

    public void putHeader(JSONObject jSONObject) {
        this.headerJson = jSONObject;
    }

    public void putJson(String str) {
        try {
            this.jsonArray.put(new JSONObject(str));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void release() {
        if (this.idBuffer != null) {
            this.idBuffer = null;
        }
    }

    public void setUniqname(String str) {
        this.uniqname = str;
    }
}
