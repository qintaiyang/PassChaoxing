package com.hyphenate.chat.adapter;

import com.hyphenate.chat.adapter.message.EMAMessage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAConversation extends EMABase {
    public static final int EMAConversationType_CHAT = 0;
    public static final int EMAConversationType_CHATROOM = 2;
    public static final int EMAConversationType_GROUPCHAT = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMAConversationType {
        CHAT,
        GROUPCHAT,
        CHATROOM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMASearchDirection {
        UP,
        DOWN
    }

    public EMAConversation(EMAConversation eMAConversation) {
        nativeInit(eMAConversation);
    }

    public boolean _removeMessage(String str) {
        return nativeRemoveMessage(str);
    }

    public int messagesCount() {
        return nativeMessagesCount();
    }

    public native boolean nativeAppendMessage(EMAMessage eMAMessage);

    public native boolean nativeClearAllMessages();

    public native void nativeClearCachedMessages();

    public native String nativeConversationId();

    public native int nativeConversationType();

    public native String nativeExtField();

    public native void nativeFinalize();

    public native long nativeGetPinnedTime();

    public native void nativeInit();

    public native void nativeInit(EMAConversation eMAConversation);

    public native boolean nativeInsertMessage(EMAMessage eMAMessage);

    public native boolean nativeIsPinned();

    public native boolean nativeIsThread();

    public native EMAMessage nativeLatestMessage();

    public native EMAMessage nativeLatestMessageFromOthers();

    public native EMAMessage nativeLoadMessage(String str);

    public native List<EMAMessage> nativeLoadMoreMessages(String str, int i11, int i12);

    public native boolean nativeMarkAllMessagesAsRead(boolean z11);

    public native boolean nativeMarkMessageAsRead(String str, boolean z11);

    public native long nativeMarkTypes();

    public native int nativeMessagesCount();

    public native int nativeMessagesCountWithTime(long j11, long j12);

    public native List<EMAMessage> nativePinnedMessages();

    public native int nativeRemindType();

    public native boolean nativeRemoveMessage(long j11, long j12);

    public native boolean nativeRemoveMessage(EMAMessage eMAMessage);

    public native boolean nativeRemoveMessage(String str);

    public native List<EMAMessage> nativeSearchCustomMessages(String str, long j11, int i11, String str2, int i12);

    public native List<EMAMessage> nativeSearchMessages(int i11, long j11, int i12, String str, int i13);

    public native List<EMAMessage> nativeSearchMessages(long j11, int i11, int i12);

    public native List<EMAMessage> nativeSearchMessages(long j11, long j12, int i11);

    public native List<EMAMessage> nativeSearchMessages(String str, long j11, int i11, String str2, int i12);

    public native List<EMAMessage> nativeSearchMessages(String str, long j11, int i11, String str2, int i12, int i13);

    public native boolean nativeSetExtField(String str);

    public native void nativeSetIsThread(boolean z11);

    public native void nativeSetPin(boolean z11);

    public native int nativeUnreadMessagesCount();

    public native boolean nativeUpdateMessage(EMAMessage eMAMessage);

    public List<EMAMessage> searchMessages(long j11, int i11, EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(j11, i11, eMASearchDirection.ordinal());
    }

    public boolean _removeMessage(long j11, long j12) {
        return nativeRemoveMessage(j11, j12);
    }

    public int messagesCount(long j11, long j12) {
        return nativeMessagesCountWithTime(j11, j12);
    }

    public List<EMAMessage> searchMessages(int i11, long j11, int i12, String str, EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(i11, j11, i12, str, eMASearchDirection.ordinal());
    }

    public EMAConversation() {
        nativeInit();
    }

    public EMAConversationType _getType() {
        int iNativeConversationType = nativeConversationType();
        if (iNativeConversationType == 0) {
            return EMAConversationType.CHAT;
        }
        if (iNativeConversationType == 1) {
            return EMAConversationType.GROUPCHAT;
        }
        if (iNativeConversationType == 2) {
            return EMAConversationType.CHATROOM;
        }
        return EMAConversationType.CHAT;
    }

    public boolean _setExtField(String str) {
        return nativeSetExtField(str);
    }

    public boolean appendMessage(EMAMessage eMAMessage) {
        return nativeInsertMessage(eMAMessage);
    }

    public boolean clearAllMessages() {
        return nativeClearAllMessages();
    }

    public String conversationId() {
        return nativeConversationId();
    }

    public String extField() {
        return nativeExtField();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public long getPinnedTime() {
        return nativeGetPinnedTime();
    }

    public boolean insertMessage(EMAMessage eMAMessage) {
        return nativeInsertMessage(eMAMessage);
    }

    public boolean isChatThread() {
        return nativeIsThread();
    }

    public boolean isPinned() {
        return nativeIsPinned();
    }

    public EMAMessage latestMessage() {
        return nativeLatestMessage();
    }

    public EMAMessage latestMessageFromOthers() {
        return nativeLatestMessageFromOthers();
    }

    public EMAMessage loadMessage(String str) {
        return nativeLoadMessage(str);
    }

    public List<EMAMessage> loadMoreMessages(String str, int i11, EMASearchDirection eMASearchDirection) {
        return nativeLoadMoreMessages(str, i11, eMASearchDirection.ordinal());
    }

    public boolean markAllMessagesAsRead(boolean z11) {
        return nativeMarkAllMessagesAsRead(z11);
    }

    public boolean markMessageAsRead(String str, boolean z11) {
        return nativeMarkMessageAsRead(str, z11);
    }

    public long marks() {
        return nativeMarkTypes();
    }

    public List<EMAMessage> pinnedMessages() {
        return nativePinnedMessages();
    }

    public int remindType() {
        return nativeRemindType();
    }

    public boolean removeMessage(EMAMessage eMAMessage) {
        return nativeRemoveMessage(eMAMessage);
    }

    public List<EMAMessage> searchCustomMessages(String str, long j11, int i11, String str2, EMASearchDirection eMASearchDirection) {
        return nativeSearchCustomMessages(str, j11, i11, str2, eMASearchDirection.ordinal());
    }

    public List<EMAMessage> searchMessages(String str, long j11, int i11, String str2, EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(str, j11, i11, str2, eMASearchDirection.ordinal());
    }

    public void setIsThread(boolean z11) {
        nativeSetIsThread(z11);
    }

    public void setPin(boolean z11) {
        nativeSetPin(z11);
    }

    public int unreadMessagesCount() {
        return nativeUnreadMessagesCount();
    }

    public boolean updateMessage(EMAMessage eMAMessage) {
        return nativeUpdateMessage(eMAMessage);
    }

    public List<EMAMessage> searchMessages(String str, long j11, int i11, String str2, int i12, int i13) {
        return nativeSearchMessages(str, j11, i11, str2, i12, i13);
    }

    public List<EMAMessage> searchMessages(long j11, long j12, int i11) {
        return nativeSearchMessages(j11, j12, i11);
    }
}
