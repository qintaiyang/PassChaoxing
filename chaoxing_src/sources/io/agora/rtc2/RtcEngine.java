package io.agora.rtc2;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import io.agora.base.VideoFrame;
import io.agora.mediaplayer.IMediaPlayer;
import io.agora.mediaplayer.IMediaPlayerCacheManager;
import io.agora.rtc2.Constants;
import io.agora.rtc2.audio.AdvancedAudioOptions;
import io.agora.rtc2.audio.AgoraRhythmPlayerConfig;
import io.agora.rtc2.audio.AudioTrackConfig;
import io.agora.rtc2.audio.IAudioSpectrumObserver;
import io.agora.rtc2.internal.AudioEncodedFrameObserverConfig;
import io.agora.rtc2.internal.AudioRecordingConfiguration;
import io.agora.rtc2.internal.DeviceUtils;
import io.agora.rtc2.internal.EncryptionConfig;
import io.agora.rtc2.internal.LastmileProbeConfig;
import io.agora.rtc2.internal.RtcEngineImpl;
import io.agora.rtc2.live.LiveTranscoding;
import io.agora.rtc2.proxy.LocalAccessPointConfiguration;
import io.agora.rtc2.video.AgoraImage;
import io.agora.rtc2.video.AgoraVideoFrame;
import io.agora.rtc2.video.BeautyOptions;
import io.agora.rtc2.video.CameraCapturerConfiguration;
import io.agora.rtc2.video.ChannelMediaRelayConfiguration;
import io.agora.rtc2.video.CodecCapInfo;
import io.agora.rtc2.video.ColorEnhanceOptions;
import io.agora.rtc2.video.ContentInspectConfig;
import io.agora.rtc2.video.EncodedVideoFrameInfo;
import io.agora.rtc2.video.IVideoEncodedFrameObserver;
import io.agora.rtc2.video.IVideoFrameObserver;
import io.agora.rtc2.video.ImageTrackOptions;
import io.agora.rtc2.video.LowLightEnhanceOptions;
import io.agora.rtc2.video.SegmentationProperty;
import io.agora.rtc2.video.VideoCanvas;
import io.agora.rtc2.video.VideoDenoiserOptions;
import io.agora.rtc2.video.VideoEncoderConfiguration;
import io.agora.rtc2.video.VideoSubscriptionOptions;
import io.agora.rtc2.video.VirtualBackgroundSource;
import io.agora.rtc2.video.WatermarkOptions;
import java.nio.ByteBuffer;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RtcEngine {
    protected static RtcEngineImpl mInstance;

    public static synchronized RtcEngine create(Context context, String appId, IRtcEngineEventHandler handler) throws Exception {
        if (context != null) {
            try {
                if (RtcEngineImpl.initializeNativeLibs()) {
                    RtcEngineConfig rtcEngineConfig = new RtcEngineConfig();
                    rtcEngineConfig.mContext = context;
                    rtcEngineConfig.mAppId = appId;
                    rtcEngineConfig.mEventHandler = handler;
                    RtcEngineImpl rtcEngineImpl = mInstance;
                    if (rtcEngineImpl == null) {
                        mInstance = new RtcEngineImpl(rtcEngineConfig);
                    } else {
                        rtcEngineImpl.reinitialize(rtcEngineConfig);
                    }
                    return mInstance;
                }
            } finally {
            }
        }
        return null;
    }

    public abstract int SetAdvancedAudioOptions(AdvancedAudioOptions options);

    @Deprecated
    public abstract int addVideoWatermark(AgoraImage watermark);

    public abstract int addVideoWatermark(String watermarkUrl, WatermarkOptions options);

    public abstract int adjustAudioMixingPlayoutVolume(int volume);

    public abstract int adjustAudioMixingPublishVolume(int volume);

    public abstract int adjustAudioMixingVolume(int volume);

    public abstract int adjustCustomAudioPlayoutVolume(int trackId, int volume);

    public abstract int adjustCustomAudioPublishVolume(int trackId, int volume);

    public abstract int adjustPlaybackSignalVolume(int volume);

    public abstract int adjustRecordingSignalVolume(int volume);

    public abstract int adjustUserPlaybackSignalVolume(int uid, int volume);

    public abstract int clearVideoWatermarks();

    public abstract int complain(String callId, String description);

    public abstract int configRhythmPlayer(AgoraRhythmPlayerConfig config);

    public abstract int createCustomAudioTrack(Constants.AudioTrackType trackType, AudioTrackConfig config);

    public abstract int createCustomEncodedVideoTrack(EncodedVideoTrackOptions encodedOpt);

    public abstract int createCustomVideoTrack();

    public abstract int createDataStream(DataStreamConfig config);

    public abstract int createDataStream(boolean reliable, boolean ordered);

    public abstract IMediaPlayer createMediaPlayer();

    public abstract int destroyCustomAudioTrack(int trackId);

    public abstract int destroyCustomEncodedVideoTrack(int video_track_id);

    public abstract int destroyCustomVideoTrack(int video_track_id);

    public abstract int disableAudio();

    public abstract int disableAudioSpectrumMonitor();

    public abstract int disableVideo();

    public abstract int enableAudio();

    @Deprecated
    public abstract int enableAudioQualityIndication(boolean enabled);

    public abstract int enableAudioSpectrumMonitor(int intervalInMS);

    public abstract int enableAudioVolumeIndication(int interval, int smooth, boolean reportVad);

    public abstract int enableContentInspect(boolean enabled, ContentInspectConfig config);

    public abstract int enableCustomAudioLocalPlayback(int trackId, boolean enabled);

    public abstract int enableDualStreamMode(boolean enabled);

    public abstract int enableDualStreamMode(boolean enabled, SimulcastStreamConfig streamConfig);

    public abstract int enableEchoCancellationExternal(boolean enabled, int audioSourceDelay);

    public abstract int enableEncryption(boolean enabled, EncryptionConfig config);

    public abstract int enableExtension(String provider, String extension, ExtensionInfo extensionInfo, boolean enable);

    public abstract int enableExtension(String provider, String extension, boolean enable);

    public abstract int enableExtension(String provider, String extension, boolean enable, Constants.MediaSourceType sourceType);

    public abstract int enableExternalAudioSourceLocalPlayback(boolean enabled);

    public abstract int enableFaceDetection(boolean enabled);

    @Deprecated
    public abstract boolean enableHighPerfWifiMode(boolean enable);

    public abstract int enableInEarMonitoring(boolean enabled);

    public abstract int enableInEarMonitoring(boolean enabled, int includeAudioFilters);

    public abstract int enableInstantMediaRendering();

    public abstract int enableLocalAudio(boolean enabled);

    public abstract int enableLocalVideo(boolean enabled);

    public abstract int enableSoundPositionIndication(boolean enabled);

    public abstract int enableSpatialAudio(boolean enabled);

    public abstract int enableVideo();

    public abstract int enableVideoImageSource(boolean enabled, ImageTrackOptions options);

    public abstract int enableVirtualBackground(boolean enabled, VirtualBackgroundSource backgroundSource, SegmentationProperty segproperty);

    public abstract int enableWebSdkInteroperability(boolean enabled);

    public abstract int enableWirelessAccelerate(boolean enabled);

    public abstract DeviceInfo getAudioDeviceInfo();

    public abstract IAudioEffectManager getAudioEffectManager();

    public abstract int getAudioMixingCurrentPosition();

    public abstract int getAudioMixingDuration();

    public abstract int getAudioMixingPlayoutVolume();

    public abstract int getAudioMixingPublishVolume();

    public abstract int getAudioTrackCount();

    public abstract String getCallId();

    public abstract float getCameraMaxZoomFactor();

    public abstract int getConnectionState();

    public abstract long getCurrentMonotonicTimeInMs();

    public abstract int getEffectCurrentPosition(int soundId);

    public abstract int getEffectDuration(String filePath);

    public abstract double getEffectsVolume();

    public abstract String getExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key);

    public abstract String getExtensionProperty(String provider, String extension, String key);

    public abstract String getExtensionProperty(String provider, String extension, String key, Constants.MediaSourceType sourceType);

    public abstract IMediaPlayerCacheManager getMediaPlayerCacheManager();

    public abstract long getNativeHandle();

    public abstract long getNativeMediaPlayer(int sourceId);

    public abstract int getNetworkType();

    public abstract long getNtpWallTimeInMs();

    public abstract String getParameter(String parameter, String args);

    public abstract String getParameters(String parameters);

    public abstract int getUserInfoByUid(int uid, UserInfo userInfo);

    public abstract int getUserInfoByUserAccount(String userAccount, UserInfo userInfo);

    public abstract int getVolumeOfEffect(int soundId);

    public abstract boolean isCameraAutoFocusFaceModeSupported();

    public abstract boolean isCameraExposurePositionSupported();

    public abstract boolean isCameraExposureSupported();

    public abstract boolean isCameraFaceDetectSupported();

    public abstract boolean isCameraFocusSupported();

    public abstract boolean isCameraTorchSupported();

    public abstract boolean isCameraZoomSupported();

    public abstract boolean isFeatureAvailableOnDevice(int type);

    public abstract boolean isSpeakerphoneEnabled();

    public abstract boolean isTextureEncodeSupported();

    public abstract int joinChannel(String token, String channelId, int uid, ChannelMediaOptions options);

    public abstract int joinChannel(String token, String channelName, String optionalInfo, int optionalUid);

    public abstract int joinChannelWithUserAccount(String token, String channelName, String userAccount);

    public abstract int joinChannelWithUserAccount(String token, String channelName, String userAccount, ChannelMediaOptions options);

    public abstract int leaveChannel();

    public abstract int leaveChannel(LeaveChannelOptions options);

    public abstract int loadExtensionProvider(String path);

    @Deprecated
    public abstract void monitorBluetoothHeadsetEvent(boolean monitor);

    @Deprecated
    public abstract void monitorHeadsetEvent(boolean monitor);

    public abstract int muteAllRemoteAudioStreams(boolean muted);

    public abstract int muteAllRemoteVideoStreams(boolean muted);

    public abstract int muteLocalAudioStream(boolean muted);

    public abstract int muteLocalVideoStream(boolean muted);

    public abstract int muteRecordingSignal(boolean muted);

    public abstract int muteRemoteAudioStream(int uid, boolean muted);

    public abstract int muteRemoteVideoStream(int userId, boolean muted);

    public abstract int pauseAllChannelMediaRelay();

    public abstract int pauseAllEffects();

    public abstract int pauseAudio();

    public abstract int pauseAudioMixing();

    public abstract int pauseEffect(int soundId);

    public abstract int playAllEffects(int loopCount, double pitch, double pan, double gain, boolean publish);

    public abstract int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish);

    public abstract int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish, int startPos);

    public abstract int preloadChannel(String token, String channelName, int optionalUid);

    public abstract int preloadChannel(String token, String channelName, String userAccount);

    public abstract int preloadEffect(int soundId, String filePath);

    public abstract int preloadEffect(int soundId, String filePath, int startPos);

    public abstract int pullPlaybackAudioFrame(ByteBuffer data, int lengthInByte);

    public abstract int pullPlaybackAudioFrame(byte[] data, int lengthInByte);

    public abstract int pushCaptureAudioFrame(ByteBuffer data, int lengthInByte);

    public abstract int pushCaptureAudioFrame(byte[] data);

    @Deprecated
    public abstract int pushExternalAudioFrame(ByteBuffer data, long timestamp, int trackId);

    public abstract int pushExternalAudioFrame(ByteBuffer data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId);

    @Deprecated
    public abstract int pushExternalAudioFrame(byte[] data, long timestamp);

    public abstract int pushExternalAudioFrame(byte[] data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId);

    public abstract int pushExternalEncodedVideoFrame(ByteBuffer data, EncodedVideoFrameInfo frameInfo);

    public abstract boolean pushExternalVideoFrame(VideoFrame frame);

    @Deprecated
    public abstract boolean pushExternalVideoFrame(AgoraVideoFrame frame);

    public abstract int pushReverseAudioFrame(ByteBuffer data, int lengthInByte);

    public abstract int pushReverseAudioFrame(byte[] data);

    public abstract CodecCapInfo[] queryCodecCapability();

    public abstract int queryDeviceScore();

    public abstract int queryScreenCaptureCapability();

    public abstract int rate(String callId, int rating, String description);

    public abstract int registerAudioEncodedFrameObserver(AudioEncodedFrameObserverConfig config, IAudioEncodedFrameObserver observer);

    public abstract int registerAudioFrameObserver(IAudioFrameObserver observer);

    public abstract int registerAudioSpectrumObserver(IAudioSpectrumObserver observer);

    public abstract int registerExtension(String provider, String extension, Constants.MediaSourceType sourceType);

    public abstract int registerLocalUserAccount(String appId, String userAccount);

    public abstract int registerMediaMetadataObserver(IMetadataObserver observer, int type);

    public abstract int registerVideoEncodedFrameObserver(IVideoEncodedFrameObserver receiver);

    public abstract int registerVideoFrameObserver(IVideoFrameObserver observer);

    public abstract int renewToken(String token);

    public abstract int resumeAllChannelMediaRelay();

    public abstract int resumeAllEffects();

    public abstract int resumeAudio();

    public abstract int resumeAudioMixing();

    public abstract int resumeEffect(int soundId);

    public abstract int selectAudioTrack(int audioIndex);

    public abstract int sendAudioMetadata(byte[] metadata);

    public abstract int sendCustomReportMessage(String id2, String category, String event, String label, int value);

    public abstract int sendStreamMessage(int streamId, byte[] message);

    public abstract int setAVSyncSource(String channelId, int uid);

    public abstract int setAudioEffectParameters(int preset, int param1, int param2);

    public abstract int setAudioEffectPreset(int preset);

    public abstract int setAudioMixingDualMonoMode(Constants.AudioMixingDualMonoMode mode);

    public abstract int setAudioMixingPitch(int pitch);

    public abstract int setAudioMixingPosition(int pos);

    public abstract int setAudioProfile(int profile);

    public abstract int setAudioProfile(int profile, int scenario);

    public abstract int setAudioScenario(int scenario);

    public abstract int setBeautyEffectOptions(boolean enabled, BeautyOptions options);

    public abstract int setCameraAutoFocusFaceModeEnabled(boolean enabled);

    public abstract int setCameraCapturerConfiguration(CameraCapturerConfiguration config);

    public abstract int setCameraExposureFactor(int factor);

    public abstract int setCameraExposurePosition(float positionXinView, float positionYinView);

    public abstract int setCameraFocusPositionInPreview(float positionX, float positionY);

    public abstract int setCameraTorchOn(boolean isOn);

    public abstract int setCameraZoomFactor(float factor);

    public abstract int setChannelProfile(int profile);

    public abstract int setClientRole(int role);

    public abstract int setClientRole(int role, ClientRoleOptions options);

    public abstract int setCloudProxy(int proxyType);

    public abstract int setColorEnhanceOptions(boolean enabled, ColorEnhanceOptions options);

    public abstract int setDefaultAudioRoutetoSpeakerphone(boolean defaultToSpeaker);

    public abstract int setDefaultMuteAllRemoteAudioStreams(boolean muted);

    public abstract int setDefaultMuteAllRemoteVideoStreams(boolean muted);

    public abstract int setDirectCdnStreamingAudioConfiguration(int profile);

    public abstract int setDirectCdnStreamingVideoConfiguration(VideoEncoderConfiguration config);

    public abstract int setDualStreamMode(Constants.SimulcastStreamMode mode);

    public abstract int setDualStreamMode(Constants.SimulcastStreamMode mode, SimulcastStreamConfig streamConfig);

    public abstract int setEarMonitoringAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall);

    public abstract int setEffectPosition(int soundId, int pos);

    public abstract int setEffectsVolume(double volume);

    public abstract int setEnableSpeakerphone(boolean enabled);

    @Deprecated
    public abstract int setEncryptionMode(String encryptionMode);

    @Deprecated
    public abstract int setEncryptionSecret(String secret);

    public abstract int setExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key, String value);

    public abstract int setExtensionProperty(String provider, String extension, String key, String value);

    public abstract int setExtensionProperty(String provider, String extension, String key, String value, Constants.MediaSourceType sourceType);

    public abstract int setExtensionProviderProperty(String provider, String key, String value);

    public abstract int setExternalAudioSink(boolean enabled, int sampleRate, int channels);

    @Deprecated
    public abstract int setExternalAudioSource(boolean enabled, int sampleRate, int channels);

    @Deprecated
    public abstract int setExternalAudioSource(boolean enabled, int sampleRate, int channels, boolean localPlayback, boolean publish);

    public abstract int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType);

    public abstract int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType, EncodedVideoTrackOptions encodedOpt);

    public abstract int setHeadphoneEQParameters(int lowGain, int highGain);

    public abstract int setHeadphoneEQPreset(int preset);

    public abstract int setHighQualityAudioParameters(boolean fullband, boolean stereo, boolean fullBitrate);

    public abstract int setInEarMonitoringVolume(int volume);

    public abstract int setLocalAccessPoint(LocalAccessPointConfiguration config);

    public abstract int setLocalPublishFallbackOption(int option);

    @Deprecated
    public abstract int setLocalRenderMode(int renderMode);

    public abstract int setLocalRenderMode(int renderMode, int mirrorMode);

    @Deprecated
    public abstract int setLocalVideoMirrorMode(int mode);

    public abstract int setLocalVoiceEqualization(Constants.AUDIO_EQUALIZATION_BAND_FREQUENCY bandFrequency, int bandGain);

    public abstract int setLocalVoicePitch(double pitch);

    public abstract int setLocalVoiceReverb(Constants.AUDIO_REVERB_TYPE reverbKey, int value);

    public abstract int setLogFile(String filePath);

    public abstract int setLogFileSize(long fileSizeInKBytes);

    public abstract int setLogFilter(int filter);

    public abstract int setLogLevel(int level);

    public abstract int setLowlightEnhanceOptions(boolean enabled, LowLightEnhanceOptions options);

    public abstract int setMixedAudioFrameParameters(int sampleRate, int channel, int samplesPerCall);

    public abstract int setParameters(String parameters);

    public abstract int setPlaybackAudioFrameBeforeMixingParameters(int sampleRate, int channel);

    public abstract int setPlaybackAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall);

    @Deprecated
    public abstract void setPreferHeadset(boolean enabled);

    public abstract int setPublishAudioFrameParameters(int sampleRate, int channel, int samplesPerCall);

    public abstract int setRecordingAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall);

    public abstract int setRemoteDefaultVideoStreamType(int streamType);

    @Deprecated
    public abstract int setRemoteRenderMode(int userId, int renderMode);

    public abstract int setRemoteRenderMode(int userId, int renderMode, int mirrorMode);

    public abstract int setRemoteSubscribeFallbackOption(int option);

    public abstract int setRemoteUserPriority(int uid, int userPriority);

    public abstract int setRemoteUserSpatialAudioParams(int uid, SpatialAudioParams params);

    public abstract int setRemoteVideoStreamType(int uid, int streamType);

    public abstract int setRemoteVideoSubscriptionOptions(int uid, VideoSubscriptionOptions options);

    public abstract int setRemoteVoicePosition(int uid, double pan, double gain);

    public abstract int setSubscribeAudioAllowlist(int[] uidList);

    public abstract int setSubscribeAudioBlocklist(int[] uidList);

    public abstract int setSubscribeVideoAllowlist(int[] uidList);

    public abstract int setSubscribeVideoBlocklist(int[] uidList);

    public abstract int setVideoDenoiserOptions(boolean enabled, VideoDenoiserOptions options);

    public abstract int setVideoEncoderConfiguration(VideoEncoderConfiguration config);

    public abstract int setVideoProfile(int profile, boolean swapWidthAndHeight);

    public abstract int setVideoQualityParameters(boolean preferFrameRateOverImageQuality);

    public abstract int setVoiceBeautifierParameters(int preset, int param1, int param2);

    public abstract int setVoiceBeautifierPreset(int preset);

    public abstract int setVoiceConversionParameters(int preset, int param1, int param2);

    public abstract int setVoiceConversionPreset(int preset);

    public abstract int setVolumeOfEffect(int soundId, double volume);

    public abstract int setupLocalVideo(VideoCanvas local);

    public abstract int setupRemoteVideo(VideoCanvas remote);

    public abstract int startAudioMixing(String filePath, boolean loopback, int cycle);

    public abstract int startAudioMixing(String filePath, boolean loopback, int cycle, int startPos);

    public abstract int startAudioRecording(AudioRecordingConfiguration config);

    public abstract int startAudioRecording(String filePath, int quality);

    public abstract int startCameraCapture(Constants.VideoSourceType sourceType, CameraCapturerConfiguration config);

    public abstract int startChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration);

    public abstract int startDirectCdnStreaming(IDirectCdnStreamingEventHandler eventHandler, String publishUrl, DirectCdnStreamingMediaOptions options);

    @Deprecated
    public abstract int startEchoTest();

    public abstract int startEchoTest(int intervalInSeconds);

    public abstract int startEchoTest(EchoTestConfiguration config);

    public abstract int startLastmileProbeTest(LastmileProbeConfig config);

    public abstract int startLocalVideoTranscoder(LocalTranscoderConfiguration config);

    public abstract int startMediaRenderingTracing();

    public abstract int startPreview();

    public abstract int startPreview(Constants.VideoSourceType sourceType);

    public abstract int startRecordingDeviceTest(int indicationInterval);

    public abstract int startRhythmPlayer(String sound1, String sound2, AgoraRhythmPlayerConfig config);

    public abstract int startRtmpStreamWithTranscoding(String url, LiveTranscoding transcoding);

    public abstract int startRtmpStreamWithoutTranscoding(String url);

    public abstract int startScreenCapture(ScreenCaptureParameters screenCaptureParameters);

    public abstract int stopAllEffects();

    public abstract int stopAudioMixing();

    public abstract int stopAudioRecording();

    public abstract int stopCameraCapture(Constants.VideoSourceType sourceType);

    public abstract int stopChannelMediaRelay();

    public abstract int stopDirectCdnStreaming();

    public abstract int stopEchoTest();

    public abstract int stopEffect(int soundId);

    public abstract int stopLastmileProbeTest();

    public abstract int stopLocalVideoTranscoder();

    public abstract int stopPreview();

    public abstract int stopPreview(Constants.VideoSourceType sourceType);

    public abstract int stopRecordingDeviceTest();

    public abstract int stopRhythmPlayer();

    public abstract int stopRtmpStream(String url);

    public abstract int stopScreenCapture();

    public abstract int switchCamera();

    public abstract int takeSnapshot(int uid, String filePath);

    public abstract int unRegisterAudioSpectrumObserver(IAudioSpectrumObserver observer);

    public abstract int unloadAllEffects();

    public abstract int unloadEffect(int soundId);

    public abstract int unregisterMediaMetadataObserver(IMetadataObserver observer, int type);

    public abstract int updateChannelMediaOptions(ChannelMediaOptions options);

    public abstract int updateChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration);

    public abstract int updateDirectCdnStreamingMediaOptions(DirectCdnStreamingMediaOptions options);

    public abstract int updateLocalTranscoderConfiguration(LocalTranscoderConfiguration config);

    public abstract int updatePreloadChannelToken(String token);

    public abstract int updateRtmpTranscoding(LiveTranscoding transcoding);

    public abstract int updateScreenCaptureParameters(ScreenCaptureParameters screenCaptureParameters);

    public abstract String uploadLogFile();

    public abstract int writeLog(int level, String format, Object... args);

    @Deprecated
    public static SurfaceView CreateRendererView(Context context) {
        return new SurfaceView(context);
    }

    @Deprecated
    public static TextureView CreateTextureView(Context context) {
        return new TextureView(context);
    }

    public static synchronized RtcEngine create(RtcEngineConfig config) throws Exception {
        if (config != null) {
            try {
                if (config.mContext != null && RtcEngineImpl.initializeNativeLibs(config.mNativeLibPath)) {
                    RtcEngineImpl rtcEngineImpl = mInstance;
                    if (rtcEngineImpl == null) {
                        mInstance = new RtcEngineImpl(config);
                    } else {
                        rtcEngineImpl.reinitialize(config);
                    }
                    return mInstance;
                }
            } finally {
            }
        }
        return null;
    }

    public static synchronized void destroy() {
        RtcEngineImpl rtcEngineImpl = mInstance;
        if (rtcEngineImpl == null) {
            return;
        }
        rtcEngineImpl.doDestroy();
        mInstance = null;
        System.gc();
    }

    public void addHandler(IRtcEngineEventHandler handler) {
        mInstance.addHandler((IAgoraEventHandler) handler);
    }

    public void removeHandler(IRtcEngineEventHandler handler) {
        mInstance.removeHandler((IAgoraEventHandler) handler);
    }

    public static String getErrorDescription(int error) {
        if (!RtcEngineImpl.initializeNativeLibs()) {
            return "";
        }
        return RtcEngineImpl.nativeGetErrorDescription(error);
    }

    @Deprecated
    public static String getMediaEngineVersion() {
        if (!RtcEngineImpl.initializeNativeLibs()) {
            return "";
        }
        return RtcEngineImpl.nativeGetChatEngineVersion();
    }

    @Deprecated
    public static int getRecommendedEncoderType() {
        return DeviceUtils.getRecommendedEncoderType();
    }

    public static String getSdkVersion() {
        if (!RtcEngineImpl.initializeNativeLibs()) {
            return "";
        }
        return RtcEngineImpl.nativeGetSdkVersion();
    }
}
