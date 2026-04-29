package com.chaoxing.mobile.live.voicelive;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VoiceParams implements Parcelable {
    public static final Parcelable.Creator<VoiceParams> CREATOR = new C16717a();
    public static final String START_VOICE_LIVE = "1";
    public static final String STOP_VOICE_LIVE = "0";
    public static final int VOICE_PLAY_TYPE = 2;
    public static final int VOICE_REPLAY_TYPE = 3;
    public static final int VOICE_STREAM_TYPE = 1;
    private int audioLiveType;
    private String funConfig;
    private int hasUnfinishedClassroomLive;
    private String liveId;
    private String mp4Url;
    private String playUrl;
    private String puid;
    private String pushUrl;
    private String status;
    private String streamName;
    private String vdoid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FunConfig implements Parcelable {
        public static final Parcelable.Creator<FunConfig> CREATOR = new C16716a();
        private String classId;
        private String courseId;
        private int funTag;
        private String iclassuid;
        private String synClassroomId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.voicelive.VoiceParams$FunConfig$a */
        public class C16716a implements Parcelable.Creator<FunConfig> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public FunConfig createFromParcel(Parcel source) {
                return new FunConfig(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public FunConfig[] newArray(int size) {
                return new FunConfig[size];
            }
        }

        public FunConfig() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FunConfig(Parcel in2) {
            this.funTag = in2.readInt();
            this.iclassuid = in2.readString();
            this.courseId = in2.readString();
            this.classId = in2.readString();
            this.synClassroomId = in2.readString();
        }

        public String getClassId() {
            return this.classId;
        }

        public String getCourseId() {
            return this.courseId;
        }

        public int getFunTag() {
            return this.funTag;
        }

        public String getIclassuid() {
            return this.iclassuid;
        }

        public String getSynClassroomId() {
            return this.synClassroomId;
        }

        public void setClassId(String classId) {
            this.classId = classId;
        }

        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }

        public void setFunTag(int funTag) {
            this.funTag = funTag;
        }

        public void setIclassuid(String iclassuid) {
            this.iclassuid = iclassuid;
        }

        public void setSynClassroomId(String synClassroomId) {
            this.synClassroomId = synClassroomId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.funTag);
            dest.writeString(this.iclassuid);
            dest.writeString(this.courseId);
            dest.writeString(this.classId);
            dest.writeString(this.synClassroomId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.VoiceParams$a */
    public class C16717a implements Parcelable.Creator<VoiceParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VoiceParams createFromParcel(Parcel source) {
            return new VoiceParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VoiceParams[] newArray(int size) {
            return new VoiceParams[size];
        }
    }

    public VoiceParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VoiceParams(Parcel in2) {
        this.funConfig = in2.readString();
        this.puid = in2.readString();
        this.liveId = in2.readString();
        this.pushUrl = in2.readString();
        this.status = in2.readString();
        this.streamName = in2.readString();
        this.vdoid = in2.readString();
        this.mp4Url = in2.readString();
        this.audioLiveType = in2.readInt();
        this.playUrl = in2.readString();
        this.hasUnfinishedClassroomLive = in2.readInt();
    }

    public int getAudioLiveType() {
        return this.audioLiveType;
    }

    public String getFunConfig() {
        return this.funConfig;
    }

    public FunConfig getFunConfigs() {
        if (C26117w.m106867s(this.funConfig)) {
            return null;
        }
        return (FunConfig) C41243d.m166798a().m107935r(this.funConfig, FunConfig.class);
    }

    public int getHasUnfinishedClassroomLive() {
        return this.hasUnfinishedClassroomLive;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public String getMp4Url() {
        return this.mp4Url;
    }

    public String getPlayUrl() {
        return this.playUrl;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getPushUrl() {
        return this.pushUrl;
    }

    public String getStatus() {
        return this.status;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getVdoid() {
        return this.vdoid;
    }

    public void setAudioLiveType(int audioLiveType) {
        this.audioLiveType = audioLiveType;
    }

    public void setFunConfig(String funConfig) {
        this.funConfig = funConfig;
    }

    public void setHasUnfinishedClassroomLive(int hasUnfinishedClassroomLive) {
        this.hasUnfinishedClassroomLive = hasUnfinishedClassroomLive;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setMp4Url(String mp4Url) {
        this.mp4Url = mp4Url;
    }

    public void setPlayUrl(String playUrl) {
        this.playUrl = playUrl;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setPushUrl(String pushUrl) {
        this.pushUrl = pushUrl;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setVdoid(String vdoid) {
        this.vdoid = vdoid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.funConfig);
        dest.writeString(this.puid);
        dest.writeString(this.liveId);
        dest.writeString(this.pushUrl);
        dest.writeString(this.status);
        dest.writeString(this.streamName);
        dest.writeString(this.vdoid);
        dest.writeString(this.mp4Url);
        dest.writeInt(this.audioLiveType);
        dest.writeString(this.playUrl);
        dest.writeInt(this.hasUnfinishedClassroomLive);
    }
}
