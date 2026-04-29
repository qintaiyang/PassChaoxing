package com.hyphenate.chat.adapter;

import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessagePinInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAChatManagerListener extends EMABase implements EMAChatManagerListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAChatManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onUpdateGroupAcks() {
    }

    public void onReceiveCmdMessages(List<EMAMessage> list) {
    }

    public void onReceiveHasDeliveredAcks(List<EMAMessage> list) {
    }

    public void onReceiveHasReadAcks(List<EMAMessage> list) {
    }

    public void onReceiveMessages(List<EMAMessage> list) {
    }

    public void onReceivePrivateMessages(List<EMAMessage> list) {
    }

    public void onReceiveReadAcksForGroupMessage(List<EMAGroupReadAck> list) {
    }

    @Deprecated
    public void onReceiveRecallMessages(List<EMAMessage> list) {
    }

    public void onReceiveRecallMessagesWithExt(List<EMARecallTuple> list) {
    }

    public void onUpdateConversationList(List<EMAConversation> list) {
    }

    public void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
    }

    public void onMessageStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
    }

    public void onReceiveReadAckForConversation(String str, String str2) {
    }

    public void onMessageContentChanged(EMAMessage eMAMessage, String str, long j11) {
    }

    public void onMessageIdChanged(String str, String str2, String str3) {
    }

    public void onMessagePinChanged(String str, String str2, int i11, EMAMessagePinInfo eMAMessagePinInfo) {
    }
}
