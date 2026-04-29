package com.chaoxing.mobile.group.topic;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Course;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseGroupInfo implements Parcelable {
    public static final Parcelable.Creator<CourseGroupInfo> CREATOR = new C14289a();
    private String classId;
    private String classInfos;
    private String courseId;
    private int position;
    private int role;
    private Course simpleCourseInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.CourseGroupInfo$a */
    public class C14289a implements Parcelable.Creator<CourseGroupInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseGroupInfo createFromParcel(Parcel in2) {
            return new CourseGroupInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseGroupInfo[] newArray(int size) {
            return new CourseGroupInfo[size];
        }
    }

    public CourseGroupInfo() {
        this.role = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getClassInfos() {
        return this.classInfos;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public int getPosition() {
        return this.position;
    }

    public int getRole() {
        return this.role;
    }

    public Course getSimpleCourseInfo() {
        return this.simpleCourseInfo;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setClassInfos(String classInfos) {
        this.classInfos = classInfos;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setSimpleCourseInfo(Course simpleCourseInfo) {
        this.simpleCourseInfo = simpleCourseInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.role);
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeString(this.classInfos);
        dest.writeInt(this.position);
        dest.writeParcelable(this.simpleCourseInfo, flags);
    }

    public CourseGroupInfo(Parcel in2) {
        this.role = -1;
        this.role = in2.readInt();
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.classInfos = in2.readString();
        this.position = in2.readInt();
        this.simpleCourseInfo = (Course) in2.readParcelable(Course.class.getClassLoader());
    }
}
