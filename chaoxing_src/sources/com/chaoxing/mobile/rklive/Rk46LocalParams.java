package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Rk46LocalParams implements Parcelable {
    public static final Parcelable.Creator<Rk46LocalParams> CREATOR = new C21618a();
    private String chapterId;
    private String courseId;
    private String courseName;
    private String filePath;
    private String subRoomId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LocalParams$a */
    public class C21618a implements Parcelable.Creator<Rk46LocalParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rk46LocalParams createFromParcel(Parcel source) {
            return new Rk46LocalParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Rk46LocalParams[] newArray(int size) {
            return new Rk46LocalParams[size];
        }
    }

    public Rk46LocalParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Rk46LocalParams(Parcel in2) {
        this.courseId = in2.readString();
        this.chapterId = in2.readString();
        this.courseName = in2.readString();
        this.filePath = in2.readString();
        this.subRoomId = in2.readString();
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getSubRoomId() {
        return this.subRoomId;
    }

    public String getTag() {
        return this.courseId + "_" + this.chapterId;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setSubRoomId(String subRoomId) {
        this.subRoomId = subRoomId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseId);
        dest.writeString(this.chapterId);
        dest.writeString(this.courseName);
        dest.writeString(this.filePath);
        dest.writeString(this.subRoomId);
    }
}
