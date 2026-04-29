package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessageBody;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAChatManager extends EMABase {
    private Set<EMAChatManagerListener> listeners = new HashSet();

    public EMAChatManager() {
    }

    public EMCursorResult<EMAMessage> fetchHistoryMessages(String str, int i11, int i12, String str2, EMAConversation.EMASearchDirection eMASearchDirection, EMAError eMAError) {
        return nativeFetchHistoryMessages(str, i11, i12, str2, eMASearchDirection.ordinal(), eMAError);
    }

    public EMAMessage getMessage(String str) {
        return nativeGetMessage(str);
    }

    public native void nativeAddConversationMark(List<String> list, int i11, EMAError eMAError);

    public native void nativeAddListener(EMAChatManagerListener eMAChatManagerListener);

    public native void nativeAsyncDeleteAllMsgsAndConversations(boolean z11, EMAError eMAError);

    public native void nativeClearListeners();

    public native EMAConversation nativeConversationWithType(String str, int i11, boolean z11, boolean z12);

    public native EMAError nativeDeleteConversationFromServer(String str, int i11, boolean z11);

    public native EMAError nativeDeleteRoamMsgFromServerById(String str, int i11, List<String> list);

    public native EMAError nativeDeleteRoamMsgFromServerByTime(String str, int i11, long j11);

    public native List<EMAMessage> nativeDownloadCombineMessages(EMAMessage eMAMessage, EMAError eMAError);

    public native void nativeDownloadMessageAttachments(EMAMessage eMAMessage);

    public native void nativeDownloadMessageThumbnail(EMAMessage eMAMessage);

    public native List<EMAConversation> nativeFetchConversationsFromServer(EMAError eMAError);

    public native EMCursorResult<EMAConversation> nativeFetchConversationsFromServerWithCursor(int i11, String str, EMAError eMAError);

    public native List<EMAConversation> nativeFetchConversationsFromServerWithPage(EMAError eMAError, int i11, int i12);

    public native EMCursorResult<EMAGroupReadAck> nativeFetchGroupReadAcks(String str, String str2, EMAError eMAError, int i11, String str3);

    public native EMCursorResult<EMAMessage> nativeFetchHistoryMessages(String str, int i11, int i12, String str2, int i13, EMAError eMAError);

    public native EMCursorResult<EMAMessage> nativeFetchHistoryMessagesByOption(String str, int i11, int i12, String str2, EMAFetchMessageOption eMAFetchMessageOption, EMAError eMAError);

    public native EMCursorResult<EMAConversation> nativeFetchPinnedConversationsFromServer(int i11, String str, EMAError eMAError);

    public native List<List<String>> nativeFetchSupportLanguages(EMAError eMAError);

    public native List<EMAConversation> nativeGetAllConversationsBySort();

    public native List<EMAConversation> nativeGetConversations();

    public native EMCursorResult<EMAConversation> nativeGetConversationsFromServerWithCursor(String str, EMAConversationFilter eMAConversationFilter, EMAError eMAError);

    public native EMAEncryptProviderInterface nativeGetEncryptProvider(boolean z11);

    public native EMAMessage nativeGetMessage(String str);

    public native EMAMessage nativeGetMessageByHandler(long j11);

    public native List<EMAMessage> nativeGetPinnedMessagesFromServer(String str, EMAError eMAError);

    public native void nativeInit(EMAChatManager eMAChatManager);

    public native List<EMAConversation> nativeLoadAllConversationsFromDB();

    public native List<EMAConversation> nativeLoadConversationsWithFilter(EMACustomConversationFilter eMACustomConversationFilter, boolean z11);

    public native void nativeMarkAllConversationsAsRead(EMAError eMAError);

    public native EMAMessage nativeModifyMessage(String str, EMAMessageBody eMAMessageBody, EMAError eMAError);

    public native void nativePinConversation(String str, boolean z11, EMAError eMAError);

    public native void nativePinMessage(String str, boolean z11, EMAError eMAError);

    public native void nativeRecallMessage(EMAMessage eMAMessage, String str, EMAError eMAError);

    public native void nativeReleaseConversationsCache();

    public native void nativeRemoveConversation(String str, boolean z11, boolean z12);

    public native void nativeRemoveConversationMark(List<String> list, int i11, EMAError eMAError);

    public native void nativeRemoveListener(EMAChatManagerListener eMAChatManagerListener);

    public native boolean nativeRemoveMessagesBeforeTimestamp(long j11);

    public native void nativeReportMessage(String str, String str2, String str3, EMAError eMAError);

    public native void nativeResendMessage(EMAMessage eMAMessage);

    public native List<EMAMessage> nativeSearchMessages(int i11, long j11, int i12, String str, int i13);

    public native List<EMAMessage> nativeSearchMessages(String str, long j11, int i11, String str2, int i12);

    public native List<EMAMessage> nativeSearchMessages(String str, long j11, int i11, String str2, int i12, int i13);

    public native void nativeSendMessage(EMAMessage eMAMessage);

    public native void nativeSendReadAckForConversation(String str, EMAError eMAError);

    public native void nativeSendReadAckForGroupMessage(EMAMessage eMAMessage, String str);

    public native void nativeSendReadAckForMessage(EMAMessage eMAMessage);

    public native void nativeSetEncryptProvider(EMAEncryptProviderInterface eMAEncryptProviderInterface);

    public native EMAMessage nativeTranslateMessage(EMAMessage eMAMessage, List<String> list, EMAError eMAError);

    public native boolean nativeUpdateParticipant(String str, String str2);

    public native void nativeUploadLog();

    public List<EMAMessage> searchMessages(int i11, long j11, int i12, String str, EMAConversation.EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(i11, j11, i12, str, eMASearchDirection.ordinal());
    }

    public void addListener(EMAChatManagerListener eMAChatManagerListener) {
        this.listeners.add(eMAChatManagerListener);
        nativeAddListener(eMAChatManagerListener);
    }

    public void clearListeners() {
        this.listeners.clear();
        nativeClearListeners();
    }

    public EMCursorResult<EMAMessage> fetchHistoryMessages(String str, int i11, int i12, String str2, EMAFetchMessageOption eMAFetchMessageOption, EMAError eMAError) {
        return nativeFetchHistoryMessagesByOption(str, i11, i12, str2, eMAFetchMessageOption, eMAError);
    }

    public EMAMessage getMessage(long j11) {
        return nativeGetMessageByHandler(j11);
    }

    public void removeListener(EMAChatManagerListener eMAChatManagerListener) {
        this.listeners.remove(eMAChatManagerListener);
        nativeRemoveListener(eMAChatManagerListener);
    }

    public List<EMAMessage> searchMessages(String str, long j11, int i11, String str2, EMAConversation.EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(str, j11, i11, str2, eMASearchDirection.ordinal());
    }

    public EMAChatManager(EMAChatManager eMAChatManager) {
        nativeInit(eMAChatManager);
    }

    public void addConversationMark(List<String> list, int i11, EMAError eMAError) {
        nativeAddConversationMark(list, i11, eMAError);
    }

    public void asyncDeleteAllMsgsAndConversations(boolean z11, EMAError eMAError) {
        nativeAsyncDeleteAllMsgsAndConversations(z11, eMAError);
    }

    public void cleanConversationsMemoryCache() {
        nativeReleaseConversationsCache();
    }

    public EMAConversation conversationWithType(String str, EMAConversation.EMAConversationType eMAConversationType, boolean z11, boolean z12) {
        return nativeConversationWithType(str, eMAConversationType.ordinal(), z11, z12);
    }

    public EMAError deleteConversationFromServer(String str, EMAConversation.EMAConversationType eMAConversationType, boolean z11) {
        return nativeDeleteConversationFromServer(str, eMAConversationType.ordinal(), z11);
    }

    public EMAError deleteRoamMsgFromServerById(String str, EMConversation.EMConversationType eMConversationType, List<String> list) {
        return nativeDeleteRoamMsgFromServerById(str, eMConversationType.ordinal(), list);
    }

    public EMAError deleteRoamMsgFromServerByTime(String str, EMConversation.EMConversationType eMConversationType, long j11) {
        return nativeDeleteRoamMsgFromServerByTime(str, eMConversationType.ordinal(), j11);
    }

    public List<EMAMessage> downloadCombineMessages(EMAMessage eMAMessage, EMAError eMAError) {
        return nativeDownloadCombineMessages(eMAMessage, eMAError);
    }

    public void downloadMessageAttachments(EMAMessage eMAMessage) {
        nativeDownloadMessageAttachments(eMAMessage);
    }

    public void downloadMessageThumbnail(EMAMessage eMAMessage) {
        nativeDownloadMessageThumbnail(eMAMessage);
    }

    public List<EMAConversation> fetchConversationsFromServer(EMAError eMAError) {
        return nativeFetchConversationsFromServer(eMAError);
    }

    public EMCursorResult<EMAConversation> fetchConversationsFromServerWithCursor(int i11, String str, EMAError eMAError) {
        return nativeFetchConversationsFromServerWithCursor(i11, str, eMAError);
    }

    public List<EMAConversation> fetchConversationsFromServerWithPage(EMAError eMAError, int i11, int i12) {
        return nativeFetchConversationsFromServerWithPage(eMAError, i11, i12);
    }

    public EMCursorResult<EMAGroupReadAck> fetchGroupReadAcks(String str, String str2, EMAError eMAError, int i11, String str3) {
        return nativeFetchGroupReadAcks(str, str2, eMAError, i11, str3);
    }

    public EMCursorResult<EMAConversation> fetchPinnedConversationsFromServer(int i11, String str, EMAError eMAError) {
        return nativeFetchPinnedConversationsFromServer(i11, str, eMAError);
    }

    public List<List<String>> fetchSupportLanguages(EMAError eMAError) {
        return nativeFetchSupportLanguages(eMAError);
    }

    public List<EMAConversation> getAllConversationsBySort() {
        return nativeGetAllConversationsBySort();
    }

    public List<EMAConversation> getConversations() {
        return nativeGetConversations();
    }

    public EMCursorResult<EMAConversation> getConversationsFromServerWithCursor(String str, EMAConversationFilter eMAConversationFilter, EMAError eMAError) {
        return nativeGetConversationsFromServerWithCursor(str, eMAConversationFilter, eMAError);
    }

    public EMAEncryptProviderInterface getEncryptProvider(boolean z11) {
        return nativeGetEncryptProvider(z11);
    }

    public List<EMAMessage> getPinnedMessagesFromServer(String str, EMAError eMAError) {
        return nativeGetPinnedMessagesFromServer(str, eMAError);
    }

    public List<EMAConversation> loadAllConversationsFromDB() {
        return nativeLoadAllConversationsFromDB();
    }

    public List<EMAConversation> loadConversationsWithFilter(EMACustomConversationFilter eMACustomConversationFilter, boolean z11) {
        return nativeLoadConversationsWithFilter(eMACustomConversationFilter, z11);
    }

    public void markAllConversationsAsRead(EMAError eMAError) {
        nativeMarkAllConversationsAsRead(eMAError);
    }

    public EMAMessage modifyMessage(String str, EMAMessageBody eMAMessageBody, EMAError eMAError) {
        return nativeModifyMessage(str, eMAMessageBody, eMAError);
    }

    public void pinConversation(String str, boolean z11, EMAError eMAError) {
        nativePinConversation(str, z11, eMAError);
    }

    public void pinMessage(String str, boolean z11, EMAError eMAError) {
        nativePinMessage(str, z11, eMAError);
    }

    public void recallMessage(EMAMessage eMAMessage, String str, EMAError eMAError) {
        nativeRecallMessage(eMAMessage, str, eMAError);
    }

    public void removeConversation(String str, boolean z11, boolean z12) {
        nativeRemoveConversation(str, z11, z12);
    }

    public void removeConversationMark(List<String> list, int i11, EMAError eMAError) {
        nativeRemoveConversationMark(list, i11, eMAError);
    }

    public boolean removeMessagesBeforeTimestamp(long j11) {
        return nativeRemoveMessagesBeforeTimestamp(j11);
    }

    public void reportMessage(String str, String str2, String str3, EMAError eMAError) {
        nativeReportMessage(str, str2, str3, eMAError);
    }

    public void resendMessage(EMAMessage eMAMessage) {
        nativeResendMessage(eMAMessage);
    }

    public List<EMAMessage> searchMessages(String str, long j11, int i11, String str2, int i12, int i13) {
        return nativeSearchMessages(str, j11, i11, str2, i12, i13);
    }

    public void sendMessage(EMAMessage eMAMessage) {
        nativeSendMessage(eMAMessage);
    }

    public void sendReadAckForConversation(String str, EMAError eMAError) {
        nativeSendReadAckForConversation(str, eMAError);
    }

    public void sendReadAckForGroupMessage(EMAMessage eMAMessage, String str) {
        nativeSendReadAckForGroupMessage(eMAMessage, str);
    }

    public void sendReadAckForMessage(EMAMessage eMAMessage) {
        nativeSendReadAckForMessage(eMAMessage);
    }

    public void setEncryptProvider(EMAEncryptProviderInterface eMAEncryptProviderInterface) {
        nativeSetEncryptProvider(eMAEncryptProviderInterface);
    }

    public EMAMessage translateMessage(EMAMessage eMAMessage, List<String> list, EMAError eMAError) {
        return nativeTranslateMessage(eMAMessage, list, eMAError);
    }

    public boolean updateParticipant(String str, String str2) {
        return nativeUpdateParticipant(str, str2);
    }

    public void uploadLog() {
        nativeUploadLog();
    }
}
