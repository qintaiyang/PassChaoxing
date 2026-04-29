package com.rongkecloud.multiVoice;

import com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack;
import java.util.List;
import java.util.Map;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RKCloudMeetingManager {
    public abstract void dial(String str, RKCloudMeetingRole rKCloudMeetingRole, RKCloudMeetingType rKCloudMeetingType, RKCloudVMRslType rKCloudVMRslType, RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack);

    public abstract Map<String, RKCloudMeetingUserBean> getAttendeeInfos();

    public abstract RKCloudMeetingInfo getMeetingInfo();

    public abstract SurfaceViewRenderer getRemoteRenderer();

    public abstract List<RKCloudMeetingUserBean> getTalkingList();

    public abstract void hangup();

    public abstract void kickOut(String str, String str2, boolean z11);

    public abstract void lookVideo(String str, String str2, boolean z11);

    public abstract void meetingClose(String str);

    public abstract void meetingMute(String str, boolean z11);

    public abstract void mute(String str, boolean z11, RKCloudMeetingMuteType rKCloudMeetingMuteType, String str2);

    public abstract void muteLocal(boolean z11, RKCloudMeetingMuteType rKCloudMeetingMuteType);

    public abstract int setCamera(RKMeetingCameraDevice rKMeetingCameraDevice);

    public abstract void setVideoQuality(RKVMVideoQuality rKVMVideoQuality);
}
