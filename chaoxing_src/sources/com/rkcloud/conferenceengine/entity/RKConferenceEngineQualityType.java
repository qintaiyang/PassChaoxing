package com.rkcloud.conferenceengine.entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum RKConferenceEngineQualityType {
    UNKNOW(0),
    EXCELLENT(1),
    GOOD(2),
    POOR(3),
    BAD(4),
    VERYBAD(5),
    DOWN(6);

    private final int value;

    public int getValue() {
        return this.value;
    }

    RKConferenceEngineQualityType(int i11) {
        this.value = i11;
    }

    public static RKConferenceEngineQualityType type(int i11) {
        switch (i11) {
            case 1:
                return EXCELLENT;
            case 2:
                return GOOD;
            case 3:
                return POOR;
            case 4:
                return BAD;
            case 5:
                return VERYBAD;
            case 6:
                return DOWN;
            default:
                return UNKNOW;
        }
    }
}
