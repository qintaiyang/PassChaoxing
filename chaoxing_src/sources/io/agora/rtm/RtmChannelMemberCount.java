package io.agora.rtm;

import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RtmChannelMemberCount {
    private String channelID;
    private int memberCount;

    public RtmChannelMemberCount() {
    }

    public RtmChannelMemberCount(String str, int i11) {
        this.channelID = str;
        this.memberCount = i11;
    }

    public String getChannelID() {
        return this.channelID;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public void setChannelID(String str) {
        this.channelID = str;
    }

    public void setMemberCount(int i11) {
        this.memberCount = i11;
    }

    public String toString() {
        return "rtmChannelMemberCount {channelID: " + this.channelID + ", memberCount: " + this.memberCount + C37850f.f139769d;
    }
}
