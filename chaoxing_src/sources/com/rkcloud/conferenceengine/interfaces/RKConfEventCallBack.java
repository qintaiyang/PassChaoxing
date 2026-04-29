package com.rkcloud.conferenceengine.interfaces;

import a10.C0054c;
import com.rkcloud.conferenceengine.constants.RKConfConstants;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.RKCloudConferenceEngineRTCStats;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.entity.RKConferenceEngineQualityType;
import com.rkcloud.conferenceengine.entity.RtcConnection;
import com.rkcloud.conferenceengine.translate.DataChannelState;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.StateReason;
import com.rkcloud.data.VideoType;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKConfEventCallBack {
    void onAudioRouteChanged(RtcConnection rtcConnection, AudioSpeakModel audioSpeakModel);

    void onAudioStateChanged(RtcConnection rtcConnection, String str, RKConferenceEngineAudioState rKConferenceEngineAudioState);

    void onCustomMessage(RtcConnection rtcConnection, String str, String str2, String str3);

    void onDataChannelStateChanged(RtcConnection rtcConnection, DataChannelState dataChannelState, String str);

    void onDataMessageReceived(RtcConnection rtcConnection, String str);

    void onNetworkQuality(RtcConnection rtcConnection, String str, RKConferenceEngineQualityType rKConferenceEngineQualityType, RKConferenceEngineQualityType rKConferenceEngineQualityType2);

    void onRepeatLogin(RtcConnection rtcConnection);

    void onReportAudioVolumeIndicationOfSpeakers(RtcConnection rtcConnection, List<C0054c> list);

    void onRoomError(RtcConnection rtcConnection, RKConfErrorCode rKConfErrorCode, String str);

    void onRoomMemberStateChange(RtcConnection rtcConnection, String str, RKConfConstants.UserState userState);

    void onRoomStateChange(RtcConnection rtcConnection, RKConfConstants.RoomState roomState);

    void onRtcStats(RtcConnection rtcConnection, RKCloudConferenceEngineRTCStats rKCloudConferenceEngineRTCStats);

    void onSnapshotTaken(RtcConnection rtcConnection, String str, RKConfVideoSourceType rKConfVideoSourceType, String str2, int i11, int i12, int i13);

    void onVideoSizeChanged(RtcConnection rtcConnection, String str, RKConfVideoSourceType rKConfVideoSourceType, int i11, int i12, int i13);

    void onVideoStateChanged(RtcConnection rtcConnection, String str, VideoType videoType, RKConferenceEngineVideoState rKConferenceEngineVideoState, StateReason stateReason);
}
