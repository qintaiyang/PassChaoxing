package io.agora.rtm.internal;

import io.agora.rtm.RtmChannelMember;
import io.agora.rtm.jni.IChannelMember;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmChannelMemberImpl extends RtmChannelMember {
    String mChannelId;
    String mUserId;

    public RtmChannelMemberImpl(IChannelMember iChannelMember) {
        this.mUserId = iChannelMember.getUserId();
        this.mChannelId = iChannelMember.getChannelId();
    }

    @Override // io.agora.rtm.RtmChannelMember
    public String getChannelId() {
        return this.mChannelId;
    }

    @Override // io.agora.rtm.RtmChannelMember
    public String getUserId() {
        return this.mUserId;
    }

    public RtmChannelMemberImpl(String str, String str2) {
        this.mUserId = str;
        this.mChannelId = str2;
    }
}
