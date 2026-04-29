package com.rongkecloud.chat.entity;

import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ODR extends ChatPushMsg {
    public static final String TYPE = "ODR";
    public String chatId;

    public static ODR parseNotifyMsg(JSONObject jSONObject) {
        ODR odr = new ODR();
        odr.chatId = ChatPushMsg.getString(jSONObject, ChatTableChatsProperty.CHAT_ID);
        odr.f113874sl = ChatPushMsg.getSl(jSONObject);
        return odr;
    }

    public String getJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.chatId);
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
