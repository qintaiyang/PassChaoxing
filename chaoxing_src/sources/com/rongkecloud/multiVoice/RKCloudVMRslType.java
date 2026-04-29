package com.rongkecloud.multiVoice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum RKCloudVMRslType {
    VIDEO_MEETING_RSL_NULL(0),
    VIDEO_MEETING_RSL_480(1),
    VIDEO_MEETING_RSL_720(2);

    private int rslType;

    public int getRslType() {
        return this.rslType;
    }

    RKCloudVMRslType(int i11) {
        this.rslType = i11;
    }
}
