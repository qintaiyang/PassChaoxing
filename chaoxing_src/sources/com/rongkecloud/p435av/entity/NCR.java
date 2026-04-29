package com.rongkecloud.p435av.entity;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NCR extends AVPushMsg {
    public static final String TYPE = "NCR";
    public String authName;
    public String authPwd;
    public String iceServer;
    public String rsTcpPort;
    public String rsTlsPort;
    public String rsWssPort;
    public String sdp;
    public String srcname = null;
    public String src = null;

    /* renamed from: rs */
    public String f113872rs = null;
    public String callId = null;
    public boolean isVideoCall = false;
    public long time = 0;
    public String destname = null;

    public static AVPushMsg parseNotifyMsg(JSONObject jSONObject) {
        NCR ncr = new NCR();
        ncr.srcname = AVPushMsg.getString(jSONObject, "srcname");
        ncr.src = AVPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        ncr.f113872rs = AVPushMsg.getString(jSONObject, "rs");
        ncr.callId = AVPushMsg.getString(jSONObject, "id");
        ncr.authName = AVPushMsg.getString(jSONObject, "authnm");
        ncr.iceServer = AVPushMsg.getString(jSONObject, "ice");
        ncr.authPwd = AVPushMsg.getString(jSONObject, "authpwd");
        ncr.isVideoCall = AVPushMsg.getInt(jSONObject, "isvideo") == 1;
        ncr.time = AVPushMsg.getLong(jSONObject, "time");
        ncr.rsTcpPort = AVPushMsg.getString(jSONObject, "tcp");
        ncr.rsTlsPort = AVPushMsg.getString(jSONObject, "tls");
        ncr.rsWssPort = AVPushMsg.getString(jSONObject, "wss");
        ncr.sdp = AVPushMsg.getString(jSONObject, "sdp");
        ncr.destname = AVPushMsg.getString(jSONObject, "dest");
        return ncr;
    }

    @Override // com.rongkecloud.p435av.entity.AVPushMsg
    public String getJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", TYPE);
            jSONObject.put("srcname", this.srcname);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SRC, this.src);
            jSONObject.put("rs", this.f113872rs);
            jSONObject.put("id", this.callId);
            jSONObject.put("isvideo", this.isVideoCall ? 1 : 0);
            jSONObject.put("time", this.time);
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
