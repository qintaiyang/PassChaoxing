package com.rkcloud.data;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum RKConferenceEngineVideoState {
    STOPED("1"),
    STARTED("2"),
    FORZEN("3"),
    FAILED("4"),
    CAPTURING("5");

    private final String value;

    public String getValue() {
        return this.value;
    }

    RKConferenceEngineVideoState(String str) {
        this.value = str;
    }
}
