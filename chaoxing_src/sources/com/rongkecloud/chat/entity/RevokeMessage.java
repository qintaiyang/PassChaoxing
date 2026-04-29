package com.rongkecloud.chat.entity;

import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RevokeMessage extends ChatPushMsg {
    public static final String TYPE = "MSR";
    private String mId;
    private String mRevokedId;
    private String mSrcName;
    private String mSrcUid;
    private long mTime;

    public static RevokeMessage parseNotifyMsg(JSONObject jSONObject) {
        RevokeMessage revokeMessage = new RevokeMessage();
        revokeMessage.mId = ChatPushMsg.getString(jSONObject, "id");
        revokeMessage.mRevokedId = ChatPushMsg.getString(jSONObject, "revokeid");
        revokeMessage.mSrcUid = ChatPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        revokeMessage.mSrcName = ChatPushMsg.getString(jSONObject, "srcname");
        revokeMessage.mTime = ChatPushMsg.getLong(jSONObject, "time");
        revokeMessage.f113874sl = ChatPushMsg.getSl(jSONObject);
        return revokeMessage;
    }

    public String getRevokeMsgId() {
        return this.mRevokedId;
    }

    @Override // com.rongkecloud.chat.entity.ChatPushMsg
    public String getType() {
        return TYPE;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TYPE);
        stringBuffer.append("[");
        stringBuffer.append("mId=");
        stringBuffer.append(this.mId);
        stringBuffer.append(", ");
        stringBuffer.append("mRevokedId=");
        stringBuffer.append(this.mRevokedId);
        stringBuffer.append(", ");
        stringBuffer.append("mSrcUid=");
        stringBuffer.append(this.mSrcUid);
        stringBuffer.append(", ");
        stringBuffer.append("mSrcName=");
        stringBuffer.append(this.mSrcName);
        stringBuffer.append(", ");
        stringBuffer.append("mTime=");
        stringBuffer.append(this.mTime);
        stringBuffer.append(", ");
        stringBuffer.append("TYPE=");
        stringBuffer.append(TYPE);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
