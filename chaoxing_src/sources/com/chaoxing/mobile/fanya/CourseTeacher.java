package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTeacher implements Parcelable {
    public static final Parcelable.Creator<CourseTeacher> CREATOR = new C12237a();
    private String courseId;
    private Long createTime;

    /* renamed from: id */
    private String f42087id;
    private int indexOrder;
    private long lastModifyTime;
    private String personId;
    private String personName;
    private int role;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.CourseTeacher$a */
    public class C12237a implements Parcelable.Creator<CourseTeacher> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseTeacher createFromParcel(Parcel source) {
            return new CourseTeacher(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseTeacher[] newArray(int size) {
            return new CourseTeacher[size];
        }
    }

    public CourseTeacher() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseTeacher(Parcel in2) {
        this.courseId = in2.readString();
        this.createTime = (Long) in2.readValue(Long.class.getClassLoader());
        this.f42087id = in2.readString();
        this.indexOrder = in2.readInt();
        this.lastModifyTime = in2.readLong();
        this.personId = in2.readString();
        this.personName = in2.readString();
        this.role = in2.readInt();
        this.userId = in2.readString();
    }

    public String getCourseId() {
        return this.courseId;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public String getId() {
        return this.f42087id;
    }

    public int getIndexOrder() {
        return this.indexOrder;
    }

    public long getLastModifyTime() {
        return this.lastModifyTime;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getPersonName() {
        return this.personName;
    }

    public int getRole() {
        return this.role;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public void setId(String id2) {
        this.f42087id = id2;
    }

    public void setIndexOrder(int indexOrder) {
        this.indexOrder = indexOrder;
    }

    public void setLastModifyTime(long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseId);
        dest.writeValue(this.createTime);
        dest.writeString(this.f42087id);
        dest.writeInt(this.indexOrder);
        dest.writeLong(this.lastModifyTime);
        dest.writeString(this.personId);
        dest.writeString(this.personName);
        dest.writeInt(this.role);
        dest.writeString(this.userId);
    }
}
