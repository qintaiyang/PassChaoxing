package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCourseCloneInfo implements Parcelable {
    public static final Parcelable.Creator<AttCourseCloneInfo> CREATOR = new C8309a();
    private CourseCloneJson cloneJson;
    private String courseDescription;
    private String courseId;
    private String courseLogo;
    private String courseName;
    private String courseTeacher;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttCourseCloneInfo$a */
    public class C8309a implements Parcelable.Creator<AttCourseCloneInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCourseCloneInfo createFromParcel(Parcel parcel) {
            return new AttCourseCloneInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCourseCloneInfo[] newArray(int i11) {
            return new AttCourseCloneInfo[i11];
        }
    }

    public AttCourseCloneInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCourseCloneInfo(Parcel parcel) {
        this.courseId = parcel.readString();
        this.courseLogo = parcel.readString();
        this.courseName = parcel.readString();
        this.courseTeacher = parcel.readString();
        this.courseDescription = parcel.readString();
        this.cloneJson = (CourseCloneJson) parcel.readParcelable(CourseCloneJson.class.getClassLoader());
    }

    public CourseCloneJson getCloneJson() {
        return this.cloneJson;
    }

    public String getCourseDescription() {
        return this.courseDescription;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseLogo() {
        return this.courseLogo;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseTeacher() {
        return this.courseTeacher;
    }

    public void setCloneJson(CourseCloneJson courseCloneJson) {
        this.cloneJson = courseCloneJson;
    }

    public void setCourseDescription(String str) {
        this.courseDescription = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setCourseLogo(String str) {
        this.courseLogo = str;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public void setCourseTeacher(String str) {
        this.courseTeacher = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.courseId);
        parcel.writeString(this.courseLogo);
        parcel.writeString(this.courseName);
        parcel.writeString(this.courseTeacher);
        parcel.writeString(this.courseDescription);
        parcel.writeParcelable(this.cloneJson, i11);
    }
}
