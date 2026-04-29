package com.rongkecloud.chat.entity;

import org.json.JSONObject;
import p693js.C35197k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TRG extends ChatPushMsg {
    public static final String TYPE = "TRG";
    public String groupCreater;
    public String groupId;
    public String msgSerialNum;
    public String sender;
    public long time;

    public static TRG parseNotifyMsg(JSONObject jSONObject) {
        TRG trg = new TRG();
        trg.groupId = ChatPushMsg.getString(jSONObject, C35197k.f132975C);
        trg.groupCreater = ChatPushMsg.getString(jSONObject, "owner");
        trg.time = ChatPushMsg.getLong(jSONObject, "time");
        trg.sender = ChatPushMsg.getString(jSONObject, "srcname");
        trg.f113874sl = ChatPushMsg.getSl(jSONObject);
        return trg;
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
        stringBuffer.append("groupCreater=");
        stringBuffer.append(this.groupCreater);
        stringBuffer.append(", ");
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append(", ");
        stringBuffer.append("sender=");
        stringBuffer.append(this.sender);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
