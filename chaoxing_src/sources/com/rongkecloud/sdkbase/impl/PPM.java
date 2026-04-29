package com.rongkecloud.sdkbase.impl;

import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PPM extends PushMsg {
    public static final String TYPE = "PPM";
    public String content;
    public String sender;
    public long time;

    public static PPM parseNotifyMsg(JSONObject jSONObject) {
        PPM ppm = new PPM();
        ppm.time = PushMsg.getLong(jSONObject, "time");
        ppm.sender = PushMsg.getString(jSONObject, "srcname");
        ppm.content = PushMsg.getString(jSONObject, "content");
        return ppm;
    }

    @Override // com.rongkecloud.sdkbase.impl.PushMsg
    public String getJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", TYPE);
            jSONObject.put("srcname", this.sender);
            jSONObject.put("time", this.time);
            jSONObject.put("content", this.content);
        } catch (JSONException e11) {
            RKCloudLog.m121570w(TYPE, "getJson--parse error, info=" + e11.getMessage());
        }
        return jSONObject.toString();
    }

    @Override // com.rongkecloud.sdkbase.impl.PushMsg
    public String getType() {
        return TYPE;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TYPE);
        stringBuffer.append("[");
        stringBuffer.append("sender=");
        stringBuffer.append(this.sender);
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append(", ");
        stringBuffer.append("content=");
        stringBuffer.append(this.content);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
