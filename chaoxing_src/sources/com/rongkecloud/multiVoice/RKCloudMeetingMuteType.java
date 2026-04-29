package com.rongkecloud.multiVoice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum RKCloudMeetingMuteType {
    MEETING_MUTE_TYPE_AUDIO(1),
    MEETING_MUTE_TYPE_VIDEO(2),
    MEETING_MUTE_TYPE_ALL(3);

    private int mute;

    public int getMute() {
        return this.mute;
    }

    RKCloudMeetingMuteType(int i11) {
        this.mute = i11;
    }
}
