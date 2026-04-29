package com.chaoxing.fanya.common.model;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class BaseGearBean implements Serializable {
    private static final long serialVersionUID = -7655597572876751972L;

    /* renamed from: id */
    public String f23564id;
    protected String jsonData;

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public String appendUrlParms() {
        return "";
    }

    public String getId() {
        return this.f23564id;
    }

    public JSONObject getJsonData() {
        try {
            return new JSONObject(this.jsonData);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public void setId(String pId) {
        this.f23564id = pId;
    }

    public void setJsonData(JSONObject jsonData) {
        setJsonData(jsonData.toString());
    }

    public String toString() {
        return this.jsonData;
    }

    public void parseJsonData() {
    }
}
