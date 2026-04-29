package io.agora.rtc2.internal;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import io.agora.base.VideoFrame;
import io.agora.base.internal.BuildConfig;
import io.agora.base.internal.CalledByNative;
import io.agora.mediaplayer.IMediaPlayer;
import io.agora.mediaplayer.IMediaPlayerAudioFrameObserver;
import io.agora.mediaplayer.IMediaPlayerCacheManager;
import io.agora.mediaplayer.IMediaPlayerCustomDataProvider;
import io.agora.mediaplayer.IMediaPlayerObserver;
import io.agora.mediaplayer.IMediaPlayerVideoFrameObserver;
import io.agora.mediaplayer.data.MediaPlayerSource;
import io.agora.mediaplayer.data.MediaStreamInfo;
import io.agora.rtc2.ChannelMediaOptions;
import io.agora.rtc2.ClientRoleOptions;
import io.agora.rtc2.Constants;
import io.agora.rtc2.DataStreamConfig;
import io.agora.rtc2.DeviceInfo;
import io.agora.rtc2.DirectCdnStreamingMediaOptions;
import io.agora.rtc2.EchoTestConfiguration;
import io.agora.rtc2.EncodedVideoTrackOptions;
import io.agora.rtc2.ExtensionInfo;
import io.agora.rtc2.IAgoraEventHandler;
import io.agora.rtc2.IAudioEffectManager;
import io.agora.rtc2.IAudioEncodedFrameObserver;
import io.agora.rtc2.IAudioFrameObserver;
import io.agora.rtc2.IDirectCdnStreamingEventHandler;
import io.agora.rtc2.IMediaRecorderCallback;
import io.agora.rtc2.IMetadataObserver;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.LeaveChannelOptions;
import io.agora.rtc2.LocalTranscoderConfiguration;
import io.agora.rtc2.PublisherConfiguration;
import io.agora.rtc2.RtcConnection;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineInternal;
import io.agora.rtc2.ScreenCaptureParameters;
import io.agora.rtc2.SimulcastStreamConfig;
import io.agora.rtc2.SpatialAudioParams;
import io.agora.rtc2.UserInfo;
import io.agora.rtc2.audio.AdvancedAudioOptions;
import io.agora.rtc2.audio.AgoraRhythmPlayerConfig;
import io.agora.rtc2.audio.AudioTrackConfig;
import io.agora.rtc2.audio.IAudioSpectrumObserver;
import io.agora.rtc2.internal.RtcEngineEvent;
import io.agora.rtc2.internal.RtcEngineMessage;
import io.agora.rtc2.live.LiveTranscoding;
import io.agora.rtc2.proxy.LocalAccessPointConfiguration;
import io.agora.rtc2.video.AgoraImage;
import io.agora.rtc2.video.AgoraVideoFrame;
import io.agora.rtc2.video.BeautyOptions;
import io.agora.rtc2.video.CameraCapturerConfiguration;
import io.agora.rtc2.video.ChannelMediaInfo;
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
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLContext;
import p951t.C40111a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RtcEngineImpl extends RtcEngineInternal implements IAudioEffectManager {
    private static final int DEFAULT_EXTERNAL_AUDIO_SOURCE_COUNT = 1;
    private static final String TAG = "RtcEngine";
    private static boolean sLibLoaded;
    private PublisherConfiguration mConfiguration;
    private final WeakReference<Context> mContext;
    private long mNativeHandle;
    private static ConcurrentHashMap<String, ExtensionLoadState> mLoadedExtensions = new ConcurrentHashMap<>();
    private static final String[] PRELOAD_EXTENSIONS = {"agora_clear_vision_extension", "agora_segmentation_extension", "agora_screen_capture_extension", "agora_audio_beauty_extension", "agora_spatial_audio_extension", "agora_content_inspect_extension", "agora_super_resolution_extension", "agora_video_decoder_extension", "agora_video_encoder_extension", "agora_video_quality_analyzer_extension", "agora_face_detection_extension"};
    static String nativeLibraryName = "agora-rtc-sdk";
    static String nativeLibraryPrefix = "lib";
    static String nativeLibrarySurffix = ".so";
    private int mExSourceAudioSampleRate = 0;
    private int mExSourceAudioChannels = 0;
    private int mExSinkAudioSampleRate = 0;
    private int mExSinkAudioChannels = 0;
    private int mPushVideoFrameInvalidCnt = 0;
    private AtomicBoolean mIsDestroying = new AtomicBoolean(false);
    private final ConcurrentHashMap<IAgoraEventHandler, Integer> mRtcHandlers = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Pair<String, Object>, ArrayList<IAgoraEventHandler>> mRtcExHandlerMap = new ConcurrentHashMap<>();
    private IRtcEngineEventHandler.RtcStats mRtcStats = null;
    private WifiManager.WifiLock mWifiLock = null;

    public enum ExtensionLoadState {
        LOADED,
        LOAD_FAIL
    }

    public static class InitResult {
        private long nativeHandle;
        private int retVal;

        @CalledByNative("InitResult")
        public InitResult(int retVal, long nativeHandle) {
            this.retVal = retVal;
            this.nativeHandle = nativeHandle;
        }
    }

    private boolean checkRelayConfiguration(ChannelMediaRelayConfiguration relayConfiguration) {
        if (relayConfiguration == null || relayConfiguration.getSrcChannelMediaInfo() == null || relayConfiguration.getDestChannelMediaInfos() == null || relayConfiguration.getDestChannelMediaInfos().isEmpty() || relayConfiguration.getDestChannelMediaInfos().size() > 4) {
            return false;
        }
        for (ChannelMediaInfo channelMediaInfo : relayConfiguration.getDestChannelMediaInfos().values()) {
            if (channelMediaInfo == null || TextUtils.isEmpty(channelMediaInfo.getChannelName())) {
                return false;
            }
        }
        return true;
    }

    public static synchronized boolean initializeNativeLibs() {
        return initializeNativeLibs(null);
    }

    private native int nativeAddVideoWatermark(long nativeRtcEngineAndroid, String url, boolean visibleInPreivew, int[] lrect, int[] prect, String channelId, int localUid);

    private native int nativeAdjustAudioMixingPlayoutVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustAudioMixingPublishVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustAudioMixingVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustCustomAudioPlayoutVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeAdjustCustomAudioPublishVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeAdjustPlaybackSignalVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeAdjustRecordingSignalVolume(long nativeRtcEngineAndroid, int volume, String channelId, int localUid);

    private native int nativeAdjustUserPlaybackSignalVolume(long nativeRtcEngineAndroid, int uid, int volume, String channelId, int localUid);

    private native int nativeClearVideoWatermarkEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeClearVideoWatermarks(long nativeRtcEngineAndroid);

    private native int nativeComplain(long nativeRtcEngineAndroid, String callId, String description);

    private native int nativeConfigRhythmPlayer(long nativeRtcEngineAndroid, AgoraRhythmPlayerConfig config);

    private native int nativeCreateCustomAudioTrack(long nativeRtcEngineAndroid, int type, boolean enableLocalPlayback);

    private native int nativeCreateCustomEncodedVideoTrack(long nativeRtcEngineAndroid, EncodedVideoTrackOptions encodedOpt);

    private native int nativeCreateCustomVideoTrack(long nativeRtcEngineAndroid);

    private native int nativeCreateDataStream(long nativeRtcEngineAndroid, boolean reliable, boolean ordered, String channelId, int localUid);

    private native int nativeCreateDataStream2(long nativeRtcEngineAndroid, boolean ordered, boolean syncWithAudio, String channelId, int localUid);

    private native int nativeCreateMediaPlayer(long nativeRtcEngineAndroid);

    private static native int nativeDestroy(long handle);

    private native int nativeDestroyCustomAudioTrack(long nativeRtcEngineAndroid, int audioTrackId);

    private native int nativeDestroyCustomEncodedVideoTrack(long nativeRtcEngineAndroid, int videoTrackId);

    private native int nativeDestroyCustomVideoTrack(long nativeRtcEngineAndroid, int videoTrackId);

    private native int nativeDisableAudioSpectrumMonitor(long nativeRtcEngineAndroid);

    private native int nativeDisableVideo(long nativeRtcEngineAndroid);

    private native int nativeEnableAudio(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeEnableAudioSpectrumMonitor(long nativeRtcEngineAndroid, int intervalInMS);

    private native int nativeEnableAudioVolumeIndication(long nativeRtcEngineAndroid, int interval, int smooth, boolean reportVad, String channelId, int localUid);

    private native int nativeEnableContentInspect(long nativeRtcEngineAndroid, boolean enabled, byte[] config, String channelId, int localUid);

    private native int nativeEnableCustomAudioLocalPlayback(long nativeRtcEngineAndroid, int sourceId, boolean enabled);

    private native int nativeEnableDualStreamModeEx(long nativeRtcEngineAndroid, boolean enabled, SimulcastStreamConfig streamConfig, String channelId, int localUid);

    private native int nativeEnableEchoCancellationExternal(long nativeRtcEngineAndroid, boolean enabled, int audioSourceDelay);

    private native int nativeEnableEncryption(long nativeRtcEngineAndroid, boolean enabled, int encryptionMode, String encryptionKey, byte[] encryptionKdfSalt, boolean datastreamEncryptionEnabled);

    private native int nativeEnableEncryptionEx(long nativeRtcEngineAndroid, boolean enabled, int encryptionMode, String encryptionKey, byte[] encryptionKdfSalt, boolean datastreamEncryptionEnabled, String channelId, int localUid);

    private native int nativeEnableExtension(long nativeRtcEngineAndroid, String provider, String extension, boolean enable, int sourceType);

    private native int nativeEnableExtension2(long nativeRtcEngineAndroid, String provider, String extension, boolean enable, int sourceType, int remoteUid, String channelId, int localUid);

    private native int nativeEnableExternalAudioSourceLocalPlayback(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableFaceDetection(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableInEarMonitoring(long nativeRtcEngineAndroid, boolean enabled, int includeAudioFilters);

    private native int nativeEnableInstantMediaRendering(long nativeRtcEngineAndroid);

    private native int nativeEnableLocalAudio(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeEnableLocalVideo(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableSoundPositionIndication(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableSpatialAudio(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeEnableVideo(long nativeRtcEngineAndroid);

    private native int nativeEnableVideoImageSource(long nativeRtcEngineAndroid, boolean enabled, String imageUrl, int fps, int mirrorMode);

    private native int nativeEnableVirtualBackground(long nativeRtcEngineAndroid, boolean enabled, int backgroundSourceType, int color, String source, int blurDegree, int modelType, float greenCapacity);

    private native DeviceInfo nativeGetAudioDeviceInfo(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingCurrentPosition(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingDuration(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingPlayoutVolume(long nativeRtcEngineAndroid);

    private native int nativeGetAudioMixingPublishVolume(long nativeRtcEngineAndroid);

    private native int nativeGetAudioTrackCount(long nativeRtcEngineAndroid);

    private native String nativeGetCallId(long nativeRtcEngineAndroid);

    private native String nativeGetCallIdEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native boolean nativeGetCameraAutoFocusFaceModeSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraExposurePositionSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraExposureSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraFaceDetectSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraFocusSupported(long nativeRtcEngineAndroid);

    private native float nativeGetCameraMaxZoomFactor(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraTorchSupported(long nativeRtcEngineAndroid);

    private native boolean nativeGetCameraZoomSupported(long nativeRtcEngineAndroid);

    public static native String nativeGetChatEngineVersion();

    private native int nativeGetConnectionState(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native long nativeGetCurrentMonotonicTimeInMs(long nativeRtcEngineAndroid);

    private native int nativeGetEffectCurrentPosition(long nativeRtcEngineAndroid, int soundId);

    private native int nativeGetEffectDuration(long nativeRtcEngineAndroid, String filePath);

    private native double nativeGetEffectsVolume(long nativeRtcEngineAndroid);

    public static native String nativeGetErrorDescription(int err);

    private native String nativeGetExtensionProperty(long nativeRtcEngineAndroid, String provider, String extension, String key, int sourceType);

    private native String nativeGetExtensionProperty2(long nativeRtcEngineAndroid, String provider, String extension, String key, int sourceType, int remoteUid, String channelId, int localUid);

    private native long nativeGetMediaPlayer(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeGetNetworkType(long nativeRtcEngineAndroid);

    private native long nativeGetNtpWallTimeInMs(long nativeRtcEngineAndroid);

    private native String nativeGetParameter(long nativeRtcEngineAndroid, String parameter, String args);

    private native String nativeGetParameters(long nativeRtcEngineAndroid, String parameters);

    private native String nativeGetProfile(long nativeRtcEngineAndroid);

    private native long nativeGetRtcEngine(long nativeRtcEngineAndroid);

    public static native String nativeGetSdkVersion();

    private native int nativeGetUserInfoByUid(long nativeRtcEngineAndroid, int uid, UserInfo userInfo);

    private native int nativeGetUserInfoByUidEx(long nativeRtcEngineAndroid, int uid, UserInfo info, String channelId, int localUid);

    private native int nativeGetUserInfoByUserAccount(long nativeRtcEngineAndroid, String userAccount, UserInfo info);

    private native int nativeGetUserInfoByUserAccountEx(long nativeRtcEngineAndroid, String userAccount, UserInfo info, String channelId, int localUid);

    private native int nativeGetVolumeOfEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeInitMediaPlayerCacheManager(long nativeRtcEngineAndroid);

    private native boolean nativeIsFeatureAvailableOnDevice(long nativeRtcEngineAndroid, int type);

    private native boolean nativeIsSpeakerphoneEnabled(long nativeRtcEngineAndroid);

    private native int nativeJoinChannel(long nativeRtcEngineAndroid, String token, String channelID, String info, int uid);

    private native int nativeJoinChannel2(long nativeRtcEngineAndroid, String token, String channelID, int uid, ChannelMediaOptions options);

    private native int nativeJoinChannelEx(long nativeRtcEngineAndroid, String token, String channelID, int uid, ChannelMediaOptions options);

    private native int nativeJoinChannelWithUserAccount(long nativeRtcEngineAndroid, String token, String channelId, String userAccount, ChannelMediaOptions options);

    private native int nativeJoinChannelWithUserAccountEx(long nativeRtcEngineAndroid, String token, String channelId, String userAccount, ChannelMediaOptions options);

    private native int nativeLeaveChannel(long nativeRtcEngineAndroid, LeaveChannelOptions options);

    private native int nativeLeaveChannelEx(long nativeRtcEngineAndroid, String channelId, int uid, LeaveChannelOptions options);

    private native int nativeLoadExtensionProvider(long nativeRtcEngineAndroid, String path);

    public static native int nativeLog(int level, String msg);

    private native String nativeMakeQualityReportUrl(long nativeRtcEngineAndroid, String channel, String listenerUid, String speakerUid, int format);

    private native int nativeMediaPlayerAdjustPlayoutVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeMediaPlayerAdjustPublishSignalVolume(long nativeRtcEngineAndroid, int sourceId, int volume);

    private native int nativeMediaPlayerChangePlaybackSpeed(long nativeRtcEngineAndroid, int sourceId, int speed);

    private native int nativeMediaPlayerDestroy(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerEnableAutoRemoveCache(long nativeRtcEngineAndroid, boolean enable);

    private native int nativeMediaPlayerEnableAutoSwitchAgoraCDN(long nativeRtcEngineAndroid, int sourceId, boolean enable);

    private native int nativeMediaPlayerGetAgoraCDNLineCount(long nativeRtcEngineAndroid, int sourceId);

    private native String nativeMediaPlayerGetCacheDir(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerGetCacheFileCount(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerGetCurrentAgoraCDNIndex(long nativeRtcEngineAndroid, int sourceId);

    private native long nativeMediaPlayerGetDuration(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetMaxCacheFileCount(long nativeRtcEngineAndroid);

    private native long nativeMediaPlayerGetMaxCacheFileSize(long nativeRtcEngineAndroid);

    private native boolean nativeMediaPlayerGetMute(long nativeRtcEngineAndroid, int sourceId);

    private native long nativeMediaPlayerGetPlayPosition(long nativeRtcEngineAndroid, int sourceId);

    private native String nativeMediaPlayerGetPlaySrc(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetPlayoutVolume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetPublishSignalVolume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetState(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerGetStreamCount(long nativeRtcEngineAndroid, int sourceId);

    private native MediaStreamInfo nativeMediaPlayerGetStreamInfo(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerMute(long nativeRtcEngineAndroid, int sourceId, boolean muted);

    private native int nativeMediaPlayerOpen(long nativeRtcEngineAndroid, int sourceId, String url, long startPos);

    private native int nativeMediaPlayerOpenWithAgoraCDNSrc(long nativeRtcEngineAndroid, int sourceId, String src, long startPos);

    private native int nativeMediaPlayerOpenWithCustormProviderData(long nativeRtcEngineAndroid, int sourceId, long startPos, IMediaPlayerCustomDataProvider provider);

    private native int nativeMediaPlayerOpenWithSource(long nativeRtcEngineAndroid, int sourceId, MediaPlayerSource source);

    private native int nativeMediaPlayerPause(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerPlay(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerPlayPreloadedSrc(long nativeRtcEngineAndroid, int sourceId, String src);

    private native int nativeMediaPlayerPreloadSrc(long nativeRtcEngineAndroid, int sourceId, String src, long startPos);

    private native int nativeMediaPlayerRegisterAudioFrameObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerAudioFrameObserver receiver, int mode);

    private native int nativeMediaPlayerRegisterPlayerObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerObserver playerObserver);

    private native int nativeMediaPlayerRegisterVideoFrameObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerVideoFrameObserver observer);

    private native int nativeMediaPlayerRemoveAllCaches(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerRemoveCacheByUri(long nativeRtcEngineAndroid, String uri);

    private native int nativeMediaPlayerRemoveOldCache(long nativeRtcEngineAndroid);

    private native int nativeMediaPlayerRenewAgoraCDNSrcToken(long nativeRtcEngineAndroid, int sourceId, String token, long ts2);

    private native int nativeMediaPlayerResume(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerSeek(long nativeRtcEngineAndroid, int sourceId, long newPos);

    private native int nativeMediaPlayerSelectAudioTrack(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSelectInternalSubtitle(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSelectMultiAudioTrack(long nativeRtcEngineAndroid, int sourceId, int playoutTrackIndex, int publishTrackIndex);

    private native int nativeMediaPlayerSetAudioDualMonoMode(long nativeRtcEngineAndroid, int sourceId, int mode);

    private native int nativeMediaPlayerSetAudioPitch(long nativeRtcEngineAndroid, int sourceId, int pitch);

    private native int nativeMediaPlayerSetCacheDir(long nativeRtcEngineAndroid, String path);

    private native int nativeMediaPlayerSetExternalSubtitle(long nativeRtcEngineAndroid, int sourceId, String url);

    private native int nativeMediaPlayerSetLoopCount(long nativeRtcEngineAndroid, int sourceId, int loopCount);

    private native int nativeMediaPlayerSetMaxCacheFileCount(long nativeRtcEngineAndroid, int count);

    private native int nativeMediaPlayerSetMaxCacheFileSize(long nativeRtcEngineAndroid, long cacheSize);

    private native int nativeMediaPlayerSetPlayerOption(long nativeRtcEngineAndroid, int sourceId, String key, int value);

    private native int nativeMediaPlayerSetPlayerOptionString(long nativeRtcEngineAndroid, int sourceId, String key, String value);

    private native int nativeMediaPlayerSetRenderMode(long nativeRtcEngineAndroid, int sourceId, int mode);

    private native int nativeMediaPlayerSetSpatialAudioParams(long nativeRtcEngineAndroid, int sourceId, SpatialAudioParams params);

    private native int nativeMediaPlayerSetView(long nativeRtcEngineAndroid, int sourceId, View videoView);

    private native int nativeMediaPlayerStop(long nativeRtcEngineAndroid, int sourceId);

    private native int nativeMediaPlayerSwitchAgoraCDNLineByIndex(long nativeRtcEngineAndroid, int sourceId, int index);

    private native int nativeMediaPlayerSwitchAgoraCDNSrc(long nativeRtcEngineAndroid, int sourceId, String src, boolean syncPts);

    private native int nativeMediaPlayerSwitchSrc(long nativeRtcEngineAndroid, int sourceId, String src, boolean syncPts);

    private native int nativeMediaPlayerTakeScreenshot(long nativeRtcEngineAndroid, int sourceId, String filename);

    private native int nativeMediaPlayerUnRegisterPlayerObserver(long nativeRtcEngineAndroid, int sourceId, IMediaPlayerObserver playerObserver);

    private native int nativeMediaPlayerUnloadSrc(long nativeRtcEngineAndroid, int sourceId, String src);

    private native int nativeMuteAllRemoteAudioStreams(long nativeRtcEngineAndroid, boolean mute, String channelId, int localUid);

    private native int nativeMuteAllRemoteVideoStreams(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteLocalAudioStream(long nativeRtcEngineAndroid, boolean mute, String channelId, int localUid);

    private native int nativeMuteLocalVideoStream(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteRecordingSignal(long nativeRtcEngineAndroid, boolean muted, String channelId, int localUid);

    private native int nativeMuteRemoteAudioStream(long nativeRtcEngineAndroid, int uid, boolean mute, String channelId, int localUid);

    private native int nativeMuteRemoteVideoStream(long nativeRtcEngineAndroid, int uid, boolean muted, String channelId, int localUid);

    private native Object nativeObjectInit(RtcEngineConfig config);

    private native int nativePauseAllChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativePauseAllEffects(long nativeRtcEngineAndroid);

    private native int nativePauseAudio(long nativeRtcEngineAndroid);

    private native int nativePauseAudioMixing(long nativeRtcEngineAndroid);

    private native int nativePauseEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativePlayAllEffects(long nativeRtcEngineAndroid, int loopCount, double pitch, double pan, double gain, boolean publish);

    private native int nativePlayEffectWithFilePath(long nativeRtcEngineAndroid, int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish, int startPos);

    private native int nativePreloadChannel(long nativeRtcEngineAndroid, String token, String channelID, int uid);

    private native int nativePreloadChannelWithUserAccount(long nativeRtcEngineAndroid, String token, String channelID, String userAccount);

    private native int nativePreloadEffect(long nativeRtcEngineAndroid, int soundId, String filePath, int startPos);

    private native int nativePullAudioFrame(long nativeRtcEngineAndroid, ByteBuffer data, int length, int sampleRate, int channel);

    private native int nativePushCaptureAudioFrame(long nativeRtcEngineAndroid, ByteBuffer data, int length, int sampleRate, int channel);

    private native int nativePushExternalAgoraVideoFrame(long nativeRtcEngineAndroid, int format, byte[] buffer, int stride, int height, int cropLeft, int cropTop, int cropRight, int cropBottom, int rotation, long timestamp, EGLContext eglContext10, android.opengl.EGLContext eglContext14, long textureid, float[] matrix, int videoTrackId);

    private native int nativePushExternalAudioFrameRawData(long nativeRtcEngineAndroid, ByteBuffer data, long timestamp, int sampleRate, int bytesPerSample, int channels, int trackId);

    private native int nativePushExternalEncodedVideoFrame(long nativeRtcEngineAndroid, ByteBuffer data, EncodedVideoFrameInfo frameInfo, int videoTrackId);

    private native int nativePushReverseAudioFrame(long nativeRtcEngineAndroid, ByteBuffer data, int length, int sampleRate, int channel);

    private native CodecCapInfo[] nativeQueryCodecCapability(long nativeRtcEngineAndroid);

    private native int nativeQueryDeviceScore(long nativeRtcEngineAndroid);

    private native int nativeQueryScreenCaptureCapability(long nativeRtcEngineAndroid);

    private native int nativeRate(long nativeRtcEngineAndroid, String callId, int rating, String description);

    private native int nativeRegisterAudioFrameObserver(long nativeRtcEngineAndroid, IAudioFrameObserver receiver);

    private native int nativeRegisterAudioSpectrumObserver(long nativeRtcEngineAndroid, IAudioSpectrumObserver observer);

    private native int nativeRegisterExtension(long nativeRtcEngineAndroid, String provider, String extension, int sourceType);

    private native int nativeRegisterLocalUserAccount(long nativeRtcEngineAndroid, String appId, String userAccount);

    private native int nativeRegisterMediaMetadataObserver(long nativeRtcEngineAndroid, Object observer, int type);

    private native int nativeRegisterMediaPlayerAudioSpectrumObserver(long nativeRtcEngineAndroid, int sourceId, IAudioSpectrumObserver observer, int intervalInMS);

    private native int nativeRegisterVideoEncodedFrameObserver(long nativeRtcEngineAndroid, IVideoEncodedFrameObserver receiver);

    private native int nativeRegisterVideoFrameObserver(long nativeRtcEngineAndroid, IVideoFrameObserver ob2);

    private native int nativeReleaseRecorder(long nativeRtcEngineAndroid);

    private native int nativeRenewToken(long nativeRtcEngineAndroid, String token);

    private native int nativeResumeAllChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeResumeAllEffects(long nativeRtcEngineAndroid);

    private native int nativeResumeAudio(long nativeRtcEngineAndroid);

    private native int nativeResumeAudioMixing(long nativeRtcEngineAndroid);

    private native int nativeResumeEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeSelectAudioTrack(long nativeRtcEngineAndroid, int audioIndex);

    private native int nativeSendAudioMetadata(long nativeRtcEngineAndroid, byte[] data, String channelId, int localUid);

    private native int nativeSendCustomReportMessage(long nativeRtcEngineAndroid, String id2, String category, String event, String label, int value, String channelId, int localUid);

    private native int nativeSendStreamMessage(long nativeRtcEngineAndroid, int streamId, byte[] data, String channelId, int localUid);

    private native int nativeSetAVSyncSource(long nativeRtcEngineAndroid, String channelId, int uid);

    private native int nativeSetAdvancedAudioOptions(long nativeRtcEngineAndroid, int audioprocessingchannels);

    private native int nativeSetApiCallMode(long nativeRtcEngineAndroid, int syncCallTimeout);

    private native int nativeSetAudioEffectParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetAudioEffectPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetAudioMixingDualMonoMode(long nativeRtcEngineAndroid, int mode);

    private native int nativeSetAudioMixingPitch(long nativeRtcEngineAndroid, int pitch);

    private native int nativeSetAudioMixingPosition(long nativeRtcEngineAndroid, int pos);

    private native int nativeSetAudioProfile(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetAudioProfileScenario(long nativeRtcEngineAndroid, int profile, int scenario);

    private native int nativeSetAudioScenario(long nativeRtcEngineAndroid, int scenario);

    private native int nativeSetBeautyEffectOptions(long nativeRtcEngineAndroid, boolean enable, int contrast, float lightening, float smoothness, float redness, float sharpness);

    private native int nativeSetCameraAutoFocusFaceModeEnabled(long nativeRtcEngineAndroid, boolean enabled);

    private native int nativeSetCameraCapturerConfiguration(long nativeRtcEngineAndroid, CameraCapturerConfiguration config);

    private native int nativeSetCameraExposureFactor(long nativeRtcEngineAndroid, int factor);

    private native int nativeSetCameraExposurePosition(long nativeRtcEngineAndroid, float positionXinView, float positionYinView);

    private native int nativeSetCameraFocusPositionInPreview(long nativeRtcEngineAndroid, float positionX, float positionY);

    private native int nativeSetCameraTorchOn(long nativeRtcEngineAndroid, boolean isOn);

    private native int nativeSetCameraZoomFactor(long nativeRtcEngineAndroid, float factor);

    private native int nativeSetChannelProfile(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetClientRole(long nativeRtcEngineAndroid, int role, Object options);

    private native int nativeSetCloudProxy(long nativeRtcEngineAndroid, int proxyType);

    private native int nativeSetColorEnhanceOptions(long nativeRtcEngineAndroid, boolean enable, float strength, float skinProtect);

    private native int nativeSetDefaultAudioRoutetoSpeakerphone(long nativeRtcEngineAndroid, boolean defaultToSpeaker);

    private native int nativeSetDefaultMuteAllRemoteAudioStreams(long nativeRtcEngineAndroid, boolean mute);

    private native int nativeSetDefaultMuteAllRemoteVideoStreams(long nativeRtcEngineAndroid, boolean muted);

    private native int nativeSetDirectCdnStreamingAudioConfiguration(long nativeRtcEngineAndroid, int profile);

    private native int nativeSetDirectCdnStreamingVideoConfiguration(long nativeRtcEngineAndroid, int width, int height, int frameRate, int bitrate, int minBitrate, int orientationMode, int mirrorMode, int degradationPrefer);

    private native int nativeSetDualStreamModeEx(long nativeRtcEngineAndroid, int mode, SimulcastStreamConfig streamConfig, String channelId, int localUid);

    private native int nativeSetEarMonitoringAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetEffectPosition(long nativeRtcEngineAndroid, int soundId, int pos);

    private native int nativeSetEffectsVolume(long nativeRtcEngineAndroid, double volume);

    private native int nativeSetEnableSpeakerphone(long nativeRtcEngineAndroid, boolean speakerOn);

    private native int nativeSetEncryptionMode(long nativeRtcEngineAndroid, String encryptionMode);

    private native int nativeSetEncryptionSecret(long nativeRtcEngineAndroid, String secret);

    private native int nativeSetExtensionProperty(long nativeRtcEngineAndroid, String provider, String extension, String key, String value, int sourceType);

    private native int nativeSetExtensionProperty2(long nativeRtcEngineAndroid, String provider, String extension, String key, String value, int sourceType, int remoteUid, String channelId, int localUid);

    private native int nativeSetExtensionProviderProperty(long nativeRtcEngineAndroid, String provider, String key, String value);

    private native int nativeSetExternalAudioSink(long nativeRtcEngineAndroid, boolean enabled, int sampleRate, int channels);

    private native int nativeSetExternalAudioSource(long nativeRtcEngineAndroid, boolean enabled, int sampleRate, int channels, boolean localPlayback, boolean publish);

    private native int nativeSetExternalVideoSource(long nativeRtcEngineAndroid, boolean enabled, boolean useTexture, int sourceType, EncodedVideoTrackOptions opt);

    private native int nativeSetHeadphoneEQParameters(long nativeRtcEngineAndroid, int lowGain, int highGain);

    private native int nativeSetHeadphoneEQPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetInEarMonitoringVolume(long nativeRtcEngineAndroid, int volume);

    private native int nativeSetLocalAccessPoint(long nativeRtcEngineAndroid, ArrayList<String> ips, ArrayList<String> domains, String verified_domain, int mode, Object customCofig);

    private native int nativeSetLocalRenderMode(long nativeRtcEngineAndroid, int renderMode, int mirrorMode);

    private native int nativeSetLocalVideoMirrorMode(long nativeRtcEngineAndroid, int mirrorMode);

    private native int nativeSetLocalVoiceEqualization(long nativeRtcEngineAndroid, int bandFrequency, int bandGain);

    private native int nativeSetLocalVoicePitch(long nativeRtcEngineAndroid, double pitch);

    private native int nativeSetLocalVoiceReverb(long nativeRtcEngineAndroid, int reverbKey, int value);

    private native int nativeSetLogFile(long nativeRtcEngineAndroid, String filePath);

    private native int nativeSetLogFileSize(long nativeRtcEngineAndroid, long fileSizeInKBytes);

    private native int nativeSetLogFilter(long nativeRtcEngineAndroid, int filter);

    private native int nativeSetLogLevel(long nativeRtcEngineAndroid, int level);

    private native int nativeSetLowlightEnhanceOptions(long nativeRtcEngineAndroid, boolean enable, int mode, int level);

    private native int nativeSetMediaRecorderObserver(long nativeRtcEngineAndroid, Object observer, String channelId, int localUid);

    private native int nativeSetMixedAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int samplesPerCall);

    private native int nativeSetParameters(long nativeRtcEngineAndroid, String parameters);

    private native int nativeSetPlaybackAudioFrameBeforeMixingParameters(long nativeRtcEngineAndroid, int sampleRate, int channel);

    private native int nativeSetPlaybackAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetProfile(long nativeRtcEngineAndroid, String profile, boolean merge);

    private native int nativeSetPublishAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int samplesPerCall);

    private native int nativeSetRecordingAudioFrameParameters(long nativeRtcEngineAndroid, int sampleRate, int channel, int mode, int samplesPerCall);

    private native int nativeSetRemoteDefaultVideoStreamType(long nativeRtcEngineAndroid, int streamType);

    private native int nativeSetRemoteRenderMode(long nativeRtcEngineAndroid, int uid, int renderMode, int mirrorMode, String channelId, int localUid);

    private native int nativeSetRemoteUserPriority(long nativeRtcEngineAndroid, int uid, int userPriority);

    private native int nativeSetRemoteUserSpatialAudioParams(long nativeRtcEngineAndroid, int uid, SpatialAudioParams params, String channelId, int localUid);

    private native int nativeSetRemoteVideoStreamType(long nativeRtcEngineAndroid, int userId, int streamType, String channelId, int localUid);

    private native int nativeSetRemoteVideoSubscriptionOptions(long nativeRtcEngineAndroid, int uid, VideoSubscriptionOptions options, String channelId, int localUid);

    private native int nativeSetRemoteVoicePosition(long nativeRtcEngineAndroid, int uid, double pan, double gain, String channelId, int localUid);

    private native int nativeSetSubscribeAudioBlacklist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeAudioWhitelist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeVideoBlacklist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetSubscribeVideoWhitelist(long nativeRtcEngineAndroid, int[] uidList, String channelId, int uid);

    private native int nativeSetVideoDenoiserOptions(long nativeRtcEngineAndroid, boolean enable, int mode, int level);

    private native int nativeSetVideoEncoderConfiguration(long nativeRtcEngineAndroid, int width, int height, int frameRate, int bitrate, int minBitrate, int orientationMode, int mirrorMode, int degradationPrefer, int compressionPreference, int encodingPreference, String channelId, int localUid);

    private native int nativeSetVoiceBeautifierParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetVoiceBeautifierPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetVoiceConversionParameters(long nativeRtcEngineAndroid, int preset, int param1, int param2);

    private native int nativeSetVoiceConversionPreset(long nativeRtcEngineAndroid, int preset);

    private native int nativeSetVolumeOfEffect(long nativeRtcEngineAndroid, int soundId, double volume);

    private native int nativeSetupLocalVideo(long nativeRtcEngineAndroid, View view, int renderMode, int mirrorMode, int sourceType, int mediaPlayerId, int[] rect, int setupMode, boolean enableAlphaMask);

    private native int nativeSetupRemoteVideo(long nativeRtcEngineAndroid, View view, int renderMode, int mirrorMode, int uid, int subviewUid, int[] rect, int setupMode, boolean enableAlphaMask, String channelId, int localUid);

    private native int nativeStartAudioMixing(long nativeRtcEngineAndroid, String filePath, boolean loopback, int cycle, int startPos);

    private native int nativeStartAudioRecording(long nativeRtcEngineAndroid, String filePath, int quality);

    private native int nativeStartAudioRecording2(long nativeRtcEngineAndroid, String filePath, boolean codec, int sampleRate, int fileRecordOption, int quality, int channel);

    private native int nativeStartCameraCapture(long nativeRtcEngineAndroid, int sourceType, CameraCapturerConfiguration config);

    private native int nativeStartChannelMediaRelay(long nativeRtcEngineAndroid, ChannelMediaInfo srcInfo, final ChannelMediaInfo[] descInfos, String channelId, int localUid);

    private native int nativeStartDirectCdnStreaming(long nativeRtcEngineAndroid, Object eventHandler, String publishUrl, DirectCdnStreamingMediaOptions options);

    private native int nativeStartEchoTest(long nativeRtcEngineAndroid);

    private native int nativeStartEchoTestWithConfig(long nativeRtcEngineAndroid, View view, boolean ea2, boolean ev2, String token, String channelId);

    private native int nativeStartEchoTestWithInterval(long nativeRtcEngineAndroid, int intervalInSeconds);

    private native int nativeStartLastmileProbeTest(long nativeRtcEngineAndroid, boolean probeUplink, boolean probeDownlink, int expectedUplinkBitrate, int expectedDownlinkBitrate);

    private native int nativeStartLocalVideoTranscoder(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeStartMediaRenderingTracing(long nativeRtcEngineAndroid);

    private native int nativeStartMediaRenderingTracingEx(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeStartPreview(long nativeRtcEngineAndroid);

    private native int nativeStartPreviewForSourceType(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStartRecording(long nativeRtcEngineAndroid, String path, int containerFormat, int streamType, int maxDuration, int interval, String channelId, int localUid);

    private native int nativeStartRecordingDeviceTest(long nativeRtcEngineAndroid, int indicationInterval);

    private native int nativeStartRhythmPlayer(long nativeRtcEngineAndroid, String sound1, String sound2, AgoraRhythmPlayerConfig config);

    private native int nativeStartRtmpStreamWithTranscoding(long nativeRtcEngineAndroid, String url, byte[] transcoding, String channelId, int localUid);

    private native int nativeStartRtmpStreamWithoutTranscoding(long nativeRtcEngineAndroid, String url, String channelId, int localUid);

    private native int nativeStartScreenCapture(long nativeRtcEngineAndroid, ScreenCaptureParameters parameters);

    private native int nativeStopAllEffects(long nativeRtcEngineAndroid);

    private native int nativeStopAudioMixing(long nativeRtcEngineAndroid);

    private native int nativeStopAudioRecording(long nativeRtcEngineAndroid);

    private native int nativeStopCameraCapture(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStopChannelMediaRelay(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeStopDirectCdnStreaming(long nativeRtcEngineAndroid);

    private native int nativeStopEchoTest(long nativeRtcEngineAndroid);

    private native int nativeStopEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeStopLastmileProbeTest(long nativeRtcEngineAndroid);

    private native int nativeStopLocalVideoTranscoder(long nativeRtcEngineAndroid);

    private native int nativeStopPreview(long nativeRtcEngineAndroid);

    private native int nativeStopPreviewForSourceType(long nativeRtcEngineAndroid, int sourceType);

    private native int nativeStopRecording(long nativeRtcEngineAndroid, String channelId, int localUid);

    private native int nativeStopRecordingDeviceTest(long nativeRtcEngineAndroid);

    private native int nativeStopRhythmPlayer(long nativeRtcEngineAndroid);

    private native int nativeStopRtmpStream(long nativeRtcEngineAndroid, String url, String channelId, int localUid);

    private native int nativeStopScreenCapture(long nativeRtcEngineAndroid);

    private native int nativeSwitchCamera(long nativeRtcEngineAndroid);

    private native int nativeTakeSnapshot(long nativeRtcEngineAndroid, int uid, String filePath, String channelId, int localUid);

    private native int nativeUnRegisterAudioSpectrumObserver(long nativeRtcEngineAndroid, IAudioSpectrumObserver observer);

    private native int nativeUnRegisterMediaPlayerAudioSpectrumObserver(long nativeRtcEngineAndroid, int sourceId, IAudioSpectrumObserver observer);

    private native int nativeUnloadAllEffects(long nativeRtcEngineAndroid);

    private native int nativeUnloadEffect(long nativeRtcEngineAndroid, int soundId);

    private native int nativeUnregisterMediaMetadataObserver(long nativeRtcEngineAndroid, Object observer, int type);

    private native int nativeUpdateChannelMediaOptions(long nativeRtcEngineAndroid, ChannelMediaOptions options, String channelId, int localUid);

    private native int nativeUpdateChannelMediaRelay(long nativeRtcEngineAndroid, ChannelMediaInfo srcInfo, final ChannelMediaInfo[] descInfos, String channelId, int localUid);

    private native int nativeUpdateDirectCdnStreamingMediaOptions(long nativeRtcEngineAndroid, DirectCdnStreamingMediaOptions options);

    private native int nativeUpdateLocalTranscoderConfiguration(long nativeRtcEngineAndroid, byte[] config);

    private native int nativeUpdatePreloadChannelToken(long nativeRtcEngineAndroid, String token);

    private native int nativeUpdateRtmpTranscoding(long nativeRtcEngineAndroid, byte[] transcoding, String channelId, int localUid);

    private native int nativeUpdateScreenCaptureParameters(long nativeRtcEngineAndroid, ScreenCaptureParameters parameters);

    private native String nativeUploadLogFile(long nativeRtcEngineAndroid);

    private native int nativeWriteLog(long nativeRtcEngineAndroid, int level, String log);

    private native int nativeregisterAudioEncodedFrameObserver(long nativeRtcEngineAndroid, IAudioEncodedFrameObserver observer, int postionType, int encodingType);

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    private static boolean safeLoadLibrary(String path, String name) {
        boolean z11 = false;
        try {
            if (TextUtils.isEmpty(path)) {
                System.loadLibrary(name);
            } else {
                System.load(getNativeLibFullPath(path, name));
            }
            z11 = true;
        } catch (NullPointerException | SecurityException | Exception | UnsatisfiedLinkError unused) {
        }
        if (!z11) {
            Log.i(TAG, "failed to load library " + name + " from " + path);
        }
        return z11;
    }

    private int setParameter(String key, int value) {
        return setParameters(formatString("{\"%s\":%d}", key, Integer.valueOf(value)));
    }

    private int setParameterObject(String key, String value) {
        return setParameters(formatString("{\"%s\":%s}", key, value));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int validatePushExternalVideoFrame(AgoraVideoFrame frame) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (frame == null) {
            return -2;
        }
        int i17 = frame.format;
        if (i17 == 10 || i17 == 11) {
            return 0;
        }
        byte[] bArr = frame.buf;
        if (bArr == null || bArr.length == 0) {
            return -2;
        }
        if (i17 == 1) {
            int i18 = frame.stride;
            i12 = (i18 + 1) / 2;
            int i19 = frame.height;
            i15 = (i18 * i19) + (((i19 + 1) / 2) * i12 * 2);
            i16 = (frame.cropRight + 1) / 2;
        } else {
            if (i17 == 2 || i17 == 4) {
                int i21 = frame.stride;
                i11 = (((frame.height * i21) * 4) - frame.cropRight) - (frame.cropBottom * i21);
                return bArr.length < i11 ? -2 : 0;
            }
            if (i17 == 3) {
                int i22 = frame.stride;
                i12 = i22 % 2 == 0 ? i22 : i22 + 1;
                int i23 = frame.height;
                i15 = (i22 * i23) + (((i23 + 1) / 2) * i12);
                i16 = frame.cropRight;
            } else {
                if (i17 != 16) {
                    return -2;
                }
                int i24 = frame.stride;
                i12 = (i24 + 1) / 2;
                int i25 = frame.height;
                i13 = ((i24 * i25) + ((i25 * i12) * 2)) - ((frame.cropRight + 1) / 2);
                i14 = frame.cropBottom;
                i11 = i13 - (i14 * i12);
                if (bArr.length < i11) {
                }
            }
        }
        i13 = i15 - i16;
        i14 = (frame.cropBottom + 1) / 2;
        i11 = i13 - (i14 * i12);
        if (bArr.length < i11) {
        }
    }

    public synchronized void addHandler(IAgoraEventHandler handler) {
        this.mRtcHandlers.put(handler, 0);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized void addHandlerEx(IRtcEngineEventHandler handler, RtcConnection connection) {
        if (handler == null || connection == null) {
            return;
        }
        addHandlerExKey(Pair.create(getChannelId(connection), Integer.valueOf(getUserId(connection))), handler);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int addVideoWatermark(AgoraImage watermark) {
        if (watermark == null || TextUtils.isEmpty(watermark.url)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                WatermarkOptions watermarkOptions = new WatermarkOptions();
                String str = watermark.url;
                watermarkOptions.visibleInPreview = false;
                WatermarkOptions.Rectangle rectangle = new WatermarkOptions.Rectangle(watermark.f129550x, watermark.f129551y, watermark.width, watermark.height);
                watermarkOptions.positionInLandscapeMode = rectangle;
                watermarkOptions.positionInPortraitMode = rectangle;
                return addVideoWatermark(str, watermarkOptions);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustRecordingSignalVolume(int volume) {
        return adjustRecordingSignalVolumeEx(volume, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustUserPlaybackSignalVolume(int uid, int volume) {
        return adjustUserPlaybackSignalVolumeEx(uid, volume, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int createDataStream(DataStreamConfig config) {
        return createDataStreamEx(config, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int createDataStreamEx(DataStreamConfig config, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeCreateDataStream2(j11, config.ordered, config.syncWithAudio, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public synchronized void doDestroy() {
        if (this.mNativeHandle != 0) {
            this.mIsDestroying.set(true);
            MediaPlayerCacheManagerImpl.destroyMediaPlayerCacheManager();
            nativeSetExternalAudioSource(this.mNativeHandle, false, 0, 0, false, false);
            nativeSetExternalVideoSource(this.mNativeHandle, false, false, Constants.ExternalVideoSourceType.getValue(Constants.ExternalVideoSourceType.VIDEO_FRAME), null);
            nativeDestroy(this.mNativeHandle);
            this.mNativeHandle = 0L;
            sLibLoaded = false;
            this.mIsDestroying.set(false);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableAudioVolumeIndication(int interval, int smooth, boolean reportVad) {
        return enableAudioVolumeIndicationEx(interval, smooth, reportVad, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableContentInspect(boolean enabled, ContentInspectConfig config) {
        return enableContentInspectEx(enabled, config, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableDualStreamMode(boolean enabled) {
        return enableDualStreamMode(enabled, new SimulcastStreamConfig());
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized int enableEncryptionEx(boolean enabled, EncryptionConfig config, RtcConnection connection) throws Throwable {
        Throwable th2;
        try {
            try {
                if (this.mIsDestroying.get()) {
                    return -8;
                }
                try {
                    synchronized (this) {
                        try {
                            long j11 = this.mNativeHandle;
                            if (j11 != 0) {
                                return nativeEnableEncryptionEx(j11, enabled, config.encryptionMode.getValue(), config.encryptionKey, config.encryptionKdfSalt, config.datastreamEncryptionEnabled, getChannelId(connection), getUserId(connection));
                            }
                            try {
                                return -7;
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            throw th;
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableExtension(String provider, String extension, ExtensionInfo extensionInfo, boolean enable) throws Throwable {
        Throwable th2;
        long j11;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    j11 = this.mNativeHandle;
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (j11 == 0) {
                        return -7;
                    }
                    if (extensionInfo == null) {
                        return -2;
                    }
                    return nativeEnableExtension2(j11, provider, extension, enable, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableInEarMonitoring(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                return enableInEarMonitoring(enabled, 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getConnectionState() {
        return getConnectionStateEx(null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 != 0 && extensionInfo != null) {
                    return nativeGetExtensionProperty2(j11, provider, extension, key, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
                }
                return null;
            } finally {
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int getUserInfoByUidEx(int uid, UserInfo userInfo, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (userInfo == null) {
            Logging.m137357e(TAG, "Failed to getUserInfoByUidEx, userInfo null");
            return -2;
        }
        if (connection == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    return nativeGetUserInfoByUidEx(this.mNativeHandle, uid, userInfo, getChannelId(connection), getUserId(connection));
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int getUserInfoByUserAccountEx(String userAccount, UserInfo userInfo, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (userInfo == null) {
            Logging.m137357e(TAG, "Failed to getUserInfoByUserAccountEx, userInfo null");
            return -2;
        }
        if (connection == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    return nativeGetUserInfoByUserAccountEx(this.mNativeHandle, userAccount, userInfo, getChannelId(connection), getUserId(connection));
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public void handleEvent(int eventId, byte[] evt, IAgoraEventHandler handler) {
        if (handler == null || !(handler instanceof IRtcEngineEventHandler)) {
            return;
        }
        if (eventId == 1108) {
            handler.onRequestToken();
            return;
        }
        if (eventId == 1109) {
            RtcEngineMessage.PClientRoleChanged pClientRoleChanged = new RtcEngineMessage.PClientRoleChanged();
            pClientRoleChanged.unmarshall(evt);
            ClientRoleOptions clientRoleOptions = new ClientRoleOptions();
            clientRoleOptions.audienceLatencyLevel = pClientRoleChanged.newRoleLatencyLevel;
            handler.onClientRoleChanged(pClientRoleChanged.oldRole, pClientRoleChanged.newRole, clientRoleOptions);
            return;
        }
        switch (eventId) {
            case 100:
                sendLogEvent(evt);
                break;
            case 101:
                RtcEngineMessage.PError pError = new RtcEngineMessage.PError();
                pError.unmarshall(evt);
                handler.onError(pError.err);
                break;
            case 102:
                RtcEngineMessage.PError pError2 = new RtcEngineMessage.PError();
                pError2.unmarshall(evt);
                handler.onWarning(pError2.err);
                break;
            default:
                switch (eventId) {
                    case 1002:
                        handler.onMediaEngineLoadSuccess();
                        break;
                    case 1102:
                        RtcEngineMessage.PMediaResAudioQuality pMediaResAudioQuality = new RtcEngineMessage.PMediaResAudioQuality();
                        pMediaResAudioQuality.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onAudioQuality(pMediaResAudioQuality.uid, pMediaResAudioQuality.quality, pMediaResAudioQuality.delay, pMediaResAudioQuality.lost);
                        break;
                    case RtcEngineEvent.EvtType.EVT_MEDIA_ENGINE_EVENT /* 1104 */:
                        RtcEngineMessage.PMediaEngineEvent pMediaEngineEvent = new RtcEngineMessage.PMediaEngineEvent();
                        pMediaEngineEvent.unmarshall(evt);
                        if (pMediaEngineEvent.code == 10) {
                            handler.onAudioMixingFinished();
                            break;
                        }
                        break;
                    case RtcEngineEvent.EvtType.EVT_API_CALL_EXECUTED /* 1106 */:
                        onApiCallExecuted(evt, handler);
                        break;
                    case 1112:
                        handler.onTranscodingUpdated();
                        break;
                    case RtcEngineEvent.EvtType.EVT_OPEN_CHANNEL_SUCCESS /* 13001 */:
                        RtcEngineMessage.PMediaResJoinMedia pMediaResJoinMedia = new RtcEngineMessage.PMediaResJoinMedia();
                        pMediaResJoinMedia.unmarshall(evt);
                        IRtcEngineEventHandler iRtcEngineEventHandler = (IRtcEngineEventHandler) handler;
                        if (pMediaResJoinMedia.firstSuccess) {
                            iRtcEngineEventHandler.onJoinChannelSuccess(pMediaResJoinMedia.channel, pMediaResJoinMedia.uid, pMediaResJoinMedia.elapsed);
                            break;
                        } else {
                            iRtcEngineEventHandler.onRejoinChannelSuccess(pMediaResJoinMedia.channel, pMediaResJoinMedia.uid, pMediaResJoinMedia.elapsed);
                            break;
                        }
                    case RtcEngineEvent.EvtType.EVT_RTC_STATS /* 13010 */:
                        RtcEngineMessage.PMediaResRtcStats pMediaResRtcStats = new RtcEngineMessage.PMediaResRtcStats();
                        pMediaResRtcStats.unmarshall(evt);
                        updateRtcStats(pMediaResRtcStats);
                        handler.onRtcStats(getRtcStats());
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_JOINED /* 13013 */:
                        RtcEngineMessage.PMediaResUserJoinedEvent pMediaResUserJoinedEvent = new RtcEngineMessage.PMediaResUserJoinedEvent();
                        pMediaResUserJoinedEvent.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onUserJoined(pMediaResUserJoinedEvent.uid, pMediaResUserJoinedEvent.elapsed);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_MUTE_AUDIO /* 13014 */:
                        RtcEngineMessage.PMediaResUserState pMediaResUserState = new RtcEngineMessage.PMediaResUserState();
                        pMediaResUserState.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onUserMuteAudio(pMediaResUserState.uid, pMediaResUserState.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_MUTE_VIDEO /* 13015 */:
                        RtcEngineMessage.PMediaResUserState pMediaResUserState2 = new RtcEngineMessage.PMediaResUserState();
                        pMediaResUserState2.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onUserMuteVideo(pMediaResUserState2.uid, pMediaResUserState2.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_ENABLE_VIDEO /* 13016 */:
                        RtcEngineMessage.PMediaResUserState pMediaResUserState3 = new RtcEngineMessage.PMediaResUserState();
                        pMediaResUserState3.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onUserEnableVideo(pMediaResUserState3.uid, pMediaResUserState3.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LASTMILE_QUALITY /* 13017 */:
                        RtcEngineMessage.PMediaResLastmileQuality pMediaResLastmileQuality = new RtcEngineMessage.PMediaResLastmileQuality();
                        pMediaResLastmileQuality.unmarshall(evt);
                        handler.onLastmileQuality(pMediaResLastmileQuality.quality);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_EFFECT_FINISHED /* 13018 */:
                        RtcEngineMessage.PMediaResAudioEffectFinished pMediaResAudioEffectFinished = new RtcEngineMessage.PMediaResAudioEffectFinished();
                        pMediaResAudioEffectFinished.unmarshall(evt);
                        handler.onAudioEffectFinished(pMediaResAudioEffectFinished.soundId);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_ENABLE_LOCAL_VIDEO /* 13019 */:
                        RtcEngineMessage.PMediaResUserState pMediaResUserState4 = new RtcEngineMessage.PMediaResUserState();
                        pMediaResUserState4.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onUserEnableLocalVideo(pMediaResUserState4.uid, pMediaResUserState4.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LASTMILE_PROBE_RESULT /* 13020 */:
                        RtcEngineMessage.PMediaResLastmileProbeResult pMediaResLastmileProbeResult = new RtcEngineMessage.PMediaResLastmileProbeResult();
                        pMediaResLastmileProbeResult.unmarshall(evt);
                        IRtcEngineEventHandler.LastmileProbeResult lastmileProbeResult = new IRtcEngineEventHandler.LastmileProbeResult();
                        lastmileProbeResult.state = pMediaResLastmileProbeResult.state;
                        lastmileProbeResult.rtt = pMediaResLastmileProbeResult.rtt;
                        IRtcEngineEventHandler.LastmileProbeResult.LastmileProbeOneWayResult lastmileProbeOneWayResult = lastmileProbeResult.uplinkReport;
                        RtcEngineMessage.PMediaResLastmileProbeResult.LastmileProbeOneWayResult lastmileProbeOneWayResult2 = pMediaResLastmileProbeResult.uplinkReport;
                        lastmileProbeOneWayResult.packetLossRate = lastmileProbeOneWayResult2.packetLossRate;
                        lastmileProbeOneWayResult.jitter = lastmileProbeOneWayResult2.jitter;
                        lastmileProbeOneWayResult.availableBandwidth = lastmileProbeOneWayResult2.availableBandwidth;
                        IRtcEngineEventHandler.LastmileProbeResult.LastmileProbeOneWayResult lastmileProbeOneWayResult3 = lastmileProbeResult.downlinkReport;
                        RtcEngineMessage.PMediaResLastmileProbeResult.LastmileProbeOneWayResult lastmileProbeOneWayResult4 = pMediaResLastmileProbeResult.downlinkReport;
                        lastmileProbeOneWayResult3.packetLossRate = lastmileProbeOneWayResult4.packetLossRate;
                        lastmileProbeOneWayResult3.jitter = lastmileProbeOneWayResult4.jitter;
                        lastmileProbeOneWayResult3.availableBandwidth = lastmileProbeOneWayResult4.availableBandwidth;
                        handler.onLastmileProbeResult(lastmileProbeResult);
                        break;
                    case RtcEngineEvent.EvtType.EVT_UPLINK_NETWORK_INFO_UPDATE /* 13021 */:
                        RtcEngineMessage.PUplinkNetworkInfoUpdated pUplinkNetworkInfoUpdated = new RtcEngineMessage.PUplinkNetworkInfoUpdated();
                        pUplinkNetworkInfoUpdated.unmarshall(evt);
                        IRtcEngineEventHandler.UplinkNetworkInfo uplinkNetworkInfo = new IRtcEngineEventHandler.UplinkNetworkInfo();
                        uplinkNetworkInfo.video_encoder_target_bitrate_bps = pUplinkNetworkInfoUpdated.videoEncoderTargetBitrateBps;
                        handler.onUplinkNetworkInfoUpdated(uplinkNetworkInfo);
                        break;
                    case RtcEngineEvent.EvtType.EVT_DOWNLINK_NETWORK_INFO_UPDATE /* 13022 */:
                        RtcEngineMessage.PDownlinkNetworkInfoUpdated pDownlinkNetworkInfoUpdated = new RtcEngineMessage.PDownlinkNetworkInfoUpdated();
                        pDownlinkNetworkInfoUpdated.unmarshall(evt);
                        IRtcEngineEventHandler.DownlinkNetworkInfo downlinkNetworkInfo = new IRtcEngineEventHandler.DownlinkNetworkInfo();
                        downlinkNetworkInfo.lastmile_buffer_delay_time_ms = pDownlinkNetworkInfoUpdated.lastmile_buffer_delay_time_ms;
                        downlinkNetworkInfo.bandwidth_estimation_bps = pDownlinkNetworkInfoUpdated.bandwidth_estimation_bps;
                        handler.onDownlinkNetworkInfoUpdated(downlinkNetworkInfo);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_STATE_CHANGED /* 13023 */:
                        onUserStateChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_CONNECTION_BANNED /* 14019 */:
                        handler.onConnectionBanned();
                        break;
                    case RtcEngineEvent.EvtType.EVT_CAMERA_FOCUS_AREA_CHANGED /* 14020 */:
                        onCameraFocusAreaChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_REMOTE_VIDEO_STATE_CHANGED /* 14021 */:
                        onRemoteVideoStateChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LOCAL_PUBLISH_FALLBACK_TO_AUDIO_ONLY /* 14022 */:
                        RtcEngineMessage.PLocalFallbackStatus pLocalFallbackStatus = new RtcEngineMessage.PLocalFallbackStatus();
                        pLocalFallbackStatus.unmarshall(evt);
                        handler.onLocalPublishFallbackToAudioOnly(pLocalFallbackStatus.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_REMOTE_SUBSCRIBE_FALLBACK_TO_AUDIO_ONLY /* 14023 */:
                        RtcEngineMessage.PMediaResUserState pMediaResUserState5 = new RtcEngineMessage.PMediaResUserState();
                        pMediaResUserState5.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onRemoteSubscribeFallbackToAudioOnly(pMediaResUserState5.uid, pMediaResUserState5.state);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_TRANSPORT_STAT /* 14024 */:
                        RtcEngineMessage.PUserTransportStat pUserTransportStat = new RtcEngineMessage.PUserTransportStat();
                        pUserTransportStat.unmarshall(evt);
                        IRtcEngineEventHandler iRtcEngineEventHandler2 = (IRtcEngineEventHandler) handler;
                        if (pUserTransportStat.isAudio) {
                            iRtcEngineEventHandler2.onRemoteAudioTransportStats(pUserTransportStat.peer_uid, pUserTransportStat.delay, pUserTransportStat.lost, pUserTransportStat.rxKBitRate);
                            break;
                        } else {
                            iRtcEngineEventHandler2.onRemoteVideoTransportStats(pUserTransportStat.peer_uid, pUserTransportStat.delay, pUserTransportStat.lost, pUserTransportStat.rxKBitRate);
                            break;
                        }
                    case RtcEngineEvent.EvtType.EVT_CONNECTION_STATE_CHANGED /* 14028 */:
                        RtcEngineMessage.PConnectionState pConnectionState = new RtcEngineMessage.PConnectionState();
                        pConnectionState.unmarshall(evt);
                        handler.onConnectionStateChanged(pConnectionState.state, pConnectionState.reason);
                        break;
                    case RtcEngineEvent.EvtType.EVT_CAMERA_EXPOSURE_AREA_CHANGED /* 14029 */:
                        onCameraExposureAreaChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_REMOTE_AUDIO_STAT /* 14030 */:
                        onRemoteAudioStat(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_NETWORK_TYPE_CHANGED /* 14031 */:
                        RtcEngineMessage.PNetworkTypeChanged pNetworkTypeChanged = new RtcEngineMessage.PNetworkTypeChanged();
                        pNetworkTypeChanged.unmarshall(evt);
                        handler.onNetworkTypeChanged(pNetworkTypeChanged.type);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_ROUTING_CHANGED /* 14032 */:
                        RtcEngineMessage.PAudioRoutingChanged pAudioRoutingChanged = new RtcEngineMessage.PAudioRoutingChanged();
                        pAudioRoutingChanged.unmarshall(evt);
                        handler.onAudioRouteChanged(pAudioRoutingChanged.routing);
                        break;
                    case RtcEngineEvent.EvtType.EVT_FIRST_REMOTE_AUDIO_DECODED /* 14033 */:
                        RtcEngineMessage.PFirstRemoteAudioDecoded pFirstRemoteAudioDecoded = new RtcEngineMessage.PFirstRemoteAudioDecoded();
                        pFirstRemoteAudioDecoded.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onFirstRemoteAudioDecoded(pFirstRemoteAudioDecoded.uid, pFirstRemoteAudioDecoded.elapsed);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LOCAL_USER_REGISTERED /* 14034 */:
                        RtcEngineMessage.PUserInfoState pUserInfoState = new RtcEngineMessage.PUserInfoState();
                        pUserInfoState.unmarshall(evt);
                        handler.onLocalUserRegistered(pUserInfoState.uid, pUserInfoState.userAccount);
                        break;
                    case RtcEngineEvent.EvtType.EVT_USER_INFO_UPDATED /* 14035 */:
                        RtcEngineMessage.PUserInfoState pUserInfoState2 = new RtcEngineMessage.PUserInfoState();
                        pUserInfoState2.unmarshall(evt);
                        handler.onUserInfoUpdated(pUserInfoState2.uid, new UserInfo(pUserInfoState2.uid, pUserInfoState2.userAccount));
                        break;
                    case RtcEngineEvent.EvtType.EVT_CROSS_CHANNEL_STATE /* 14037 */:
                        onChannelMediaRelayStateChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_CROSS_CHANNEL_EVENT /* 14038 */:
                        onChannelMediaRelayEvent(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_REMOTE_AUDIO_STATE_CHANGED /* 14040 */:
                        onRemoteAudioStateChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LOCAL_AUDIO_STAT /* 14041 */:
                        onLocalAudioStat(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LOCAL_AUDIO_STATE_CHANGED /* 14042 */:
                        RtcEngineMessage.PLocalAudioState pLocalAudioState = new RtcEngineMessage.PLocalAudioState();
                        pLocalAudioState.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onLocalAudioStateChanged(pLocalAudioState.state, pLocalAudioState.errorCode);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_MIXING_STATE_CHANGED /* 14043 */:
                        RtcEngineMessage.PAudioMixingStateChanged pAudioMixingStateChanged = new RtcEngineMessage.PAudioMixingStateChanged();
                        pAudioMixingStateChanged.unmarshall(evt);
                        handler.onAudioMixingStateChanged(pAudioMixingStateChanged.state, pAudioMixingStateChanged.reasonCode);
                        break;
                    case RtcEngineEvent.EvtType.EVT_INTRA_REQUEST_RECEIVED /* 14044 */:
                        handler.onIntraRequestReceived();
                        break;
                    case RtcEngineEvent.EvtType.EVT_ENCRYPTION_ERROR /* 14046 */:
                        RtcEngineMessage.PEncryptionError pEncryptionError = new RtcEngineMessage.PEncryptionError();
                        pEncryptionError.unmarshall(evt);
                        handler.onEncryptionError(pEncryptionError.errorType);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_SUBSCRIBE_STATE_CHANGED /* 14048 */:
                        RtcEngineMessage.PSubscribeAudioStateChanged pSubscribeAudioStateChanged = new RtcEngineMessage.PSubscribeAudioStateChanged();
                        pSubscribeAudioStateChanged.unmarshall(evt);
                        handler.onAudioSubscribeStateChanged(pSubscribeAudioStateChanged.channelId, pSubscribeAudioStateChanged.uid, pSubscribeAudioStateChanged.oldState, pSubscribeAudioStateChanged.newState, pSubscribeAudioStateChanged.elapseSinceLastState);
                        break;
                    case RtcEngineEvent.EvtType.EVT_VIDEO_SUBSCRIBE_STATE_CHANGED /* 14049 */:
                        RtcEngineMessage.PSubscribeVideoStateChanged pSubscribeVideoStateChanged = new RtcEngineMessage.PSubscribeVideoStateChanged();
                        pSubscribeVideoStateChanged.unmarshall(evt);
                        handler.onVideoSubscribeStateChanged(pSubscribeVideoStateChanged.channelId, pSubscribeVideoStateChanged.uid, pSubscribeVideoStateChanged.oldState, pSubscribeVideoStateChanged.newState, pSubscribeVideoStateChanged.elapseSinceLastState);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_PUBLISH_STATE_CHANGED /* 14050 */:
                        RtcEngineMessage.PPublishAudioStateChanged pPublishAudioStateChanged = new RtcEngineMessage.PPublishAudioStateChanged();
                        pPublishAudioStateChanged.unmarshall(evt);
                        handler.onAudioPublishStateChanged(pPublishAudioStateChanged.channelId, pPublishAudioStateChanged.oldState, pPublishAudioStateChanged.newState, pPublishAudioStateChanged.elapseSinceLastState);
                        break;
                    case RtcEngineEvent.EvtType.EVT_VIDEO_PUBLISH_STATE_CHANGED /* 14051 */:
                        RtcEngineMessage.PPublishVideoStateChanged pPublishVideoStateChanged = new RtcEngineMessage.PPublishVideoStateChanged();
                        pPublishVideoStateChanged.unmarshall(evt);
                        handler.onVideoPublishStateChanged(Constants.VideoSourceType.fromInt(pPublishVideoStateChanged.source), pPublishVideoStateChanged.channelId, pPublishVideoStateChanged.oldState, pPublishVideoStateChanged.newState, pPublishVideoStateChanged.elapseSinceLastState);
                        break;
                    case RtcEngineEvent.EvtType.EVT_PERMISSION_ERROR /* 14052 */:
                        RtcEngineMessage.PPermissionError pPermissionError = new RtcEngineMessage.PPermissionError();
                        pPermissionError.unmarshall(evt);
                        handler.onPermissionError(pPermissionError.permission);
                        break;
                    case RtcEngineEvent.EvtType.EVT_FACE_DETECT_VALUE /* 14053 */:
                        onFacePositionChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_RHYTHM_PLAYFR_STATE_CHANGED /* 14054 */:
                        onRhythmPlayerStateChanged(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_UPLOAD_LOG_RESULT /* 14055 */:
                        RtcEngineMessage.PUploadLogResult pUploadLogResult = new RtcEngineMessage.PUploadLogResult();
                        pUploadLogResult.unmarshall(evt);
                        handler.onUploadLogResult(pUploadLogResult.requestId, pUploadLogResult.success, pUploadLogResult.reason);
                        break;
                    case RtcEngineEvent.EvtType.EVT_FIRST_REMOTE_AUDIO_FRAME /* 14058 */:
                        RtcEngineMessage.PFirstRemoteAudioFrame pFirstRemoteAudioFrame = new RtcEngineMessage.PFirstRemoteAudioFrame();
                        pFirstRemoteAudioFrame.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onFirstRemoteAudioFrame(pFirstRemoteAudioFrame.uid, pFirstRemoteAudioFrame.elapsed);
                        break;
                    case RtcEngineEvent.EvtType.EVT_PROXY_CONNECTED /* 14059 */:
                        RtcEngineMessage.PProxyConnect pProxyConnect = new RtcEngineMessage.PProxyConnect();
                        pProxyConnect.unmarshall(evt);
                        ((IRtcEngineEventHandler) handler).onProxyConnected(pProxyConnect.channel, pProxyConnect.uid, pProxyConnect.proxyType, pProxyConnect.localProxyIp, pProxyConnect.elapsed);
                        break;
                    case RtcEngineEvent.EvtType.EVT_WLACC_MESSAGE /* 14060 */:
                        RtcEngineMessage.PMediaResWlAccMessage pMediaResWlAccMessage = new RtcEngineMessage.PMediaResWlAccMessage();
                        pMediaResWlAccMessage.unmarshall(evt);
                        handler.onWlAccMessage(pMediaResWlAccMessage.reason, pMediaResWlAccMessage.action, pMediaResWlAccMessage.wlAccMsg);
                        break;
                    case RtcEngineEvent.EvtType.EVT_WLACC_STATS /* 14061 */:
                        RtcEngineMessage.PMediaResWlAccStats pMediaResWlAccStats = new RtcEngineMessage.PMediaResWlAccStats();
                        pMediaResWlAccStats.unmarshall(evt);
                        IRtcEngineEventHandler.WlAccStats wlAccStats = new IRtcEngineEventHandler.WlAccStats();
                        wlAccStats.e2eDelayPercent = pMediaResWlAccStats.e2eDelayPercentCur;
                        wlAccStats.frozenRatioPercent = pMediaResWlAccStats.frozenRatioPercentCur;
                        wlAccStats.lossRatePercent = pMediaResWlAccStats.lossRatePercentCur;
                        IRtcEngineEventHandler.WlAccStats wlAccStats2 = new IRtcEngineEventHandler.WlAccStats();
                        wlAccStats2.e2eDelayPercent = pMediaResWlAccStats.e2eDelayPercentAve;
                        wlAccStats2.frozenRatioPercent = pMediaResWlAccStats.frozenRatioPercentAve;
                        wlAccStats2.lossRatePercent = pMediaResWlAccStats.lossRatePercentAve;
                        handler.onWlAccStats(wlAccStats, wlAccStats2);
                        break;
                    case RtcEngineEvent.EvtType.EVT_SNAPSHOT_TAKEN_VALUE /* 14062 */:
                        onSnapshotTaken(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_CONTENT_INSPECT_RESULT_VALUE /* 14063 */:
                        onContentInspectResult(evt, handler);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_MIXING_POSITION_CHANGED /* 14064 */:
                        RtcEngineMessage.PAudioMixingPositionChanged pAudioMixingPositionChanged = new RtcEngineMessage.PAudioMixingPositionChanged();
                        pAudioMixingPositionChanged.unmarshall(evt);
                        handler.onAudioMixingPositionChanged(pAudioMixingPositionChanged.position);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LICENSE_VERIFY /* 14065 */:
                        RtcEngineMessage.PLicenseVerifyFailed pLicenseVerifyFailed = new RtcEngineMessage.PLicenseVerifyFailed();
                        pLicenseVerifyFailed.unmarshall(evt);
                        handler.onLicenseValidationFailure(pLicenseVerifyFailed.reason);
                        break;
                    case RtcEngineEvent.EvtType.EVT_VIDEO_RENDERING_TRACING_RESULT /* 14066 */:
                        RtcEngineMessage.PVideoRenderingTracingInfo pVideoRenderingTracingInfo = new RtcEngineMessage.PVideoRenderingTracingInfo();
                        pVideoRenderingTracingInfo.unmarshall(evt);
                        IRtcEngineEventHandler.VideoRenderingTracingInfo videoRenderingTracingInfo = new IRtcEngineEventHandler.VideoRenderingTracingInfo();
                        Constants.MEDIA_TRACE_EVENT media_trace_eventFromInt = Constants.MEDIA_TRACE_EVENT.fromInt(pVideoRenderingTracingInfo.event);
                        videoRenderingTracingInfo.elapsedTime = pVideoRenderingTracingInfo.elapsedTime;
                        videoRenderingTracingInfo.start2JoinChannel = pVideoRenderingTracingInfo.start2JoinChannel;
                        videoRenderingTracingInfo.join2JoinSuccess = pVideoRenderingTracingInfo.join2JoinSuccess;
                        videoRenderingTracingInfo.joinSuccess2RemoteJoined = pVideoRenderingTracingInfo.joinSuccess2RemoteJoined;
                        videoRenderingTracingInfo.remoteJoined2SetView = pVideoRenderingTracingInfo.remoteJoined2SetView;
                        videoRenderingTracingInfo.remoteJoined2UnmuteVideo = pVideoRenderingTracingInfo.remoteJoined2UnmuteVideo;
                        videoRenderingTracingInfo.remoteJoined2PacketReceived = pVideoRenderingTracingInfo.remoteJoined2PacketReceived;
                        handler.onVideoRenderingTracingResult(pVideoRenderingTracingInfo.uid, media_trace_eventFromInt, videoRenderingTracingInfo);
                        break;
                    case RtcEngineEvent.EvtType.EVT_LOCAL_TRANSCODING /* 14067 */:
                        RtcEngineMessage.PTranscodingVideoStream pTranscodingVideoStream = new RtcEngineMessage.PTranscodingVideoStream();
                        Log.d(TAG, "handleEvent: onVideoLayoutInfo " + new String(evt));
                        pTranscodingVideoStream.unmarshall(evt);
                        LocalTranscoderConfiguration.TranscodingVideoStream transcodingVideoStream = new LocalTranscoderConfiguration.TranscodingVideoStream();
                        transcodingVideoStream.sourceType = Constants.VideoSourceType.fromInt(pTranscodingVideoStream.sourceType);
                        transcodingVideoStream.remoteUserUid = pTranscodingVideoStream.remoteUserUid;
                        transcodingVideoStream.imageUrl = pTranscodingVideoStream.imageUrl;
                        transcodingVideoStream.f129534x = pTranscodingVideoStream.f129543x;
                        transcodingVideoStream.f129535y = pTranscodingVideoStream.f129544y;
                        transcodingVideoStream.width = pTranscodingVideoStream.width;
                        transcodingVideoStream.height = pTranscodingVideoStream.height;
                        transcodingVideoStream.zOrder = pTranscodingVideoStream.zOrder;
                        transcodingVideoStream.alpha = pTranscodingVideoStream.alpha;
                        transcodingVideoStream.mirror = pTranscodingVideoStream.mirror;
                        ((IRtcEngineEventHandler) handler).onLocalVideoTranscoderError(transcodingVideoStream, pTranscodingVideoStream.error);
                        break;
                    case RtcEngineEvent.EvtType.EVT_VIDEO_LAYOUT_INFO /* 14068 */:
                        RtcEngineMessage.PVideoLayoutInfo pVideoLayoutInfo = new RtcEngineMessage.PVideoLayoutInfo();
                        pVideoLayoutInfo.unmarshall(evt);
                        IRtcEngineEventHandler.VideoLayoutInfo videoLayoutInfo = new IRtcEngineEventHandler.VideoLayoutInfo();
                        videoLayoutInfo.width = pVideoLayoutInfo.width;
                        videoLayoutInfo.height = pVideoLayoutInfo.height;
                        int i11 = pVideoLayoutInfo.layoutCount;
                        videoLayoutInfo.layoutCount = i11;
                        if (i11 > 0) {
                            videoLayoutInfo.layoutList = new IRtcEngineEventHandler.VideoLayout[i11];
                            for (int i12 = 0; i12 < videoLayoutInfo.layoutCount; i12++) {
                                videoLayoutInfo.layoutList[i12] = new IRtcEngineEventHandler.VideoLayout();
                                IRtcEngineEventHandler.VideoLayout videoLayout = videoLayoutInfo.layoutList[i12];
                                RtcEngineMessage.PVideoLayoutInfo.Layout layout = pVideoLayoutInfo.layoutList[i12];
                                videoLayout.channelId = layout.channel;
                                videoLayout.uid = layout.uid;
                                videoLayout.strUid = layout.strUid;
                                videoLayout.f129532x = layout.f129545x;
                                videoLayout.f129533y = layout.f129546y;
                                videoLayout.width = layout.width;
                                videoLayout.height = layout.height;
                                videoLayout.videoState = layout.videoState;
                            }
                        }
                        ((IRtcEngineEventHandler) handler).onTranscodedStreamLayoutInfo(pVideoLayoutInfo.uid, videoLayoutInfo);
                        break;
                    case RtcEngineEvent.EvtType.EVT_AUDIO_METADATA_RECEIVED /* 14069 */:
                        onAudioMetadataReceived(evt, handler);
                        break;
                    default:
                        switch (eventId) {
                            case 1005:
                                handler.onCameraReady();
                                break;
                            case 1006:
                                handler.onMediaEngineStartCallSuccess();
                                break;
                            case 1007:
                                handler.onVideoStopped();
                                break;
                            default:
                                switch (eventId) {
                                    case RtcEngineEvent.EvtType.EVT_STREAM_INJECTED_STATUS /* 1116 */:
                                        RtcEngineMessage.PStreamInjectedStatus pStreamInjectedStatus = new RtcEngineMessage.PStreamInjectedStatus();
                                        pStreamInjectedStatus.unmarshall(evt);
                                        ((IRtcEngineEventHandler) handler).onStreamInjectedStatus(pStreamInjectedStatus.url, pStreamInjectedStatus.userId, pStreamInjectedStatus.status);
                                        break;
                                    case RtcEngineEvent.EvtType.EVT_PRIVILEGE_WILL_EXPIRE /* 1117 */:
                                        RtcEngineMessage.PPrivilegeWillExpire pPrivilegeWillExpire = new RtcEngineMessage.PPrivilegeWillExpire();
                                        pPrivilegeWillExpire.unmarshall(evt);
                                        handler.onTokenPrivilegeWillExpire(pPrivilegeWillExpire.token);
                                        break;
                                    case RtcEngineEvent.EvtType.EVT_LOCAL_VIDEO_STATE_CHANGED /* 1118 */:
                                        RtcEngineMessage.PLocalVideoState pLocalVideoState = new RtcEngineMessage.PLocalVideoState();
                                        pLocalVideoState.unmarshall(evt);
                                        ((IRtcEngineEventHandler) handler).onLocalVideoStateChanged(Constants.VideoSourceType.fromInt(pLocalVideoState.source), pLocalVideoState.state, pLocalVideoState.errorCode);
                                        break;
                                    default:
                                        switch (eventId) {
                                            case RtcEngineEvent.EvtType.EVT_PUBLISH_STREAM_STATE /* 1120 */:
                                                RtcEngineMessage.PStreamPublishState pStreamPublishState = new RtcEngineMessage.PStreamPublishState();
                                                pStreamPublishState.unmarshall(evt);
                                                handler.onRtmpStreamingStateChanged(pStreamPublishState.url, pStreamPublishState.state, pStreamPublishState.error);
                                                break;
                                            case RtcEngineEvent.EvtType.EVT_CLIENT_ROLE_CHANGE_FAILED /* 1121 */:
                                                RtcEngineMessage.PClientRoleChangeFailed pClientRoleChangeFailed = new RtcEngineMessage.PClientRoleChangeFailed();
                                                pClientRoleChangeFailed.unmarshall(evt);
                                                handler.onClientRoleChangeFailed(pClientRoleChangeFailed.reason, pClientRoleChangeFailed.currentRole);
                                                break;
                                            case RtcEngineEvent.EvtType.EVT_PUBLISH_STREAM_EVENT /* 1122 */:
                                                RtcEngineMessage.PStreamPublishEvent pStreamPublishEvent = new RtcEngineMessage.PStreamPublishEvent();
                                                pStreamPublishEvent.unmarshall(evt);
                                                handler.onRtmpStreamingEvent(pStreamPublishEvent.url, pStreamPublishEvent.event);
                                                break;
                                            default:
                                                switch (eventId) {
                                                    case RtcEngineEvent.EvtType.EVT_LEAVE_CHANNEL /* 13006 */:
                                                        RtcEngineMessage.PMediaResRtcStats pMediaResRtcStats2 = new RtcEngineMessage.PMediaResRtcStats();
                                                        pMediaResRtcStats2.unmarshall(evt);
                                                        updateRtcStats(pMediaResRtcStats2);
                                                        handler.onLeaveChannel(getRtcStats());
                                                        break;
                                                    case RtcEngineEvent.EvtType.EVT_NETWORK_QUALITY /* 13007 */:
                                                        RtcEngineMessage.PMediaResNetworkQuality pMediaResNetworkQuality = new RtcEngineMessage.PMediaResNetworkQuality();
                                                        pMediaResNetworkQuality.unmarshall(evt);
                                                        ((IRtcEngineEventHandler) handler).onNetworkQuality(pMediaResNetworkQuality.uid, pMediaResNetworkQuality.txQuality, pMediaResNetworkQuality.rxQuality);
                                                        break;
                                                    case RtcEngineEvent.EvtType.EVT_USER_OFFLINE /* 13008 */:
                                                        RtcEngineMessage.PMediaResUserOfflineEvent pMediaResUserOfflineEvent = new RtcEngineMessage.PMediaResUserOfflineEvent();
                                                        pMediaResUserOfflineEvent.unmarshall(evt);
                                                        ((IRtcEngineEventHandler) handler).onUserOffline(pMediaResUserOfflineEvent.uid, pMediaResUserOfflineEvent.reason);
                                                        break;
                                                    default:
                                                        switch (eventId) {
                                                            case 14001:
                                                                onSpeakersReport(evt, handler);
                                                                break;
                                                            case 14002:
                                                                onFirstRemoteVideoFrame(evt, handler);
                                                                break;
                                                            case 14003:
                                                                onLocalVideoStat(evt, handler);
                                                                break;
                                                            case 14004:
                                                                onRemoteVideoStat(evt, handler);
                                                                break;
                                                            case 14005:
                                                                onFirstLocalVideoFrame(evt, handler);
                                                                break;
                                                            default:
                                                                switch (eventId) {
                                                                    case RtcEngineEvent.EvtType.EVT_FIRST_REMOTE_VIDEO_DECODED /* 14007 */:
                                                                        onFirstRemoteVideoDecoded(evt, handler);
                                                                        break;
                                                                    case RtcEngineEvent.EvtType.EVT_CONNECTION_LOST /* 14008 */:
                                                                        handler.onConnectionLost();
                                                                        break;
                                                                    case RtcEngineEvent.EvtType.EVT_STREAM_MESSAGE /* 14009 */:
                                                                        onStreamMessage(evt, handler);
                                                                        break;
                                                                    case RtcEngineEvent.EvtType.EVT_CONNECTION_INTERRUPTED /* 14010 */:
                                                                        handler.onConnectionInterrupted();
                                                                        break;
                                                                    default:
                                                                        switch (eventId) {
                                                                            case RtcEngineEvent.EvtType.EVT_STREAM_MESSAGE_ERROR /* 14012 */:
                                                                                onStreamMessageError(evt, handler);
                                                                                break;
                                                                            case RtcEngineEvent.EvtType.EVT_VIDEO_SIZE_CHANGED /* 14013 */:
                                                                                onVideoSizeChanged(evt, handler);
                                                                                break;
                                                                            case RtcEngineEvent.EvtType.EVT_FIRST_LOCAL_AUDIO_FRAME_PUBLISHED /* 14014 */:
                                                                                onFirstLocalAudioFramePublished(evt, handler);
                                                                                break;
                                                                            case RtcEngineEvent.EvtType.EVT_FIRST_LOCAL_VIDEO_FRAME_PUBLISHED /* 14015 */:
                                                                                onFirstLocalVideoFramePublished(evt, handler);
                                                                                break;
                                                                            case RtcEngineEvent.EvtType.EVT_ACTIVE_SPEAKER /* 14016 */:
                                                                                RtcEngineMessage.PActiveSpeaker pActiveSpeaker = new RtcEngineMessage.PActiveSpeaker();
                                                                                pActiveSpeaker.unmarshall(evt);
                                                                                ((IRtcEngineEventHandler) handler).onActiveSpeaker(pActiveSpeaker.uid);
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized boolean isCameraExposureSupported() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
            return false;
        }
        return nativeGetCameraExposureSupported(j11);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int joinChannel(String token, String channelId, int uid, ChannelMediaOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeJoinChannel2(j11, token, channelId, uid, options);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int joinChannelWithUserAccount(String token, String channelId, String userAccount) {
        return joinChannelWithUserAccount(token, channelId, userAccount, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int leaveChannel() {
        return leaveChannel(new LeaveChannelOptions());
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int leaveChannelEx(RtcConnection connection) {
        return leaveChannelEx(connection, new LeaveChannelOptions());
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteAllRemoteAudioStreams(boolean muted) {
        return muteAllRemoteAudioStreamsEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteAllRemoteVideoStreams(boolean muted) {
        return muteAllRemoteVideoStreamsEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteLocalAudioStream(boolean muted) {
        return muteLocalAudioStreamEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteLocalVideoStream(boolean muted) {
        return muteLocalVideoStreamEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteRecordingSignal(boolean muted) {
        return muteRecordingSignalEx(muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteRemoteAudioStream(int uid, boolean muted) {
        return muteRemoteAudioStreamEx(uid, muted, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int muteRemoteVideoStream(int uid, boolean muted) {
        return muteRemoteVideoStreamEx(uid, muted, null);
    }

    public native int nativePushExternalVideoFrame(long nativeRtcEngineAndroid, VideoFrame frame, int videoTrackId);

    @Override // io.agora.rtc2.RtcEngine
    public int pauseAllChannelMediaRelay() {
        return pauseAllChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.IAudioEffectManager
    @Deprecated
    public int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain) {
        return playEffect(soundId, filePath, loopCount, pitch, pan, gain, false);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int preloadChannel(String token, String channelName, int optionalUid) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePreloadChannel(j11, token, channelName, optionalUid);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int preloadEffect(int soundId, String filePath) {
        return preloadEffect(soundId, filePath, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pullPlaybackAudioFrame(ByteBuffer data, int lengthInByte) throws Throwable {
        Throwable th2;
        if (data == null || data.capacity() != lengthInByte) {
            return -2;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePullAudioFrame(j11, data, lengthInByte, this.mExSinkAudioSampleRate, this.mExSinkAudioChannels);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushCaptureAudioFrame(ByteBuffer data, int lengthInByte) throws Throwable {
        Throwable th2;
        if (data == null || data.capacity() != lengthInByte) {
            return -2;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePushCaptureAudioFrame(j11, data, lengthInByte, this.mExSourceAudioSampleRate, this.mExSourceAudioChannels);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushExternalAudioFrame(ByteBuffer data, long timestamp, int trackId) {
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativePushExternalAudioFrameRawData(j11, data, timestamp, this.mExSourceAudioSampleRate, 2, this.mExSourceAudioChannels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushExternalEncodedVideoFrame(ByteBuffer data, EncodedVideoFrameInfo frameInfo) {
        return pushExternalEncodedVideoFrameEx(data, frameInfo, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean pushExternalVideoFrame(VideoFrame frame) {
        int iPushExternalVideoFrameEx = pushExternalVideoFrameEx(frame, 0);
        if (iPushExternalVideoFrameEx == 0) {
            return true;
        }
        Logging.m137357e(TAG, "Failed to pushExternalVideoFrame, " + iPushExternalVideoFrameEx);
        return false;
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int pushExternalVideoFrameEx(VideoFrame frame, int videoTrackId) {
        if (frame == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePushExternalVideoFrame(j11, frame, videoTrackId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushReverseAudioFrame(ByteBuffer data, int lengthInByte) throws Throwable {
        Throwable th2;
        if (data == null || data.capacity() != lengthInByte) {
            return -2;
        }
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePushReverseAudioFrame(j11, data, lengthInByte, this.mExSourceAudioSampleRate, this.mExSourceAudioChannels);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public synchronized void reinitialize(RtcEngineConfig config) {
        this.mRtcHandlers.clear();
        addHandler(config.mEventHandler);
    }

    public synchronized void removeHandler(IAgoraEventHandler handler) {
        this.mRtcHandlers.remove(handler);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public synchronized void removeHandlerEx(IRtcEngineEventHandler handler, RtcConnection connection) {
        if (handler == null || connection == null) {
            return;
        }
        ArrayList<IAgoraEventHandler> arrayList = this.mRtcExHandlerMap.get(Pair.create(getChannelId(connection), Integer.valueOf(getUserId(connection))));
        if (arrayList != null) {
            arrayList.remove(handler);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int resumeAllChannelMediaRelay() {
        return resumeAllChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int sendAudioMetadata(byte[] metadata) {
        return sendAudioMetadataEx(metadata, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int sendCustomReportMessage(String id2, String category, String event, String label, int value) {
        return sendCustomReportMessageEx(id2, category, event, label, value, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int sendStreamMessage(int streamId, byte[] message) {
        return sendStreamMessageEx(streamId, message, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioProfile(int profile) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioProfile(j11, profile);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int setCameraExposureFactor(int factor) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetCameraExposureFactor(j11, factor);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setClientRole(int role) {
        return setClientRole(role, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDualStreamMode(Constants.SimulcastStreamMode mode) {
        return setDualStreamMode(mode, new SimulcastStreamConfig());
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExtensionProperty(String provider, String extension, ExtensionInfo extensionInfo, String key, String value) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                if (extensionInfo == null) {
                    return -2;
                }
                return nativeSetExtensionProperty2(j11, provider, extension, key, value, Constants.MediaSourceType.getValue(extensionInfo.mediaSourceType), extensionInfo.remoteUid, extensionInfo.channelId, extensionInfo.localUid);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalAudioSource(boolean enabled, int sampleRate, int channels) {
        return setExternalAudioSource(enabled, sampleRate, channels, false, true);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType) {
        return setExternalVideoSource(enable, useTexture, sourceType, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public int setLocalRenderMode(int renderMode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLocalRenderMode(j11, renderMode, 0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public int setRemoteRenderMode(int userId, int renderMode) {
        return setRemoteRenderModeEx(userId, renderMode, 2, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteUserSpatialAudioParams(int uid, SpatialAudioParams params) {
        return setRemoteUserSpatialAudioParamsEx(uid, params, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteVideoStreamType(int userId, int streamType) {
        return setRemoteVideoStreamTypeEx(userId, streamType, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteVideoSubscriptionOptions(int uid, VideoSubscriptionOptions options) {
        return setRemoteVideoSubscriptionOptionsEx(uid, options, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteVoicePosition(int uid, double pan, double gain) {
        return setRemoteVoicePositionEx(uid, pan, gain, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setSubscribeAudioAllowlist(int[] uidList) {
        return setSubscribeAudioAllowlistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setSubscribeAudioBlocklist(int[] uidList) {
        return setSubscribeAudioBlocklistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setSubscribeVideoAllowlist(int[] uidList) {
        return setSubscribeVideoAllowlistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setSubscribeVideoBlocklist(int[] uidList) {
        return setSubscribeVideoBlocklistEx(uidList, null);
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int setTextureId(int id2, android.opengl.EGLContext sharedContext, int width, int height, long ts2) {
        return -4;
    }

    public int setTextureIdWithMatrix(int id2, android.opengl.EGLContext sharedContext, int format, int width, int height, long ts2, float[] matrix) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVideoEncoderConfiguration(VideoEncoderConfiguration config) {
        return setVideoEncoderConfigurationEx(config, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setupRemoteVideo(VideoCanvas remote) {
        return setupRemoteVideoEx(remote, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setupRemoteVideoEx(VideoCanvas remote, RtcConnection connection) {
        int[] iArr;
        if (remote == null || !validateVideoRendererView(remote.view)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                int i11 = remote.uid;
                int i12 = remote.subviewUid;
                if (i11 == 0) {
                    return -1;
                }
                Rect rect = remote.rect;
                if (rect != null) {
                    int i13 = rect.left;
                    int i14 = rect.top;
                    iArr = new int[]{i13, i14, rect.right - i13, rect.bottom - i14};
                } else {
                    iArr = null;
                }
                return nativeSetupRemoteVideo(j11, remote.view, remote.renderMode, remote.mirrorMode, i11, i12, iArr, remote.setupMode, remote.enableAlphaMask, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startAudioMixing(String filePath, boolean loopback, int cycle) {
        return startAudioMixing(filePath, loopback, cycle, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startAudioRecording(AudioRecordingConfiguration config) throws Throwable {
        Throwable th2;
        if (TextUtils.isEmpty(config.filePath)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeStartAudioRecording2(j11, config.filePath, config.codec, config.sampleRate, config.fileRecordOption, config.quality, config.recordingChannel);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        return startChannelMediaRelayEx(channelMediaRelayConfiguration, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startEchoTest() {
        Context context;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle != 0 && (context = this.mContext.get()) != null) {
                    doMonitorSystemEvent(context);
                    return nativeStartEchoTest(this.mNativeHandle);
                }
                return -7;
            } finally {
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startPreview() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartPreview(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startRtmpStreamWithTranscoding(String url, LiveTranscoding transcoding) {
        return startRtmpStreamWithTranscodingEx(url, transcoding, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startRtmpStreamWithoutTranscoding(String url) {
        return startRtmpStreamWithoutTranscodingEx(url, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startScreenCapture(ScreenCaptureParameters parameters) {
        if (parameters == null) {
            Logging.m137357e(TAG, "Failed to startScreenCapture, parameters null");
            return -2;
        }
        if (getOSVersion() < 21) {
            Logging.m137356e("current android version not support for screen capture!");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                int i11 = 0;
                if (getOSVersion() < 29 && parameters.captureAudio) {
                    Logging.m137356e("current android version not support for capture audio!");
                    parameters.captureAudio = false;
                    i11 = -3;
                }
                if (parameters.captureAudio) {
                    allowCaptureCurrentApp(parameters);
                }
                int iNativeStartScreenCapture = nativeStartScreenCapture(this.mNativeHandle, parameters);
                return iNativeStartScreenCapture != 0 ? iNativeStartScreenCapture : i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopChannelMediaRelay() {
        return stopChannelMediaRelayEx(null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopPreview() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopPreview(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopRtmpStream(String url) {
        return stopRtmpStreamEx(url, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int takeSnapshot(int uid, String filePath) {
        return takeSnapshotEx(null, uid, filePath);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateChannelMediaOptions(ChannelMediaOptions options) {
        return updateChannelMediaOptionsEx(options, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        return updateChannelMediaRelayEx(channelMediaRelayConfiguration, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateRtmpTranscoding(LiveTranscoding transcoding) {
        return updateRtmpTranscodingEx(transcoding, null);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateScreenCaptureParameters(ScreenCaptureParameters parameters) {
        if (parameters == null) {
            Logging.m137357e(TAG, "Failed to updateScreenCaptureParameters, parameters null");
            return -2;
        }
        if (getOSVersion() < 21) {
            Logging.m137356e("current android version not support for screen capture!");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                int i11 = 0;
                if (getOSVersion() < 29 && parameters.captureAudio) {
                    Logging.m137356e("current android version not support for capture audio!");
                    parameters.captureAudio = false;
                    i11 = -3;
                }
                if (parameters.captureAudio) {
                    allowCaptureCurrentApp(parameters);
                }
                int iNativeUpdateScreenCaptureParameters = nativeUpdateScreenCaptureParameters(this.mNativeHandle, parameters);
                return iNativeUpdateScreenCaptureParameters != 0 ? iNativeUpdateScreenCaptureParameters : i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int updateSharedContext(android.opengl.EGLContext sharedContext) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public synchronized int writeLog(int level, String format, Object... args) {
        if (this.mNativeHandle == 0) {
            return -7;
        }
        return nativeWriteLog(this.mNativeHandle, level, String.format(format, args));
    }

    private void addHandlerExKey(Pair<String, Object> key, IRtcEngineEventHandler handler) {
        ArrayList<IAgoraEventHandler> arrayList = this.mRtcExHandlerMap.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(handler)) {
            return;
        }
        arrayList.add(handler);
        this.mRtcExHandlerMap.put(key, arrayList);
    }

    private void doStopMonitorSystemEvent() {
        WifiManager.WifiLock wifiLock = this.mWifiLock;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.mWifiLock.release();
        Logging.m137360i(TAG, "hp connection mode ended");
    }

    private static String formatString(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }

    public static String getChannelId(RtcConnection connection) {
        if (connection != null) {
            return connection.channelId;
        }
        return null;
    }

    public static String getNativeLibFullPath(String path, String name) {
        String str = nativeLibraryPrefix + name + nativeLibrarySurffix;
        if (TextUtils.isEmpty(path)) {
            return str;
        }
        String str2 = File.separator;
        if (path.endsWith(str2)) {
            return path + str;
        }
        return path + str2 + str;
    }

    private IRtcEngineEventHandler.RtcStats getRtcStats() {
        if (this.mRtcStats == null) {
            this.mRtcStats = new IRtcEngineEventHandler.RtcStats();
        }
        return this.mRtcStats;
    }

    public static int getUserId(RtcConnection connection) {
        if (connection != null) {
            return connection.localUid;
        }
        return 0;
    }

    public static synchronized boolean initializeNativeLibs(String libPath) {
        if (!sLibLoaded) {
            int i11 = 0;
            while (true) {
                List<String> list = BuildConfig.so_list;
                if (i11 >= list.size()) {
                    sLibLoaded = safeLoadLibrary(libPath, nativeLibraryName);
                    break;
                }
                boolean zSafeLoadLibrary = safeLoadLibrary(libPath, list.get(i11));
                sLibLoaded = zSafeLoadLibrary;
                if (!zSafeLoadLibrary) {
                    return zSafeLoadLibrary;
                }
                i11++;
            }
        }
        return sLibLoaded;
    }

    private void onApiCallExecuted(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PApiCallExecuted pApiCallExecuted = new RtcEngineMessage.PApiCallExecuted();
        pApiCallExecuted.unmarshall(evt);
        handler.onApiCallExecuted(pApiCallExecuted.error, pApiCallExecuted.api, pApiCallExecuted.result);
    }

    private void onAudioMetadataReceived(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PAudioMetadataReceived pAudioMetadataReceived = new RtcEngineMessage.PAudioMetadataReceived();
        pAudioMetadataReceived.unmarshall(evt);
        handler.onAudioMetadataReceived(pAudioMetadataReceived.uid, pAudioMetadataReceived.payload);
    }

    private void onCameraExposureAreaChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PCameraExposureAreaChanged pCameraExposureAreaChanged = new RtcEngineMessage.PCameraExposureAreaChanged();
        pCameraExposureAreaChanged.unmarshall(evt);
        int i11 = pCameraExposureAreaChanged.f129537x;
        int i12 = pCameraExposureAreaChanged.f129538y;
        handler.onCameraExposureAreaChanged(new Rect(i11, i12, pCameraExposureAreaChanged.width + i11, pCameraExposureAreaChanged.height + i12));
    }

    private void onCameraFocusAreaChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PCameraFocusAreaChanged pCameraFocusAreaChanged = new RtcEngineMessage.PCameraFocusAreaChanged();
        pCameraFocusAreaChanged.unmarshall(evt);
        int i11 = pCameraFocusAreaChanged.f129539x;
        int i12 = pCameraFocusAreaChanged.f129540y;
        handler.onCameraFocusAreaChanged(new Rect(i11, i12, pCameraFocusAreaChanged.width + i11, pCameraFocusAreaChanged.height + i12));
    }

    private void onChannelMediaRelayEvent(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PCrossChannelEvent pCrossChannelEvent = new RtcEngineMessage.PCrossChannelEvent();
        pCrossChannelEvent.unmarshall(data);
        handler.onChannelMediaRelayEvent(pCrossChannelEvent.code);
    }

    private void onChannelMediaRelayStateChanged(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PCrossChannelState pCrossChannelState = new RtcEngineMessage.PCrossChannelState();
        pCrossChannelState.unmarshall(data);
        handler.onChannelMediaRelayStateChanged(pCrossChannelState.state, pCrossChannelState.code);
    }

    private void onContentInspectResult(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PContentInspectResult pContentInspectResult = new RtcEngineMessage.PContentInspectResult();
        pContentInspectResult.unmarshall(evt);
        handler.onContentInspectResult(pContentInspectResult.result);
    }

    private void onFacePositionChanged(byte[] evt, IAgoraEventHandler handler) {
        IRtcEngineEventHandler.AgoraFacePositionInfo[] agoraFacePositionInfoArr;
        RtcEngineMessage.PFacePositionChanged pFacePositionChanged = new RtcEngineMessage.PFacePositionChanged();
        pFacePositionChanged.unmarshall(evt);
        RtcEngineMessage.PFacePositionChanged.FaceRect[] faceRectArr = pFacePositionChanged.rectArr;
        int i11 = 0;
        if (faceRectArr != null && faceRectArr.length > 0) {
            agoraFacePositionInfoArr = new IRtcEngineEventHandler.AgoraFacePositionInfo[faceRectArr.length];
            while (true) {
                RtcEngineMessage.PFacePositionChanged.FaceRect[] faceRectArr2 = pFacePositionChanged.rectArr;
                if (i11 >= faceRectArr2.length) {
                    break;
                }
                RtcEngineMessage.PFacePositionChanged.FaceRect faceRect = faceRectArr2[i11];
                IRtcEngineEventHandler.AgoraFacePositionInfo agoraFacePositionInfo = new IRtcEngineEventHandler.AgoraFacePositionInfo();
                agoraFacePositionInfo.f129530x = faceRect.f129541x;
                agoraFacePositionInfo.f129531y = faceRect.f129542y;
                agoraFacePositionInfo.width = faceRect.width;
                agoraFacePositionInfo.height = faceRect.height;
                agoraFacePositionInfo.distance = pFacePositionChanged.disArr[i11];
                agoraFacePositionInfoArr[i11] = agoraFacePositionInfo;
                i11++;
            }
        } else {
            agoraFacePositionInfoArr = new IRtcEngineEventHandler.AgoraFacePositionInfo[0];
        }
        handler.onFacePositionChanged(pFacePositionChanged.imageWidth, pFacePositionChanged.imageHeight, agoraFacePositionInfoArr);
    }

    private void onFirstLocalAudioFramePublished(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PFirstLocalAudioFrame pFirstLocalAudioFrame = new RtcEngineMessage.PFirstLocalAudioFrame();
        pFirstLocalAudioFrame.unmarshall(data);
        handler.onFirstLocalAudioFramePublished(pFirstLocalAudioFrame.elapsed);
    }

    private void onFirstLocalVideoFrame(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PFirstLocalVideoFrame pFirstLocalVideoFrame = new RtcEngineMessage.PFirstLocalVideoFrame();
        pFirstLocalVideoFrame.unmarshall(evt);
        handler.onFirstLocalVideoFrame(Constants.VideoSourceType.fromInt(pFirstLocalVideoFrame.source), pFirstLocalVideoFrame.width, pFirstLocalVideoFrame.height, pFirstLocalVideoFrame.elapsed);
    }

    private void onFirstLocalVideoFramePublished(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PFirstLocalVideoFramePublished pFirstLocalVideoFramePublished = new RtcEngineMessage.PFirstLocalVideoFramePublished();
        pFirstLocalVideoFramePublished.unmarshall(data);
        handler.onFirstLocalVideoFramePublished(Constants.VideoSourceType.fromInt(pFirstLocalVideoFramePublished.source), pFirstLocalVideoFramePublished.elapsed);
    }

    private void onFirstRemoteVideoDecoded(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PFirstRemoteVideoDecoded pFirstRemoteVideoDecoded = new RtcEngineMessage.PFirstRemoteVideoDecoded();
        pFirstRemoteVideoDecoded.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onFirstRemoteVideoDecoded(pFirstRemoteVideoDecoded.uid, pFirstRemoteVideoDecoded.width, pFirstRemoteVideoDecoded.height, pFirstRemoteVideoDecoded.elapsed);
        }
    }

    private void onFirstRemoteVideoFrame(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PFirstRemoteVideoFrame pFirstRemoteVideoFrame = new RtcEngineMessage.PFirstRemoteVideoFrame();
        pFirstRemoteVideoFrame.unmarshall(data);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onFirstRemoteVideoFrame(pFirstRemoteVideoFrame.uid, pFirstRemoteVideoFrame.width, pFirstRemoteVideoFrame.height, pFirstRemoteVideoFrame.elapsed);
        }
    }

    private void onLocalAudioStat(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PLocalAudioStat pLocalAudioStat = new RtcEngineMessage.PLocalAudioStat();
        pLocalAudioStat.unmarshall(data);
        handler.onLocalAudioStats(pLocalAudioStat.stats);
    }

    private void onLocalVideoStat(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PLocalVideoStat pLocalVideoStat = new RtcEngineMessage.PLocalVideoStat();
        pLocalVideoStat.unmarshall(data);
        handler.onLocalVideoStats(Constants.VideoSourceType.fromInt(pLocalVideoStat.source), pLocalVideoStat.stats);
    }

    private void onRemoteAudioStat(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PRemoteAudioStat pRemoteAudioStat = new RtcEngineMessage.PRemoteAudioStat();
        pRemoteAudioStat.unmarshall(data);
        IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats = pRemoteAudioStat.stats;
        if (remoteAudioStats.uid == 0) {
            return;
        }
        handler.onRemoteAudioStats(remoteAudioStats);
    }

    private void onRemoteAudioStateChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PRemoteAudioState pRemoteAudioState = new RtcEngineMessage.PRemoteAudioState();
        pRemoteAudioState.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onRemoteAudioStateChanged(pRemoteAudioState.uid, pRemoteAudioState.state, pRemoteAudioState.reason, pRemoteAudioState.elapsed);
        }
    }

    private void onRemoteVideoStat(byte[] data, IAgoraEventHandler handler) {
        RtcEngineMessage.PRemoteVideoStat pRemoteVideoStat = new RtcEngineMessage.PRemoteVideoStat();
        pRemoteVideoStat.unmarshall(data);
        handler.onRemoteVideoStats(pRemoteVideoStat.stats);
    }

    private void onRemoteVideoStateChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PRemoteVideoState pRemoteVideoState = new RtcEngineMessage.PRemoteVideoState();
        pRemoteVideoState.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onRemoteVideoStateChanged(pRemoteVideoState.uid, pRemoteVideoState.state, pRemoteVideoState.reason, pRemoteVideoState.elapsed);
        }
    }

    private void onRhythmPlayerStateChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PRhythmPlayerStateChanged pRhythmPlayerStateChanged = new RtcEngineMessage.PRhythmPlayerStateChanged();
        pRhythmPlayerStateChanged.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onRhythmPlayerStateChanged(pRhythmPlayerStateChanged.state, pRhythmPlayerStateChanged.errorCode);
        }
    }

    private void onSnapshotTaken(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PSnapshotTaken pSnapshotTaken = new RtcEngineMessage.PSnapshotTaken();
        pSnapshotTaken.unmarshall(evt);
        handler.onSnapshotTaken(pSnapshotTaken.uid, pSnapshotTaken.filepath, pSnapshotTaken.width, pSnapshotTaken.height, pSnapshotTaken.errCode);
    }

    private void onSpeakersReport(byte[] evt, IAgoraEventHandler handler) {
        if (evt == null) {
            return;
        }
        RtcEngineMessage.PMediaResSpeakersReport pMediaResSpeakersReport = new RtcEngineMessage.PMediaResSpeakersReport();
        pMediaResSpeakersReport.unmarshall(evt);
        RtcEngineMessage.PMediaResSpeakersReport.Speaker[] speakerArr = pMediaResSpeakersReport.speakers;
        if (speakerArr == null || speakerArr.length <= 0) {
            handler.onAudioVolumeIndication(new IRtcEngineEventHandler.AudioVolumeInfo[0], pMediaResSpeakersReport.mixVolume);
            return;
        }
        IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr = new IRtcEngineEventHandler.AudioVolumeInfo[speakerArr.length];
        for (int i11 = 0; i11 < pMediaResSpeakersReport.speakers.length; i11++) {
            IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = new IRtcEngineEventHandler.AudioVolumeInfo();
            audioVolumeInfoArr[i11] = audioVolumeInfo;
            RtcEngineMessage.PMediaResSpeakersReport.Speaker speaker = pMediaResSpeakersReport.speakers[i11];
            audioVolumeInfo.uid = speaker.uid;
            audioVolumeInfo.volume = speaker.volume;
            audioVolumeInfo.vad = speaker.vad;
            audioVolumeInfo.voicePitch = speaker.voicePitch;
        }
        handler.onAudioVolumeIndication(audioVolumeInfoArr, pMediaResSpeakersReport.mixVolume);
    }

    private void onStreamMessage(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PStreamMessage pStreamMessage = new RtcEngineMessage.PStreamMessage();
        pStreamMessage.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onStreamMessage(pStreamMessage.uid, pStreamMessage.streamId, pStreamMessage.payload);
        }
    }

    private void onStreamMessageError(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PStreamMessageError pStreamMessageError = new RtcEngineMessage.PStreamMessageError();
        pStreamMessageError.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onStreamMessageError(pStreamMessageError.uid, pStreamMessageError.streamId, pStreamMessageError.error, pStreamMessageError.missed, pStreamMessageError.cached);
        }
    }

    private void onUserStateChanged(byte[] evt, IAgoraEventHandler handler) {
        if (evt == null) {
            return;
        }
        RtcEngineMessage.PUserStateChanged pUserStateChanged = new RtcEngineMessage.PUserStateChanged();
        pUserStateChanged.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onUserStateChanged(pUserStateChanged.uid, pUserStateChanged.state);
        }
    }

    private void onVideoSizeChanged(byte[] evt, IAgoraEventHandler handler) {
        RtcEngineMessage.PVideoSizeChanged pVideoSizeChanged = new RtcEngineMessage.PVideoSizeChanged();
        pVideoSizeChanged.unmarshall(evt);
        if (handler instanceof IRtcEngineEventHandler) {
            ((IRtcEngineEventHandler) handler).onVideoSizeChanged(Constants.VideoSourceType.fromInt(pVideoSizeChanged.source), pVideoSizeChanged.uid, pVideoSizeChanged.width, pVideoSizeChanged.height, pVideoSizeChanged.rotation);
        }
    }

    private void sendLogEvent(byte[] evt) {
        try {
            onLogEvent(0, new String(evt, "ISO-8859-1"));
        } catch (UnsupportedEncodingException unused) {
        }
    }

    private int setParameter(String key, String value) {
        return setParameters(formatString("{\"%s\":\"%s\"}", key, value));
    }

    private int setUidCompatibleMode(boolean enabled) {
        return setParameter("rtc.api.set_uid_compatible_mode", enabled);
    }

    private boolean validateVideoRendererView(View view) {
        return view == null || (view instanceof SurfaceView) || (view instanceof TextureView);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int SetAdvancedAudioOptions(AdvancedAudioOptions options) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAdvancedAudioOptions(j11, options.audioProcessingChannels.getValue());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int addVideoWatermark(String watermarkUrl, WatermarkOptions options) {
        return addVideoWatermarkEx(watermarkUrl, options, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int addVideoWatermarkEx(String watermarkUrl, WatermarkOptions options, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (watermarkUrl == null || TextUtils.isEmpty(watermarkUrl) || options == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    try {
                        if (j11 == 0) {
                            return -7;
                        }
                        int[] iArr = new int[4];
                        int[] iArr2 = new int[4];
                        WatermarkOptions.Rectangle rectangle = options.positionInLandscapeMode;
                        if (rectangle != null) {
                            iArr[0] = rectangle.f129554x;
                            iArr[1] = rectangle.f129555y;
                            iArr[2] = rectangle.width;
                            iArr[3] = rectangle.height;
                        }
                        WatermarkOptions.Rectangle rectangle2 = options.positionInPortraitMode;
                        if (rectangle2 != null) {
                            iArr2[0] = rectangle2.f129554x;
                            iArr2[1] = rectangle2.f129555y;
                            iArr2[2] = rectangle2.width;
                            iArr2[3] = rectangle2.height;
                        }
                        return nativeAddVideoWatermark(j11, watermarkUrl, options.visibleInPreview, iArr, iArr2, getChannelId(connection), getUserId(connection));
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustAudioMixingPlayoutVolume(int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustAudioMixingPlayoutVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustAudioMixingPublishVolume(int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustAudioMixingPublishVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustAudioMixingVolume(int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustAudioMixingVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustCustomAudioPlayoutVolume(int trackId, int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustCustomAudioPlayoutVolume(j11, trackId, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustCustomAudioPublishVolume(int trackId, int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustCustomAudioPublishVolume(j11, trackId, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int adjustPlaybackSignalVolume(int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeAdjustPlaybackSignalVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int adjustRecordingSignalVolumeEx(int volume, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeAdjustRecordingSignalVolume(j11, volume, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int adjustUserPlaybackSignalVolumeEx(int uid, int volume, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeAdjustUserPlaybackSignalVolume(j11, uid, volume, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public void allowCaptureCurrentApp(ScreenCaptureParameters parameters) {
        if (Build.VERSION.SDK_INT >= 29 && this.mContext.get() != null) {
            ((AudioManager) getContext().getSystemService("audio")).setAllowedCapturePolicy(parameters.audioCaptureParameters.allowCaptureCurrentApp ? 1 : 3);
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int clearVideoWatermarkEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeClearVideoWatermarkEx(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int clearVideoWatermarks() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeClearVideoWatermarks(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int complain(String callId, String description) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeComplain(j11, callId, description);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int configRhythmPlayer(AgoraRhythmPlayerConfig config) {
        if (config == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeConfigRhythmPlayer(j11, config);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int createCustomAudioTrack(Constants.AudioTrackType trackType, AudioTrackConfig config) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeCreateCustomAudioTrack(j11, Constants.AudioTrackType.getValue(trackType), config.enableLocalPlayback);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int createCustomEncodedVideoTrack(EncodedVideoTrackOptions encodedOpt) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeCreateCustomEncodedVideoTrack(j11, encodedOpt);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int createCustomVideoTrack() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeCreateCustomVideoTrack(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int createDataStream(boolean reliable, boolean ordered) {
        return createDataStreamEx(reliable, ordered, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int createDataStreamEx(boolean reliable, boolean ordered, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeCreateDataStream(j11, reliable, ordered, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public IMediaPlayer createMediaPlayer() {
        MediaPlayerImpl mediaPlayerImpl = null;
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                } else {
                    int iNativeCreateMediaPlayer = nativeCreateMediaPlayer(j11);
                    if (iNativeCreateMediaPlayer >= 0) {
                        mediaPlayerImpl = new MediaPlayerImpl(this, iNativeCreateMediaPlayer);
                    } else {
                        Logging.m137357e(TAG, "Create media player failed " + iNativeCreateMediaPlayer);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaPlayerImpl;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int destroyCustomAudioTrack(int audioTrackId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeDestroyCustomAudioTrack(j11, audioTrackId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int destroyCustomEncodedVideoTrack(int videoTrackId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeDestroyCustomEncodedVideoTrack(j11, videoTrackId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int destroyCustomVideoTrack(int videoTrackId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeDestroyCustomVideoTrack(j11, videoTrackId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int disableAudio() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableAudio(j11, false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int disableAudioSpectrumMonitor() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeDisableAudioSpectrumMonitor(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int disableVideo() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeDisableVideo(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableAudio() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableAudio(j11, true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableAudioQualityIndication(boolean enabled) {
        return setParameter("che.audio.quality_indication", enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableAudioSpectrumMonitor(int intervalInMS) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableAudioSpectrumMonitor(j11, intervalInMS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int enableAudioVolumeIndicationEx(int interval, int smooth, boolean reportVad, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeEnableAudioVolumeIndication(j11, interval, smooth, reportVad, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int enableContentInspectEx(boolean enabled, ContentInspectConfig config, RtcConnection connection) throws Throwable {
        Throwable th2;
        byte[] bArrMarshall;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                if (!enabled) {
                    bArrMarshall = null;
                } else {
                    if (config == null) {
                        return -2;
                    }
                    bArrMarshall = new RtcEngineMessage.PContentInspectConfig().marshall(config);
                }
                return nativeEnableContentInspect(this.mNativeHandle, enabled, bArrMarshall, getChannelId(connection), getUserId(connection));
            } catch (Throwable th5) {
                th2 = th5;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableCustomAudioLocalPlayback(int trackId, boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableCustomAudioLocalPlayback(j11, trackId, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableDualStreamMode(boolean enabled, SimulcastStreamConfig streamConfig) {
        return enableDualStreamModeEx(enabled, streamConfig, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int enableDualStreamModeEx(boolean enabled, SimulcastStreamConfig streamConfig, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (this.mNativeHandle == 0) {
                        return -7;
                    }
                    if (streamConfig == null) {
                        streamConfig = new SimulcastStreamConfig();
                    }
                    return nativeEnableDualStreamModeEx(this.mNativeHandle, enabled, streamConfig, getChannelId(connection), getUserId(connection));
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableEchoCancellationExternal(boolean enabled, int audioSourceDelay) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableEchoCancellationExternal(j11, enabled, audioSourceDelay);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableEncryption(boolean enabled, EncryptionConfig config) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeEnableEncryption(j11, enabled, config.encryptionMode.getValue(), config.encryptionKey, config.encryptionKdfSalt, config.datastreamEncryptionEnabled);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableExtension(String provider, String extension, boolean enable) {
        return enableExtension(provider, extension, enable, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableExternalAudioSourceLocalPlayback(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableExternalAudioSourceLocalPlayback(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableFaceDetection(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableFaceDetection(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean enableHighPerfWifiMode(boolean enable) {
        Context context = this.mContext.get();
        if (context == null) {
            return false;
        }
        if (!enable) {
            this.mWifiLock = null;
            return true;
        }
        if (context.checkPermission("android.permission.WAKE_LOCK", Process.myPid(), Process.myUid()) != 0) {
            Logging.m137362w(TAG, "Failed to enableHighPerfWifiMode, permission WAKE_LOCK not granted ");
            this.mWifiLock = null;
            return false;
        }
        if (this.mWifiLock != null) {
            return true;
        }
        this.mWifiLock = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).createWifiLock(3, "agora.voip.lock");
        return true;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableInEarMonitoring(boolean enabled, int includeAudioFilters) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableInEarMonitoring(j11, enabled, includeAudioFilters);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableInstantMediaRendering() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableInstantMediaRendering(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableLocalAudio(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableLocalAudio(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableLocalVideo(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableLocalVideo(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableSoundPositionIndication(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableSoundPositionIndication(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableSpatialAudio(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableSpatialAudio(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int enableTransportQualityIndication(boolean enabled) {
        return setParameter("rtc.transport_quality_indication", enabled);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableVideo() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeEnableVideo(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableVideoImageSource(boolean enabled, ImageTrackOptions options) throws Throwable {
        Throwable th2;
        int mirrorMode;
        int i11;
        if (enabled && (options == null || TextUtils.isEmpty(options.getImageUrl()) || options.getFps() <= 0)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (this.mNativeHandle == 0) {
                        return -7;
                    }
                    String imageUrl = "";
                    int value = VideoEncoderConfiguration.MIRROR_MODE_TYPE.MIRROR_MODE_DISABLED.getValue();
                    if (options != null) {
                        imageUrl = options.getImageUrl();
                        int fps = options.getFps();
                        mirrorMode = options.getMirrorMode();
                        i11 = fps;
                    } else {
                        mirrorMode = value;
                        i11 = 0;
                    }
                    return nativeEnableVideoImageSource(this.mNativeHandle, enabled, imageUrl, i11, mirrorMode);
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    @Override // io.agora.rtc2.RtcEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int enableVirtualBackground(boolean enabled, VirtualBackgroundSource backgroundSource, SegmentationProperty segProperty) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (this.mNativeHandle == 0) {
                        return -7;
                    }
                    if (backgroundSource != null) {
                        if (segProperty == null) {
                            if (!enabled) {
                                segProperty = new SegmentationProperty();
                            }
                        }
                        return nativeEnableVirtualBackground(this.mNativeHandle, enabled, backgroundSource.backgroundSourceType, backgroundSource.color, backgroundSource.source, backgroundSource.blurDegree, segProperty.modelType, segProperty.greenCapacity);
                    }
                    if (!enabled) {
                        backgroundSource = new VirtualBackgroundSource();
                        if (segProperty == null) {
                        }
                        return nativeEnableVirtualBackground(this.mNativeHandle, enabled, backgroundSource.backgroundSourceType, backgroundSource.color, backgroundSource.source, backgroundSource.blurDegree, segProperty.modelType, segProperty.greenCapacity);
                    }
                    return -2;
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableWirelessAccelerate(boolean enabled) {
        return setParameters(formatString("{\"rtc.video.wifi_acc_enable\":%s}", enabled ? C40111a.f146200j : "false"));
    }

    public void finalize() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            nativeDestroy(j11);
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public DeviceInfo getAudioDeviceInfo() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return null;
                }
                return nativeGetAudioDeviceInfo(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getAudioMixingCurrentPosition() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetAudioMixingCurrentPosition(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getAudioMixingDuration() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetAudioMixingDuration(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getAudioMixingPlayoutVolume() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetAudioMixingPlayoutVolume(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getAudioMixingPublishVolume() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetAudioMixingPublishVolume(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getAudioTrackCount() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetAudioTrackCount(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getCallId() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeGetCallId(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public String getCallIdEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeGetCallIdEx(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public float getCameraMaxZoomFactor() {
        if (this.mIsDestroying.get()) {
            return 1.0f;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return 1.0f;
                }
                return nativeGetCameraMaxZoomFactor(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int getConnectionStateEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return -7;
                }
                return nativeGetConnectionState(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context getContext() {
        return this.mContext.get();
    }

    @Override // io.agora.rtc2.RtcEngine
    public long getCurrentMonotonicTimeInMs() {
        if (this.mIsDestroying.get()) {
            return -8L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7L;
                }
                return nativeGetCurrentMonotonicTimeInMs(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getEffectCurrentPosition(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetEffectCurrentPosition(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getEffectDuration(String filePath) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetEffectDuration(j11, filePath);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public double getEffectsVolume() {
        if (this.mIsDestroying.get()) {
            return 0.0d;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return 0.0d;
                }
                return nativeGetEffectsVolume(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getExtensionProperty(String provider, String extension, String key) {
        return getExtensionProperty(provider, extension, key, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public IMediaPlayerCacheManager getMediaPlayerCacheManager() {
        String str;
        String str2;
        IMediaPlayerCacheManager iMediaPlayerCacheManager = null;
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle != 0) {
                    IMediaPlayerCacheManager mediaPlayerCacheManager = MediaPlayerCacheManagerImpl.getMediaPlayerCacheManager(this);
                    if (mediaPlayerCacheManager == null) {
                        str = TAG;
                        str2 = "mediaPlayerCacheManager is not init";
                    } else {
                        iMediaPlayerCacheManager = mediaPlayerCacheManager;
                    }
                } else {
                    str = TAG;
                    str2 = "mNativeHandle is not init";
                }
                Logging.m137357e(str, str2);
            } finally {
            }
        }
        return iMediaPlayerCacheManager;
    }

    @Override // io.agora.rtc2.RtcEngine
    public long getNativeHandle() {
        if (this.mIsDestroying.get()) {
            return 0L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return 0L;
                }
                return nativeGetRtcEngine(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public long getNativeMediaPlayer(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7L;
                }
                return nativeGetMediaPlayer(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getNetworkType() {
        if (this.mIsDestroying.get()) {
            return -1;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -1;
                }
                return nativeGetNetworkType(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public long getNtpWallTimeInMs() {
        if (this.mIsDestroying.get()) {
            return 0L;
        }
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return 0L;
        }
        return nativeGetNtpWallTimeInMs(j11);
    }

    public int getOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getParameter(String parameter, String args) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeGetParameter(j11, parameter, args);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getParameters(String parameters) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeGetParameters(j11, parameters);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getProfile() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeGetProfile(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getUserInfoByUid(int uid, UserInfo userInfo) {
        if (userInfo == null) {
            Logging.m137357e(TAG, "Failed to getUserInfoByUid, userInfo null");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetUserInfoByUid(j11, uid, userInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getUserInfoByUserAccount(String userAccount, UserInfo userInfo) {
        if (userInfo == null) {
            Logging.m137357e(TAG, "Failed to getUserInfoByUserAccount, userInfo null");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetUserInfoByUserAccount(j11, userAccount, userInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int getVolumeOfEffect(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeGetVolumeOfEffect(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int initMediaPlayerCacheManager() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeInitMediaPlayerCacheManager(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraAutoFocusFaceModeSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraAutoFocusFaceModeSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraExposurePositionSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraExposurePositionSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraFaceDetectSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraFaceDetectSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraFocusSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraFocusSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraTorchSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraTorchSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isCameraZoomSupported() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeGetCameraZoomSupported(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isFeatureAvailableOnDevice(int type) {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return false;
                }
                return nativeIsFeatureAvailableOnDevice(j11, type);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isSpeakerphoneEnabled() {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return false;
                }
                return nativeIsSpeakerphoneEnabled(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int joinChannel(String key, String channelName, String optionalInfo, int optionalUid) throws Throwable {
        Throwable th2;
        Context context;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
            try {
                if (this.mNativeHandle != 0 && (context = this.mContext.get()) != null) {
                    doMonitorSystemEvent(context);
                    PublisherConfiguration publisherConfiguration = this.mConfiguration;
                    if (publisherConfiguration != null && publisherConfiguration.validate()) {
                        if (optionalInfo != null) {
                            Logging.m137362w(TAG, "override optionalInfo by publisherConfiguration");
                        }
                        optionalInfo = this.mConfiguration.toJsonString();
                    }
                    return nativeJoinChannel(this.mNativeHandle, key, channelName, optionalInfo, optionalUid);
                }
                return -7;
            } catch (Throwable th5) {
                th2 = th5;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int joinChannelEx(String token, RtcConnection connection, ChannelMediaOptions options, IRtcEngineEventHandler eventHandler) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    String channelId = getChannelId(connection);
                    int userId = getUserId(connection);
                    int iNativeJoinChannelEx = nativeJoinChannelEx(this.mNativeHandle, token, channelId, userId, options);
                    if (iNativeJoinChannelEx == 0) {
                        this.mRtcExHandlerMap.remove(Pair.create(channelId, Integer.valueOf(userId)));
                        addHandlerEx(eventHandler, connection);
                    }
                    return iNativeJoinChannelEx;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int joinChannelWithUserAccount(String token, String channelId, String userAccount, ChannelMediaOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeJoinChannelWithUserAccount(j11, token, channelId, userAccount, options);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int joinChannelWithUserAccountEx(String token, String channelId, String userAccount, ChannelMediaOptions options, IRtcEngineEventHandler eventHandler) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    int iNativeJoinChannelWithUserAccountEx = nativeJoinChannelWithUserAccountEx(j11, token, channelId, userAccount, options);
                    if (iNativeJoinChannelWithUserAccountEx == 0) {
                        this.mRtcExHandlerMap.remove(Pair.create(channelId, userAccount));
                        addHandlerExKey(Pair.create(channelId, userAccount), eventHandler);
                    }
                    return iNativeJoinChannelWithUserAccountEx;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int leaveChannel(LeaveChannelOptions options) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                doStopMonitorSystemEvent();
                return nativeLeaveChannel(this.mNativeHandle, options);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int leaveChannelEx(RtcConnection connection, LeaveChannelOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeLeaveChannelEx(j11, getChannelId(connection), getUserId(connection), options);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int loadExtensionProvider(String path) {
        ExtensionLoadState extensionLoadState = mLoadedExtensions.get(path);
        ExtensionLoadState extensionLoadState2 = ExtensionLoadState.LOADED;
        if (extensionLoadState == extensionLoadState2) {
            return 0;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                int iNativeLoadExtensionProvider = nativeLoadExtensionProvider(j11, path);
                ConcurrentHashMap<String, ExtensionLoadState> concurrentHashMap = mLoadedExtensions;
                if (iNativeLoadExtensionProvider != 0) {
                    extensionLoadState2 = ExtensionLoadState.LOAD_FAIL;
                }
                concurrentHashMap.put(path, extensionLoadState2);
                return iNativeLoadExtensionProvider;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public String makeQualityReportUrl(String channelName, String listenerUid, String speakerUid, int format) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMakeQualityReportUrl(j11, channelName, listenerUid, speakerUid, format);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerAdjustPlayoutVolume(int sourceId, int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerAdjustPlayoutVolume)");
                    return -7;
                }
                return nativeMediaPlayerAdjustPlayoutVolume(j11, sourceId, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerAdjustPublishSignalVolume(int sourceId, int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerAdjustPublishSignalVolume)");
                    return -7;
                }
                return nativeMediaPlayerAdjustPublishSignalVolume(j11, sourceId, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheEnableAutoRemoveCache(boolean enable) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerEnableAutoRemoveCache(j11, enable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String mediaPlayerCacheGetCacheDir() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return null;
                }
                return nativeMediaPlayerGetCacheDir(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheGetCacheFileCount() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerGetCacheFileCount(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheGetMaxCacheFileCount() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerGetMaxCacheFileCount(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long mediaPlayerCacheGetMaxCacheFileSize() {
        if (this.mIsDestroying.get()) {
            return -8L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7L;
                }
                return nativeMediaPlayerGetMaxCacheFileSize(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheRemoveAllCaches() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerRemoveAllCaches(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheRemoveCacheByUri(String uri) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerRemoveCacheByUri(j11, uri);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheRemoveOldCache() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerRemoveOldCache(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheSetCacheDir(String path) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerSetCacheDir(j11, path);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheSetMaxCacheFileCount(int count) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerSetMaxCacheFileCount(j11, count);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerCacheSetMaxCacheFileSize(long cacheSize) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerSetMaxCacheFileSize(j11, cacheSize);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerChangePlaybackSpeed(int sourceId, int speed) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerChangePlaybackSpeed)");
                    return -7;
                }
                return nativeMediaPlayerChangePlaybackSpeed(j11, sourceId, speed);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerDestroy(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSourceDestroy)");
                    return -7;
                }
                return nativeMediaPlayerDestroy(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerEnableAutoSwitchAgoraCDN(int sourceId, boolean enable) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerEnableAutoSwitchAgoraCDN(j11, sourceId, enable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetAgoraCDNLineCount(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerGetAgoraCDNLineCount(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetCurrentAgoraCDNIndex(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerGetCurrentAgoraCDNIndex(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long mediaPlayerGetDuration(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetDuration)");
                    return -7L;
                }
                return nativeMediaPlayerGetDuration(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean mediaPlayerGetMute(int sourceId) {
        if (this.mIsDestroying.get()) {
            return false;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerIsMuted)");
                    return false;
                }
                return nativeMediaPlayerGetMute(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long mediaPlayerGetPlayPosition(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8L;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlayPosition)");
                    return -7L;
                }
                return nativeMediaPlayerGetPlayPosition(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String mediaPlayerGetPlaySrc(int sourceId) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlaySrc)");
                    return null;
                }
                return nativeMediaPlayerGetPlaySrc(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetPlayoutVolume(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPlayoutVolume)");
                    return -7;
                }
                return nativeMediaPlayerGetPlayoutVolume(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetPublishSignalVolume(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetPublishSignalVolume)");
                    return -7;
                }
                return nativeMediaPlayerGetPublishSignalVolume(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetState(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetState)");
                    return -7;
                }
                return nativeMediaPlayerGetState(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerGetStreamCount(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetStreamCount)");
                    return -7;
                }
                return nativeMediaPlayerGetStreamCount(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MediaStreamInfo mediaPlayerGetStreamInfo(int sourceId, int index) {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerGetStreamInfo)");
                    return null;
                }
                return nativeMediaPlayerGetStreamInfo(j11, sourceId, index);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerMute(int sourceId, boolean muted) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerMute)");
                    return -7;
                }
                return nativeMediaPlayerMute(j11, sourceId, muted);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerOpen(int sourceId, String url, long startPos) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerOpen(j11, sourceId, url, startPos);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerOpen)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerOpenWithAgoraCDNSrc(int sourceId, String src, long startPos) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerOpenWithAgoraCDNSrc(j11, sourceId, src, startPos);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Deprecated
    public int mediaPlayerOpenWithCustomSource(int sourceId, long startPos, IMediaPlayerCustomDataProvider provider) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerOpenWithCustormProviderData(j11, sourceId, startPos, provider);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerOpenWithCustomSource)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerOpenWithMediaSource(int sourceId, MediaPlayerSource source) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerOpenWithSource(j11, sourceId, source);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerPause(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerPause)");
                    return -7;
                }
                return nativeMediaPlayerPause(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerPlay(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerPlay)");
                    return -7;
                }
                return nativeMediaPlayerPlay(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerPlayPreloadedSrc(int sourceId, String src) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerPlayPreloadedSrc(j11, sourceId, src);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerPreloadSrc(int sourceId, String src, long startPos) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerPreloadSrc(j11, sourceId, src, startPos);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int mediaPlayerRegisterAudioFrameObserver(int sourceId, IMediaPlayerAudioFrameObserver audioFrameObserver, int mode) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerRegisterAudioFrameObserver(j11, sourceId, audioFrameObserver, mode);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterAudioFrameObserver)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerRegisterPlayerObserver(int sourceId, IMediaPlayerObserver playerObserver) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterPlayerObserver)");
                    return -7;
                }
                return nativeMediaPlayerRegisterPlayerObserver(j11, sourceId, playerObserver);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerRegisterVideoFrameObserver(int sourceId, IMediaPlayerVideoFrameObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterVideoFrameObserver)");
                    return -7;
                }
                return nativeMediaPlayerRegisterVideoFrameObserver(j11, sourceId, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerRenewAgoraCDNSrcToken(int sourceId, String token, long ts2) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerRenewAgoraCDNSrcToken(j11, sourceId, token, ts2);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int mediaPlayerResume(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerResume)");
                    return -7;
                }
                return nativeMediaPlayerResume(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSeek(int sourceId, long newPos) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSeek(j11, sourceId, newPos);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSeek)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int mediaPlayerSelectAudioTrack(int sourceId, int index) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectAudioTrack)");
                    return -7;
                }
                return nativeMediaPlayerSelectAudioTrack(j11, sourceId, index);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSelectInternalSubtitle(int sourceId, int index) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectInternalSubtitle)");
                    return -7;
                }
                return nativeMediaPlayerSelectInternalSubtitle(j11, sourceId, index);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSelectMultiAudioTrack(int sourceId, int playoutTrackIndex, int publishTrackIndex) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSelectMultiAudioTrack(j11, sourceId, playoutTrackIndex, publishTrackIndex);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSelectMultiAudioTrack)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerSetAudioDualMonoMode(int sourceId, int mode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetAudioDualMonoMode)");
                    return -7;
                }
                return nativeMediaPlayerSetAudioDualMonoMode(j11, sourceId, mode);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetAudioPitch(int sourceId, int pitch) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetAudioPitch)");
                    return -7;
                }
                return nativeMediaPlayerSetAudioPitch(j11, sourceId, pitch);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetExternalSubtitle(int sourceId, String url) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetExternalSubtitle)");
                    return -7;
                }
                return nativeMediaPlayerSetExternalSubtitle(j11, sourceId, url);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetLoopCount(int sourceId, int loopCount) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetLoopCount)");
                    return -7;
                }
                return nativeMediaPlayerSetLoopCount(j11, sourceId, loopCount);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetPlayerOption(int sourceId, String key, int value) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSetPlayerOption(j11, sourceId, key, value);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetPlayerOption)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerSetPlayerOptionString(int sourceId, String key, String value) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSetPlayerOptionString(j11, sourceId, key, value);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetPlayerOption)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public int mediaPlayerSetRenderMode(int sourceId, int mode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetRenderMode)");
                    return -7;
                }
                return nativeMediaPlayerSetRenderMode(j11, sourceId, mode);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetSpatialAudioParams(int sourceId, SpatialAudioParams params) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetSpatialAudioParams)");
                    return -7;
                }
                return nativeMediaPlayerSetSpatialAudioParams(j11, sourceId, params);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSetView(int sourceId, View videoView) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerSetView)");
                    return -7;
                }
                return nativeMediaPlayerSetView(j11, sourceId, videoView);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerStop(int sourceId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerStop)");
                    return -7;
                }
                return nativeMediaPlayerStop(j11, sourceId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSwitchAgoraCDNLineByIndex(int sourceId, int index) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerSwitchAgoraCDNLineByIndex(j11, sourceId, index);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerSwitchAgoraCDNSrc(int sourceId, String src, boolean syncPts) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSwitchAgoraCDNSrc(j11, sourceId, src, syncPts);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int mediaPlayerSwitchSrc(int sourceId, String src, boolean syncPts) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMediaPlayerSwitchSrc(j11, sourceId, src, syncPts);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int mediaPlayerTakeScreenshot(int sourceId, String filename) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerTakeScreenshot)");
                    return -7;
                }
                return nativeMediaPlayerTakeScreenshot(j11, sourceId, filename);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerUnRegisterPlayerObserver(int sourceId, IMediaPlayerObserver playerObserver) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerUnRegisterPlayerObserver)");
                    return -7;
                }
                return nativeMediaPlayerUnRegisterPlayerObserver(j11, sourceId, playerObserver);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int mediaPlayerUnloadSrc(int sourceId, String src) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeMediaPlayerUnloadSrc(j11, sourceId, src);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int monitorAudioRouteChange(boolean isMonitoring) {
        Logging.m137359i("API call monitorAudioRouteChange:" + isMonitoring);
        return 0;
    }

    @Override // io.agora.rtc2.RtcEngine
    @TargetApi(11)
    @Deprecated
    public void monitorBluetoothHeadsetEvent(boolean monitor) {
        Logging.m137360i(TAG, "enter monitorBluetoothHeadsetEvent:" + monitor);
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public void monitorHeadsetEvent(boolean monitor) {
        Logging.m137360i(TAG, "enter monitorHeadsetEvent:" + monitor);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteAllRemoteAudioStreamsEx(boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteAllRemoteAudioStreams(j11, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteAllRemoteVideoStreamsEx(boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteAllRemoteVideoStreams(j11, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteLocalAudioStreamEx(boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteLocalAudioStream(j11, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteLocalVideoStreamEx(boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteLocalVideoStream(j11, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteRecordingSignalEx(boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteRecordingSignal(j11, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteRemoteAudioStreamEx(int uid, boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteRemoteAudioStream(j11, uid, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int muteRemoteVideoStreamEx(int uid, boolean muted, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeMuteRemoteVideoStream(j11, uid, muted, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @CalledByNative
    public void onEvent(int eventId, byte[] evt) {
        Iterator<IAgoraEventHandler> it = this.mRtcHandlers.keySet().iterator();
        while (it.hasNext()) {
            IAgoraEventHandler next = it.next();
            if (next == null) {
                it.remove();
            } else {
                handleEvent(eventId, evt, next);
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int pauseAllChannelMediaRelayEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePauseAllChannelMediaRelay(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int pauseAllEffects() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePauseAllEffects(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pauseAudio() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePauseAudio(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pauseAudioMixing() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePauseAudioMixing(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int pauseEffect(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePauseEffect(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int playAllEffects(int loopCount, double pitch, double pan, double gain, boolean publish) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePlayAllEffects(j11, loopCount, pitch, pan, gain, publish);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish) {
        return playEffect(soundId, filePath, loopCount, pitch, pan, gain, publish, 0);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int preloadChannel(String token, String channelName, String userAccount) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePreloadChannelWithUserAccount(j11, token, channelName, userAccount);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int preloadEffect(int soundId, String filePath, int startPos) throws Throwable {
        Throwable th2;
        if (TextUtils.isEmpty(filePath)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativePreloadEffect(j11, soundId, filePath, startPos);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pullPlaybackAudioFrame(byte[] data, int lengthInByte) throws Throwable {
        if (data == null || data.length != lengthInByte) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(lengthInByte);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        int iPullPlaybackAudioFrame = pullPlaybackAudioFrame(byteBufferAllocateDirect, lengthInByte);
        if (iPullPlaybackAudioFrame == 0) {
            byteBufferAllocateDirect.get(data, 0, lengthInByte);
        }
        return iPullPlaybackAudioFrame;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushCaptureAudioFrame(byte[] data) {
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return pushCaptureAudioFrame(byteBufferAllocateDirect, data.length);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushExternalAudioFrame(ByteBuffer data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId) {
        if (!data.isDirect()) {
            throw new IllegalArgumentException("data must be direct buffer!");
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativePushExternalAudioFrameRawData(j11, data, timestamp, sampleRate, Constants.BytesPerSample.getValue(bytesPerSample), channels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean pushExternalVideoFrame(AgoraVideoFrame frame) {
        return pushExternalVideoFrameEx(frame, 0) == 0;
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int pushExternalVideoFrameEx(AgoraVideoFrame frame, int videoTrackId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                int iValidatePushExternalVideoFrame = validatePushExternalVideoFrame(frame);
                if (iValidatePushExternalVideoFrame == 0) {
                    return nativePushExternalAgoraVideoFrame(this.mNativeHandle, frame.format, frame.buf, frame.stride, frame.height, frame.cropLeft, frame.cropTop, frame.cropRight, frame.cropBottom, frame.rotation, frame.timeStamp, frame.eglContext10, frame.eglContext14, frame.textureID, frame.transform, videoTrackId);
                }
                int i11 = this.mPushVideoFrameInvalidCnt + 1;
                this.mPushVideoFrameInvalidCnt = i11;
                if (i11 % 150 == 1) {
                    Logging.m137357e(TAG, "failed to push video frame: " + frame);
                }
                return iValidatePushExternalVideoFrame;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushReverseAudioFrame(byte[] data) {
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return pushReverseAudioFrame(byteBufferAllocateDirect, data.length);
    }

    @Override // io.agora.rtc2.RtcEngine
    public CodecCapInfo[] queryCodecCapability() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return null;
                }
                return nativeQueryCodecCapability(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int queryDeviceScore() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeQueryDeviceScore(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int queryScreenCaptureCapability() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeQueryScreenCaptureCapability(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int rate(String callId, int rating, String description) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeRate(j11, callId, rating, description);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerAudioEncodedFrameObserver(AudioEncodedFrameObserverConfig config, IAudioEncodedFrameObserver observer) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (this.mNativeHandle == 0) {
                        return -7;
                    }
                    if (config == null) {
                        config = new AudioEncodedFrameObserverConfig();
                    }
                    return nativeregisterAudioEncodedFrameObserver(this.mNativeHandle, observer, config.postionType, config.encodingType);
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerAudioFrameObserver(IAudioFrameObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterAudioFrameObserver(j11, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterAudioSpectrumObserver(j11, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerExtension(String provider, String extension, Constants.MediaSourceType sourceType) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeRegisterExtension(j11, provider, extension, Constants.MediaSourceType.getValue(sourceType));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerLocalUserAccount(String appId, String userAccount) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterLocalUserAccount(j11, appId, userAccount);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerMediaMetadataObserver(IMetadataObserver observer, int type) {
        if (observer == null) {
            Logging.m137357e(TAG, "Failed to registerMediaMetadataObserver, observer null");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterMediaMetadataObserver(j11, observer, type);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int registerMediaPlayerAudioSpectrumObserver(int sourceId, IAudioSpectrumObserver observer, int intervalInMS) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeRegisterMediaPlayerAudioSpectrumObserver(j11, sourceId, observer, intervalInMS);
                    }
                    try {
                        Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerRegisterPlayerObserver)");
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerVideoEncodedFrameObserver(IVideoEncodedFrameObserver receiver) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterVideoEncodedFrameObserver(j11, receiver);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int registerVideoFrameObserver(IVideoFrameObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRegisterVideoFrameObserver(j11, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int releaseRecorder() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeReleaseRecorder(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int renewToken(String token) {
        if (token == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeRenewToken(j11, token);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int resumeAllChannelMediaRelayEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeResumeAllChannelMediaRelay(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int resumeAllEffects() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeResumeAllEffects(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int resumeAudio() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeResumeAudio(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int resumeAudioMixing() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeResumeAudioMixing(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int resumeEffect(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeResumeEffect(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int selectAudioTrack(int audioIndex) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSelectAudioTrack(j11, audioIndex);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int sendAudioMetadataEx(byte[] metadata, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSendAudioMetadata(j11, metadata, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int sendCustomReportMessageEx(String id2, String category, String event, String label, int value, RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSendCustomReportMessage(j11, id2, category, event, label, value, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int sendStreamMessageEx(int streamId, byte[] message, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSendStreamMessage(j11, streamId, message, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAVSyncSource(String channelId, int uid) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAVSyncSource(j11, channelId, uid);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int setApiCallMode(int syncCallTimeout) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetApiCallMode(j11, syncCallTimeout);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioEffectParameters(int preset, int param1, int param2) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetAudioEffectParameters(j11, preset, param1, param2);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioEffectPreset(int preset) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioEffectPreset(j11, preset);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioMixingDualMonoMode(Constants.AudioMixingDualMonoMode mode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioMixingDualMonoMode(j11, Constants.AudioMixingDualMonoMode.getValue(mode));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioMixingPitch(int pitch) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioMixingPitch(j11, pitch);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioMixingPosition(int pos) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioMixingPosition(j11, pos);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioProfile(int profile, int scenario) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioProfileScenario(j11, profile, scenario);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setAudioScenario(int scenario) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetAudioScenario(j11, scenario);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setBeautyEffectOptions(boolean enabled, BeautyOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetBeautyEffectOptions(j11, enabled, options.lighteningContrastLevel, options.lighteningLevel, options.smoothnessLevel, options.rednessLevel, options.sharpnessLevel);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraAutoFocusFaceModeEnabled(boolean enabled) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraAutoFocusFaceModeEnabled(j11, enabled);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraCapturerConfiguration(CameraCapturerConfiguration config) {
        if (config == null) {
            Logging.m137357e(TAG, "CameraCapturerConfiguration is null");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraCapturerConfiguration(j11, config);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraExposurePosition(float positionXinView, float positionYinView) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraExposurePosition(j11, positionXinView, positionYinView);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraFocusPositionInPreview(float positionX, float positionY) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraFocusPositionInPreview(j11, positionX, positionY);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraTorchOn(boolean isOn) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraTorchOn(j11, isOn);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCameraZoomFactor(float factor) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCameraZoomFactor(j11, factor);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setChannelProfile(int profile) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetChannelProfile(j11, profile);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setClientRole(int role, ClientRoleOptions options) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetClientRole(j11, role, options);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setCloudProxy(int proxyType) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetCloudProxy(j11, proxyType);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setColorEnhanceOptions(boolean enabled, ColorEnhanceOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetColorEnhanceOptions(j11, enabled, options.strengthLevel, options.skinProtectLevel);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDefaultAudioRoutetoSpeakerphone(boolean defaultToSpeaker) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetDefaultAudioRoutetoSpeakerphone(j11, defaultToSpeaker);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDefaultMuteAllRemoteAudioStreams(boolean muted) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                setParameter("che.audio.set_default_mute_peers", muted);
                return nativeSetDefaultMuteAllRemoteAudioStreams(this.mNativeHandle, muted);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDefaultMuteAllRemoteVideoStreams(boolean muted) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                setParameter("rtc.video.set_default_mute_peers", muted);
                return nativeSetDefaultMuteAllRemoteVideoStreams(this.mNativeHandle, muted);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDirectCdnStreamingAudioConfiguration(int profile) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetDirectCdnStreamingAudioConfiguration(j11, profile);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDirectCdnStreamingVideoConfiguration(VideoEncoderConfiguration config) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        VideoEncoderConfiguration.VideoDimensions videoDimensions = config.dimensions;
                        return nativeSetDirectCdnStreamingVideoConfiguration(j11, videoDimensions.width, videoDimensions.height, config.frameRate, config.bitrate, config.minBitrate, config.orientationMode.getValue(), config.mirrorMode.getValue(), config.degradationPrefer.getValue());
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setDualStreamMode(Constants.SimulcastStreamMode mode, SimulcastStreamConfig streamConfig) {
        return setDualStreamModeEx(mode, streamConfig, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setDualStreamModeEx(Constants.SimulcastStreamMode mode, SimulcastStreamConfig streamConfig, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    try {
                        if (this.mNativeHandle == 0) {
                            return -7;
                        }
                        if (streamConfig == null) {
                            streamConfig = new SimulcastStreamConfig();
                        }
                        return nativeSetDualStreamModeEx(this.mNativeHandle, Constants.SimulcastStreamMode.getValue(mode), streamConfig, getChannelId(connection), getUserId(connection));
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setEarMonitoringAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetEarMonitoringAudioFrameParameters(j11, sampleRate, channel, mode, samplesPerCall);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setEffectPosition(int soundId, int pos) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetEffectPosition(j11, soundId, pos);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int setEffectsVolume(double volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetEffectsVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setEnableSpeakerphone(boolean speakerOn) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetEnableSpeakerphone(j11, speakerOn);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setEncryptionMode(String encryptionMode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetEncryptionMode(j11, encryptionMode);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setEncryptionSecret(String secret) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetEncryptionSecret(j11, secret);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExtensionProperty(String provider, String extension, String key, String value) {
        return setExtensionProperty(provider, extension, key, value, Constants.MediaSourceType.UNKNOWN_MEDIA_SOURCE);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExtensionProviderProperty(String provider, String key, String value) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetExtensionProviderProperty(j11, provider, key, value);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalAudioSink(boolean enabled, int sampleRate, int channels) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    this.mExSinkAudioSampleRate = sampleRate;
                    this.mExSinkAudioChannels = channels;
                    return nativeSetExternalAudioSink(j11, enabled, sampleRate, channels);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalAudioSource(boolean enabled, int sampleRate, int channels, boolean localPlayback, boolean publish) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    this.mExSourceAudioSampleRate = sampleRate;
                    this.mExSourceAudioChannels = channels;
                    return nativeSetExternalAudioSource(j11, enabled, sampleRate, channels, localPlayback, publish);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExternalVideoSource(boolean enable, boolean useTexture, Constants.ExternalVideoSourceType sourceType, EncodedVideoTrackOptions encoded_opt) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetExternalVideoSource(j11, enable, useTexture, Constants.ExternalVideoSourceType.getValue(sourceType), encoded_opt);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setHeadphoneEQParameters(int lowGain, int highGain) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetHeadphoneEQParameters(j11, lowGain, highGain);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setHeadphoneEQPreset(int preset) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetHeadphoneEQPreset(j11, preset);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setInEarMonitoringVolume(int volume) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetInEarMonitoringVolume(j11, volume);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalAccessPoint(LocalAccessPointConfiguration config) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    try {
                        if (this.mNativeHandle == 0) {
                            return -7;
                        }
                        if (config.ipList == null) {
                            config.ipList = new ArrayList<>();
                        }
                        if (config.domainList == null) {
                            config.domainList = new ArrayList<>();
                        }
                        if (config.verifyDomainName == null) {
                            config.verifyDomainName = "";
                        }
                        if (config.advancedConfig == null) {
                            config.advancedConfig = new LocalAccessPointConfiguration.AdvancedConfigInfo();
                        }
                        return nativeSetLocalAccessPoint(this.mNativeHandle, config.ipList, config.domainList, config.verifyDomainName, config.mode, config.advancedConfig);
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalPublishFallbackOption(int option) {
        return setParameter("rtc.local_publish_fallback_option", option);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalRenderMode(int renderMode, int mirrorMode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLocalRenderMode(j11, renderMode, mirrorMode);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public int setLocalVideoMirrorMode(int mode) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                if (mode != 0 && mode != 1 && mode != 2) {
                    return -2;
                }
                return nativeSetLocalVideoMirrorMode(j11, mode);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalVoiceEqualization(Constants.AUDIO_EQUALIZATION_BAND_FREQUENCY bandFrequency, int bandGain) {
        if (bandFrequency == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLocalVoiceEqualization(j11, bandFrequency.getValue(), bandGain);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalVoicePitch(double pitch) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLocalVoicePitch(j11, pitch);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLocalVoiceReverb(Constants.AUDIO_REVERB_TYPE reverbKey, int value) {
        if (reverbKey == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLocalVoiceReverb(j11, reverbKey.getValue(), value);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLogFile(String filePath) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLogFile(j11, filePath);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLogFileSize(long fileSizeInKBytes) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLogFileSize(j11, fileSizeInKBytes);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLogFilter(int filter) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLogFilter(j11, filter & Constants.LOG_FILTER_DEBUG);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLogLevel(int level) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetLogLevel(j11, level);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setLowlightEnhanceOptions(boolean enabled, LowLightEnhanceOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetLowlightEnhanceOptions(j11, enabled, options.lowlightEnhanceMode, options.lowlightEnhanceLevel);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int setMediaRecorderObserver(IMediaRecorderCallback callback, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetMediaRecorderObserver(j11, callback, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setMixedAudioFrameParameters(int sampleRate, int channel, int samplesPerCall) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetMixedAudioFrameParameters(j11, sampleRate, channel, samplesPerCall);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setParameters(String parameters) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetParameters(j11, parameters);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setPlaybackAudioFrameBeforeMixingParameters(int sampleRate, int channel) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetPlaybackAudioFrameBeforeMixingParameters(j11, sampleRate, channel);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setPlaybackAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetPlaybackAudioFrameParameters(j11, sampleRate, channel, mode, samplesPerCall);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int setProfile(String profile, boolean merge) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetProfile(j11, profile, merge);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setPublishAudioFrameParameters(int sampleRate, int channel, int samplesPerCall) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetPublishAudioFrameParameters(j11, sampleRate, channel, samplesPerCall);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRecordingAudioFrameParameters(int sampleRate, int channel, int mode, int samplesPerCall) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetRecordingAudioFrameParameters(j11, sampleRate, channel, mode, samplesPerCall);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteDefaultVideoStreamType(int streamType) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                setParameter("rtc.video.set_remote_default_video_stream_type", streamType);
                return nativeSetRemoteDefaultVideoStreamType(this.mNativeHandle, streamType);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteRenderMode(int userId, int renderMode, int mirrorMode) {
        return setRemoteRenderModeEx(userId, renderMode, mirrorMode, null);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setRemoteRenderModeEx(int userId, int renderMode, int mirrorMode, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetRemoteRenderMode(j11, userId, renderMode, mirrorMode, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteSubscribeFallbackOption(int option) {
        return setParameter("rtc.remote_subscribe_fallback_option", option);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setRemoteUserPriority(int uid, int userPriority) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetRemoteUserPriority(j11, uid, userPriority);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setRemoteUserSpatialAudioParamsEx(int uid, SpatialAudioParams params, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (params == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetRemoteUserSpatialAudioParams(j11, uid, params, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setRemoteVideoStreamTypeEx(int uid, int streamType, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetRemoteVideoStreamType(j11, uid, streamType, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setRemoteVideoSubscriptionOptionsEx(int uid, VideoSubscriptionOptions options, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (options == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetRemoteVideoSubscriptionOptions(j11, uid, options, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setRemoteVoicePositionEx(int uid, double pan, double gain, RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetRemoteVoicePosition(j11, uid, pan, gain, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setSubscribeAudioAllowlistEx(int[] uidList, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetSubscribeAudioWhitelist(j11, uidList, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setSubscribeAudioBlocklistEx(int[] uidList, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetSubscribeAudioBlacklist(j11, uidList, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setSubscribeVideoAllowlistEx(int[] uidList, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetSubscribeVideoWhitelist(j11, uidList, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setSubscribeVideoBlocklistEx(int[] uidList, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetSubscribeVideoBlacklist(j11, uidList, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int setTextureId(int id2, EGLContext sharedContext, int width, int height, long ts2) {
        return -4;
    }

    public int setTextureIdWithMatrix(int id2, EGLContext sharedContext, int format, int width, int height, long ts2, float[] matrix) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVideoDenoiserOptions(boolean enabled, VideoDenoiserOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetVideoDenoiserOptions(j11, enabled, options.denoiserMode, options.denoiserLevel);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int setVideoEncoderConfigurationEx(VideoEncoderConfiguration config, RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                VideoEncoderConfiguration.VideoDimensions videoDimensions = config.dimensions;
                return nativeSetVideoEncoderConfiguration(j11, videoDimensions.width, videoDimensions.height, config.frameRate, config.bitrate, config.minBitrate, config.orientationMode.getValue(), config.mirrorMode.getValue(), config.degradationPrefer.getValue(), config.advanceOptions.compressionPreference.getValue(), config.advanceOptions.encodingPreference.getValue(), getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVideoProfile(int profile, boolean swapWidthAndHeight) {
        if (profile < 0) {
            return -2;
        }
        return setParameters(formatString("{\"rtc.video.profile\":[%d,%b]}", Integer.valueOf(profile), Boolean.valueOf(swapWidthAndHeight)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVoiceBeautifierParameters(int preset, int param1, int param2) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetVoiceBeautifierParameters(j11, preset, param1, param2);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVoiceBeautifierPreset(int preset) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetVoiceBeautifierPreset(j11, preset);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVoiceConversionParameters(int preset, int param1, int param2) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetVoiceConversionParameters(j11, preset, param1, param2);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVoiceConversionPreset(int preset) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSetVoiceConversionPreset(j11, preset);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int setVolumeOfEffect(int soundId, double volume) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetVolumeOfEffect(j11, soundId, volume);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setupLocalVideo(VideoCanvas local) throws Throwable {
        Throwable th2;
        int iNativeSetupLocalVideo;
        int[] iArr;
        if (local != null && !validateVideoRendererView(local.view)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    try {
                        if (j11 == 0) {
                            return -7;
                        }
                        if (local != null) {
                            Rect rect = local.rect;
                            if (rect != null) {
                                int i11 = rect.left;
                                int i12 = rect.top;
                                iArr = new int[]{i11, i12, rect.right - i11, rect.bottom - i12};
                            } else {
                                iArr = null;
                            }
                            iNativeSetupLocalVideo = nativeSetupLocalVideo(j11, local.view, local.renderMode, local.mirrorMode, local.sourceType, local.mediaPlayerId, iArr, local.setupMode, local.enableAlphaMask);
                        } else {
                            iNativeSetupLocalVideo = nativeSetupLocalVideo(j11, null, 1, 0, 0, 0, null, 1, false);
                        }
                        return iNativeSetupLocalVideo;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startAudioMixing(String filePath, boolean loopback, int cycle, int startPos) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeStartAudioMixing(j11, filePath, loopback, cycle, startPos);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startAudioRecording(String filePath, int quality) {
        if (TextUtils.isEmpty(filePath)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartAudioRecording(j11, filePath, quality);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startCameraCapture(Constants.VideoSourceType sourceType, CameraCapturerConfiguration config) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartCameraCapture(j11, Constants.VideoSourceType.getValue(sourceType), config);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startDirectCdnStreaming(IDirectCdnStreamingEventHandler eventHandler, String publishUrl, DirectCdnStreamingMediaOptions options) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeStartDirectCdnStreaming(j11, eventHandler, publishUrl, options);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startEchoTest(int intervalInSeconds) {
        Context context;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle != 0 && (context = this.mContext.get()) != null) {
                    doMonitorSystemEvent(context);
                    return nativeStartEchoTestWithInterval(this.mNativeHandle, intervalInSeconds);
                }
                return -7;
            } finally {
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startLastmileProbeTest(LastmileProbeConfig config) throws Throwable {
        Throwable th2;
        Context context;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle != 0 && (context = this.mContext.get()) != null) {
                        doMonitorSystemEvent(context);
                        return nativeStartLastmileProbeTest(this.mNativeHandle, config.probeUplink, config.probeDownlink, config.expectedUplinkBitrate, config.expectedDownlinkBitrate);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startLocalVideoTranscoder(LocalTranscoderConfiguration config) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                return nativeStartLocalVideoTranscoder(this.mNativeHandle, new RtcEngineMessage.PLocalLiveTranscoderConfiguration().marshall(config));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startMediaRenderingTracing() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartMediaRenderingTracing(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int startMediaRenderingTracingEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartMediaRenderingTracingEx(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startPreview(Constants.VideoSourceType sourceType) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartPreviewForSourceType(j11, Constants.VideoSourceType.getValue(sourceType));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int startRecording(String path, int containerFormat, int streamType, int maxDuration, int interval, RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartRecording(j11, path, containerFormat, streamType, maxDuration, interval, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startRecordingDeviceTest(int indicationInterval) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStartRecordingDeviceTest(j11, indicationInterval);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int startRtmpStreamWithTranscodingEx(String url, LiveTranscoding transcoding, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (transcoding == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle != 0) {
                        return nativeStartRtmpStreamWithTranscoding(this.mNativeHandle, url, new RtcEngineMessage.PLiveTranscoding().marshall(transcoding), getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int startRtmpStreamWithoutTranscodingEx(String url, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeStartRtmpStreamWithoutTranscoding(j11, url, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int stopAllEffects() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopAllEffects(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int stopAllRemoteVideo() {
        return setParameter("che.video.peer.stop_all_renders", true);
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopAudioMixing() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopAudioMixing(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopAudioRecording() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopAudioRecording(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopCameraCapture(Constants.VideoSourceType sourceType) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopCameraCapture(j11, Constants.VideoSourceType.getValue(sourceType));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int stopChannelMediaRelayEx(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopChannelMediaRelay(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopDirectCdnStreaming() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopDirectCdnStreaming(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopEchoTest() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopEchoTest(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int stopEffect(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopEffect(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopLastmileProbeTest() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopLastmileProbeTest(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopLocalVideoTranscoder() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopLocalVideoTranscoder(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopPreview(Constants.VideoSourceType sourceType) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopPreviewForSourceType(j11, Constants.VideoSourceType.getValue(sourceType));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int stopRecording(RtcConnection connection) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopRecording(j11, getChannelId(connection), getUserId(connection));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopRecordingDeviceTest() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopRecordingDeviceTest(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int stopRemoteVideo(int uid) {
        return setParameter("che.video.peer.stop_video", toStringUserId(uid));
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopRhythmPlayer() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopRhythmPlayer(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int stopRtmpStreamEx(String url, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeStopRtmpStream(j11, url, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int stopScreenCapture() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeStopScreenCapture(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int switchCamera() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeSwitchCamera(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int takeSnapshotEx(RtcConnection connection, int uid, String filePath) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeTakeSnapshot(j11, uid, filePath, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int unRegisterAudioSpectrumObserver(IAudioSpectrumObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUnRegisterAudioSpectrumObserver(j11, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int unloadAllEffects() {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUnloadAllEffects(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int unloadEffect(int soundId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUnloadEffect(j11, soundId);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int unregisterMediaMetadataObserver(IMetadataObserver observer, int type) {
        if (observer == null) {
            Logging.m137357e(TAG, "Failed to unRegisterMediaMetadataObserver, observer null");
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUnregisterMediaMetadataObserver(j11, observer, type);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int unregisterMediaPlayerAudioSpectrumObserver(int sourceId, IAudioSpectrumObserver observer) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed (mediaPlayerUnRegisterPlayerObserver)");
                    return -7;
                }
                return nativeUnRegisterMediaPlayerAudioSpectrumObserver(j11, sourceId, observer);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int updateChannelMediaOptionsEx(ChannelMediaOptions options, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeUpdateChannelMediaOptions(j11, options, getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateDirectCdnStreamingMediaOptions(DirectCdnStreamingMediaOptions options) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUpdateDirectCdnStreamingMediaOptions(j11, options);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updateLocalTranscoderConfiguration(LocalTranscoderConfiguration config) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                if (this.mNativeHandle == 0) {
                    return -7;
                }
                return nativeUpdateLocalTranscoderConfiguration(this.mNativeHandle, new RtcEngineMessage.PLocalLiveTranscoderConfiguration().marshall(config));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int updatePreloadChannelToken(String token) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativeUpdatePreloadChannelToken(j11, token);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int updateRtmpTranscodingEx(LiveTranscoding transcoding, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (transcoding == null) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle != 0) {
                        return nativeUpdateRtmpTranscoding(this.mNativeHandle, new RtcEngineMessage.PLiveTranscoding().marshall(transcoding), getChannelId(connection), getUserId(connection));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngineInternal
    public int updateSharedContext(EGLContext sharedContext) {
        return -4;
    }

    @Override // io.agora.rtc2.RtcEngine
    public String uploadLogFile() {
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    Logging.m137357e(TAG, "RtcEngine does not initialize or it may be destroyed");
                    return null;
                }
                return nativeUploadLogFile(j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public RtcEngineImpl(RtcEngineConfig config) throws Exception {
        this.mNativeHandle = 0L;
        config.mExtensionList.addAll(Arrays.asList(PRELOAD_EXTENSIONS));
        for (String str : config.mExtensionList) {
            Logging.m137360i(TAG, "load extension: " + str);
            safeLoadLibrary(config.mNativeLibPath, str);
        }
        this.mContext = new WeakReference<>(config.mContext);
        addHandler(config.mEventHandler);
        InitResult initResult = (InitResult) nativeObjectInit(config);
        if (initResult.retVal == 0) {
            this.mNativeHandle = initResult.nativeHandle;
            setUidCompatibleMode(true);
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.getDefault(), "cannot initialize Agora Rtc Engine, error=%d", Integer.valueOf(Math.abs(initResult.retVal))));
    }

    private void doMonitorSystemEvent(Context context) {
        WifiManager.WifiLock wifiLock;
        if (Connectivity.getNetworkType(context) == 2 && (wifiLock = this.mWifiLock) != null) {
            wifiLock.acquire();
            Logging.m137360i(TAG, "hp connection mode detected");
        }
    }

    private int setParameter(String key, boolean value) {
        return setParameters(formatString("{\"%s\":%b}", key, Boolean.valueOf(value)));
    }

    private static String toStringUserId(int uid) {
        return RtcEngineMessage.toStringUserId(uid);
    }

    private void updateRtcStats(RtcEngineMessage.PMediaResRtcStats stats) {
        IRtcEngineEventHandler.RtcStats rtcStats = getRtcStats();
        rtcStats.totalDuration = stats.totalDuration;
        rtcStats.txBytes = stats.totalTxBytes;
        rtcStats.rxBytes = stats.totalRxBytes;
        rtcStats.txAudioBytes = stats.txAudioBytes;
        rtcStats.rxAudioBytes = stats.rxAudioBytes;
        rtcStats.txVideoBytes = stats.txVideoBytes;
        rtcStats.rxVideoBytes = stats.rxVideoBytes;
        rtcStats.txKBitRate = stats.txKBitRate;
        rtcStats.rxKBitRate = stats.rxKBitRate;
        rtcStats.txAudioKBitRate = stats.txAudioKBitRate;
        rtcStats.rxAudioKBitRate = stats.rxAudioKBitRate;
        rtcStats.txVideoKBitRate = stats.txVideoKBitRate;
        rtcStats.rxVideoKBitRate = stats.rxVideoKBitRate;
        rtcStats.lastmileDelay = stats.lastmileDelay;
        rtcStats.users = stats.users;
        rtcStats.cpuTotalUsage = stats.cpuTotalUsage / 100.0d;
        rtcStats.gatewayRtt = stats.gatewayRtt;
        rtcStats.cpuAppUsage = stats.cpuAppUsage / 100.0d;
        rtcStats.connectTimeMs = stats.connectTimeMs;
        rtcStats.txPacketLossRate = stats.txPacketLossRate;
        rtcStats.rxPacketLossRate = stats.rxPacketLossRate;
        rtcStats.memoryAppUsageRatio = stats.memoryAppUsageRatio;
        rtcStats.memoryTotalUsageRatio = stats.memoryTotalUsageRatio;
        rtcStats.memoryAppUsageInKbytes = stats.memoryAppUsageInKbytes;
        rtcStats.playoutDeviceGlitch = stats.playoutDeviceGlitch;
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableExtension(String provider, String extension, boolean enable, Constants.MediaSourceType sourceType) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeEnableExtension(j11, provider, extension, enable, Constants.MediaSourceType.getValue(sourceType));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public int enableRemoteVideo(boolean enabled, int uid) {
        return setParameterObject("che.video.peer.receive", formatString("{\"enable\":%b, \"uid\":\"%s\"}", Boolean.valueOf(enabled), toStringUserId(uid)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public int enableWebSdkInteroperability(boolean enabled) {
        return setParameters(String.format("{\"rtc.video.web_h264_interop_enable\":%b,\"che.video.web_h264_interop_enable\":%b}", Boolean.valueOf(enabled), Boolean.valueOf(enabled)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public String getExtensionProperty(String provider, String extension, String key, Constants.MediaSourceType sourceType) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeGetExtensionProperty(j11, provider, extension, key, Constants.MediaSourceType.getValue(sourceType));
                    }
                    try {
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public boolean isTextureEncodeSupported() {
        if (DeviceUtils.getRecommendedEncoderType() == 0) {
            return true;
        }
        return false;
    }

    @CalledByNative
    public void onEventEx(String channelId, int uid, String userId, int eventId, byte[] evt) {
        ArrayList<IAgoraEventHandler> arrayList;
        if (!TextUtils.isEmpty(userId)) {
            arrayList = this.mRtcExHandlerMap.get(Pair.create(channelId, userId));
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = this.mRtcExHandlerMap.get(Pair.create(channelId, Integer.valueOf(uid)));
        }
        if (arrayList != null) {
            Iterator<IAgoraEventHandler> it = arrayList.iterator();
            while (it.hasNext()) {
                handleEvent(eventId, evt, it.next());
            }
        } else {
            Log.e(TAG, "onEventEx: can't find exhandler for channelId=" + channelId + " uid=" + uid);
        }
    }

    @Override // io.agora.rtc2.RtcEngine, io.agora.rtc2.IAudioEffectManager
    public int playEffect(int soundId, String filePath, int loopCount, double pitch, double pan, double gain, boolean publish, int startPos) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 == 0) {
                    return -7;
                }
                return nativePlayEffectWithFilePath(j11, soundId, filePath, loopCount, pitch, pan, gain, publish, startPos);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushExternalAudioFrame(byte[] data, long timestamp) {
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return pushExternalAudioFrame(byteBufferAllocateDirect, timestamp, 0);
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int pushExternalEncodedVideoFrameEx(ByteBuffer data, EncodedVideoFrameInfo frameInfo, int videoTrackId) throws Throwable {
        Throwable th2;
        if (data.isDirect()) {
            if (this.mIsDestroying.get()) {
                return -8;
            }
            synchronized (this) {
                try {
                    try {
                        long j11 = this.mNativeHandle;
                        if (j11 == 0) {
                            try {
                                return -7;
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        return nativePushExternalEncodedVideoFrame(j11, data, frameInfo, videoTrackId);
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    throw th2;
                }
            }
        }
        throw new IllegalArgumentException("data must be direct buffer!");
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setExtensionProperty(String provider, String extension, String key, String value, Constants.MediaSourceType sourceType) throws Throwable {
        Throwable th2;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    long j11 = this.mNativeHandle;
                    if (j11 != 0) {
                        return nativeSetExtensionProperty(j11, provider, extension, key, value, Constants.MediaSourceType.getValue(sourceType));
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setHighQualityAudioParameters(boolean fullband, boolean stereo, boolean fullBitrate) {
        return setParameterObject("che.audio.codec.hq", formatString("{\"fullband\":%b,\"stereo\":%b,\"fullBitrate\":%b}", Boolean.valueOf(fullband), Boolean.valueOf(stereo), Boolean.valueOf(fullBitrate)));
    }

    @Override // io.agora.rtc2.RtcEngine
    public int setVideoQualityParameters(boolean preferFrameRateOverImageQuality) {
        return setParameters(String.format("{\"rtc.video.prefer_frame_rate\":%b,\"che.video.prefer_frame_rate\":%b}", Boolean.valueOf(preferFrameRateOverImageQuality), Boolean.valueOf(preferFrameRateOverImageQuality)));
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int startChannelMediaRelayEx(ChannelMediaRelayConfiguration channelMediaRelayConfiguration, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (!checkRelayConfiguration(channelMediaRelayConfiguration)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    Map<String, ChannelMediaInfo> destChannelMediaInfos = channelMediaRelayConfiguration.getDestChannelMediaInfos();
                    ChannelMediaInfo[] channelMediaInfoArr = new ChannelMediaInfo[destChannelMediaInfos.size()];
                    destChannelMediaInfos.values().toArray(channelMediaInfoArr);
                    return nativeStartChannelMediaRelay(this.mNativeHandle, channelMediaRelayConfiguration.getSrcChannelMediaInfo(), channelMediaInfoArr, getChannelId(connection), getUserId(connection));
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startEchoTest(EchoTestConfiguration config) throws Throwable {
        Throwable th2;
        Context context;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle != 0 && (context = this.mContext.get()) != null) {
                        doMonitorSystemEvent(context);
                        return nativeStartEchoTestWithConfig(this.mNativeHandle, config.view, config.enableAudio, config.enableVideo, config.token, config.channelId);
                    }
                    try {
                        return -7;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int startRhythmPlayer(String sound1, String sound2, AgoraRhythmPlayerConfig config) throws Throwable {
        Throwable th2;
        if (!TextUtils.isEmpty(sound1) && !TextUtils.isEmpty(sound2) && config != null) {
            if (this.mIsDestroying.get()) {
                return -8;
            }
            synchronized (this) {
                try {
                    try {
                        long j11 = this.mNativeHandle;
                        if (j11 == 0) {
                            try {
                                return -7;
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        return nativeStartRhythmPlayer(j11, sound1, sound2, config);
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    throw th2;
                }
            }
        }
        return -2;
    }

    @Override // io.agora.rtc2.RtcEngineEx
    public int updateChannelMediaRelayEx(ChannelMediaRelayConfiguration channelMediaRelayConfiguration, RtcConnection connection) throws Throwable {
        Throwable th2;
        if (!checkRelayConfiguration(channelMediaRelayConfiguration)) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this) {
            try {
                try {
                    if (this.mNativeHandle == 0) {
                        try {
                            return -7;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    Map<String, ChannelMediaInfo> destChannelMediaInfos = channelMediaRelayConfiguration.getDestChannelMediaInfos();
                    ChannelMediaInfo[] channelMediaInfoArr = new ChannelMediaInfo[destChannelMediaInfos.size()];
                    destChannelMediaInfos.values().toArray(channelMediaInfoArr);
                    return nativeUpdateChannelMediaRelay(this.mNativeHandle, channelMediaRelayConfiguration.getSrcChannelMediaInfo(), channelMediaInfoArr, getChannelId(connection), getUserId(connection));
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.RtcEngine
    public int pushExternalAudioFrame(byte[] data, long timestamp, int sampleRate, int channels, Constants.BytesPerSample bytesPerSample, int trackId) {
        if (this.mIsDestroying.get()) {
            return -8;
        }
        if (this.mNativeHandle == 0) {
            return -7;
        }
        if (data == null) {
            return -2;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(data.length);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocateDirect.put(data, 0, data.length);
        byteBufferAllocateDirect.flip();
        return nativePushExternalAudioFrameRawData(this.mNativeHandle, byteBufferAllocateDirect, timestamp, sampleRate, Constants.BytesPerSample.getValue(bytesPerSample), channels, trackId);
    }

    @Override // io.agora.rtc2.RtcEngine
    public IAudioEffectManager getAudioEffectManager() {
        return this;
    }

    @Override // io.agora.rtc2.RtcEngine
    @Deprecated
    public void setPreferHeadset(boolean enabled) {
    }

    @CalledByNative
    private void onLogEvent(int level, String message) {
    }
}
