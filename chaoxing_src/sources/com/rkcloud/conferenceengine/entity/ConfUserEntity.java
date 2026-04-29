package com.rkcloud.conferenceengine.entity;

import androidx.window.embedding.C2556a;
import com.rkcloud.conferenceengine.constants.RKConfConstants;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ConfUserEntity {
    private RKConfConstants.AudioState audioState;
    private String ext;

    /* renamed from: os */
    private final RKConfConstants.OsType f113513os;
    private boolean publishAudio;
    private boolean publishShare;
    private boolean publishVideo;
    private RKConfConstants.ShareState shareState;
    private final String userId;
    private final String userName;
    private RKConfConstants.VideoState videoState;

    public ConfUserEntity(String userId, String userName, String str, boolean z11, boolean z12, boolean z13, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.OsType osType) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        this.userId = userId;
        this.userName = userName;
        this.ext = str;
        this.publishAudio = z11;
        this.publishVideo = z12;
        this.publishShare = z13;
        this.audioState = audioState;
        this.videoState = videoState;
        this.shareState = shareState;
        this.f113513os = osType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfUserEntity)) {
            return false;
        }
        ConfUserEntity confUserEntity = (ConfUserEntity) obj;
        return C35645f0.m144267g(this.userId, confUserEntity.userId) && C35645f0.m144267g(this.userName, confUserEntity.userName) && C35645f0.m144267g(this.ext, confUserEntity.ext) && this.publishAudio == confUserEntity.publishAudio && this.publishVideo == confUserEntity.publishVideo && this.publishShare == confUserEntity.publishShare && this.audioState == confUserEntity.audioState && this.videoState == confUserEntity.videoState && this.shareState == confUserEntity.shareState && this.f113513os == confUserEntity.f113513os;
    }

    public static /* synthetic */ ConfUserEntity copy$default(ConfUserEntity confUserEntity, String str, String str2, String str3, boolean z11, boolean z12, boolean z13, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.OsType osType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = confUserEntity.userId;
        }
        if ((i11 & 2) != 0) {
            str2 = confUserEntity.userName;
        }
        if ((i11 & 4) != 0) {
            str3 = confUserEntity.ext;
        }
        if ((i11 & 8) != 0) {
            z11 = confUserEntity.publishAudio;
        }
        if ((i11 & 16) != 0) {
            z12 = confUserEntity.publishVideo;
        }
        if ((i11 & 32) != 0) {
            z13 = confUserEntity.publishShare;
        }
        if ((i11 & 64) != 0) {
            audioState = confUserEntity.audioState;
        }
        if ((i11 & 128) != 0) {
            videoState = confUserEntity.videoState;
        }
        if ((i11 & 256) != 0) {
            shareState = confUserEntity.shareState;
        }
        if ((i11 & 512) != 0) {
            osType = confUserEntity.f113513os;
        }
        RKConfConstants.ShareState shareState2 = shareState;
        RKConfConstants.OsType osType2 = osType;
        RKConfConstants.AudioState audioState2 = audioState;
        RKConfConstants.VideoState videoState2 = videoState;
        boolean z14 = z12;
        boolean z15 = z13;
        return confUserEntity.copy(str, str2, str3, z11, z14, z15, audioState2, videoState2, shareState2, osType2);
    }

    public final String component1() {
        return this.userId;
    }

    public final RKConfConstants.OsType component10() {
        return this.f113513os;
    }

    public final String component2() {
        return this.userName;
    }

    public final String component3$RKCloudConferenceEngine_release() {
        return this.ext;
    }

    public final boolean component4$RKCloudConferenceEngine_release() {
        return this.publishAudio;
    }

    public final boolean component5$RKCloudConferenceEngine_release() {
        return this.publishVideo;
    }

    public final boolean component6$RKCloudConferenceEngine_release() {
        return this.publishShare;
    }

    public final RKConfConstants.AudioState component7$RKCloudConferenceEngine_release() {
        return this.audioState;
    }

    public final RKConfConstants.VideoState component8$RKCloudConferenceEngine_release() {
        return this.videoState;
    }

    public final RKConfConstants.ShareState component9$RKCloudConferenceEngine_release() {
        return this.shareState;
    }

    public final RKConfConstants.AudioState getAudioState() {
        return this.audioState;
    }

    public final RKConfConstants.AudioState getAudioState$RKCloudConferenceEngine_release() {
        return this.audioState;
    }

    public final String getExt() {
        return this.ext;
    }

    public final String getExt$RKCloudConferenceEngine_release() {
        return this.ext;
    }

    public final RKConfConstants.OsType getOs() {
        return this.f113513os;
    }

    public final boolean getPublishAudio$RKCloudConferenceEngine_release() {
        return this.publishAudio;
    }

    public final boolean getPublishShare$RKCloudConferenceEngine_release() {
        return this.publishShare;
    }

    public final boolean getPublishVideo$RKCloudConferenceEngine_release() {
        return this.publishVideo;
    }

    public final RKConfConstants.ShareState getShareState() {
        return this.shareState;
    }

    public final RKConfConstants.ShareState getShareState$RKCloudConferenceEngine_release() {
        return this.shareState;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final RKConfConstants.VideoState getVideoState() {
        return this.videoState;
    }

    public final RKConfConstants.VideoState getVideoState$RKCloudConferenceEngine_release() {
        return this.videoState;
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.userName.hashCode()) * 31;
        String str = this.ext;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + C2556a.m2314a(this.publishAudio)) * 31) + C2556a.m2314a(this.publishVideo)) * 31) + C2556a.m2314a(this.publishShare)) * 31;
        RKConfConstants.AudioState audioState = this.audioState;
        int iHashCode3 = (iHashCode2 + (audioState == null ? 0 : audioState.hashCode())) * 31;
        RKConfConstants.VideoState videoState = this.videoState;
        int iHashCode4 = (iHashCode3 + (videoState == null ? 0 : videoState.hashCode())) * 31;
        RKConfConstants.ShareState shareState = this.shareState;
        int iHashCode5 = (iHashCode4 + (shareState == null ? 0 : shareState.hashCode())) * 31;
        RKConfConstants.OsType osType = this.f113513os;
        return iHashCode5 + (osType != null ? osType.hashCode() : 0);
    }

    public final boolean isEnablePublishAudio() {
        return this.publishAudio;
    }

    public final boolean isEnablePublishShare() {
        return this.publishShare;
    }

    public final boolean isEnablePublishVideo() {
        return this.publishVideo;
    }

    public final void setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState audioState) {
        this.audioState = audioState;
    }

    public final void setExt$RKCloudConferenceEngine_release(String str) {
        this.ext = str;
    }

    public final void setPublishAudio$RKCloudConferenceEngine_release(boolean z11) {
        this.publishAudio = z11;
    }

    public final void setPublishShare$RKCloudConferenceEngine_release(boolean z11) {
        this.publishShare = z11;
    }

    public final void setPublishVideo$RKCloudConferenceEngine_release(boolean z11) {
        this.publishVideo = z11;
    }

    public final void setShareState$RKCloudConferenceEngine_release(RKConfConstants.ShareState shareState) {
        this.shareState = shareState;
    }

    public final void setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState videoState) {
        this.videoState = videoState;
    }

    public String toString() {
        return "ConfUserEntity(userId=" + this.userId + ", userName=" + this.userName + ", ext=" + this.ext + ", publishAudio=" + this.publishAudio + ", publishVideo=" + this.publishVideo + ", publishShare=" + this.publishShare + ", audioState=" + this.audioState + ", videoState=" + this.videoState + ", shareState=" + this.shareState + ", os=" + this.f113513os + ")";
    }

    public final ConfUserEntity copy(String userId, String userName, String str, boolean z11, boolean z12, boolean z13, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.OsType osType) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(userName, "userName");
        return new ConfUserEntity(userId, userName, str, z11, z12, z13, audioState, videoState, shareState, osType);
    }

    public /* synthetic */ ConfUserEntity(String str, String str2, String str3, boolean z11, boolean z12, boolean z13, RKConfConstants.AudioState audioState, RKConfConstants.VideoState videoState, RKConfConstants.ShareState shareState, RKConfConstants.OsType osType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? false : z13, (i11 & 64) != 0 ? RKConfConstants.AudioState.MUTE : audioState, (i11 & 128) != 0 ? RKConfConstants.VideoState.CLOSE : videoState, (i11 & 256) != 0 ? RKConfConstants.ShareState.CLOSE : shareState, (i11 & 512) != 0 ? null : osType);
    }
}
