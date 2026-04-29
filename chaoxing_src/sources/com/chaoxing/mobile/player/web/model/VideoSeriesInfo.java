package com.chaoxing.mobile.player.web.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoSeriesInfo implements Parcelable {
    public static final Parcelable.Creator<VideoSeriesInfo> CREATOR = new C20704a();
    private boolean canDownLoad;
    private int moduleId;
    private int playPosition;
    private String seriesid;
    private String speaker;
    private String speakerInstructors;
    private String speakerPosition;
    private String summary;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.model.VideoSeriesInfo$a */
    public class C20704a implements Parcelable.Creator<VideoSeriesInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoSeriesInfo createFromParcel(Parcel in2) {
            return new VideoSeriesInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoSeriesInfo[] newArray(int size) {
            return new VideoSeriesInfo[size];
        }
    }

    public VideoSeriesInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoSeriesInfo(Parcel in2) {
        this.title = in2.readString();
        this.seriesid = in2.readString();
        this.canDownLoad = in2.readByte() != 0;
        this.playPosition = in2.readInt();
        this.summary = in2.readString();
        this.speaker = in2.readString();
        this.speakerPosition = in2.readString();
        this.speakerInstructors = in2.readString();
        this.moduleId = in2.readInt();
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public int getPlayPosition() {
        return this.playPosition;
    }

    public String getSeriesid() {
        return this.seriesid;
    }

    public String getSpeaker() {
        return this.speaker;
    }

    public String getSpeakerInstructors() {
        return this.speakerInstructors;
    }

    public String getSpeakerPosition() {
        return this.speakerPosition;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isCanDownLoad() {
        return this.canDownLoad;
    }

    public void setCanDownLoad(boolean canDownLoad) {
        this.canDownLoad = canDownLoad;
    }

    public void setModuleId(int moduleId) {
        this.moduleId = moduleId;
    }

    public void setPlayPosition(int playPosition) {
        this.playPosition = playPosition;
    }

    public void setSeriesid(String seriesid) {
        this.seriesid = seriesid;
    }

    public void setSpeaker(String speaker) {
        this.speaker = speaker;
    }

    public void setSpeakerInstructors(String speakerInstructors) {
        this.speakerInstructors = speakerInstructors;
    }

    public void setSpeakerPosition(String speakerPosition) {
        this.speakerPosition = speakerPosition;
    }

    public void setSummary(String introduction) {
        this.summary = introduction;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.seriesid);
        parcel.writeByte(this.canDownLoad ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.playPosition);
        parcel.writeString(this.summary);
        parcel.writeString(this.speaker);
        parcel.writeString(this.speakerPosition);
        parcel.writeString(this.speakerInstructors);
        parcel.writeInt(this.moduleId);
    }
}
