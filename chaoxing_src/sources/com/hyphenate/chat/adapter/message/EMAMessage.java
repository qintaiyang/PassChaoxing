package com.hyphenate.chat.adapter.message;

import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.adapter.EMABase;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.chat.adapter.EMAMessageReaction;
import com.hyphenate.chat.adapter.EMAThreadInfo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessage extends EMABase {
    public static final int EMAChatType_CHATROOM = 2;
    public static final int EMAChatType_GROUP = 1;
    public static final int EMAChatType_SINGLE = 0;
    public static final int EMAMessageStatus_DELIVERING = 1;
    public static final int EMAMessageStatus_FAIL = 3;
    public static final int EMAMessageStatus_NEW = 0;
    public static final int EMAMessageStatus_SUCCESS = 2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMAChatType {
        SINGLE,
        GROUP,
        CHATROOM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMADirection {
        SEND,
        RECEIVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMAMessageStatus {
        NEW,
        DELIVERING,
        SUCCESS,
        FAIL
    }

    public EMAMessage(EMAMessage eMAMessage) {
        nativeInit(eMAMessage);
    }

    public static native EMAMessage nativeCreateReceiveMessage(String str, String str2, EMAMessageBody eMAMessageBody, int i11);

    public static native EMAMessage nativeCreateSendMessage(String str, String str2, EMAMessageBody eMAMessageBody, int i11);

    public native void nativeAddBody(EMAMessageBody eMAMessageBody);

    public native List<EMAMessageBody> nativeBodies();

    public native int nativeChatType();

    public native void nativeClearBodies();

    public native String nativeConversationId();

    public native void nativeDeliverOnlineOnly(boolean z11);

    public native int nativeDirection();

    public native Map<String, Object> nativeExt();

    public native void nativeFinalize();

    public native String nativeFrom();

    public native Map<String, Object> nativeGetAttributes();

    public native boolean nativeGetBooleanAttribute(String str, boolean z11, AtomicBoolean atomicBoolean);

    public native EMAThreadInfo nativeGetChatThread();

    public native boolean nativeGetDoubleAttribute(String str, double d11, AtomicReference atomicReference);

    public native boolean nativeGetFloatAttribute(String str, float f11, AtomicReference atomicReference);

    public native boolean nativeGetIntAttribute(String str, int i11, AtomicInteger atomicInteger);

    public native boolean nativeGetJsonAttribute(String str, String str2, StringBuilder sb2);

    public native long nativeGetLocalTime();

    public native boolean nativeGetLongAttribute(String str, long j11, AtomicLong atomicLong);

    public native String nativeGetRecaller();

    public native boolean nativeGetStringAttribute(String str, String str2, StringBuilder sb2);

    public native int nativeGroupAckCount();

    public native void nativeInit();

    public native void nativeInit(EMAMessage eMAMessage);

    public native boolean nativeIsAcked();

    public native boolean nativeIsBroadcast();

    public native boolean nativeIsContentReplaced();

    public native boolean nativeIsDeliverAcked();

    public native boolean nativeIsDeliverOnlineOnly();

    public native boolean nativeIsListened();

    public native boolean nativeIsNeedGroupAck();

    public native boolean nativeIsOnlineState();

    public native boolean nativeIsRead();

    public native boolean nativeIsThread();

    public native String nativeMsgId();

    public native EMAMessagePinInfo nativePinedInfo();

    public native int nativeProgress();

    public native List<EMAMessageReaction> nativeReactionList();

    public native List<String> nativeReceiverList();

    public native void nativeSetAttribute(String str, double d11);

    public native void nativeSetAttribute(String str, float f11);

    public native void nativeSetAttribute(String str, int i11);

    public native void nativeSetAttribute(String str, long j11);

    public native void nativeSetAttribute(String str, String str2);

    public native void nativeSetAttribute(String str, boolean z11);

    public native void nativeSetCallback(EMACallback eMACallback);

    public native void nativeSetChatType(int i11);

    public native void nativeSetConversationId(String str);

    public native void nativeSetDirection(int i11);

    public native void nativeSetFrom(String str);

    public native void nativeSetGroupAckCount(int i11);

    public native void nativeSetIsAcked(boolean z11);

    public native void nativeSetIsDeliverAcked(boolean z11);

    public native void nativeSetIsNeedGroupAck(boolean z11);

    public native void nativeSetIsRead(boolean z11);

    public native void nativeSetIsThread(boolean z11);

    public native void nativeSetJsonAttribute(String str, String str2);

    public native void nativeSetListened(boolean z11);

    public native void nativeSetLocalTime(long j11);

    public native void nativeSetMsgId(String str);

    public native void nativeSetPriority(int i11);

    public native void nativeSetProgress(int i11);

    public native void nativeSetReceiverList(List<String> list);

    public native void nativeSetStatus(int i11);

    public native void nativeSetTimeStamp(long j11);

    public native void nativeSetTo(String str);

    public native int nativeStatus();

    public native long nativeTimeStamp();

    public native String nativeTo();

    public void setAttribute(String str, int i11) {
        nativeSetAttribute(str, i11);
    }

    public void setAttribute(String str, long j11) {
        nativeSetAttribute(str, j11);
    }

    public EMAMessage() {
        nativeInit();
    }

    public static EMAMessage createReceiveMessage(String str, String str2, EMAMessageBody eMAMessageBody, int i11) {
        return nativeCreateReceiveMessage(str, str2, eMAMessageBody, i11);
    }

    public static EMAMessage createSendMessage(String str, String str2, EMAMessageBody eMAMessageBody, int i11) {
        return nativeCreateSendMessage(str, str2, eMAMessageBody, i11);
    }

    public EMAMessageStatus _status() {
        int iNativeStatus = nativeStatus();
        if (iNativeStatus != 0) {
            if (iNativeStatus != 1) {
                if (iNativeStatus != 2) {
                    if (iNativeStatus != 3) {
                        return EMAMessageStatus.FAIL;
                    }
                    return EMAMessageStatus.FAIL;
                }
                return EMAMessageStatus.SUCCESS;
            }
            return EMAMessageStatus.DELIVERING;
        }
        return EMAMessageStatus.NEW;
    }

    public void addBody(EMAMessageBody eMAMessageBody) {
        nativeAddBody(eMAMessageBody);
    }

    public List<EMAMessageBody> bodies() {
        return nativeBodies();
    }

    public EMAChatType chatType() {
        int iNativeChatType = nativeChatType();
        EMAChatType eMAChatType = EMAChatType.SINGLE;
        if (iNativeChatType == eMAChatType.ordinal()) {
            return eMAChatType;
        }
        EMAChatType eMAChatType2 = EMAChatType.GROUP;
        if (iNativeChatType == eMAChatType2.ordinal()) {
            return eMAChatType2;
        }
        return EMAChatType.CHATROOM;
    }

    public void clearBodies() {
        nativeClearBodies();
    }

    public String conversationId() {
        return nativeConversationId();
    }

    public void deliverOnlineOnly(boolean z11) {
        nativeDeliverOnlineOnly(z11);
    }

    public EMADirection direction() {
        int iNativeDirection = nativeDirection();
        EMADirection eMADirection = EMADirection.SEND;
        if (iNativeDirection == eMADirection.ordinal()) {
            return eMADirection;
        }
        return EMADirection.RECEIVE;
    }

    public Map ext() {
        return nativeExt();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String from() {
        return nativeFrom();
    }

    public Map<String, Object> getAttributes() {
        return nativeGetAttributes();
    }

    public boolean getBooleanAttribute(String str, boolean z11, AtomicBoolean atomicBoolean) {
        return nativeGetBooleanAttribute(str, z11, atomicBoolean);
    }

    public EMAThreadInfo getChatThread() {
        return nativeGetChatThread();
    }

    public boolean getDoubleAttribute(String str, double d11, AtomicReference atomicReference) {
        return nativeGetDoubleAttribute(str, d11, atomicReference);
    }

    public boolean getFloatAttribute(String str, float f11, AtomicReference atomicReference) {
        return nativeGetFloatAttribute(str, f11, atomicReference);
    }

    public boolean getIntAttribute(String str, int i11, AtomicInteger atomicInteger) {
        return nativeGetIntAttribute(str, i11, atomicInteger);
    }

    public boolean getJsonAttribute(String str, String str2, StringBuilder sb2) {
        return nativeGetJsonAttribute(str, str2, sb2);
    }

    public long getLocalTime() {
        return nativeGetLocalTime();
    }

    public boolean getLongAttribute(String str, long j11, AtomicLong atomicLong) {
        return nativeGetLongAttribute(str, j11, atomicLong);
    }

    public String getRecaller() {
        return nativeGetRecaller();
    }

    public boolean getStringAttribute(String str, String str2, StringBuilder sb2) {
        return nativeGetStringAttribute(str, str2, sb2);
    }

    public int groupAckCount() {
        return nativeGroupAckCount();
    }

    public boolean isAcked() {
        return nativeIsAcked();
    }

    public boolean isBroadcast() {
        return nativeIsBroadcast();
    }

    public boolean isChatThreadMessage() {
        return nativeIsThread();
    }

    public boolean isContentReplaced() {
        return nativeIsContentReplaced();
    }

    public boolean isDeliverAcked() {
        return nativeIsDeliverAcked();
    }

    public boolean isDeliverOnlineOnly() {
        return nativeIsDeliverOnlineOnly();
    }

    public boolean isListened() {
        return nativeIsListened();
    }

    public boolean isNeedGroupAck() {
        return nativeIsNeedGroupAck();
    }

    public boolean isOnlineState() {
        return nativeIsOnlineState();
    }

    public boolean isRead() {
        return nativeIsRead();
    }

    public String msgId() {
        return nativeMsgId();
    }

    public EMAMessagePinInfo pinedInfo() {
        return nativePinedInfo();
    }

    public int progress() {
        return nativeProgress();
    }

    public List<EMAMessageReaction> reactionList() {
        return nativeReactionList();
    }

    public List<String> receiverList() {
        return nativeReceiverList();
    }

    public void setAttribute(String str, float f11) {
        nativeSetAttribute(str, f11);
    }

    public void setCallback(EMACallback eMACallback) {
        nativeSetCallback(eMACallback);
    }

    public void setChatType(EMAChatType eMAChatType) {
        nativeSetChatType(eMAChatType.ordinal());
    }

    public void setConversationId(String str) {
        nativeSetConversationId(str);
    }

    public void setDirection(int i11) {
        nativeSetDirection(i11);
    }

    public void setFrom(String str) {
        nativeSetFrom(str);
    }

    public void setGroupAckCount(int i11) {
        nativeSetGroupAckCount(i11);
    }

    public void setIsAcked(boolean z11) {
        nativeSetIsAcked(z11);
    }

    public void setIsChatThreadMessage(boolean z11) {
        nativeSetIsThread(z11);
    }

    public void setIsDeliverAcked(boolean z11) {
        nativeSetIsDeliverAcked(z11);
    }

    public void setIsNeedGroupAck(boolean z11) {
        nativeSetIsNeedGroupAck(z11);
    }

    public void setIsRead(boolean z11) {
        nativeSetIsRead(z11);
    }

    public void setJsonAttribute(String str, String str2) {
        nativeSetJsonAttribute(str, str2);
    }

    public void setListened(boolean z11) {
        nativeSetListened(z11);
    }

    public void setLocalTime(long j11) {
        nativeSetLocalTime(j11);
    }

    public void setMsgId(String str) {
        nativeSetMsgId(str);
    }

    public void setPriority(EMMessage.EMChatRoomMessagePriority eMChatRoomMessagePriority) {
        nativeSetPriority(eMChatRoomMessagePriority.ordinal());
    }

    public void setProgress(int i11) {
        nativeSetProgress(i11);
    }

    public void setReceiverList(List<String> list) {
        nativeSetReceiverList(list);
    }

    public void setStatus(int i11) {
        nativeSetStatus(i11);
    }

    public void setTimeStamp(long j11) {
        nativeSetTimeStamp(j11);
    }

    public void setTo(String str) {
        nativeSetTo(str);
    }

    public long timeStamp() {
        return nativeTimeStamp();
    }

    /* renamed from: to */
    public String m112935to() {
        return nativeTo();
    }

    public void setAttribute(String str, double d11) {
        nativeSetAttribute(str, d11);
    }

    public void setAttribute(String str, String str2) {
        nativeSetAttribute(str, str2);
    }

    public void setAttribute(String str, boolean z11) {
        nativeSetAttribute(str, z11);
    }
}
