package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseInfo implements Parcelable {
    public static final Parcelable.Creator<CourseInfo> CREATOR = new C11523a();
    private String bbsid;
    private String chatid;
    private String classId;
    private String clazzName;
    private String courseId;
    private String courseName;
    private String courseSquareUrl;
    private String imgUrl;
    private int isCourseSquare;
    private String personid;
    private int role;
    private int teaRole;
    private String teacherfactor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CourseInfo$a */
    public class C11523a implements Parcelable.Creator<CourseInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseInfo createFromParcel(Parcel in2) {
            return new CourseInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseInfo[] newArray(int size) {
            return new CourseInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getChatid() {
        return this.chatid;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseSquareUrl() {
        return this.courseSquareUrl;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getIsCourseSquare() {
        return this.isCourseSquare;
    }

    public String getPersonid() {
        return this.personid;
    }

    public int getRole() {
        return this.role;
    }

    public int getTeaRole() {
        return this.teaRole;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setChatid(String chatid) {
        this.chatid = chatid;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseSquareUrl(String courseSquareUrl) {
        this.courseSquareUrl = courseSquareUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setIsCourseSquare(int isCourseSquare) {
        this.isCourseSquare = isCourseSquare;
    }

    public void setPersonid(String personid) {
        this.personid = personid;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setTeaRole(int teaRole) {
        this.teaRole = teaRole;
    }

    public void setTeacherfactor(String teacherfactor) {
        this.teacherfactor = teacherfactor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.teacherfactor);
        dest.writeString(this.imgUrl);
        dest.writeString(this.courseName);
        dest.writeInt(this.role);
        dest.writeInt(this.teaRole);
        dest.writeString(this.personid);
        dest.writeString(this.courseId);
        dest.writeInt(this.isCourseSquare);
        dest.writeString(this.courseSquareUrl);
        dest.writeString(this.classId);
        dest.writeString(this.bbsid);
        dest.writeString(this.chatid);
        dest.writeString(this.clazzName);
    }

    public CourseInfo(Parcel in2) {
        this.teacherfactor = in2.readString();
        this.imgUrl = in2.readString();
        this.courseName = in2.readString();
        this.role = in2.readInt();
        this.teaRole = in2.readInt();
        this.personid = in2.readString();
        this.courseId = in2.readString();
        this.isCourseSquare = in2.readInt();
        this.courseSquareUrl = in2.readString();
        this.classId = in2.readString();
        this.bbsid = in2.readString();
        this.chatid = in2.readString();
        this.clazzName = in2.readString();
    }
}
