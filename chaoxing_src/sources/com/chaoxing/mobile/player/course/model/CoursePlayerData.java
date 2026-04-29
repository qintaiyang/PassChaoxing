package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CoursePlayerData implements Parcelable {
    public static final Parcelable.Creator<CoursePlayerData> CREATOR = new C20563a();
    private String comeFrom;
    private String videoJson;
    private String videoTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.CoursePlayerData$a */
    public class C20563a implements Parcelable.Creator<CoursePlayerData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoursePlayerData createFromParcel(Parcel in2) {
            return new CoursePlayerData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CoursePlayerData[] newArray(int size) {
            return new CoursePlayerData[size];
        }
    }

    public CoursePlayerData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CoursePlayerData(Parcel in2) {
        this.videoJson = in2.readString();
        this.videoTitle = in2.readString();
        this.comeFrom = in2.readString();
    }

    public String getComeFrom() {
        return this.comeFrom;
    }

    public String getVideoJson() {
        return this.videoJson;
    }

    public String getVideoTitle() {
        return this.videoTitle;
    }

    public void setComeFrom(String comeFrom) {
        this.comeFrom = comeFrom;
    }

    public void setVideoJson(String videoJson) {
        this.videoJson = videoJson;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.videoJson);
        dest.writeString(this.videoTitle);
        dest.writeString(this.comeFrom);
    }
}
