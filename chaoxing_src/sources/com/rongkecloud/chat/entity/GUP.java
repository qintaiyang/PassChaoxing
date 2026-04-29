package com.rongkecloud.chat.entity;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GUP extends ChatPushMsg {
    public static final String TYPE = "GUP";
    public String groupId;

    public static GUP parseNotifyMsg(JSONObject jSONObject) {
        GUP gup = new GUP();
        String string = ChatPushMsg.getString(jSONObject, "group");
        gup.groupId = string;
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException("group id was null.");
        }
        gup.f113874sl = ChatPushMsg.getSl(jSONObject);
        return gup;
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
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
