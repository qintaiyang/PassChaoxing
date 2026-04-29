package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMetadataObserver {
    public static final int UNKNOWN_METADATA = -1;
    public static final int VIDEO_METADATA = 0;

    @CalledByNative
    int getMaxMetadataSize();

    @CalledByNative
    void onMetadataReceived(byte[] buffer, int uid, long timeStampMs);

    @CalledByNative
    byte[] onReadyToSendMetadata(long timeStampMs, int sourceType);
}
