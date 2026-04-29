package com.chaoxing.mobile.conferencesw;

import android.text.TextUtils;
import android.util.SparseLongArray;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import ie.C33960f;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserStatusData implements Serializable {
    public static final int AUDIO_MUTED = 2;
    public static final int DEFAULT_STATUS = 0;
    public static final int DESK_SHARE = 4;
    public static final int DESK_SHARE_PAUSE = 16;
    public static final int PHONE_CALLING = 8;
    public static final String TAG = "UserStatusData";
    public static final int VIDEO_MUTED = 1;
    private IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo;
    private boolean enableSubscriberAudio;
    private boolean enableSubscriberShare;
    private boolean enableSubscriberVideo;
    private int height;
    public boolean isActiveSpeaker;
    private boolean isVideoStatusChanged;
    private long joinTime;
    private LessonMember lessonMember;
    private MutableLiveData<UserStatusData> liveDataStatus;
    private MutableLiveData<UserStatusData> liveDataStatusScreen;
    private String mPuid;
    private Integer mStatus;
    private SparseLongArray mStatusChangeTime;
    public int mUid;
    private IRtcEngineEventHandler.RemoteVideoStats mVideoStats;
    public ViewGroup mView;
    private MeetRole role;
    public int screenShown;
    private String sharePauseTip;
    private long videoStopTime;
    private int width;

    public UserStatusData() {
        this.liveDataStatus = new MutableLiveData<>();
        this.liveDataStatusScreen = new MutableLiveData<>();
        this.mUid = -1;
        this.mStatus = 3;
        this.mStatusChangeTime = new SparseLongArray();
        this.joinTime = System.currentTimeMillis();
        this.videoStopTime = 0L;
        this.isVideoStatusChanged = false;
        this.screenShown = 0;
        this.width = -1;
        this.height = -1;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        return o11 != null && getClass() == o11.getClass() && this.mUid == ((UserStatusData) o11).mUid;
    }

    private void onStatusChange(int i11, boolean z11) {
        this.mStatusChangeTime.put((i11 << 1) & (z11 ? 1 : 0), System.currentTimeMillis());
        if (getUid() == C11350s1.m43545A().f38513i) {
            C6335d.m22919d().m23008u().mo22909i(TAG, "onStatusChange = " + this.mStatus);
        }
    }

    public boolean containStatus(int status) {
        return (this.mStatus.intValue() & status) == status;
    }

    public IRtcEngineEventHandler.AudioVolumeInfo getAudioVolumeInfo() {
        return this.audioVolumeInfo;
    }

    public int getHeight() {
        return this.height;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public LessonMember getLessonMember() {
        return this.lessonMember;
    }

    public LiveData<UserStatusData> getLiveDataStatus() {
        this.liveDataStatus.postValue(this);
        return this.liveDataStatus;
    }

    public String getPuid() {
        return this.mPuid;
    }

    public MeetRole getRole() {
        if (this.role == null) {
            this.role = C11350s1.m43546C(this.mUid);
        }
        return this.role;
    }

    public LiveData<UserStatusData> getScreenLiveDataStatus() {
        return this.liveDataStatusScreen;
    }

    public int getScreenShown() {
        return this.screenShown;
    }

    public String getSharePauseTip() {
        return TextUtils.isEmpty(this.sharePauseTip) ? "对方已暂停屏幕共享" : this.sharePauseTip;
    }

    public long getStatusChangeTime(int i11, boolean z11) {
        return this.mStatusChangeTime.get((i11 << 1) & (z11 ? 1 : 0));
    }

    public int getUid() {
        return this.mUid;
    }

    public IRtcEngineEventHandler.RemoteVideoStats getVideoStats() {
        return this.mVideoStats;
    }

    public long getVideoStopTime() {
        return this.videoStopTime;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mUid));
    }

    public boolean isActiveSpeaker() {
        return this.isActiveSpeaker;
    }

    public boolean isEnableSubscriberVideo() {
        return this.enableSubscriberVideo;
    }

    public boolean isVideoStatusChanged() {
        return this.isVideoStatusChanged;
    }

    public void setActiveSpeaker(boolean activeSpeaker) {
        this.isActiveSpeaker = activeSpeaker;
    }

    public void setAudioVolumeInfo(IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo) {
        if (this.audioVolumeInfo != audioVolumeInfo) {
            this.audioVolumeInfo = audioVolumeInfo;
            this.liveDataStatus.postValue(this);
        }
    }

    public void setEnableSubscriberVideo(boolean enableSubscriberVideo) {
        this.enableSubscriberVideo = enableSubscriberVideo;
    }

    public void setLessonMember(LessonMember lessonMember) {
        if (lessonMember != null) {
            if (this.mUid == -1) {
                this.mUid = Integer.parseInt(lessonMember.getPuid());
            }
            if (C33960f.m137129e(this.mPuid)) {
                this.mPuid = lessonMember.getPuid();
            }
        }
        this.lessonMember = lessonMember;
    }

    public void setPuid(String mPuid) {
        this.mPuid = mPuid;
    }

    public void setRole(MeetRole role) {
        if (this.role != role) {
            this.role = role;
            this.liveDataStatus.postValue(this);
        }
    }

    public void setScreenShown(int screenShown) {
        this.screenShown = screenShown;
    }

    public void setScreenSize(int width, int height) {
        this.width = width;
        this.height = height;
        this.liveDataStatusScreen.postValue(this);
    }

    public void setSharePauseTip(String tip) {
        this.sharePauseTip = tip;
    }

    public void setUid(int mUid) {
        this.mUid = mUid;
    }

    public void setVideoStats(IRtcEngineEventHandler.RemoteVideoStats mVideoStats) {
        this.mVideoStats = mVideoStats;
    }

    public void setVideoStatusChanged(boolean videoStatusChanged) {
        this.isVideoStatusChanged = videoStatusChanged;
    }

    public void setVideoStopTime(long videoStopTime) {
        this.videoStopTime = videoStopTime;
    }

    public String toString() {
        return "UserStatusData{mUid=" + (this.mUid & 4294967295L) + ", mView=" + this.mView + ", mStatus=" + this.mStatus + '}';
    }

    public boolean appendStatus(int status) {
        if (containStatus(status)) {
            return false;
        }
        if (status == 1) {
            this.videoStopTime = System.currentTimeMillis();
            this.isVideoStatusChanged = true;
        }
        this.mStatus = Integer.valueOf(this.mStatus.intValue() | status);
        onStatusChange(status, true);
        this.liveDataStatus.postValue(this);
        return true;
    }

    public boolean removeStatus(int status) {
        if (!containStatus(status)) {
            return false;
        }
        if (status == 1) {
            this.isVideoStatusChanged = true;
        }
        this.mStatus = Integer.valueOf(this.mStatus.intValue() & (~status));
        onStatusChange(status, false);
        this.liveDataStatus.postValue(this);
        return true;
    }

    public UserStatusData(int uid, ViewGroup view) {
        this.liveDataStatus = new MutableLiveData<>();
        this.liveDataStatusScreen = new MutableLiveData<>();
        this.mUid = -1;
        this.mStatus = 3;
        this.mStatusChangeTime = new SparseLongArray();
        this.joinTime = System.currentTimeMillis();
        this.videoStopTime = 0L;
        this.isVideoStatusChanged = false;
        this.screenShown = 0;
        this.width = -1;
        this.height = -1;
        this.mUid = uid;
        this.mView = view;
    }
}
