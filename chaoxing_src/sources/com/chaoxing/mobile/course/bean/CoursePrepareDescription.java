package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CoursePrepareDescription implements Parcelable {
    public static final Parcelable.Creator<CoursePrepareDescription> CREATOR = new C11526a();
    private int catalogId;
    private int courseId;
    private String courseName;
    private String imageUrl;
    private String teacherFactor;
    private int useTimes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CoursePrepareDescription$a */
    public class C11526a implements Parcelable.Creator<CoursePrepareDescription> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoursePrepareDescription createFromParcel(Parcel source) {
            return new CoursePrepareDescription(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CoursePrepareDescription[] newArray(int size) {
            return new CoursePrepareDescription[size];
        }
    }

    public CoursePrepareDescription() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CoursePrepareDescription(Parcel in2) {
        this.courseName = in2.readString();
        this.catalogId = in2.readInt();
        this.imageUrl = in2.readString();
        this.teacherFactor = in2.readString();
        this.courseId = in2.readInt();
        this.useTimes = in2.readInt();
    }

    public int getCatalogId() {
        return this.catalogId;
    }

    public int getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getTeacherFactor() {
        return this.teacherFactor;
    }

    public int getUseTimes() {
        return this.useTimes;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setTeacherFactor(String teacherFactor) {
        this.teacherFactor = teacherFactor;
    }

    public void setUseTimes(int useTimes) {
        this.useTimes = useTimes;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseName);
        dest.writeInt(this.catalogId);
        dest.writeString(this.imageUrl);
        dest.writeString(this.teacherFactor);
        dest.writeInt(this.courseId);
        dest.writeInt(this.useTimes);
    }
}
