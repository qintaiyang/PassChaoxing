package io.agora.mediaplayer;

import io.agora.base.internal.CalledByNative;
import io.agora.mediaplayer.Constants;
import io.agora.mediaplayer.data.PlayerUpdatedInfo;
import io.agora.mediaplayer.data.SrcInfo;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMediaPlayerObserver {
    @CalledByNative
    void onAgoraCDNTokenWillExpire();

    @CalledByNative
    void onAudioVolumeIndication(int volume);

    @CalledByNative
    void onMetaData(Constants.MediaPlayerMetadataType type, byte[] data);

    @CalledByNative
    void onPlayBufferUpdated(long playCachedBuffer);

    @CalledByNative
    void onPlayerEvent(Constants.MediaPlayerEvent eventCode, long elapsedTime, String message);

    @CalledByNative
    void onPlayerInfoUpdated(PlayerUpdatedInfo info);

    @CalledByNative
    void onPlayerSrcInfoChanged(SrcInfo from, SrcInfo to2);

    @CalledByNative
    void onPlayerStateChanged(Constants.MediaPlayerState state, Constants.MediaPlayerError error);

    @CalledByNative
    void onPositionChanged(long positionMs, long timestampMs);

    @CalledByNative
    void onPreloadEvent(String src, Constants.MediaPlayerPreloadEvent event);
}
