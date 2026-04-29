package io.agora.rtm;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface RtmChannelListener {
    void onAttributesUpdated(List<RtmChannelAttribute> list);

    void onFileMessageReceived(RtmFileMessage rtmFileMessage, RtmChannelMember rtmChannelMember);

    void onImageMessageReceived(RtmImageMessage rtmImageMessage, RtmChannelMember rtmChannelMember);

    void onMemberCountUpdated(int i11);

    void onMemberJoined(RtmChannelMember rtmChannelMember);

    void onMemberLeft(RtmChannelMember rtmChannelMember);

    void onMessageReceived(RtmMessage rtmMessage, RtmChannelMember rtmChannelMember);
}
