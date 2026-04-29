package com.hyphenate.chat.adapter;

import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessagePinInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMAChatManagerListenerInterface {
    void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError);

    void onMessageContentChanged(EMAMessage eMAMessage, String str, long j11);

    void onMessageIdChanged(String str, String str2, String str3);

    void onMessagePinChanged(String str, String str2, int i11, EMAMessagePinInfo eMAMessagePinInfo);

    void onMessageStatusChanged(EMAMessage eMAMessage, EMAError eMAError);

    void onReceiveCmdMessages(List<EMAMessage> list);

    void onReceiveHasDeliveredAcks(List<EMAMessage> list);

    void onReceiveHasReadAcks(List<EMAMessage> list);

    void onReceiveMessages(List<EMAMessage> list);

    void onReceivePrivateMessages(List<EMAMessage> list);

    void onReceiveReadAckForConversation(String str, String str2);

    void onReceiveReadAcksForGroupMessage(List<EMAGroupReadAck> list);

    void onReceiveRecallMessages(List<EMAMessage> list);

    void onReceiveRecallMessagesWithExt(List<EMARecallTuple> list);

    void onUpdateConversationList(List<EMAConversation> list);

    void onUpdateGroupAcks();
}
