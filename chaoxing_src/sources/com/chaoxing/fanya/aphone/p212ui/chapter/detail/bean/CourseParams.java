package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseParams implements Parcelable {
    public static final Parcelable.Creator<CourseParams> CREATOR = new C6954a();
    private int app;
    private String courseId;
    private String courseName;
    private String fid;
    private int mirror;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.CourseParams$a */
    public class C6954a implements Parcelable.Creator<CourseParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseParams createFromParcel(Parcel source) {
            return new CourseParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseParams[] newArray(int size) {
            return new CourseParams[size];
        }
    }

    public CourseParams(String fid) {
        this.fid = fid;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getApp() {
        return this.app;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getFid() {
        return this.fid;
    }

    public int getMirror() {
        return this.mirror;
    }

    public void setApp(int app) {
        this.app = app;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setMirror(int mirror) {
        this.mirror = mirror;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseId);
        dest.writeString(this.courseName);
        dest.writeInt(this.mirror);
        dest.writeString(this.fid);
        dest.writeInt(this.app);
    }

    public CourseParams() {
    }

    public CourseParams(Parcel in2) {
        this.courseId = in2.readString();
        this.courseName = in2.readString();
        this.mirror = in2.readInt();
        this.fid = in2.readString();
        this.app = in2.readInt();
    }
}
