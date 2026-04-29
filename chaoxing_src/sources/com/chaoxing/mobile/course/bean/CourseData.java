package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseData implements Parcelable {
    public static final Parcelable.Creator<CourseData> CREATOR = new C11522a();
    private String chatId;
    private String classId;
    private String clazzid;
    private String courseName;
    private String courseid;
    private String createrName;
    private String imageurl;
    private int isMain;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CourseData$a */
    public class C11522a implements Parcelable.Creator<CourseData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseData createFromParcel(Parcel source) {
            return new CourseData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseData[] newArray(int size) {
            return new CourseData[size];
        }
    }

    public CourseData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseData(Parcel in2) {
        this.chatId = in2.readString();
        this.classId = in2.readString();
        this.clazzid = in2.readString();
        this.courseid = in2.readString();
        this.courseName = in2.readString();
        this.createrName = in2.readString();
        this.imageurl = in2.readString();
        this.isMain = in2.readInt();
    }

    public String getChatId() {
        return this.chatId;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getClazzid() {
        return this.clazzid;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseid() {
        return this.courseid;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public int getIsMain() {
        return this.isMain;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setClazzid(String clazzid) {
        this.clazzid = clazzid;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseid(String courseid) {
        this.courseid = courseid;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public void setIsMain(int isMain) {
        this.isMain = isMain;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.chatId);
        dest.writeString(this.classId);
        dest.writeString(this.clazzid);
        dest.writeString(this.courseid);
        dest.writeString(this.courseName);
        dest.writeString(this.createrName);
        dest.writeString(this.imageurl);
        dest.writeInt(this.isMain);
    }

    public void readFromParcel(Parcel source) {
        this.chatId = source.readString();
        this.classId = source.readString();
        this.clazzid = source.readString();
        this.courseid = source.readString();
        this.courseName = source.readString();
        this.createrName = source.readString();
        this.imageurl = source.readString();
        this.isMain = source.readInt();
    }
}
