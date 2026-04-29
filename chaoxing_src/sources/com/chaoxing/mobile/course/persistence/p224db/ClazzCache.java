package com.chaoxing.mobile.course.persistence.p224db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"puid", "classId", "courseId"}, tableName = "ClazzCache")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzCache implements Parcelable {
    public static final Parcelable.Creator<ClazzCache> CREATOR = new C11565a();
    private String bbsid;
    private String chatid;

    @NonNull
    private String classId;
    private String clazzName;

    @NonNull
    private String courseId;
    private String courseName;
    private String fid;
    private String imgUrl;
    private int isMirror;
    private String personid;

    @NonNull
    private String puid;
    private int role;
    private String teacherfactor;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.ClazzCache$a */
    public class C11565a implements Parcelable.Creator<ClazzCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClazzCache createFromParcel(Parcel source) {
            return new ClazzCache(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClazzCache[] newArray(int size) {
            return new ClazzCache[size];
        }
    }

    public ClazzCache() {
        this.role = 4;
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

    public String getFid() {
        return this.fid;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getPersonid() {
        return this.personid;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRole() {
        return this.role;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public long getUpdateTime() {
        return this.updateTime;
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

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setPersonid(String personid) {
        this.personid = personid;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setTeacherfactor(String teacherfactor) {
        this.teacherfactor = teacherfactor;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeInt(this.isMirror);
        dest.writeString(this.fid);
        dest.writeString(this.chatid);
        dest.writeString(this.bbsid);
        dest.writeString(this.courseName);
        dest.writeString(this.clazzName);
        dest.writeString(this.teacherfactor);
        dest.writeString(this.imgUrl);
        dest.writeInt(this.role);
        dest.writeString(this.personid);
        dest.writeString(this.puid);
        dest.writeLong(this.updateTime);
    }

    public ClazzCache(Parcel in2) {
        this.role = 4;
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
        this.chatid = in2.readString();
        this.bbsid = in2.readString();
        this.courseName = in2.readString();
        this.clazzName = in2.readString();
        this.teacherfactor = in2.readString();
        this.imgUrl = in2.readString();
        this.role = in2.readInt();
        this.personid = in2.readString();
        this.puid = in2.readString();
        this.updateTime = in2.readLong();
    }
}
