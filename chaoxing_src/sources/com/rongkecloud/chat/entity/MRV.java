package com.rongkecloud.chat.entity;

import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MRV extends ChatPushMsg {
    public static final String TYPE = "MRV";
    public String msgSerialNum;

    public static MRV parseNotifyMsg(JSONObject jSONObject) {
        MRV mrv = new MRV();
        mrv.msgSerialNum = ChatPushMsg.getString(jSONObject, "id");
        mrv.f113874sl = ChatPushMsg.getSl(jSONObject);
        return mrv;
    }

    public String getJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.msgSerialNum);
            jSONObject.put("type", TYPE);
            return jSONObject.toString();
        } catch (JSONException e11) {
            RKCloudLog.m121570w(TYPE, "getJson--parse error, info=" + e11.getMessage());
            return "";
        }
    }

    @Override // com.rongkecloud.chat.entity.ChatPushMsg
    public String getType() {
        return TYPE;
    }
}
