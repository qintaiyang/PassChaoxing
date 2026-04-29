package com.ndk.cxim;

import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMMessage implements Serializable {
    private long messageObj;

    public CXIMMessage() {
        this.messageObj = CreateMessageObj();
    }

    private native void AddBodyObj(long messageObj, CXIMMessageBody messagebody);

    private native long CreateMessageObj();

    private native void FreeMessageObj(long messageObj);

    private native Object GetAttributeObj(long messageObj, String key);

    private native int GetConversationTypeObj(long messageObj);

    private native CXIMMessageBody[] GetMessageBodysObj(long messageObj);

    private native String GetMessageIdObj(long messageObj, boolean islocal);

    private native boolean GetMessageIsReadObj(long messageObj);

    private native int GetMessageStateObj(long messageObj);

    private native long GetMessageTimestampObj(long messageObj);

    private native int GetMessageTypeObj(long messageObj);

    private native String GetRecvIdObj(long messageObj);

    private native String GetSendUidObj(long messageObj);

    private native void SetAttributeObj(long messageObj, String key, Object value, boolean isJsonStr);

    private native void SetConversationTypeObj(long messageObj, int conversationType);

    private native void SetMessageTypeObj(long messageObj, int messageType);

    private native void SetRecvUidObj(long messageObj, String strRecvUid);

    public void setAttribute(String str, boolean z11) {
        SetAttributeObj(this.messageObj, str, Integer.valueOf(z11 ? 1 : 0), false);
    }

    public void addBody(CXIMMessageBody messageBody) {
        AddBodyObj(this.messageObj, messageBody);
    }

    public void free() {
        FreeMessageObj(this.messageObj);
    }

    public boolean getBooleanAttribute(String key) throws CXIMException {
        Object objGetAttributeObj = GetAttributeObj(this.messageObj, key);
        if (objGetAttributeObj == null) {
            throw new CXIMException("attribute " + key + " not found");
        }
        if (objGetAttributeObj instanceof Integer) {
            return ((Integer) objGetAttributeObj).intValue() == 1;
        }
        if (objGetAttributeObj instanceof Long) {
            return ((int) ((Long) objGetAttributeObj).longValue()) == 1;
        }
        throw new CXIMException("Value of attribute " + key + " to boolean fail");
    }

    public CXIMDefines.CXIMConversationType getConversationTYpe() {
        int iGetConversationTypeObj = GetConversationTypeObj(this.messageObj);
        CXIMDefines.CXIMConversationType cXIMConversationType = CXIMDefines.CXIMConversationType.CT_SINGLE;
        if (iGetConversationTypeObj != 0) {
            if (iGetConversationTypeObj == 1) {
                return CXIMDefines.CXIMConversationType.CT_GROUP;
            }
            if (iGetConversationTypeObj == 2) {
                return CXIMDefines.CXIMConversationType.CT_CHATROOM;
            }
        }
        return cXIMConversationType;
    }

    public int getIntAttribute(String key) throws CXIMException {
        Object objGetAttributeObj = GetAttributeObj(this.messageObj, key);
        if (objGetAttributeObj == null) {
            throw new CXIMException("attribute " + key + " not found");
        }
        if (objGetAttributeObj instanceof Integer) {
            return ((Integer) objGetAttributeObj).intValue();
        }
        if (objGetAttributeObj instanceof Long) {
            Long l11 = (Long) objGetAttributeObj;
            if (l11.longValue() <= 2147483647L && l11.longValue() >= -2147483648L) {
                return (int) l11.longValue();
            }
        }
        throw new CXIMException("Value of attribute " + key + " to int fail");
    }

    public JSONObject getJSONObjectAttribute(String key) throws CXIMException {
        Object objGetAttributeObj = GetAttributeObj(this.messageObj, key);
        if (objGetAttributeObj == null) {
            throw new CXIMException("attribute " + key + " not found");
        }
        if (objGetAttributeObj instanceof String) {
            try {
                return new JSONObject((String) objGetAttributeObj);
            } catch (JSONException unused) {
                return null;
            }
        }
        throw new CXIMException("attribute " + key + " not JSONObject type");
    }

    public long getLongAttribute(String key) throws CXIMException {
        Object objGetAttributeObj = GetAttributeObj(this.messageObj, key);
        if (objGetAttributeObj == null) {
            throw new CXIMException("attribute " + objGetAttributeObj + " not found");
        }
        if (objGetAttributeObj instanceof Integer) {
            return ((Integer) objGetAttributeObj).intValue();
        }
        if (objGetAttributeObj instanceof Long) {
            return ((Long) objGetAttributeObj).longValue();
        }
        throw new CXIMException("Value of attribute " + objGetAttributeObj + " to long fail");
    }

    public CXIMMessageBody[] getMessageBodys() {
        return GetMessageBodysObj(this.messageObj);
    }

    public String getMessageId() {
        return GetMessageIdObj(this.messageObj, false);
    }

    public boolean getMessageIsRead() {
        return GetMessageIsReadObj(this.messageObj);
    }

    public String getMessageLocalId() {
        return GetMessageIdObj(this.messageObj, true);
    }

    public CXIMDefines.SendMessageState getMessageState() {
        int iGetMessageStateObj = GetMessageStateObj(this.messageObj);
        CXIMDefines.SendMessageState sendMessageState = CXIMDefines.SendMessageState.SENDMESSAGESTATE_SUCCESS;
        if (iGetMessageStateObj == 0) {
            return CXIMDefines.SendMessageState.SENDMESSAGESTATE_SENDING;
        }
        if (iGetMessageStateObj != 1) {
            if (iGetMessageStateObj == 2) {
                return CXIMDefines.SendMessageState.SENDMESSAGESTATE_FAILED;
            }
            if (iGetMessageStateObj == 3) {
                return CXIMDefines.SendMessageState.SENDMESSAGESTATE_READACK;
            }
            if (iGetMessageStateObj == 4) {
                return CXIMDefines.SendMessageState.SENDMESSAGESTATE_NOSEND;
            }
            if (iGetMessageStateObj == 5) {
                return CXIMDefines.SendMessageState.SENDMESSAGESTATE_NOSEND_READACK;
            }
        }
        return sendMessageState;
    }

    public long getMessageTimestamp() {
        return GetMessageTimestampObj(this.messageObj);
    }

    public CXIMDefines.CXMessagetype getMessageType() {
        int iGetMessageTypeObj = GetMessageTypeObj(this.messageObj);
        CXIMDefines.CXMessagetype cXMessagetype = CXIMDefines.CXMessagetype.MT_Chat;
        if (iGetMessageTypeObj != 0) {
            if (iGetMessageTypeObj == 1) {
                return CXIMDefines.CXMessagetype.MT_Notify;
            }
            if (iGetMessageTypeObj == 2) {
                return CXIMDefines.CXMessagetype.MT_cmd;
            }
            if (iGetMessageTypeObj == 3) {
                return CXIMDefines.CXMessagetype.MT_receipt;
            }
            if (iGetMessageTypeObj == 4) {
                return CXIMDefines.CXMessagetype.MT_groupOperate;
            }
            if (iGetMessageTypeObj == 5) {
                return CXIMDefines.CXMessagetype.MT_userabout;
            }
        }
        return cXMessagetype;
    }

    public String getSendUid() {
        return GetSendUidObj(this.messageObj);
    }

    public String getStringAttribute(String key) throws CXIMException {
        Object objGetAttributeObj = GetAttributeObj(this.messageObj, key);
        if (objGetAttributeObj != null) {
            return (String) objGetAttributeObj;
        }
        throw new CXIMException("attribute " + key + " not found");
    }

    public void setAttribute(String key, int value) {
        SetAttributeObj(this.messageObj, key, Integer.valueOf(value), false);
    }

    public void setConversationType(CXIMDefines.CXIMConversationType conversationType) {
        SetConversationTypeObj(this.messageObj, conversationType == CXIMDefines.CXIMConversationType.CT_SINGLE ? 0 : conversationType == CXIMDefines.CXIMConversationType.CT_GROUP ? 1 : 2);
    }

    public void setMessagePtr(long objPtr) {
        this.messageObj = objPtr;
    }

    public void setMessageType(CXIMDefines.CXMessagetype messageType) {
        SetMessageTypeObj(this.messageObj, messageType.ordinal());
    }

    public void setRecvUid(String strRecvUid) {
        SetRecvUidObj(this.messageObj, strRecvUid);
    }

    public CXIMMessage(boolean bl2) {
        if (bl2) {
            this.messageObj = CreateMessageObj();
        }
    }

    public String getConversationChatter() {
        CXIMDefines.SendMessageState messageState = getMessageState();
        if (messageState != CXIMDefines.SendMessageState.SENDMESSAGESTATE_NOSEND && messageState != CXIMDefines.SendMessageState.SENDMESSAGESTATE_NOSEND_READACK) {
            return GetRecvIdObj(this.messageObj);
        }
        if (getConversationTYpe() != CXIMDefines.CXIMConversationType.CT_SINGLE) {
            return GetRecvIdObj(this.messageObj);
        }
        return getSendUid();
    }

    public void setAttribute(String key, long value) {
        SetAttributeObj(this.messageObj, key, Long.valueOf(value), false);
    }

    public void setAttribute(String key, String value) {
        SetAttributeObj(this.messageObj, key, value, false);
    }

    public void setAttribute(String key, JSONArray value) {
        SetAttributeObj(this.messageObj, key, value.toString(), true);
    }

    public void setAttribute(String key, JSONObject value) {
        SetAttributeObj(this.messageObj, key, value.toString(), true);
    }
}
