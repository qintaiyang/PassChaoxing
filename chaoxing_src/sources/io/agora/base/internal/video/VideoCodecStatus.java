package io.agora.base.internal.video;

import io.agora.base.internal.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum VideoCodecStatus {
    REQUEST_SLI(2),
    NO_OUTPUT(1),
    OK(0),
    ERROR(-1),
    LEVEL_EXCEEDED(-2),
    MEMORY(-3),
    ERR_PARAMETER(-4),
    ERR_SIZE(-5),
    TIMEOUT(-6),
    UNINITIALIZED(-7),
    ERR_REQUEST_SLI(-12),
    FALLBACK_SOFTWARE(-13),
    TARGET_BITRATE_OVERSHOOT(-14),
    SIMULCAST_PARAMETERS_NOT_SUPPORTED(-15),
    FALLBACK_DEFAULT_PROFILE(-16),
    CODEC_RESET_CODEC(-18);

    private final int number;

    @CalledByNative
    public int getNumber() {
        return this.number;
    }

    VideoCodecStatus(int i11) {
        this.number = i11;
    }
}
