package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LessonPlan implements Parcelable {
    public static final Parcelable.Creator<LessonPlan> CREATOR = new C17310a();
    private long courseId;
    private String courseName;
    private String createName;
    private long createTime;
    private long createUid;

    /* renamed from: id */
    private long f61853id;
    private int isDelete;
    private String name;
    private String teachPlanContent;
    private long updateTime;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.LessonPlan$a */
    public class C17310a implements Parcelable.Creator<LessonPlan> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonPlan createFromParcel(Parcel in2) {
            return new LessonPlan(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonPlan[] newArray(int size) {
            return new LessonPlan[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCreateName() {
        return this.createName;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getCreateUid() {
        return this.createUid;
    }

    public long getId() {
        return this.f61853id;
    }

    public int getIsDelete() {
        return this.isDelete;
    }

    public String getName() {
        return this.name;
    }

    public String getTeachPlanContent() {
        return this.teachPlanContent;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCreateName(String createName) {
        this.createName = createName;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreateUid(long createUid) {
        this.createUid = createUid;
    }

    public void setId(long id2) {
        this.f61853id = id2;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTeachPlanContent(String teachPlanContent) {
        this.teachPlanContent = teachPlanContent;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.teachPlanContent);
        dest.writeString(this.name);
        dest.writeLong(this.courseId);
        dest.writeLong(this.createUid);
        dest.writeLong(this.createTime);
        dest.writeLong(this.f61853id);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.isDelete);
        dest.writeString(this.courseName);
        dest.writeString(this.createName);
        dest.writeString(this.version);
    }

    public LessonPlan(Parcel in2) {
        this.teachPlanContent = in2.readString();
        this.name = in2.readString();
        this.courseId = in2.readLong();
        this.createUid = in2.readLong();
        this.createTime = in2.readLong();
        this.f61853id = in2.readLong();
        this.updateTime = in2.readLong();
        this.isDelete = in2.readInt();
        this.courseName = in2.readString();
        this.createName = in2.readString();
        this.version = in2.readString();
    }
}
