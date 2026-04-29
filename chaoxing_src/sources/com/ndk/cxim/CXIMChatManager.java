package com.ndk.cxim;

import com.ndk.cxim.CXIMDefines;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p753lz.InterfaceC37575a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMChatManager implements Serializable {
    private static final List<InterfaceC37575a> delegates = new CopyOnWriteArrayList();
    private long chatManagerObj;

    private native long CreateChatManagerObj(CXIMClient client);

    private native boolean DeleteConversationByIdObj(long obj, String conversationId, boolean isDeleteMessages);

    private native void DownloadFullImgForMessageObj(long obj, CXIMMessage message);

    private native void DownloadThumbnailImgForMessageObj(long obj, CXIMMessage message);

    private native ArrayList<CXIMConversation> GetAllConversationObj(long obj);

    private native CXIMConversation GetConversationByIdAndTypeObj(long obj, String conversationId, int conversationType, boolean isCreate);

    private native boolean InsertMessagesToDbForChatterObj(long obj, ArrayList<CXIMMessage> messages, String chatter);

    private native boolean ResendMessageObj(long obj, CXIMMessage message);

    private native boolean SendMessageObj(long obj, CXIMMessage message);

    private native boolean SendReadAckForMessages(long obj, ArrayList<CXIMMessage> messages);

    public void DidReadAllConversations() {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63509K5();
        }
    }

    public void DidReceiveCmdMessage(CXIMMessage message) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63511L2(message);
        }
    }

    public void DidReceiveHasReadResponse(CXIMMessage message) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63542p2(message);
        }
    }

    public void DidRecvOfflineMessages(ArrayList<CXIMMessage> messages) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63518S3(messages);
        }
    }

    public void DownloadMessageAttachmentState(CXIMMessage message, boolean isSuccess) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63516R7(message, isSuccess);
        }
    }

    public void MessageAttachmentProgress(CXIMMessage message, float progress) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63521W2(message, progress);
        }
    }

    public void RecvMessage(CXIMMessage message) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63506H5(message);
        }
    }

    public void SendMessageState(long messagePtr, int state) {
        CXIMMessage cXIMMessage = new CXIMMessage(false);
        cXIMMessage.setMessagePtr(messagePtr);
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63524Y2(cXIMMessage, state);
        }
    }

    public void UploadMessageAttachmentState(CXIMMessage message, boolean isSuccess) {
        Iterator<InterfaceC37575a> it = delegates.iterator();
        while (it.hasNext()) {
            it.next().mo63545q5(message, isSuccess);
        }
    }

    public void addDelegate(InterfaceC37575a delegate) {
        delegates.add(delegate);
    }

    public boolean deleteConversationById(String conversatonId, boolean isDeleteMessages) {
        return DeleteConversationByIdObj(this.chatManagerObj, conversatonId, isDeleteMessages);
    }

    public void downloadFullImgForMessage(CXIMMessage message) {
        DownloadFullImgForMessageObj(this.chatManagerObj, message);
    }

    public void downloadThumbnailImgForMessage(CXIMMessage message) {
        DownloadThumbnailImgForMessageObj(this.chatManagerObj, message);
    }

    public ArrayList<CXIMConversation> getAllConversation() {
        return GetAllConversationObj(this.chatManagerObj);
    }

    public CXIMConversation getConversationByIdAndType(String conversationId, CXIMDefines.CXIMConversationType conversationType, boolean isCreate) {
        return GetConversationByIdAndTypeObj(this.chatManagerObj, conversationId, (conversationType != CXIMDefines.CXIMConversationType.CT_SINGLE && conversationType == CXIMDefines.CXIMConversationType.CT_GROUP) ? 1 : 0, isCreate);
    }

    public boolean insertMessagesToDbForChatter(ArrayList<CXIMMessage> messages, String chatter) {
        return InsertMessagesToDbForChatterObj(this.chatManagerObj, messages, chatter);
    }

    public boolean reSendMessage(CXIMMessage message) {
        return ResendMessageObj(this.chatManagerObj, message);
    }

    public void removeDelegate(InterfaceC37575a delegate) {
        delegates.remove(delegate);
    }

    public boolean sendMessage(CXIMMessage message) {
        return SendMessageObj(this.chatManagerObj, message);
    }

    public boolean sendReadAckForMessages(ArrayList<CXIMMessage> messages) {
        return SendReadAckForMessages(this.chatManagerObj, messages);
    }

    public CXIMChatManager(CXIMClient client) {
        this.chatManagerObj = CreateChatManagerObj(client);
    }
}
