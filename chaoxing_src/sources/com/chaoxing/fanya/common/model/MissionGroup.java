package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MissionGroup implements Parcelable {
    public static final Parcelable.Creator<MissionGroup> CREATOR = new C7413a();
    private String classId;
    private String content;
    private String courseId;
    private int fid;

    /* renamed from: id */
    private String f23567id;
    private int isDelete;
    private String name;
    private int show;
    private int sort;
    private int type;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.MissionGroup$a */
    public class C7413a implements Parcelable.Creator<MissionGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MissionGroup createFromParcel(Parcel in2) {
            return new MissionGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MissionGroup[] newArray(int size) {
            return new MissionGroup[size];
        }
    }

    public MissionGroup(Parcel in2) {
        this.content = in2.readString();
        this.fid = in2.readInt();
        this.f23567id = in2.readString();
        this.isDelete = in2.readInt();
        this.uid = in2.readString();
        this.sort = in2.readInt();
        this.classId = in2.readString();
        this.name = in2.readString();
        this.courseId = in2.readString();
        this.type = in2.readInt();
        this.show = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public int getFid() {
        return this.fid;
    }

    public String getId() {
        return this.f23567id;
    }

    public int getIsDelete() {
        return this.isDelete;
    }

    public String getName() {
        return this.name;
    }

    public int getShow() {
        return this.show;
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

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setId(String id2) {
        this.f23567id = id2;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShow(int show) {
        this.show = show;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeInt(this.fid);
        dest.writeString(this.f23567id);
        dest.writeInt(this.isDelete);
        dest.writeString(this.uid);
        dest.writeInt(this.sort);
        dest.writeString(this.classId);
        dest.writeString(this.name);
        dest.writeString(this.courseId);
        dest.writeInt(this.type);
        dest.writeInt(this.show);
    }

    public MissionGroup() {
    }
}
