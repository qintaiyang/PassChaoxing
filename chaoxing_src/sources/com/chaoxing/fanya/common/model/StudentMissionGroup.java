package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentMissionGroup implements Parcelable {
    public static final Parcelable.Creator<StudentMissionGroup> CREATOR = new C7424a();
    private String classId;
    private String content;
    private String courseId;
    private String createTime;
    private String fid;
    private transient boolean fold;

    /* renamed from: id */
    private int f23571id;
    private int isDelete;
    private String name;
    private int sort;
    private int type;
    private String uid;
    private String updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.StudentMissionGroup$a */
    public class C7424a implements Parcelable.Creator<StudentMissionGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentMissionGroup createFromParcel(Parcel source) {
            return new StudentMissionGroup(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentMissionGroup[] newArray(int size) {
            return new StudentMissionGroup[size];
        }
    }

    public StudentMissionGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentMissionGroup(Parcel in2) {
        this.content = in2.readString();
        this.fid = in2.readString();
        this.f23571id = in2.readInt();
        this.isDelete = in2.readInt();
        this.uid = in2.readString();
        this.createTime = in2.readString();
        this.sort = in2.readInt();
        this.classId = in2.readString();
        this.updateTime = in2.readString();
        this.name = in2.readString();
        this.courseId = in2.readString();
        this.type = in2.readInt();
    }

    public String getClassId() {
        return this.classId;
    }

    public String getContent() {
        return this.content;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public Object getCreateTime() {
        return this.createTime;
    }

    public String getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f23571id;
    }

    public int getIsDelete() {
        return this.isDelete;
    }

    public String getName() {
        return this.name;
    }

    public int getSort() {
        return this.sort;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public Object getUpdateTime() {
        return this.updateTime;
    }

    public boolean isFold() {
        return this.fold;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFold(boolean fold) {
        this.fold = fold;
    }

    public void setId(int id2) {
        this.f23571id = id2;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeString(this.fid);
        dest.writeInt(this.f23571id);
        dest.writeInt(this.isDelete);
        dest.writeString(this.uid);
        dest.writeString(this.createTime);
        dest.writeInt(this.sort);
        dest.writeString(this.classId);
        dest.writeString(this.updateTime);
        dest.writeString(this.name);
        dest.writeString(this.courseId);
        dest.writeInt(this.type);
    }
}
