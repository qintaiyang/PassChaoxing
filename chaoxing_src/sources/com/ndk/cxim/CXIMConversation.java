package com.ndk.cxim;

import com.ndk.cxim.CXIMDefines;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMConversation implements Serializable {
    private long conversationObj;

    private native String GetChatterJni(long obj);

    private native String GetConversationExtJni(long obj, String key);

    private native int GetConversationTypeJni(long obj);

    private native CXIMMessage GetLatestMessageJni(long obj);

    private native int GetUnreadMessagesCountJni(long obj);

    private native ArrayList<CXIMMessage> LoadAllMessagesJni(long obj);

    private native ArrayList<CXIMMessage> LoadMoreMessaegsWithMsgIdJni(long obj, String startMsgId, int count);

    private native ArrayList<CXIMMessage> LoadMoreMessagesWithTimeJni(long obj, long Timestamp, int count);

    private native boolean MarkAllMessageAsReadJni(long obj, boolean isRead);

    private native boolean MarkMessageAsReadJni(long obj, String MsgId, boolean isRead);

    private native boolean RemoveAllMessagesJni(long obj);

    private native int RemoveMessageByMidsJni(long obj, ArrayList<String> messageIds);

    private native boolean RemoveMessageJni(long obj, CXIMMessage message);

    private native void SetChatterJni(long obj, String chatter);

    private native void SetConversationExtJni(long obj, String key, String value);

    public String getChatter() throws CXIMException {
        String strGetChatterJni = GetChatterJni(this.conversationObj);
        if (strGetChatterJni != null) {
            return strGetChatterJni;
        }
        throw new CXIMException("conversation obj isNULL");
    }

    public CXIMDefines.CXIMConversationType getConverSationType() throws CXIMException {
        int iGetConversationTypeJni = GetConversationTypeJni(this.conversationObj);
        if (iGetConversationTypeJni != -1) {
            return iGetConversationTypeJni == 0 ? CXIMDefines.CXIMConversationType.CT_SINGLE : CXIMDefines.CXIMConversationType.CT_GROUP;
        }
        throw new CXIMException("conversation obj isNULL");
    }

    public String getConversationExt() {
        return GetConversationExtJni(this.conversationObj, "conversationExt");
    }

    public CXIMMessage getLatestMessage() {
        return GetLatestMessageJni(this.conversationObj);
    }

    public int getUnreadMessagesCount() {
        return GetUnreadMessagesCountJni(this.conversationObj);
    }

    public ArrayList<CXIMMessage> loadAllMessages() {
        return LoadAllMessagesJni(this.conversationObj);
    }

    public ArrayList<CXIMMessage> loadMoreMessaegsWithMsgId(String startMsgId, int count) {
        return LoadMoreMessaegsWithMsgIdJni(this.conversationObj, startMsgId, count);
    }

    public ArrayList<CXIMMessage> loadMoreMessagesWithTime(long Timestamp, int count) {
        return LoadMoreMessagesWithTimeJni(this.conversationObj, Timestamp, count);
    }

    public boolean markAllMessageAsRead(boolean isRead) {
        return MarkAllMessageAsReadJni(this.conversationObj, isRead);
    }

    public boolean markMessageAsRead(String MsgId, boolean isRead) {
        return MarkMessageAsReadJni(this.conversationObj, MsgId, isRead);
    }

    public boolean removeAllMessages() {
        return RemoveAllMessagesJni(this.conversationObj);
    }

    public boolean removeMessage(CXIMMessage message) {
        return RemoveMessageJni(this.conversationObj, message);
    }

    public int removeMessageByMids(ArrayList<String> messageIds) {
        return RemoveMessageByMidsJni(this.conversationObj, messageIds);
    }

    public void setChatter(String chatter) {
        SetChatterJni(this.conversationObj, chatter);
    }

    public void setConversationExt(String ext) {
        SetConversationExtJni(this.conversationObj, "conversationExt", ext);
    }
}
