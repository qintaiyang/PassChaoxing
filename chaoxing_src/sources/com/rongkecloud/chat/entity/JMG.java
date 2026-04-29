package com.rongkecloud.chat.entity;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class JMG extends ChatPushMsg {
    public static final String TYPE = "JMG";
    public String groupId = null;
    public int groupUserCount = 0;
    public String inviter = null;
    public String invitees = null;
    public long time = 0;

    public static JMG parseNotifyMsg(JSONObject jSONObject) throws JSONException {
        JMG jmg = new JMG();
        jmg.groupId = jSONObject.getString("group");
        jmg.groupUserCount = jSONObject.optInt("total", 0);
        jmg.inviter = ChatPushMsg.getString(jSONObject, "srcname");
        jmg.invitees = ChatPushMsg.getString(jSONObject, "join");
        jmg.time = ChatPushMsg.getLong(jSONObject, "time");
        jmg.f113874sl = ChatPushMsg.getLong(jSONObject, "sl");
        if (TextUtils.isEmpty(jmg.groupId)) {
            throw new IllegalArgumentException("group id was null.");
        }
        return jmg;
    }

    @Override // com.rongkecloud.chat.entity.ChatPushMsg
    public String getType() {
        return TYPE;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TYPE);
        stringBuffer.append("[");
        stringBuffer.append("groupId=");
        stringBuffer.append(this.groupId);
        stringBuffer.append(", ");
        stringBuffer.append("gourpUserCount=");
        stringBuffer.append(this.groupUserCount);
        stringBuffer.append(", ");
        stringBuffer.append("inviter=");
        stringBuffer.append(this.inviter);
        stringBuffer.append(", ");
        stringBuffer.append("invitees=");
        stringBuffer.append(this.invitees);
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
