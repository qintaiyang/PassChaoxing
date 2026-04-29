package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum DirectCdnStreamingState {
    IDLE(0),
    RUNNING(1),
    STOPPED(2),
    FAILED(3),
    RECOVERING(4);

    private int value;

    public int getValue() {
        return this.value;
    }

    DirectCdnStreamingState(int v11) {
        this.value = v11;
    }

    @CalledByNative
    public static DirectCdnStreamingState fromInt(int v11) {
        for (DirectCdnStreamingState directCdnStreamingState : values()) {
            if (directCdnStreamingState.getValue() == v11) {
                return directCdnStreamingState;
            }
        }
        return FAILED;
    }
}
