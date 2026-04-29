package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IDirectCdnStreamingEventHandler {
    @CalledByNative
    void onDirectCdnStreamingStateChanged(DirectCdnStreamingState state, DirectCdnStreamingError error, String message);

    @CalledByNative
    void onDirectCdnStreamingStats(DirectCdnStreamingStats stats);
}
