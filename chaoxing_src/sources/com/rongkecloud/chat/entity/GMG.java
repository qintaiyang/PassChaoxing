package com.rongkecloud.chat.entity;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GMG extends ChatPushMsg {
    public static final String TYPE = "GMG";
    public String atUser;
    public String content;
    public int duration;
    public String extension;
    public long fileId;
    public String fileName;
    public long fileSize;
    public String groupId;
    public int imgHeight;
    public int imgWidth;
    public String msgSerialNum;
    public String msgSummary;
    public String msgType;
    public String sender;
    String senderUid;
    public long thumbFileId;
    public long time;

    public static GMG parseNotifyMsg(JSONObject jSONObject) {
        GMG gmg = new GMG();
        gmg.groupId = ChatPushMsg.getString(jSONObject, "group");
        gmg.msgSerialNum = ChatPushMsg.getString(jSONObject, "id");
        gmg.senderUid = ChatPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        gmg.time = ChatPushMsg.getLong(jSONObject, "time");
        gmg.sender = ChatPushMsg.getString(jSONObject, "srcname");
        gmg.extension = ChatPushMsg.getString(jSONObject, SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        gmg.f113874sl = ChatPushMsg.getSl(jSONObject);
        gmg.msgSummary = ChatPushMsg.getString(jSONObject, "msgsum");
        String upperCase = ChatPushMsg.getString(jSONObject, "mime").toUpperCase();
        gmg.msgType = upperCase;
        if ("TEXT".equals(upperCase)) {
            gmg.content = ChatPushMsg.getString(jSONObject, "text");
            gmg.atUser = ChatPushMsg.getString(jSONObject, "remind");
        } else if ("IMAGE".equals(gmg.msgType)) {
            gmg.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            gmg.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            gmg.fileName = ChatPushMsg.getString(jSONObject, "filename");
            gmg.imgWidth = ChatPushMsg.getInt(jSONObject, "width");
            gmg.imgHeight = ChatPushMsg.getInt(jSONObject, "height");
        } else if ("AUDIO".equals(gmg.msgType)) {
            gmg.duration = ChatPushMsg.getInt(jSONObject, "duration");
            gmg.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            gmg.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            gmg.fileName = ChatPushMsg.getString(jSONObject, "filename");
        } else if ("VIDEO".equals(gmg.msgType)) {
            gmg.duration = ChatPushMsg.getInt(jSONObject, "duration");
            gmg.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            gmg.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            gmg.fileName = ChatPushMsg.getString(jSONObject, "filename");
            gmg.thumbFileId = ChatPushMsg.getLong(jSONObject, "ftid");
        } else if ("FILE".equals(gmg.msgType)) {
            gmg.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            gmg.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            gmg.fileName = ChatPushMsg.getString(jSONObject, "filename");
        } else if ("CUSTOM".equals(gmg.msgType)) {
            gmg.content = ChatPushMsg.getString(jSONObject, "text");
        }
        if (TextUtils.isEmpty(gmg.groupId)) {
            throw new IllegalArgumentException("group id was null.");
        }
        return gmg;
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
        stringBuffer.append("msgSerialNum=");
        stringBuffer.append(this.msgSerialNum);
        stringBuffer.append(", ");
        stringBuffer.append("sender=");
        stringBuffer.append(this.sender);
        stringBuffer.append(", ");
        stringBuffer.append("time=");
        stringBuffer.append(this.time);
        stringBuffer.append(", ");
        stringBuffer.append("msgType=");
        stringBuffer.append(this.msgType);
        stringBuffer.append(", ");
        stringBuffer.append("extension=");
        stringBuffer.append(this.extension);
        stringBuffer.append(", ");
        stringBuffer.append("content=");
        stringBuffer.append(this.content);
        stringBuffer.append(", ");
        stringBuffer.append("fileId=");
        stringBuffer.append(this.fileId);
        stringBuffer.append(", ");
        stringBuffer.append("thumbFileId=");
        stringBuffer.append(this.thumbFileId);
        stringBuffer.append(", ");
        stringBuffer.append("fileSize=");
        stringBuffer.append(this.fileSize);
        stringBuffer.append(", ");
        stringBuffer.append("fileName=");
        stringBuffer.append(this.fileName);
        stringBuffer.append(", ");
        stringBuffer.append("duration=");
        stringBuffer.append(this.duration);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
