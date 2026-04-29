package com.rongkecloud.p435av.entity;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RMC extends AVPushMsg {
    public static final String TYPE = "RMC";
    public String callId = null;
    public String srcname = null;
    public String src = null;
    public long time = 0;
    public boolean isVideoCall = false;

    public static AVPushMsg parseNotifyMsg(JSONObject jSONObject) {
        RMC rmc = new RMC();
        rmc.callId = AVPushMsg.getString(jSONObject, "id");
        rmc.src = AVPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        rmc.srcname = AVPushMsg.getString(jSONObject, "srcname");
        rmc.time = AVPushMsg.getLong(jSONObject, "time");
        boolean z11 = false;
        if (jSONObject.has("isvideo") && AVPushMsg.getInt(jSONObject, "isvideo") == 1) {
            z11 = true;
        }
        rmc.isVideoCall = z11;
        return rmc;
    }

    @Override // com.rongkecloud.p435av.entity.AVPushMsg
    public String getJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", TYPE);
            jSONObject.put("srcname", this.srcname);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SRC, this.src);
            jSONObject.put("id", this.callId);
            jSONObject.put("time", this.time);
            jSONObject.put("isvideo", this.isVideoCall ? 1 : 0);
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
