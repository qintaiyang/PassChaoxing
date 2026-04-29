package com.rongkecloud.chat.entity;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LMG extends ChatPushMsg {
    public static final String TYPE = "LMG";
    public String groupId = null;
    public int groupUserCount = 0;
    String opeUser = null;
    public String leaver = null;
    public long time = 0;
    public int leaveType = -1;

    public static LMG parseNotifyMsg(JSONObject jSONObject) {
        LMG lmg = new LMG();
        lmg.groupId = ChatPushMsg.getString(jSONObject, "group");
        lmg.groupUserCount = ChatPushMsg.getInt(jSONObject, "total");
        lmg.opeUser = ChatPushMsg.getString(jSONObject, "srcname");
        lmg.leaver = ChatPushMsg.getString(jSONObject, "leave");
        lmg.leaveType = ChatPushMsg.getInt(jSONObject, "ltype");
        lmg.time = ChatPushMsg.getLong(jSONObject, "time");
        lmg.f113874sl = ChatPushMsg.getSl(jSONObject);
        if (TextUtils.isEmpty(lmg.groupId)) {
            throw new IllegalArgumentException("group id was null.");
        }
        return lmg;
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
        stringBuffer.append("groupUserCount=");
        stringBuffer.append(this.groupUserCount);
        stringBuffer.append(", ");
        stringBuffer.append("opeUser=");
        stringBuffer.append(this.opeUser);
        stringBuffer.append(", ");
        stringBuffer.append("leaver=");
        stringBuffer.append(this.leaver);
        stringBuffer.append(", ");
        stringBuffer.append("leaveType=");
        stringBuffer.append(this.leaveType);
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
