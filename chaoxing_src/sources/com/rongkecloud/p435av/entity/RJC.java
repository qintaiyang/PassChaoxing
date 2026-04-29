package com.rongkecloud.p435av.entity;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RJC extends AVPushMsg {
    public static final String CAUSE_IN_CALL = "2";
    public static final String CAUSE_OTHER = "255";
    public static final String CAUSE_REJECT = "1";
    public static final String TYPE = "RJC";
    public int cause;
    public String callId = null;
    public String srcname = null;
    public String src = null;
    public long time = 0;
    public String destname = null;

    public static AVPushMsg parseNotifyMsg(JSONObject jSONObject) {
        RJC rjc = new RJC();
        rjc.callId = AVPushMsg.getString(jSONObject, "id");
        rjc.src = AVPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        rjc.srcname = AVPushMsg.getString(jSONObject, "srcname");
        rjc.time = AVPushMsg.getLong(jSONObject, "time");
        rjc.cause = AVPushMsg.getInt(jSONObject, "cause");
        rjc.destname = AVPushMsg.getString(jSONObject, "dest");
        return rjc;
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
            jSONObject.put("cause", this.cause);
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
