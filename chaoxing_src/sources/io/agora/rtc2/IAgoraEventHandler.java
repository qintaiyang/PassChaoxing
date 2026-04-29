package io.agora.rtc2;

import android.graphics.Rect;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IAgoraEventHandler {
    @Deprecated
    void onApiCallExecuted(int error, String api, String result);

    void onAudioEffectFinished(int soundId);

    void onAudioMetadataReceived(int uid, byte[] data);

    void onAudioMixingFinished();

    void onAudioMixingPositionChanged(long position);

    void onAudioMixingStateChanged(int state, int reasonCode);

    void onAudioPublishStateChanged(String channel, int oldState, int newState, int elapseSinceLastState);

    void onAudioRouteChanged(int routing);

    void onAudioSubscribeStateChanged(String channel, int uid, int oldState, int newState, int elapseSinceLastState);

    void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] speakers, int totalVolume);

    void onCameraExposureAreaChanged(Rect rect);

    void onCameraFocusAreaChanged(Rect rect);

    void onCameraReady();

    void onChannelMediaRelayEvent(int code);

    void onChannelMediaRelayStateChanged(int state, int code);

    void onClientRoleChangeFailed(int reason, int currentRole);

    void onClientRoleChanged(int oldRole, int newRole, ClientRoleOptions newRoleOptions);

    void onConnectionBanned();

    void onConnectionInterrupted();

    void onConnectionLost();

    void onConnectionStateChanged(int state, int reason);

    void onContentInspectResult(int result);

    void onDownlinkNetworkInfoUpdated(IRtcEngineEventHandler.DownlinkNetworkInfo info);

    void onEncryptionError(int errorType);

    void onError(int err);

    void onFacePositionChanged(int imageWidth, int imageHeight, IRtcEngineEventHandler.AgoraFacePositionInfo[] faceRectArr);

    void onFirstLocalAudioFramePublished(int elapsed);

    void onFirstLocalVideoFrame(Constants.VideoSourceType source, int width, int height, int elapsed);

    void onFirstLocalVideoFramePublished(Constants.VideoSourceType source, int elapsed);

    void onFirstRemoteAudioDecoded(int uid, int elapsed);

    void onFirstRemoteAudioFrame(int uid, int elapsed);

    void onIntraRequestReceived();

    void onLastmileProbeResult(IRtcEngineEventHandler.LastmileProbeResult result);

    void onLastmileQuality(int quality);

    void onLeaveChannel(IRtcEngineEventHandler.RtcStats stats);

    void onLicenseValidationFailure(int error);

    void onLocalAudioStats(IRtcEngineEventHandler.LocalAudioStats stats);

    void onLocalPublishFallbackToAudioOnly(boolean isFallbackOrRecover);

    void onLocalUserRegistered(int uid, String userAccount);

    @Deprecated
    void onLocalVideoStat(int sentBitrate, int sentFrameRate);

    void onLocalVideoStats(Constants.VideoSourceType source, IRtcEngineEventHandler.LocalVideoStats stats);

    void onMediaEngineLoadSuccess();

    void onMediaEngineStartCallSuccess();

    void onNetworkTypeChanged(int type);

    void onPermissionError(int permission);

    void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats stats);

    void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats stats);

    void onRequestToken();

    void onRtcStats(IRtcEngineEventHandler.RtcStats stats);

    void onRtmpStreamingEvent(String url, int event);

    void onRtmpStreamingStateChanged(String url, int state, int errCode);

    void onSnapshotTaken(int uid, String filePath, int width, int height, int errCode);

    void onTokenPrivilegeWillExpire(String token);

    void onTranscodingUpdated();

    void onUplinkNetworkInfoUpdated(IRtcEngineEventHandler.UplinkNetworkInfo info);

    void onUploadLogResult(String requestId, boolean success, int reason);

    void onUserInfoUpdated(int uid, UserInfo info);

    void onUserStateChanged(int uid, int state);

    void onVideoPublishStateChanged(Constants.VideoSourceType source, String channel, int oldState, int newState, int elapseSinceLastState);

    void onVideoRenderingTracingResult(int uid, Constants.MEDIA_TRACE_EVENT currentEvent, IRtcEngineEventHandler.VideoRenderingTracingInfo tracingInfo);

    void onVideoStopped();

    void onVideoSubscribeStateChanged(String channel, int uid, int oldState, int newState, int elapseSinceLastState);

    void onWarning(int warn);

    void onWlAccMessage(int reason, int action, String wlAccMsg);

    void onWlAccStats(IRtcEngineEventHandler.WlAccStats currentStats, IRtcEngineEventHandler.WlAccStats averageStats);
}
