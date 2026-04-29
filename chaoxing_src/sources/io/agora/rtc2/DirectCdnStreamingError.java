package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum DirectCdnStreamingError {
    OK(0),
    FAILED(1),
    AUDIO_PUBLICATION(2),
    VIDEO_PUBLICATION(3),
    NET_CONNECT(4),
    BAD_NAME(5);

    private int value;

    public int getValue() {
        return this.value;
    }

    DirectCdnStreamingError(int v11) {
        this.value = v11;
    }

    @CalledByNative
    public static DirectCdnStreamingError fromInt(int v11) {
        for (DirectCdnStreamingError directCdnStreamingError : values()) {
            if (directCdnStreamingError.getValue() == v11) {
                return directCdnStreamingError;
            }
        }
        return FAILED;
    }
}
