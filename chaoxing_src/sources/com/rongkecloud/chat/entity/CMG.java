package com.rongkecloud.chat.entity;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CMG extends ChatPushMsg {
    public static final String TYPE = "CMG";
    public String groupDescription;
    public String groupId;
    public String groupName;
    public int groupUserCounts;
    public int remindStatus = -1;
    public String sender;
    public long time;

    public static CMG parseNotifyMsg(JSONObject jSONObject) {
        CMG cmg = new CMG();
        cmg.groupId = ChatPushMsg.getString(jSONObject, "group");
        cmg.groupName = ChatPushMsg.getString(jSONObject, "gname");
        cmg.groupUserCounts = ChatPushMsg.getInt(jSONObject, "total");
        cmg.time = ChatPushMsg.getLong(jSONObject, "time");
        cmg.sender = ChatPushMsg.getString(jSONObject, "srcname");
        cmg.groupDescription = ChatPushMsg.getString(jSONObject, "descri");
        cmg.remindStatus = ChatPushMsg.getInt(jSONObject, "mask");
        cmg.f113874sl = ChatPushMsg.getSl(jSONObject);
        return cmg;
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
        stringBuffer.append("groupName=");
        stringBuffer.append(this.groupName);
        stringBuffer.append(", ");
        stringBuffer.append("groupUserCounts=");
        stringBuffer.append(this.groupUserCounts);
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append(", ");
        stringBuffer.append("sender=");
        stringBuffer.append(this.sender);
        stringBuffer.append(", ");
        stringBuffer.append("groupDescription=");
        stringBuffer.append(this.groupDescription);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
