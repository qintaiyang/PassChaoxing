package com.rongkecloud.chat.entity;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MMS extends ChatPushMsg {
    public static final String TYPE = "MMS";
    public String content;
    public String dest;
    public int duration;
    public String extension;
    public long fileId;
    public String fileName;
    public long fileSize;
    public int imgHeight;
    public int imgWidth;
    public String msgSerialNum;
    public String msgSummary;
    public String msgType;
    public String sender;
    String senderUid;
    public long thumbFileId;
    public long time;

    public static MMS parseNotifyMsg(JSONObject jSONObject) {
        MMS mms = new MMS();
        mms.msgSerialNum = ChatPushMsg.getString(jSONObject, "id");
        mms.senderUid = ChatPushMsg.getString(jSONObject, MapBundleKey.MapObjKey.OBJ_SRC);
        mms.time = ChatPushMsg.getLong(jSONObject, "time");
        mms.sender = ChatPushMsg.getString(jSONObject, "srcname");
        mms.extension = ChatPushMsg.getString(jSONObject, SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        mms.dest = ChatPushMsg.getString(jSONObject, "dest");
        mms.f113874sl = ChatPushMsg.getSl(jSONObject);
        mms.msgSummary = ChatPushMsg.getString(jSONObject, "msgsum");
        String upperCase = ChatPushMsg.getString(jSONObject, "mime").toUpperCase();
        mms.msgType = upperCase;
        if ("TEXT".equals(upperCase)) {
            mms.content = ChatPushMsg.getString(jSONObject, "text");
            return mms;
        }
        if ("IMAGE".equals(mms.msgType)) {
            mms.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            mms.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            mms.fileName = ChatPushMsg.getString(jSONObject, "filename");
            mms.imgWidth = ChatPushMsg.getInt(jSONObject, "width");
            mms.imgHeight = ChatPushMsg.getInt(jSONObject, "height");
            return mms;
        }
        if ("AUDIO".equals(mms.msgType)) {
            mms.duration = ChatPushMsg.getInt(jSONObject, "duration");
            mms.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            mms.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            mms.fileName = ChatPushMsg.getString(jSONObject, "filename");
            return mms;
        }
        if ("VIDEO".equals(mms.msgType)) {
            mms.duration = ChatPushMsg.getInt(jSONObject, "duration");
            mms.fileId = ChatPushMsg.getLong(jSONObject, "fid");
            mms.fileSize = ChatPushMsg.getLong(jSONObject, "size");
            mms.fileName = ChatPushMsg.getString(jSONObject, "filename");
            mms.thumbFileId = ChatPushMsg.getLong(jSONObject, "ftid");
            return mms;
        }
        if (!"FILE".equals(mms.msgType)) {
            if ("CUSTOM".equals(mms.msgType)) {
                mms.content = ChatPushMsg.getString(jSONObject, "text");
            }
            return mms;
        }
        mms.fileId = ChatPushMsg.getLong(jSONObject, "fid");
        mms.fileSize = ChatPushMsg.getLong(jSONObject, "size");
        mms.fileName = ChatPushMsg.getString(jSONObject, "filename");
        return mms;
    }

    @Override // com.rongkecloud.chat.entity.ChatPushMsg
    public String getType() {
        return TYPE;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TYPE);
        stringBuffer.append("[");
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
