package io.agora.rtc2.internal;

import android.net.Uri;
import android.view.View;
import io.agora.mediaplayer.Constants;
import io.agora.mediaplayer.IMediaPlayer;
import io.agora.mediaplayer.IMediaPlayerAudioFrameObserver;
import io.agora.mediaplayer.IMediaPlayerCustomDataProvider;
import io.agora.mediaplayer.IMediaPlayerObserver;
import io.agora.mediaplayer.IMediaPlayerVideoFrameObserver;
import io.agora.mediaplayer.data.MediaPlayerSource;
import io.agora.mediaplayer.data.MediaStreamInfo;
import io.agora.rtc2.SpatialAudioParams;
import io.agora.rtc2.audio.IAudioSpectrumObserver;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MediaPlayerImpl implements IMediaPlayer {
    private static final String TAG = "MediaPlayerImpl";
    private final int mNativeMediaPlayerSourceId;
    private final RtcEngineImpl mRtcEngineImpl;

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int open(Uri uri, long startPos) throws Throwable {
        String contentFilePath = CommonUtility.getContentFilePath(this.mRtcEngineImpl.getContext(), uri);
        if (contentFilePath != null && !contentFilePath.equals("")) {
            return this.mRtcEngineImpl.mediaPlayerOpen(this.mNativeMediaPlayerSourceId, contentFilePath, startPos);
        }
        io.agora.base.internal.Logging.m137317e(TAG, "Media Player Can not open incorrect Uri Param");
        return -2;
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int adjustPlayoutVolume(int volume) {
        return this.mRtcEngineImpl.mediaPlayerAdjustPlayoutVolume(this.mNativeMediaPlayerSourceId, volume);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int adjustPublishSignalVolume(int volume) {
        return this.mRtcEngineImpl.mediaPlayerAdjustPublishSignalVolume(this.mNativeMediaPlayerSourceId, volume);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int destroy() {
        return this.mRtcEngineImpl.mediaPlayerDestroy(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int enableAutoSwitchAgoraCDN(boolean enable) {
        return this.mRtcEngineImpl.mediaPlayerEnableAutoSwitchAgoraCDN(this.mNativeMediaPlayerSourceId, enable);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getAgoraCDNLineCount() {
        return this.mRtcEngineImpl.mediaPlayerGetAgoraCDNLineCount(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getCurrentAgoraCDNIndex() {
        return this.mRtcEngineImpl.mediaPlayerGetCurrentAgoraCDNIndex(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public long getDuration() {
        return this.mRtcEngineImpl.mediaPlayerGetDuration(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getMediaPlayerId() {
        return this.mNativeMediaPlayerSourceId;
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public boolean getMute() {
        return this.mRtcEngineImpl.mediaPlayerGetMute(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public long getPlayPosition() {
        return this.mRtcEngineImpl.mediaPlayerGetPlayPosition(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public String getPlaySrc() {
        return this.mRtcEngineImpl.mediaPlayerGetPlaySrc(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getPlayoutVolume() {
        return this.mRtcEngineImpl.mediaPlayerGetPlayoutVolume(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getPublishSignalVolume() {
        return this.mRtcEngineImpl.mediaPlayerGetPublishSignalVolume(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public Constants.MediaPlayerState getState() {
        return Constants.MediaPlayerState.getStateByValue(this.mRtcEngineImpl.mediaPlayerGetState(this.mNativeMediaPlayerSourceId));
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int getStreamCount() {
        return this.mRtcEngineImpl.mediaPlayerGetStreamCount(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public MediaStreamInfo getStreamInfo(int index) {
        return this.mRtcEngineImpl.mediaPlayerGetStreamInfo(this.mNativeMediaPlayerSourceId, index);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int mute(boolean muted) {
        return this.mRtcEngineImpl.mediaPlayerMute(this.mNativeMediaPlayerSourceId, muted);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int open(String url, long startPos) {
        return this.mRtcEngineImpl.mediaPlayerOpen(this.mNativeMediaPlayerSourceId, url, startPos);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int openWithAgoraCDNSrc(String src, long startPos) {
        return this.mRtcEngineImpl.mediaPlayerOpenWithAgoraCDNSrc(this.mNativeMediaPlayerSourceId, src, startPos);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    @Deprecated
    public int openWithCustomSource(long startPos, IMediaPlayerCustomDataProvider provider) {
        return this.mRtcEngineImpl.mediaPlayerOpenWithCustomSource(this.mNativeMediaPlayerSourceId, startPos, provider);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int openWithMediaSource(MediaPlayerSource source) {
        return this.mRtcEngineImpl.mediaPlayerOpenWithMediaSource(this.mNativeMediaPlayerSourceId, source);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int pause() {
        return this.mRtcEngineImpl.mediaPlayerPause(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int play() {
        return this.mRtcEngineImpl.mediaPlayerPlay(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int playPreloadedSrc(String src) {
        return this.mRtcEngineImpl.mediaPlayerPlayPreloadedSrc(this.mNativeMediaPlayerSourceId, src);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int preloadSrc(String src, long startPos) {
        return this.mRtcEngineImpl.mediaPlayerPreloadSrc(this.mNativeMediaPlayerSourceId, src, startPos);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerAudioFrameObserver(IMediaPlayerAudioFrameObserver audioFrameObserver, int mode) {
        return this.mRtcEngineImpl.mediaPlayerRegisterAudioFrameObserver(this.mNativeMediaPlayerSourceId, audioFrameObserver, mode);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerMediaPlayerAudioSpectrumObserver(IAudioSpectrumObserver observer, int intervalInMS) {
        return this.mRtcEngineImpl.registerMediaPlayerAudioSpectrumObserver(this.mNativeMediaPlayerSourceId, observer, intervalInMS);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerPlayerObserver(IMediaPlayerObserver playerObserver) {
        return this.mRtcEngineImpl.mediaPlayerRegisterPlayerObserver(this.mNativeMediaPlayerSourceId, playerObserver);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int registerVideoFrameObserver(IMediaPlayerVideoFrameObserver videoFrameObserver) {
        return this.mRtcEngineImpl.mediaPlayerRegisterVideoFrameObserver(this.mNativeMediaPlayerSourceId, videoFrameObserver);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int renewAgoraCDNSrcToken(String token, long ts2) {
        return this.mRtcEngineImpl.mediaPlayerRenewAgoraCDNSrcToken(this.mNativeMediaPlayerSourceId, token, ts2);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int resume() {
        return this.mRtcEngineImpl.mediaPlayerResume(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int seek(long newPos) {
        return this.mRtcEngineImpl.mediaPlayerSeek(this.mNativeMediaPlayerSourceId, newPos);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectAudioTrack(int index) {
        return this.mRtcEngineImpl.mediaPlayerSelectAudioTrack(this.mNativeMediaPlayerSourceId, index);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectInternalSubtitle(int index) {
        return this.mRtcEngineImpl.mediaPlayerSelectInternalSubtitle(this.mNativeMediaPlayerSourceId, index);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int selectMultiAudioTrack(int playoutTrackIndex, int publishTrackIndex) {
        return this.mRtcEngineImpl.mediaPlayerSelectMultiAudioTrack(this.mNativeMediaPlayerSourceId, playoutTrackIndex, publishTrackIndex);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setAudioDualMonoMode(int mode) {
        return this.mRtcEngineImpl.mediaPlayerSetAudioDualMonoMode(this.mNativeMediaPlayerSourceId, mode);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setAudioPitch(int pitch) {
        return this.mRtcEngineImpl.mediaPlayerSetAudioPitch(this.mNativeMediaPlayerSourceId, pitch);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setExternalSubtitle(String url) {
        return this.mRtcEngineImpl.mediaPlayerSetExternalSubtitle(this.mNativeMediaPlayerSourceId, url);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setLoopCount(int loopCount) {
        return this.mRtcEngineImpl.mediaPlayerSetLoopCount(this.mNativeMediaPlayerSourceId, loopCount);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlaybackSpeed(int speed) {
        return this.mRtcEngineImpl.mediaPlayerChangePlaybackSpeed(this.mNativeMediaPlayerSourceId, speed);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlayerOption(String key, int value) {
        return this.mRtcEngineImpl.mediaPlayerSetPlayerOption(this.mNativeMediaPlayerSourceId, key, value);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setPlayerOptionString(String key, String value) {
        return this.mRtcEngineImpl.mediaPlayerSetPlayerOptionString(this.mNativeMediaPlayerSourceId, key, value);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setRenderMode(int mode) {
        return this.mRtcEngineImpl.mediaPlayerSetRenderMode(this.mNativeMediaPlayerSourceId, mode);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setSpatialAudioParams(SpatialAudioParams spatialAudioParams) {
        return this.mRtcEngineImpl.mediaPlayerSetSpatialAudioParams(this.mNativeMediaPlayerSourceId, spatialAudioParams);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int setView(View videoView) {
        return this.mRtcEngineImpl.mediaPlayerSetView(this.mNativeMediaPlayerSourceId, videoView);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int stop() {
        return this.mRtcEngineImpl.mediaPlayerStop(this.mNativeMediaPlayerSourceId);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchAgoraCDNLineByIndex(int index) {
        return this.mRtcEngineImpl.mediaPlayerSwitchAgoraCDNLineByIndex(this.mNativeMediaPlayerSourceId, index);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchAgoraCDNSrc(String src, boolean syncPts) {
        return this.mRtcEngineImpl.mediaPlayerSwitchAgoraCDNSrc(this.mNativeMediaPlayerSourceId, src, syncPts);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int switchSrc(String src, boolean syncPts) {
        return this.mRtcEngineImpl.mediaPlayerSwitchSrc(this.mNativeMediaPlayerSourceId, src, syncPts);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int takeScreenshot(String filename) {
        return this.mRtcEngineImpl.mediaPlayerTakeScreenshot(this.mNativeMediaPlayerSourceId, filename);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unRegisterPlayerObserver(IMediaPlayerObserver playerObserver) {
        return this.mRtcEngineImpl.mediaPlayerUnRegisterPlayerObserver(this.mNativeMediaPlayerSourceId, playerObserver);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unloadSrc(String src) {
        return this.mRtcEngineImpl.mediaPlayerUnloadSrc(this.mNativeMediaPlayerSourceId, src);
    }

    @Override // io.agora.mediaplayer.IMediaPlayer
    public int unregisterMediaPlayerAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        return this.mRtcEngineImpl.unregisterMediaPlayerAudioSpectrumObserver(this.mNativeMediaPlayerSourceId, observer);
    }

    public MediaPlayerImpl(RtcEngineImpl rtcEngineImpl, int sourceId) {
        this.mRtcEngineImpl = rtcEngineImpl;
        this.mNativeMediaPlayerSourceId = sourceId;
    }
}
