package com.rongkecloud.multiVoice.impl;

import com.rongkecloud.multiVoice.RKCloudMeetingInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudMeetingInfoImpl extends RKCloudMeetingInfo {
    public void clear() {
        this.callState = 0;
        this.extension = "";
        this.meetingType = 0;
        this.currentMeetingState = false;
        this.currentMeetingAudioState = false;
        this.currentMeetingVideoState = false;
        this.currentMeetingShareState = false;
    }
}
