package com.rongkecloud.p435av.entity;

import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ASR extends AVPushMsg {
    public static final String TYPE = "ASR";
    public String callId = null;
    public String srcname = null;
    public long time = 0;
    public String destname = null;

    public static AVPushMsg parseNotifyMsg(JSONObject jSONObject) {
        ASR asr = new ASR();
        asr.callId = AVPushMsg.getString(jSONObject, "id");
        asr.srcname = AVPushMsg.getString(jSONObject, "srcname");
        asr.time = AVPushMsg.getLong(jSONObject, "time");
        asr.destname = AVPushMsg.getString(jSONObject, "dest");
        return asr;
    }

    @Override // com.rongkecloud.p435av.entity.AVPushMsg
    public String getJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", TYPE);
            jSONObject.put("srcname", this.srcname);
            jSONObject.put("id", this.callId);
            jSONObject.put("time", this.time);
            jSONObject.put("dest", this.destname);
            return jSONObject.toString();
        } catch (JSONException e11) {
            RKCloudLog.m121570w(TYPE, "getJson--parse error, info=" + e11.getMessage());
            return "";
        }
    }

    @Override // com.rongkecloud.p435av.entity.AVPushMsg
    public String getType() {
        return TYPE;
    }
}
